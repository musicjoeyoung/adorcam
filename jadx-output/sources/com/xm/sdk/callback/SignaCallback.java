package com.xm.sdk.callback;

import com.xm.sdk.interfaces.av.StreamListener;
import com.xm.sdk.log.XMLog;
import com.xm.sdk.struct.APPToDevS;
import com.xm.sdk.struct.b;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class SignaCallback {
    StreamListener a;
    private OnCustomSendCallback b;

    public SignaCallback(StreamListener streamListener) {
        this.a = streamListener;
    }

    private void a(int i, JSONObject jSONObject) {
        int i2;
        int i3;
        String str;
        if (i == 16) {
            this.a.onSetDeviceSceneModeProcResult(jSONObject);
        }
        if (i == 17) {
            this.a.onSetCameraSwitchProcResult(jSONObject);
            return;
        }
        switch (i) {
            case 1:
                if (jSONObject != null) {
                    try {
                        if (jSONObject.toString().contains("devtype")) {
                            b.a = jSONObject.getInt("devtype");
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                this.a.onStartConnect(jSONObject);
                break;
            case 2:
                this.a.onStartVideoStreamProcResult(jSONObject);
                break;
            case 3:
                this.a.onStopVideoStreamProcResult(jSONObject);
                break;
            case 4:
                this.a.onOpenCameraMicProcResult(jSONObject);
                break;
            case 5:
                this.a.onCloseCameraMicProcResult(jSONObject);
                break;
            case 6:
                this.a.onOpenCameraSpeakerProcResult(jSONObject);
                break;
            case 7:
                this.a.onCloseCameraSpeakerProcResult(jSONObject);
                break;
            case 8:
                this.a.onStartAudioStreamProcResult(jSONObject);
                break;
            case 9:
                this.a.onStopAudioStreamProcResult(jSONObject);
                break;
            case 10:
                this.a.onStartTalkbackProcResult(jSONObject);
                break;
            case 11:
                this.a.onStopTalkbackProcResult(jSONObject);
                break;
            case 12:
                this.a.onxMP2P_CMD_SET_OPT_CHANNEL(jSONObject);
                break;
            case 13:
                this.a.onSetVideoResolutionProcResult(jSONObject);
                break;
            case 14:
                this.a.onGetWiFiListInfoProcResult(jSONObject);
                break;
            default:
                if (i != 21) {
                    if (i != 23) {
                        if (i != 41) {
                            if (i != 43) {
                                if (i != 400) {
                                    if (i != 2000) {
                                        if (i != 2002) {
                                            if (i != 9999) {
                                                if (i != 900) {
                                                    if (i != 901) {
                                                        switch (i) {
                                                            case APPToDevS.xMP2P_CMD_GET_LEDCTRL /* 328 */:
                                                                this.a.onGetLightSwitchProcResult(jSONObject);
                                                                break;
                                                            case APPToDevS.xMP2P_CMD_SET_LEDCTRL /* 329 */:
                                                                this.a.onSetLightSwitchProcResult(jSONObject);
                                                                break;
                                                            case APPToDevS.xMP2P_CMD_GET_ALARMTIME /* 330 */:
                                                                this.a.onGetAlarmTimeProcResult(jSONObject);
                                                                break;
                                                            case APPToDevS.xMP2P_CMD_SET_ALARMTIME /* 331 */:
                                                                this.a.onSetAlarmTimeProcResult(jSONObject);
                                                                break;
                                                            case APPToDevS.xMP2P_CMD_GET_RECAIFLAG /* 332 */:
                                                                this.a.onGetAudioRecCalFlagProcResult(jSONObject);
                                                                break;
                                                            case APPToDevS.xMP2P_CMD_SET_RECAIFLAG /* 333 */:
                                                                this.a.onSetAudioRecCalFlagProcResult(jSONObject);
                                                                break;
                                                            case APPToDevS.xMP2P_CMD_GET_CIRCFLAG /* 334 */:
                                                                this.a.onGetSDCardRecycleFlagProcResult(jSONObject);
                                                                break;
                                                            case APPToDevS.xMP2P_CMD_SET_CIRCFLAG /* 335 */:
                                                                this.a.onSetSDCardRecycleFlagProcResult(jSONObject);
                                                                break;
                                                            case APPToDevS.xMP2P_CMD_GET_SADTHR /* 336 */:
                                                                this.a.onGetMotionDetectionLevelProcResult(jSONObject);
                                                                break;
                                                            case APPToDevS.xMP2P_CMD_SET_SADTHR /* 337 */:
                                                                this.a.onSetMotionDetectionLevelProcResult(jSONObject);
                                                                break;
                                                            case APPToDevS.xMP2P_CMD_GET_RECFILETIME /* 338 */:
                                                                this.a.onGetRecFileTimeProcResult(jSONObject);
                                                                break;
                                                            case APPToDevS.xMP2P_CMD_SET_RECFILETIME /* 339 */:
                                                                this.a.onSetRecFileTimeProcResult(jSONObject);
                                                                break;
                                                            case APPToDevS.xMP2P_CMD_GET_VIDEOCSCATTR /* 340 */:
                                                                this.a.onGetVideoSCATTRProcResult(jSONObject);
                                                                break;
                                                            case APPToDevS.xMP2P_CMD_SET_VIDEOCSCATTR /* 341 */:
                                                                this.a.onSetVideoSCATTRProcResult(jSONObject);
                                                                break;
                                                            case APPToDevS.xMP2P_CMD_GET_RECMODE /* 342 */:
                                                                this.a.onGetRecModeProcResult(jSONObject);
                                                                break;
                                                            case APPToDevS.xMP2P_CMD_SET_RECMODE /* 343 */:
                                                                this.a.onSetRecModeProcResult(jSONObject);
                                                                break;
                                                            case APPToDevS.xMP2P_CMD_GET_PLANALARM /* 344 */:
                                                                this.a.onGetPlanAlarmSwitchProcResult(jSONObject);
                                                                break;
                                                            case APPToDevS.xMP2P_CMD_SET_PLANALARM /* 345 */:
                                                                this.a.onSetPlanAlarmSwitchProcResult(jSONObject);
                                                                break;
                                                            case APPToDevS.xMP2P_CMD_GET_IFOSDDISPLAY /* 346 */:
                                                                this.a.onGetOSDDisplayProcResult(jSONObject);
                                                                break;
                                                            case APPToDevS.xMP2P_CMD_SET_IFOSDDISPLAY /* 347 */:
                                                                this.a.onSetOSDDisplayProcResult(jSONObject);
                                                                break;
                                                            case APPToDevS.xMP2P_CMD_GET_LIGHTMODE /* 348 */:
                                                                this.a.onGetCorridorLightsModeProcResult(jSONObject);
                                                                break;
                                                            case 349:
                                                                this.a.onSetCorridorLightsModeProcResult(jSONObject);
                                                                break;
                                                            case APPToDevS.xMP2P_CMD_CTR_LIGHT /* 350 */:
                                                                this.a.onSetCorridorLightsSwitchProcResult(jSONObject);
                                                                break;
                                                            case 351:
                                                                this.a.onGetCorridorLightsSwitchProcResult(jSONObject);
                                                                break;
                                                            case APPToDevS.xMP2P_CMD_GET_ALARMSOUNDSTATUS /* 352 */:
                                                                this.a.onGetAlarmSoundStatusProcResult(jSONObject);
                                                                break;
                                                            case 353:
                                                                this.a.onSetAlarmSoundStatusProcResult(jSONObject);
                                                                break;
                                                            default:
                                                                switch (i) {
                                                                    case APPToDevS.xMP2P_CMD_SET_VIDEO_FRAME_RATE /* 355 */:
                                                                        this.a.onSetVideoFrameRateProcResult(jSONObject);
                                                                        break;
                                                                    case APPToDevS.xMP2P_CMD_GET_VIDEO_FRAME_RATE /* 356 */:
                                                                        this.a.onGetVideoFrameRateProcResult(jSONObject);
                                                                        break;
                                                                    case APPToDevS.xMP2P_CMD_GET_PRES_BUTTON_LED /* 357 */:
                                                                        this.a.onGetPresButtonLedProcResult(jSONObject);
                                                                        break;
                                                                    case APPToDevS.xMP2P_CMD_SET_PRES_BUTTON_LED /* 358 */:
                                                                        this.a.onSetPresButtonLedProcResult(jSONObject);
                                                                        break;
                                                                    case APPToDevS.XMP2P_CMD_GET_TAMPER_ALARM /* 359 */:
                                                                        this.a.onGetCameraTamperAlarmProcResult(jSONObject);
                                                                        break;
                                                                    case APPToDevS.XMP2P_CMD_SET_TAMPER_ALARM /* 360 */:
                                                                        this.a.onSetMagnetSensorResult(jSONObject);
                                                                        this.a.onSetCameraTamperAlarmProcResult(jSONObject);
                                                                        break;
                                                                    case APPToDevS.xMP2P_CMD_GET_DEVICE_SOUND_STATUS /* 361 */:
                                                                        this.a.onGetBaseStationToneProcResult(jSONObject);
                                                                        break;
                                                                    case APPToDevS.xMP2P_CMD_SET_DEVICE_SOUND_STATUS /* 362 */:
                                                                        this.a.onSetBaseStationToneProcResult(jSONObject);
                                                                        break;
                                                                    case APPToDevS.xMP2P_CMD_SET_AUTO_ANSWER /* 363 */:
                                                                        this.a.onSetCameraAutoAnswerProcResult(jSONObject);
                                                                        break;
                                                                    case APPToDevS.xMP2P_CMD_GET_AUTO_ANSWER /* 364 */:
                                                                        this.a.onGetCameraAutoAnswerProcResult(jSONObject);
                                                                        break;
                                                                    case APPToDevS.xMP2P_CMD_GET_CAMERA_SOUND_STATUS /* 365 */:
                                                                        this.a.onGetCameraToneProcResult(jSONObject);
                                                                        break;
                                                                    case APPToDevS.xMP2P_CMD_SET_CAMERA_SOUND_STATUS /* 366 */:
                                                                        this.a.onSetCameraToneProcResult(jSONObject);
                                                                        break;
                                                                    case APPToDevS.xMP2P_CMD_SET_DSP_VOL /* 367 */:
                                                                        this.a.onSetCameraVolumeProcResult(jSONObject);
                                                                        break;
                                                                    case APPToDevS.xMP2P_CMD_GET_DSP_VOL /* 368 */:
                                                                        this.a.onGetCameraVolumeProcResult(jSONObject);
                                                                        break;
                                                                    default:
                                                                        switch (i) {
                                                                            case APPToDevS.xMP2P_CMD_SET_GRAVITY_SENSOR /* 371 */:
                                                                                this.a.onSetGravitySensorResult(jSONObject);
                                                                                break;
                                                                            case APPToDevS.xMP2P_CMD_SET_MAGNET_SENSOR /* 372 */:
                                                                                this.a.onSetMagnetSensorResult(jSONObject);
                                                                                break;
                                                                            case APPToDevS.xMP2P_CMD_SYNC_DOOR_VOICE /* 373 */:
                                                                                this.a.onSyncQuickVoiceResult(jSONObject);
                                                                                break;
                                                                            default:
                                                                                switch (i) {
                                                                                    case APPToDevS.xMP2P_CMD_SET_CONNECT_WIFI_STATUS /* 375 */:
                                                                                        this.a.onSetWiFiConnectStatusProcResult(jSONObject);
                                                                                        break;
                                                                                    case APPToDevS.xMP2P_CMD_GET_CAMERA_LIST /* 376 */:
                                                                                        this.a.onGetCameraStatusListProcResult(jSONObject);
                                                                                        break;
                                                                                    case APPToDevS.xMP2P_CMD_SET_DEVICE_MIC_VOL /* 377 */:
                                                                                        this.a.onSetDeviceMicVolProcResult(jSONObject);
                                                                                        break;
                                                                                    case APPToDevS.xMP2P_CMD_SET_DEVICE_SHAKING /* 378 */:
                                                                                        this.a.onCtrlMotorPTZProcResult(jSONObject);
                                                                                        break;
                                                                                    case APPToDevS.xMP2P_CMD_QUICK_REPLY_UPDATE /* 379 */:
                                                                                        this.a.onUpdateQuickReplyListProcResult(jSONObject);
                                                                                        break;
                                                                                    case APPToDevS.xMP2P_CMD_QUICK_REPLY_PLAY /* 380 */:
                                                                                        this.a.onPlayQuickReplyProcResult(jSONObject);
                                                                                        break;
                                                                                    case APPToDevS.XMP2P_CMD_SET_DINGTONE_MODEL /* 381 */:
                                                                                        this.a.onConfigTinkleModeProcResult(jSONObject);
                                                                                        break;
                                                                                    case APPToDevS.XMP2P_CMD_SET_DINGTONE_VOICE_TYPE /* 382 */:
                                                                                        this.a.onConfigTinkleMusicProcResult(jSONObject);
                                                                                        break;
                                                                                    case APPToDevS.XMP2P_CMD_SET_DINGTONE_VOLUME /* 383 */:
                                                                                        this.a.onSetTinkleVolumeProcResult(jSONObject);
                                                                                        break;
                                                                                    case APPToDevS.XMP2P_CMD_SET_DINGTONE_BELL_REFRESH /* 384 */:
                                                                                        this.a.onNotifyTinkleSyncRingProcResult(jSONObject);
                                                                                        break;
                                                                                    case APPToDevS.XMP2P_CMD_SET_DINGTONE_CHECK_UPDATES /* 385 */:
                                                                                        this.a.onNotifyTinkleCheckVersionProcResult(jSONObject);
                                                                                        break;
                                                                                    case APPToDevS.XMP2P_CMD_SET_DINGTONE_DELETE /* 386 */:
                                                                                        this.a.onCleanTinkleProcResult(jSONObject);
                                                                                        break;
                                                                                    default:
                                                                                        switch (i) {
                                                                                            case 1000:
                                                                                                this.a.onFactoryDeviceProcResult(jSONObject);
                                                                                                break;
                                                                                            case 1001:
                                                                                                this.a.onClearCameraMatchInfoProcResult(jSONObject);
                                                                                                break;
                                                                                            case 1002:
                                                                                            case 1004:
                                                                                                this.a.onNotifyGateWayNewVersionProcResult(jSONObject);
                                                                                                break;
                                                                                            case 1003:
                                                                                                this.a.onResetCameraParamWithChannelProcResult(jSONObject);
                                                                                                break;
                                                                                            case 1005:
                                                                                                this.a.onGatewayRegisterProcResult(jSONObject);
                                                                                                break;
                                                                                            default:
                                                                                                switch (i) {
                                                                                                    case 25:
                                                                                                        this.a.onSetCameraWorkModeProcResult(jSONObject);
                                                                                                        break;
                                                                                                    case 26:
                                                                                                        this.a.onAddCameraProcResult(jSONObject);
                                                                                                        break;
                                                                                                    case 27:
                                                                                                    case 28:
                                                                                                        this.a.onSetSpotlightProcResult(jSONObject);
                                                                                                        break;
                                                                                                    case 29:
                                                                                                        this.a.onMqttCtrlProResult(jSONObject);
                                                                                                        break;
                                                                                                    default:
                                                                                                        switch (i) {
                                                                                                            case 100:
                                                                                                                this.a.onGetDeviceInformationProcResult(jSONObject);
                                                                                                                break;
                                                                                                            case 101:
                                                                                                                this.a.onGetCameraBatteryProcResult(jSONObject);
                                                                                                                break;
                                                                                                            case 102:
                                                                                                                this.a.onGetSDCardInformationProcResult(jSONObject);
                                                                                                                break;
                                                                                                            case 103:
                                                                                                                this.a.onGetCameraInfoProcResult(jSONObject);
                                                                                                                break;
                                                                                                            case 104:
                                                                                                                this.a.onGetRecordFileCfgLenProcResult(jSONObject);
                                                                                                                break;
                                                                                                            case 105:
                                                                                                                this.a.onGetMotionDetectParamProcResult(jSONObject);
                                                                                                                break;
                                                                                                            case 106:
                                                                                                                this.a.onGetMotionDetectStatusProcResult(jSONObject);
                                                                                                                break;
                                                                                                            case 107:
                                                                                                                this.a.onGetArmingInfoProcResult(jSONObject);
                                                                                                                break;
                                                                                                            case 108:
                                                                                                                this.a.onGetArmStatusProcResult(jSONObject);
                                                                                                                break;
                                                                                                            case 109:
                                                                                                                this.a.onGetMirrorModeProcResult(jSONObject);
                                                                                                                break;
                                                                                                            case 110:
                                                                                                                this.a.onGetIRModeProcResult(jSONObject);
                                                                                                                break;
                                                                                                            case 111:
                                                                                                                this.a.onGetPIRSwitchProcResult(jSONObject);
                                                                                                                break;
                                                                                                            case 112:
                                                                                                                this.a.onGetPIRSensitivityProcResult(jSONObject);
                                                                                                                break;
                                                                                                            case 113:
                                                                                                                this.a.onGetCameraLockStatusProcResult(jSONObject);
                                                                                                                break;
                                                                                                            default:
                                                                                                                switch (i) {
                                                                                                                    case 115:
                                                                                                                        this.a.onGetUpdateStatusProcResult(jSONObject);
                                                                                                                        break;
                                                                                                                    case 116:
                                                                                                                        this.a.onSearchRecordDateListProcResult(jSONObject);
                                                                                                                        break;
                                                                                                                    case 117:
                                                                                                                        this.a.onSearchRecordFileListProcResult(jSONObject);
                                                                                                                        break;
                                                                                                                    case 118:
                                                                                                                        this.a.onStartFetchRecThumbProcResult(jSONObject);
                                                                                                                        break;
                                                                                                                    case 119:
                                                                                                                        this.a.onStopFetchRecThumbProcResult(jSONObject);
                                                                                                                        break;
                                                                                                                    case 120:
                                                                                                                        this.a.onDeleteRecFileOfStorageProcResult(jSONObject);
                                                                                                                        break;
                                                                                                                    case 121:
                                                                                                                        this.a.onGetDeviceConnectedSessionNumProcResult(jSONObject);
                                                                                                                        break;
                                                                                                                    case 122:
                                                                                                                        this.a.onGetAllTimeRecordParamProcResult(jSONObject);
                                                                                                                        break;
                                                                                                                    case 123:
                                                                                                                        this.a.onGetCameraSignalProcResult(jSONObject);
                                                                                                                        break;
                                                                                                                    case 124:
                                                                                                                        this.a.onGetCameraUSBStatusProcResult(jSONObject);
                                                                                                                        break;
                                                                                                                    default:
                                                                                                                        switch (i) {
                                                                                                                            case 126:
                                                                                                                                this.a.onSetRadarSensitivityProResult(jSONObject);
                                                                                                                                break;
                                                                                                                            case 127:
                                                                                                                                this.a.onSetWideDynaRangeResult(jSONObject);
                                                                                                                                break;
                                                                                                                            case 128:
                                                                                                                                this.a.onSetPowerFreqResult(jSONObject);
                                                                                                                                break;
                                                                                                                            case APPToDevS.xMP2P_CMD_SET_VOICE_CODE /* 129 */:
                                                                                                                                this.a.onSetVoiceCodeProcResult(jSONObject);
                                                                                                                                break;
                                                                                                                            case APPToDevS.xMP2P_CMD_GET_DSP_STATUS /* 130 */:
                                                                                                                                this.a.onGetDSPStatusProResult(jSONObject);
                                                                                                                                break;
                                                                                                                            case APPToDevS.xMP2P_CMD_SET_CHARGE_MODE /* 131 */:
                                                                                                                                this.a.onSetChargeModeResult(jSONObject);
                                                                                                                                break;
                                                                                                                            default:
                                                                                                                                switch (i) {
                                                                                                                                    case 200:
                                                                                                                                        this.a.onPlayDeviceRecordVideoProcResult(jSONObject);
                                                                                                                                        break;
                                                                                                                                    case 201:
                                                                                                                                        this.a.onPlayRecViewCtrlProcResult(jSONObject);
                                                                                                                                        break;
                                                                                                                                    case 202:
                                                                                                                                        this.a.onPlayRecOffsetCtrlProcResult(jSONObject);
                                                                                                                                        break;
                                                                                                                                    default:
                                                                                                                                        switch (i) {
                                                                                                                                            case 300:
                                                                                                                                                this.a.onSetToneLanguageProcResult(jSONObject);
                                                                                                                                                break;
                                                                                                                                            case 301:
                                                                                                                                                this.a.onChangeDevicePasswordProcResult(jSONObject);
                                                                                                                                                break;
                                                                                                                                            case 302:
                                                                                                                                                this.a.onFormatSDCardProcResult(jSONObject);
                                                                                                                                                break;
                                                                                                                                            case 303:
                                                                                                                                                this.a.onSetRecFileLengthByTimeProcResult(jSONObject);
                                                                                                                                                break;
                                                                                                                                            case 304:
                                                                                                                                                this.a.onSetMotionDetectParamProcResult(jSONObject);
                                                                                                                                                break;
                                                                                                                                            case 305:
                                                                                                                                                this.a.onSetResolutionProcResult(jSONObject);
                                                                                                                                                break;
                                                                                                                                            case 306:
                                                                                                                                                this.a.onSetBitRateProcResult(jSONObject);
                                                                                                                                                break;
                                                                                                                                            case 307:
                                                                                                                                                this.a.onSetMirrorModeProcResult(jSONObject);
                                                                                                                                                break;
                                                                                                                                            case 308:
                                                                                                                                                this.a.onSetIRModeProcResult(jSONObject);
                                                                                                                                                break;
                                                                                                                                            case 309:
                                                                                                                                                this.a.onSetPIRSwitchProcResult(jSONObject);
                                                                                                                                                break;
                                                                                                                                            case 310:
                                                                                                                                                this.a.onSetPIRSensitivityProcResult(jSONObject);
                                                                                                                                                break;
                                                                                                                                            case 311:
                                                                                                                                                this.a.onSetArmingInfoProcResult(jSONObject);
                                                                                                                                                break;
                                                                                                                                            case 312:
                                                                                                                                                this.a.onConfigWIFIProcResult(jSONObject);
                                                                                                                                                break;
                                                                                                                                            case 313:
                                                                                                                                                this.a.onSyncDevicetimeProcResult(jSONObject);
                                                                                                                                                break;
                                                                                                                                            case 314:
                                                                                                                                                this.a.onRebootDeviceProcResult(jSONObject);
                                                                                                                                                break;
                                                                                                                                            case 315:
                                                                                                                                                this.a.onGetDeviceTimeProcResult(jSONObject);
                                                                                                                                                break;
                                                                                                                                            default:
                                                                                                                                                switch (i) {
                                                                                                                                                    case 317:
                                                                                                                                                        this.a.onxMP2P_CMD_SET_PLANRECORDINFO(jSONObject);
                                                                                                                                                        break;
                                                                                                                                                    case 318:
                                                                                                                                                        this.a.onxMP2P_CMD_GET_PLANRECORDINFO(jSONObject);
                                                                                                                                                        break;
                                                                                                                                                    case APPToDevS.xMP2P_CMD_SET_VIDEOMODE /* 319 */:
                                                                                                                                                        this.a.onSetCameraVideoMode(jSONObject);
                                                                                                                                                        break;
                                                                                                                                                    case APPToDevS.xMP2P_CMD_GET_VIDEOMODE /* 320 */:
                                                                                                                                                        this.a.onGetCameraVideoMode(jSONObject);
                                                                                                                                                        break;
                                                                                                                                                    case APPToDevS.xMP2P_CMD_SET_VIDEORATE /* 321 */:
                                                                                                                                                        this.a.onSetVideoQualityProcResult(jSONObject);
                                                                                                                                                        break;
                                                                                                                                                    case APPToDevS.xMP2P_CMD_GET_VIDEORATE /* 322 */:
                                                                                                                                                        this.a.onGetCameraClarityProcResult(jSONObject);
                                                                                                                                                        break;
                                                                                                                                                    case APPToDevS.xMP2P_CMD_SET_VIDEOAREAPTZ /* 323 */:
                                                                                                                                                        this.a.onxMP2P_CMD_SET_VIDEOAREAPTZ(jSONObject);
                                                                                                                                                        break;
                                                                                                                                                    case APPToDevS.xMP2P_CMD_GET_VIDEOAREAPTZ /* 324 */:
                                                                                                                                                        this.a.onxMP2P_CMD_GET_VIDEOAREAPTZ(jSONObject);
                                                                                                                                                        break;
                                                                                                                                                    case APPToDevS.xMP2P_CMD_SET_AUDIOVOL /* 325 */:
                                                                                                                                                        this.a.onSetDeviceAudioVolProcResult(jSONObject);
                                                                                                                                                        break;
                                                                                                                                                    case APPToDevS.xMP2P_CMD_GET_AUDIOVOL /* 326 */:
                                                                                                                                                        this.a.onGetDeviceAudioVolProcResult(jSONObject);
                                                                                                                                                        break;
                                                                                                                                                }
                                                                                                                                                break;
                                                                                                                                        }
                                                                                                                                        break;
                                                                                                                                }
                                                                                                                                break;
                                                                                                                        }
                                                                                                                        break;
                                                                                                                }
                                                                                                                break;
                                                                                                        }
                                                                                                        break;
                                                                                                }
                                                                                                break;
                                                                                        }
                                                                                        break;
                                                                                }
                                                                                break;
                                                                        }
                                                                        break;
                                                                }
                                                                break;
                                                        }
                                                    } else {
                                                        this.a.onManualRecordVideoProcResult(jSONObject);
                                                        break;
                                                    }
                                                } else {
                                                    this.a.onManualSnapshotProcResult(jSONObject);
                                                    break;
                                                }
                                            } else {
                                                if (jSONObject.has("CommId")) {
                                                    try {
                                                        if (this.b != null) {
                                                            int i4 = jSONObject.getInt("CommId");
                                                            if (i4 == 1 || i4 == 2) {
                                                                i2 = jSONObject.getInt("TotalPacket");
                                                                i3 = jSONObject.getInt("CurPacket");
                                                            } else {
                                                                i2 = 0;
                                                                i3 = 0;
                                                            }
                                                            XMLog.log(jSONObject.toString());
                                                            if (i4 == 0) {
                                                                this.b.onSendResult(0, i2, i3);
                                                                str = "错误";
                                                            } else if (i4 == 1) {
                                                                this.b.onSendResult(1, i2, i3);
                                                                str = "有丢包";
                                                            } else if (i4 == 2) {
                                                                this.b.onSendResult(2, i2, i3);
                                                                str = "正常接收数据";
                                                            } else if (i4 == 3) {
                                                                this.b.onSendResult(3, i2, i3);
                                                                str = "接收所有数据完成";
                                                            }
                                                            XMLog.log(str);
                                                        }
                                                    } catch (Exception e2) {
                                                        e2.printStackTrace();
                                                    }
                                                }
                                                this.a.onSendCustomParameterResult(jSONObject);
                                                break;
                                            }
                                        } else {
                                            this.a.onDebugModeProcResult(jSONObject);
                                            break;
                                        }
                                    } else {
                                        this.a.onUploadDeviceLogProcResult(jSONObject);
                                        break;
                                    }
                                } else {
                                    this.a.onLockCameraProcResult(jSONObject);
                                    break;
                                }
                            } else {
                                this.a.onSetCameraScreenBrightnessProcResult(jSONObject);
                                break;
                            }
                        } else {
                            this.a.onSyncDeviceInfoProcResult(jSONObject);
                            break;
                        }
                    } else {
                        this.a.onOptionSDCardProcResult(jSONObject);
                        break;
                    }
                } else {
                    this.a.onSetCameraAlarmVolumeProcResult(jSONObject);
                    break;
                }
                break;
        }
    }

    private boolean a(String str) {
        return str.startsWith("ZTZF") || str.startsWith("DDMPP") || str.startsWith("DMS");
    }

    private void b(int i, JSONObject jSONObject) {
        if (i == 10) {
            this.a.onGetDeviceInformationProcResult(jSONObject);
        }
        if (i == 401) {
            this.a.onSetCameraBackgroundModeProcResult(jSONObject);
            return;
        }
        if (i == 305) {
            this.a.onSetResolutionProcResult(jSONObject);
            return;
        }
        if (i == 306) {
            this.a.onSetBitRateProcResult(jSONObject);
            return;
        }
        switch (i) {
            case 1:
                if (jSONObject != null) {
                    try {
                        if (jSONObject.toString().contains("devtype")) {
                            b.a = jSONObject.getInt("devtype");
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
                this.a.onStartConnect(jSONObject);
                break;
            case 2:
                this.a.onStartVideoStreamProcResult(jSONObject);
                break;
            case 3:
                this.a.onStopVideoStreamProcResult(jSONObject);
                break;
            case 4:
                this.a.onStartAudioStreamProcResult(jSONObject);
                break;
            case 5:
                this.a.onStopAudioStreamProcResult(jSONObject);
                break;
            case 6:
                this.a.onStartTalkbackProcResult(jSONObject);
                break;
            case 7:
                this.a.onStopTalkbackProcResult(jSONObject);
                break;
            default:
                switch (i) {
                    case 40:
                        this.a.onNotifyGateWayNewVersionProcResult(jSONObject);
                        break;
                    case 41:
                        this.a.onSyncDeviceInfoProcResult(jSONObject);
                        break;
                    case 42:
                        this.a.onFormatSDCardProcResult(jSONObject);
                        break;
                    default:
                        a(i, jSONObject);
                        break;
                }
                break;
        }
    }

    private void c(int i, JSONObject jSONObject) {
        this.a.onPushCmdRet(i, jSONObject);
    }

    public void callbackAPPToDev(String str, int i, JSONObject jSONObject) {
        if (str == null || !a(str)) {
            a(i, jSONObject);
        } else {
            b(i, jSONObject);
        }
    }

    public void callbackDevToAPP(String str, int i, JSONObject jSONObject) {
        c(i, jSONObject);
    }

    public void setOnCustomSendCallback(OnCustomSendCallback onCustomSendCallback) {
        this.b = onCustomSendCallback;
    }

    public void setStreamListener(StreamListener streamListener) {
        this.a = streamListener;
    }
}
