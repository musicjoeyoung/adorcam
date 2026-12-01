# Adorcam / AlkiVision C2 Reverse-Engineering Handoff

## Objective
Investigate and salvage an AlkiVision C2 battery IP camera using reverse engineering of the Adorcam Android app and its bundled SDK. The preferred outcome is local/custom provisioning and control without dependence on the Adorcam cloud, if technically feasible. Be evidence-driven: distinguish confirmed facts from hypotheses and avoid risky hardware actions, especially around the lithium battery.

## Working environment
- User is on an Intel MacBook Pro running macOS, using zsh.
- Project directory: `~/Projects/adorcam-re`
- XAPK: `~/Projects/adorcam-re/Adorcam_1.7.5_APKPure.xapk`
- Extracted XAPK directory: `extracted/`
- Main APK: `extracted/com.xm.adorcam.apk`
- JADX 1.5.7 manually extracted at `~/Projects/adorcam-re/jadx-tool/`
- Decompiled source tree: `~/Projects/adorcam-re/jadx-output/`
- Decompile command used:
  ```bash
  ./jadx-tool/bin/jadx -d jadx-output extracted/com.xm.adorcam.apk
  ```
- Java OpenJDK 25 installed.

## Camera and initial observations
- Camera: AlkiVision C2, using Adorcam app.
- Manual: https://manuals.plus/alkivision/alkivision-c2-security-cameras-wireless-outdoor
- Camera powers up, beeps and announces "awaiting Wi-Fi".
- Wi-Fi is 2.4 GHz compatible, QR-based onboarding.
- Tried standard Wi-Fi QR payload (`WIFI:T:WPA;S:...;P:...;;`); camera did not accept it. Beeping occurred, but setup was not successful.
- USB connection test on Mac via `system_profiler SPUSBDataType` did not reveal camera. Port may be charge-only; not conclusive without further testing.
- Camera disassembly was started, but main PCB is still behind housing. Avoid battery damage, puncturing, shorting or desoldering.

## QR provisioning format: confirmed from decompiled code
File:
`jadx-output/sources/com/xm/adorcam/activity/device/guide/QRCodeFragment.java`

Method `qrCodeString(...)` builds JSON containing:
- `ssid`: Wi-Fi SSID
- `pd`: Wi-Fi password
- `t`: bind token
- `c`: country code (default 1; China server path may use 86)

The QR payload format is approximately:
```json
{"ssid":"WIFI_NAME","pd":"WIFI_PASSWORD","t":"BIND_TOKEN","c":1}
```

Constants located in `com/xm/adorcam/common/Constants.java`:
- `JSON_BIND_TOKEN_KEY = "bind_token"`
- `JSON_C_KEY = "c"`
- `JSON_PD_KEY = "pd"`
- `JSON_SSID_KEY = "ssid"`
- `JSON_T_KEY = "t"`

`QRCodeFragment.bindToken()`:
- Reads SSID and password from bundle.
- Constructs QR JSON.
- Calls `XMAccountController.postP2pConnectInfo(...)`, a logging/telemetry request.
- Displays QR locally.

`getDevBindToken()`:
- Calls `XMAccountController.getBindDevToken()`.
- Receives `bind_token` in backend response.
- Stores token with timestamp and triggers EventBus to generate/display QR.
- Token is reused for less than 54 seconds (`54000 ms`) before fetching a new one.

## Cloud endpoint findings
File: `jadx-output/sources/com/xm/adorcam/utils/XMAccountController.java`
- `getBindDevToken()` calls `/device/family/token?zone=...`
- `postP2pConnectInfo(...)` posts JSON to `/user/logging/device`
- `getDevList()` GETs `/device/list`
- `getURL()` reads the configured server URL from local cache/MMKV.
- `OkHttpUtil.isNeedToken()` indicates most endpoints require app session authorization, except a limited set of login/registration/server-URL endpoints.

