#!/usr/bin/env python3
"""Generate the JSON QR format used by Adorcam's battery-camera setup flow."""

import argparse
import getpass
import json
import shutil
import subprocess
import sys


def main() -> int:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("-o", "--output", default="camera-setup-qr.png", help="PNG path (default: %(default)s)")
    parser.add_argument("-c", "--country", type=int, default=1, help="Adorcam country/region code (default: %(default)s)")
    args = parser.parse_args()

    encoder = shutil.which("qrencode")
    if encoder is None:
        sys.exit("qrencode is required. On macOS, install it with: brew install qrencode")

    ssid = input("2.4 GHz Wi-Fi name (SSID): ")
    password = getpass.getpass("Wi-Fi password (input hidden): ")
    token = getpass.getpass("Adorcam bind token (press Return to try without one): ")

    # These exact keys are emitted by Adorcam 1.7.5's QRCodeFragment.
    payload = json.dumps(
        {"ssid": ssid, "pd": password, "t": token, "c": args.country},
        ensure_ascii=False,
        separators=(",", ":"),
    )
    subprocess.run(
        [encoder, "-o", args.output, "-s", "12", "-m", "4", "-l", "H"],
        input=payload,
        text=True,
        check=True,
    )
    print(f"QR image saved to {args.output}")
    if not token:
        print("No bind token was included. This may provision Wi-Fi while cloud binding remains unavailable.")
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