## Device metadata and cloud list
File: `jadx-output/sources/com/xm/adorcam/utils/cache/DataCacheUtil.java`
- `getDevList()` response objects are processed into local `DeviceInfo` records.
- `createHomeBaseDevice(...)` and `createCameraDevice(...)` map server-provided data.
- Metadata copied from `RespDeviceInfo` includes `device_sn`, `device_did`, `service_string`, `p2p_password`, device type, IP, MAC, current SSID, country/zone and other settings.
- This establishes that ordinary app device management uses cloud-provided device metadata; it does not establish that direct/local camera access necessarily requires cloud access.

API call:
```java
public static Call getDevList(OkHttpUtil.NetCall netCall) {
    return OkHttpUtil.getInstance().getDataAsyn(getURL() + AccountURLCommon.GET_DEV_LIST, netCall);
}
```
`GET_DEV_LIST` is `/device/list`.

## P2P Wi-Fi configuration SDK: confirmed
File: `jadx-output/sources/com/xm/sdk/apis/b.java`
- Wi-Fi configuration uses command 312 (`xMP2P_CMD_WIFI_CONFIG = 312`).
- `configWIFI(...)` calls a payload builder in `com/xm/sdk/struct/c/b.java`.

Payload builder creates JSON:
- `ssid`
- `passwd`
- `authType`
- `channel`
- `auto_connect` (set to 1)

This is a P2P SDK command, distinct from the QR payload scanned by the camera.

## Onboarding/discovery flow: confirmed
File: `jadx-output/sources/com/xm/adorcam/activity/device/guide/SearchHomeBaseFragment.java`
- Instantiates SDK class `SearchDID` with `SearchDIDListener`.
- `onSearchNewDevice(DevSearchInfo)` stops discovery if SN is non-null and advances onboarding.
- Calls `startSearch(bindToken, countryCode, URL)` after a 2-second delay.
- `DevSearchInfo` is passed into the subsequent `CameraConnectFragment`.

This is promising: an SDK-level discovery mechanism exists. Its underlying transport and whether it is local, cloud-assisted, UDP, etc. are not yet known.

## Bind check: confirmed
File: `jadx-output/sources/com/xm/adorcam/activity/device/guide/CameraConnectFragment.java`
- `checkBindDevice(token)` calls `XMAccountController.checkBindDev(token, ...)` repeatedly.
- On success, parses payload fields including device type and `device_sn`, calls `AddGuideActivity.createDeviceInfo(sn, type)`, and advances.
- Therefore the token also participates in a backend bind-status check after the discovery phase. The backend may be essential for completing account/device registration, but it is not yet established whether the device itself can be provisioned or controlled locally without that step.

## `DeviceInfo` / P2P connection
File: `jadx-output/sources/com/xm/adorcam/entity/DeviceInfo.java`
Fields include:
- `deviceSn`, `deviceDid`, `cameraChannel`, `serviceString`, `deviceType`, `ipAddr`, `macAddr`, `p2pPassword` (initial default `admin`), and camera settings.

`P2PStreamCall.connectDevice(DeviceInfo)`:
- Attempts an HTTP wake-device request (failure appears ignored).
- Cleans session data and checks for existing connection.
- Constructs P2P parameters using DID, serial, channel, username/password, service string and region.
- Username/password logic defaults to admin/admin when P2P password is null or `admin`; otherwise username is SN and stored password is used.
- Calls SDK `startConnectDevice(...)`, retries certain error codes.
- Cloud wake call may be a convenience rather than required; not yet proven.

## Relevant code paths already identified
- `QRCodeFragment.java`
- `SearchHomeBaseFragment.java`
- `CameraConnectFragment.java`
- `WifiConfigFragment.java`
- `XMAccountController.java`
- `DataCacheUtil.java`
- `DeviceInfo.java`
- `P2PStreamCall.java`
- SDK `SearchDID`
- SDK `DevSearchInfo`
- SDK P2P connection/config methods and command 312

## Immediate next investigation
1. Locate the actual `SearchDID` class:
   ```bash
   grep -Rni 'class SearchDID' jadx-output/sources/com/xm/sdk
   ```
2. Inspect `SearchDID` implementation and related SDK networking/discovery classes. Trace `startSearch(...)`, the bind token's role, listener callbacks, transport (LAN broadcast/multicast/UDP/cloud/etc.), and what fields are populated in `DevSearchInfo`.
3. Inspect `DevSearchInfo` and how its values are handed into `CameraConnectFragment` / `AddGuideActivity`.
4. Trace `XMAccountController.checkBindDev()` endpoint and payload, but do not assume cloud binding is required for local provisioning until evidence supports that.
5. Trace QR scanning behavior in camera firmware indirectly if possible; do not assume token is solely an authorization value—it may be part of the discovery/provisioning protocol.
6. Look for SDK native libraries (`.so`) and JNI/native code. JADX Java output may not contain the transport implementation. Inspect `jadx-output/resources`, APK lib folders and SDK packaged resources.
7. Continue one focused step at a time; summarize evidence and uncertainty as findings.

## Working approach / safety
- Prefer static analysis and narrow targeted commands.
- Do not dump huge grep output unnecessarily.
- Keep the project findings in a persistent Markdown document as investigation progresses.
- Do not expose the camera or test network to unnecessary risk; avoid unsafe battery handling.
- Goal is a custom local solution, if feasible, not to bypass security of unrelated devices. This is the user's own camera.

## Follow-up findings: SDK discovery packet (2026-12-01)

### Confirmed local transport
`jadx-output/sources/com/xm/sdk/interfaces/match/SearchDID.java` implements discovery entirely through Java `DatagramSocket` calls:
- Sends UDP datagrams to IPv4 broadcast `255.255.255.255:5001`, every 200 ms, for a default 6-second window (the app uses this default duration).
- Receives on the same socket, with a 1-second receive timeout.
- Also accepts a caller-supplied timeout via `startSearch(long)`.
- No HTTP/cloud call occurs in `SearchDID` itself. This confirms local broadcast discovery exists; it does not prove the camera's later provisioning/binding flow can complete offline.

### Search request layout and inputs
`jadx-output/sources/com/xm/sdk/struct/a.java` builds requests with a 16-byte header: 32-bit marker `296362683`, command `512`, a 32-bit request length (16, 20, or 84 depending on overload), and a zero word. The 3-argument overload used by the app then places:
- bind token string at byte offset 16 in a fixed 32-byte slot,
- country code integer at offset 32,
- server URL string at offset 36 in a fixed 64-byte slot.

The app calls `startSearch(token, countryCode, URL)` after a 2-second delay in `SearchHomeBaseFragment`. Thus token, country code, and URL are broadcast over the local network in the discovery request (the Java builder shows no encryption in this frame). A device may use these values when responding or provisioning, but the specific semantic role of each remains unproven. The receiver response parser recognizes marker `1437226410` and extracts DID, optional SN, IP, device type, version, and online/channel count from fixed-width fields. A second response format is accumulated and parsed as a command/length framed packet; command 513 can provide SN and type.

### App handling and caveats
The guide advances when a discovery callback has a non-null SN. `DevSearchInfo` can carry DID, SN, IP, device type/version, and online/channel count. Although `nextPager()` accepts this object, the observed method only advances the pager and does not visibly persist its values there; the next page's bind check polls `/device/family/check/{token}`. Backend registration therefore remains a separate step.

More precisely, `CameraConnectFragment.checkBindDevice(token)` polls that endpoint every 5 seconds while setup progress is below 95. A successful response supplies `device_type` and `device_sn`, which the app passes to `AddGuideActivity.createDeviceInfo(...)`; the app then advances. The local discovery callback is therefore a gate to get into the polling screen, while the server response supplies the identity used by the rest of the app. This makes cloud binding necessary for this app's normal onboarding path, but still says nothing conclusive about whether a device can accept Wi-Fi credentials locally and then operate through another client.

The SDK contains a separate `SearchLan` class which also broadcasts to UDP port 5001, but it uses a different JSON-style request builder and appears to be a distinct LAN query path. No `.so` native libraries were found under `extracted/` or `jadx-output/`; the discovery path examined here is Java, though this does not rule out native code elsewhere in the APK container.

### Next useful step
Trace the exact camera response/provisioning behavior by examining command `512`/`513` handling and request builder consumers in the SDK, then inspect `/device/family/check/{token}` response handling. If doing live network capture later, first use a controlled isolated 2.4 GHz test network; discovery broadcast is local but contains the bind token and configured server URL.
