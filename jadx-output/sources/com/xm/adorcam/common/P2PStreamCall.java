package com.xm.adorcam.common;

import android.view.SurfaceView;
import androidx.exifinterface.media.ExifInterface;
import com.p2p.pppp_api.st_PPCS_Session;
import com.xm.adorcam.entity.DeviceInfo;
import com.xm.adorcam.entity.HttpErrorInfo;
import com.xm.adorcam.entity.P2PInfo;
import com.xm.adorcam.entity.Result;
import com.xm.adorcam.entity.bus.ABusBase;
import com.xm.adorcam.utils.AVList;
import com.xm.adorcam.utils.AppLog;
import com.xm.adorcam.utils.GsonUtils;
import com.xm.adorcam.utils.OkHttpUtil;
import com.xm.adorcam.utils.XMAccountController;
import com.xm.adorcam.utils.cache.MMKVUtils;
import com.xm.sdk.apis.XMStreamComCtrl;
import com.xm.sdk.bean.ParamConnectDev;
import com.xm.sdk.bean.ParamConnectP2P;
import com.xm.sdk.bean.ParamInitDev;
import com.xm.sdk.interfaces.av.StreamListener;
import com.xm.sdk.log.XMLog;
import com.xm.sdk.struct.APPToDevS;
import com.xm.sdk.struct.stream.AVStreamHeader;
import com.xmitech.sdk.H264Frame;
import com.xmitech.sdk.XmMovieViewController;
import com.xmitech.sdk.frame.FrameAV;
import java.io.FileOutputStream;
import java.io.IOException;
import okhttp3.Call;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class P2PStreamCall extends StreamListener {
    private static int region;
    private int audioNum;
    private int connectVideoNum;
    private String currentDid;
    FileOutputStream fileOutputStream;
    boolean flag;
    private int handleSession;
    private long lastAudioTime;
    private long lastCount;
    private long lastVideoTime;
    private AVStreamHeaderListener listener;
    private int mCurrentConnectNum;
    private boolean mCurrentConnectState;
    private int videoNum;
    private final int MAX_CONNECT_NUM = 3;
    private boolean liveView = true;
    AVList videoList = new AVList();
    int newFrameRate = 15;

    public interface AVStreamHeaderListener {
        void onAStreamHeader(AVStreamHeader aVStreamHeader);

        void onVStreamHeader(AVStreamHeader aVStreamHeader);
    }

    public void releaseCodec() {
    }

    public static void refreshRegion() {
        region = 0;
    }

    private void cleanDate() {
        this.videoNum = 0;
        this.audioNum = 0;
        this.lastVideoTime = 0L;
        this.lastAudioTime = 0L;
        this.connectVideoNum = 0;
        this.videoList.clear();
    }

    public void setLiveView(boolean z) {
        this.liveView = z;
        this.flag = false;
    }

    public void setLiveView(boolean z, boolean z2) {
        this.liveView = z;
        this.flag = z2;
    }

    public static XmMovieViewController getCodecInstance() {
        return SingletonHolder.codecInstance;
    }

    public static P2PStreamCall getInstance() {
        return SingletonHolder.instance;
    }

    public static XMStreamComCtrl getInstanceP2P() {
        return SingletonHolder.xmStreamComCtrl;
    }

    public static final String byte2hex(byte[] bArr) {
        if (bArr == null) {
            throw new IllegalArgumentException("Argument b ( byte array ) is null! ");
        }
        String str = "";
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & 255);
            str = hexString.length() == 1 ? str + "0" + hexString : str + hexString;
        }
        return str.toUpperCase();
    }

    public synchronized int connectDevice(DeviceInfo deviceInfo) {
        int i;
        httpWakeDevice(deviceInfo.getDeviceSn());
        AppLog.log("connectDevice paramDeviceInfo = " + deviceInfo);
        cleanDate();
        String str = this.currentDid;
        if (str != null && str.equals(deviceInfo.getDeviceDid())) {
            if (getInstanceP2P().isConnected(this.handleSession)) {
                EventBus.getDefault().post(ABusBase.newInstance(Constants.BUS_SEND_CMD_LIST));
                return this.handleSession;
            }
        } else if (this.handleSession > 0) {
            stopConnect();
        }
        this.mCurrentConnectState = true;
        AppLog.log("connectDevice ");
        ParamConnectDev paramConnectDev = new ParamConnectDev();
        paramConnectDev.setChannel(deviceInfo.getCameraChannel());
        paramConnectDev.setDid(deviceInfo.getDeviceDid());
        if (deviceInfo.getP2pPassword() == null || deviceInfo.getP2pPassword().equals("admin")) {
            paramConnectDev.setUserName("admin");
            paramConnectDev.setPassword("admin");
        } else {
            paramConnectDev.setUserName(deviceInfo.getDeviceSn());
            paramConnectDev.setPassword(deviceInfo.getP2pPassword());
        }
        AppLog.log("deviceSn = " + deviceInfo.getDeviceSn());
        paramConnectDev.setSn(deviceInfo.getDeviceSn());
        XMLog.log("paramConnectDev sn-->" + paramConnectDev.getSn());
        XMLog.log("paramConnectDev did-->" + paramConnectDev.getDid());
        XMLog.log("paramConnectDev password-->" + paramConnectDev.getPassword());
        ParamConnectP2P paramConnectP2P = new ParamConnectP2P();
        paramConnectP2P.setUdpPort(0);
        paramConnectP2P.setConnectMode((byte) 126);
        paramConnectP2P.setServiceString(deviceInfo.getServiceString());
        if (region == 0) {
            region = MMKVUtils.getUserInstant().decodeInt(Constants.COUNTRY_CODE, 1);
        }
        if (region == 86) {
            paramConnectP2P.setRegion("CN");
        } else {
            paramConnectP2P.setRegion("US");
        }
        getInstanceP2P().setStreamListener(this);
        ParamInitDev paramInitDev = new ParamInitDev();
        paramInitDev.setEnableVideo(1);
        paramInitDev.setEnableMic(1);
        int iStartConnectDevice = getInstanceP2P().startConnectDevice(paramConnectDev, paramConnectP2P);
        this.handleSession = iStartConnectDevice;
        if (iStartConnectDevice < 0) {
            this.currentDid = null;
            if (iStartConnectDevice == -3 && this.mCurrentConnectState && (i = this.mCurrentConnectNum) <= 3) {
                this.mCurrentConnectNum = i + 1;
                AppLog.log("connectDevice mCurrentConnectNum = " + this.mCurrentConnectNum + ", Thread name = " + Thread.currentThread().getName() + ", mCurrentConnectState = " + this.mCurrentConnectState);
                return connectDevice(deviceInfo);
            }
        } else {
            sessionStatus();
        }
        this.mCurrentConnectNum = 0;
        this.currentDid = deviceInfo.getDeviceDid();
        return this.handleSession;
    }

    private void httpWakeDevice(String str) {
        AppLog.log("httpWakeDevice");
        try {
            XMAccountController.postMqttWakeDevice(str, new OkHttpUtil.NetCall() { // from class: com.xm.adorcam.common.P2PStreamCall.1
                @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
                public void error(HttpErrorInfo httpErrorInfo) {
                }

                @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
                public void failed(Call call, IOException iOException) {
                }

                @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
                public void success(Result result, Call call, String str2) {
                    AppLog.log("result = " + result);
                }
            });
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    private void sendConnectInfo(int i, DeviceInfo deviceInfo, long j) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(Constants.JsonKey.JSON_LOG_TYPE_KEY, 1);
            jSONObject.put("device_sn", deviceInfo.getDeviceSn());
            jSONObject.put(Constants.JsonKey.JSON_DEVICE_DID_KEY, deviceInfo.getDeviceDid());
            st_PPCS_Session seesionInfo = getInstanceP2P().getSeesionInfo();
            if (seesionInfo == null || i < 0) {
                jSONObject.put(Constants.JsonKey.JSON_P2P_INFO_KEY, "");
            } else {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(Constants.JsonKey.JSON_LOCAL_ADDRESS_KEY, seesionInfo.getMyLocalIP());
                jSONObject2.put(Constants.JsonKey.JSON_LOCAL_ADDRESS_PORT_KEY, seesionInfo.getMyLocalPort());
                jSONObject2.put("mode", seesionInfo.getMode());
                jSONObject2.put(Constants.JsonKey.JSON_REMOTE_ADDRESS_KEY, seesionInfo.getRemoteIP());
                jSONObject2.put(Constants.JsonKey.JSON_REMOTE_ADDRESS_PORT_KEY, seesionInfo.getRemotePort());
                jSONObject2.put(Constants.JsonKey.JSON_WAN_ADDRESS_KEY, seesionInfo.getMyWanIP());
                jSONObject2.put(Constants.JsonKey.JSON_WAN_ADDRESS_PORT_KEY, seesionInfo.getMyWanPort());
                jSONObject.put(Constants.JsonKey.JSON_P2P_INFO_KEY, jSONObject2);
            }
            jSONObject.put(Constants.JsonKey.JSON_CONNECT_TYPE_KEY, 126);
            jSONObject.put(Constants.JsonKey.JSON_CONNECT_START_TIME_KEY, j);
            long jCurrentTimeMillis = System.currentTimeMillis();
            jSONObject.put(Constants.JsonKey.JSON_CONNECT_RESULT_TIME_KEY, jCurrentTimeMillis);
            jSONObject.put(Constants.JsonKey.JSON_CONNECT_TIME_CONSUM_KEY, jCurrentTimeMillis - j);
            jSONObject.put(Constants.JsonKey.JSON_SESSION_KEY, i);
            AppLog.log("p2p connect info{" + jSONObject.toString() + "}");
            XMAccountController.postP2pConnectInfo(jSONObject.toString(), new OkHttpUtil.NetCall() { // from class: com.xm.adorcam.common.P2PStreamCall.2
                @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
                public void error(HttpErrorInfo httpErrorInfo) {
                }

                @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
                public void success(Result result, Call call, String str) {
                    AppLog.log("p2p连接信息上传成功 " + str);
                }

                @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
                public void failed(Call call, IOException iOException) {
                    AppLog.log("p2p连接信息上传失败 ");
                }
            });
        } catch (JSONException unused) {
            AppLog.log("p2p连接信息上传失败 Json数据异常");
        }
    }

    private void sessionStatus() {
        st_PPCS_Session seesionInfo = getInstanceP2P().getSeesionInfo();
        if (seesionInfo == null) {
            AppLog.log("----->连接信息=NULL");
            return;
        }
        P2PInfo p2PInfo = new P2PInfo();
        p2PInfo.setMode(seesionInfo.getMode());
        p2PInfo.setRemoteIP(seesionInfo.getRemoteIP());
        p2PInfo.setRegion(seesionInfo.getRemoteIP());
        AppLog.log("p2p日志----->DID=" + seesionInfo.getDID());
        AppLog.log("p2p日志----->Mode=" + seesionInfo.getMode());
        AppLog.log("p2p日志----->MyLocal IP=" + seesionInfo.getMyLocalIP());
        AppLog.log("p2p日志----->MyWan IP=" + seesionInfo.getMyWanIP());
        AppLog.log("p2p日志----->Remote IP=" + seesionInfo.getRemoteIP());
        AppLog.log("p2p日志----->Remote Port =" + seesionInfo.getRemotePort());
        AppLog.log("p2p日志------>Connect Time=" + seesionInfo.getConnectTime());
        AppLog.log("p2p日志------>Skt=" + seesionInfo.getSkt());
        if (seesionInfo.getMode() == 0) {
            AppLog.log("P2P---->");
        } else {
            AppLog.log("Relay---->");
        }
    }

    public boolean isConnect(int i) {
        return getInstanceP2P().isConnected(i);
    }

    @Override // com.xm.sdk.interfaces.av.AVStreamListener
    public void onAudioDataAVStreamHeader(byte[] bArr, int i, AVStreamHeader aVStreamHeader) {
        super.onAudioDataAVStreamHeader(bArr, i, aVStreamHeader);
        this.audioNum++;
        FrameAV frameAV = new FrameAV();
        if (aVStreamHeader.m_VideoFrameModel == 18) {
            frameAV.setFrameType(1);
        } else if (aVStreamHeader.m_VideoFrameModel == 16) {
            frameAV.setFrameType(0);
        }
        frameAV.setFrameData(bArr);
        frameAV.setFrameTimeStamp(aVStreamHeader.m_TimeStamp);
        if (this.flag) {
            getCodecInstance().InputMP4AAC(frameAV);
        } else {
            getCodecInstance().InputMediaAudio(frameAV);
        }
    }

    @Override // com.xm.sdk.interfaces.av.StreamListener
    public void onCloseCameraMicProcResult(JSONObject jSONObject) {
        super.onCloseCameraMicProcResult(jSONObject);
        sendP2PResult(jSONObject, 5);
    }

    @Override // com.xm.sdk.interfaces.av.StreamListener
    public void onAddCameraProcResult(JSONObject jSONObject) {
        super.onAddCameraProcResult(jSONObject);
        sendP2PResult(jSONObject, Constants.P2P_ADD_CAMERA_SUCCESS);
        AppLog.log("onAddCameraProcResult jsonObject = " + jSONObject);
    }

    @Override // com.xm.sdk.interfaces.av.StreamListener
    public void onCloseCameraSpeakerProcResult(JSONObject jSONObject) {
        super.onCloseCameraSpeakerProcResult(jSONObject);
        sendP2PResult(jSONObject, 7);
    }

    @Override // com.xm.sdk.interfaces.av.AVStreamListener
    public void onConnectfailed(int i) {
        AppLog.log("onConnectfailed mCurrentConnectNum = " + this.mCurrentConnectNum);
        if (i == -3 && this.mCurrentConnectNum < 3) {
            EventBus.getDefault().post(ABusBase.newInstance("connect_timeout_error", Integer.valueOf(i)));
            return;
        }
        AppLog.log("onConnectfailed send message paramInt = " + i);
        EventBus.getDefault().post(ABusBase.newInstance(Constants.BUS_ERROR_CONNECT, i + ""));
    }

    @Override // com.xm.sdk.interfaces.av.StreamListener
    public void onFormatSDCardProcResult(JSONObject jSONObject) {
        super.onFormatSDCardProcResult(jSONObject);
        AppLog.log(jSONObject.toString());
        sendP2PResult(jSONObject, 302);
    }

    @Override // com.xm.sdk.interfaces.av.StreamListener
    public void onSetRadarSensitivityProResult(JSONObject jSONObject) {
        int i;
        super.onSetRadarSensitivityProResult(jSONObject);
        AppLog.log(jSONObject.toString());
        try {
            i = jSONObject.getInt(Constants.JsonKey.JSON_ERRNO_KEY);
        } catch (JSONException e) {
            e.printStackTrace();
            i = 0;
        }
        if (i == 116) {
            EventBus.getDefault().post(ABusBase.newInstance(Constants.BUS_ERROR_116_CONNECT, 126));
        } else {
            sendP2PResult(jSONObject, 126);
        }
    }

    @Override // com.xm.sdk.interfaces.av.StreamListener
    public void onSetDeviceMicVolProcResult(JSONObject jSONObject) {
        super.onSetDeviceMicVolProcResult(jSONObject);
        sendP2PResult(jSONObject, APPToDevS.xMP2P_CMD_SET_DEVICE_MIC_VOL);
    }

    @Override // com.xm.sdk.interfaces.av.StreamListener
    public void onGetCameraInfoProcResult(JSONObject jSONObject) {
        super.onGetCameraInfoProcResult(jSONObject);
        AppLog.log(jSONObject.toString());
    }

    @Override // com.xm.sdk.interfaces.av.StreamListener
    public void onGetDeviceInformationProcResult(JSONObject jSONObject) {
        super.onGetDeviceInformationProcResult(jSONObject);
        AppLog.log(jSONObject.toString());
        EventBus.getDefault().post(ABusBase.newInstance("100", jSONObject.toString()));
    }

    @Override // com.xm.sdk.interfaces.av.StreamListener
    public void onGetSDCardInformationProcResult(JSONObject jSONObject) {
        super.onGetSDCardInformationProcResult(jSONObject);
        AppLog.log("onGetSDCardInformationProcResult --->" + jSONObject.toString());
        sendP2PResult(jSONObject, 102);
    }

    @Override // com.xm.sdk.interfaces.av.StreamListener
    public void onNotifyGateWayNewVersionProcResult(JSONObject jSONObject) {
        super.onNotifyGateWayNewVersionProcResult(jSONObject);
        AppLog.log(jSONObject.toString());
        sendP2PResult(jSONObject, 1004);
    }

    @Override // com.xm.sdk.interfaces.av.StreamListener
    public void onDeleteRecFileOfStorageProcResult(JSONObject jSONObject) {
        super.onDeleteRecFileOfStorageProcResult(jSONObject);
        AppLog.log(jSONObject.toString());
        sendP2PResult(jSONObject, 120);
    }

    @Override // com.xm.sdk.interfaces.av.StreamListener
    public void onOpenCameraMicProcResult(JSONObject jSONObject) {
        super.onOpenCameraMicProcResult(jSONObject);
        AppLog.log(jSONObject.toString());
        sendP2PResult(jSONObject, 4);
    }

    @Override // com.xm.sdk.interfaces.av.StreamListener
    public void onOpenCameraSpeakerProcResult(JSONObject jSONObject) {
        super.onOpenCameraSpeakerProcResult(jSONObject);
        AppLog.log(jSONObject.toString());
        sendP2PResult(jSONObject, 6);
    }

    @Override // com.xm.sdk.interfaces.av.StreamListener
    public void onOptionSDCardProcResult(JSONObject jSONObject) {
        AppLog.log(jSONObject.toString());
        sendP2PResult(jSONObject, 23);
    }

    @Override // com.xm.sdk.interfaces.av.StreamListener
    public void onPlayDeviceRecordVideoProcResult(JSONObject jSONObject) throws JSONException {
        super.onPlayDeviceRecordVideoProcResult(jSONObject);
        XMLog.log("onPlayDeviceRecordVideoProcResult paramJSONObject = " + jSONObject.toString());
        int i = 0;
        try {
            if (jSONObject.toString().contains(Constants.JsonKey.JSON_ERRNO_KEY)) {
                i = jSONObject.getInt(Constants.JsonKey.JSON_ERRNO_KEY);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        if (i == 116) {
            EventBus.getDefault().post(ABusBase.newInstance(Constants.BUS_ERROR_116_CONNECT, 200));
        } else {
            sendP2PResult(jSONObject, 200);
        }
    }

    @Override // com.xm.sdk.interfaces.av.StreamListener
    public void onPlayRecViewCtrlProcResult(JSONObject jSONObject) {
        super.onPlayRecViewCtrlProcResult(jSONObject);
        AppLog.log(jSONObject.toString());
        EventBus.getDefault().post(ABusBase.newInstance("201", jSONObject.toString()));
    }

    @Override // com.xm.sdk.interfaces.av.AVStreamListener
    public void onPushCmdRet(int i, JSONObject jSONObject) {
        super.onPushCmdRet(i, jSONObject);
        AppLog.log("onPushCmdRet--->" + i);
        if (i == 101) {
            EventBus.getDefault().post(ABusBase.newInstance(Constants.BUS_PLAY_VIEW_END, Integer.valueOf(i)));
        }
    }

    @Override // com.xm.sdk.interfaces.av.StreamListener
    public void onUploadDeviceLogProcResult(JSONObject jSONObject) {
        super.onUploadDeviceLogProcResult(jSONObject);
        sendP2PResult(jSONObject, 2000);
    }

    @Override // com.xm.sdk.interfaces.av.StreamListener
    public void onRebootDeviceProcResult(JSONObject jSONObject) {
        super.onRebootDeviceProcResult(jSONObject);
        AppLog.log(jSONObject.toString());
        sendP2PResult(jSONObject, 314);
    }

    @Override // com.xm.sdk.interfaces.av.StreamListener
    public void onSetChargeModeResult(JSONObject jSONObject) {
        super.onSetChargeModeResult(jSONObject);
        AppLog.log(jSONObject.toString());
        sendP2PResult(jSONObject, APPToDevS.xMP2P_CMD_SET_CHARGE_MODE);
    }

    @Override // com.xm.sdk.interfaces.av.StreamListener
    public void onSearchRecordDateListProcResult(JSONObject jSONObject) {
        super.onSearchRecordDateListProcResult(jSONObject);
        sendP2PResult(jSONObject, 116);
    }

    @Override // com.xm.sdk.interfaces.av.StreamListener
    public void onSearchRecordFileListProcResult(JSONObject jSONObject) {
        super.onSearchRecordFileListProcResult(jSONObject);
        AppLog.log("=====>" + GsonUtils.toJson(jSONObject));
        sendP2PResult(jSONObject, 117);
    }

    @Override // com.xm.sdk.interfaces.av.StreamListener
    public void onSetCameraAlarmVolumeProcResult(JSONObject jSONObject) {
        super.onSetCameraAlarmVolumeProcResult(jSONObject);
        AppLog.log(jSONObject.toString());
        sendP2PResult(jSONObject, 21);
    }

    @Override // com.xm.sdk.interfaces.av.StreamListener
    public void onSetCameraSwitchProcResult(JSONObject jSONObject) {
        super.onSetCameraSwitchProcResult(jSONObject);
        AppLog.log(jSONObject.toString());
        sendP2PResult(jSONObject, 17);
    }

    @Override // com.xm.sdk.interfaces.av.StreamListener
    public void onSetCameraWorkModeProcResult(JSONObject jSONObject) {
        super.onSetCameraWorkModeProcResult(jSONObject);
        AppLog.log(jSONObject.toString());
        sendP2PResult(jSONObject, 25);
    }

    @Override // com.xm.sdk.interfaces.av.StreamListener
    public void onSetDeviceSceneModeProcResult(JSONObject jSONObject) {
        super.onSetDeviceSceneModeProcResult(jSONObject);
        AppLog.log(jSONObject.toString());
        sendP2PResult(jSONObject, 16);
    }

    @Override // com.xm.sdk.interfaces.av.StreamListener
    public void onSetIRModeProcResult(JSONObject jSONObject) {
        super.onSetIRModeProcResult(jSONObject);
        AppLog.log(jSONObject.toString());
        sendP2PResult(jSONObject, 308);
    }

    @Override // com.xm.sdk.interfaces.av.StreamListener
    public void onSetPIRSensitivityProcResult(JSONObject jSONObject) {
        super.onSetPIRSensitivityProcResult(jSONObject);
        AppLog.log(jSONObject.toString());
        sendP2PResult(jSONObject, 310);
    }

    @Override // com.xm.sdk.interfaces.av.StreamListener
    public void onConfigWIFIProcResult(JSONObject jSONObject) {
        super.onConfigWIFIProcResult(jSONObject);
        AppLog.log(jSONObject.toString());
        sendP2PResult(jSONObject, 312);
    }

    @Override // com.xm.sdk.interfaces.av.StreamListener
    public void onFactoryDeviceProcResult(JSONObject jSONObject) {
        super.onFactoryDeviceProcResult(jSONObject);
        AppLog.log(jSONObject + "");
        EventBus.getDefault().post(ABusBase.newInstance("1000", jSONObject.toString()));
    }

    @Override // com.xm.sdk.interfaces.av.StreamListener
    public void onSetPIRSwitchProcResult(JSONObject jSONObject) {
        super.onSetPIRSwitchProcResult(jSONObject);
        AppLog.log(jSONObject.toString());
        sendP2PResult(jSONObject, 309);
    }

    @Override // com.xm.sdk.interfaces.av.StreamListener
    public void onSetOSDDisplayProcResult(JSONObject jSONObject) {
        super.onSetOSDDisplayProcResult(jSONObject);
        sendP2PResult(jSONObject, APPToDevS.xMP2P_CMD_GET_IFOSDDISPLAY);
    }

    @Override // com.xm.sdk.interfaces.av.StreamListener
    public void onSetSpotlightProcResult(JSONObject jSONObject) {
        super.onSetSpotlightProcResult(jSONObject);
        AppLog.log(jSONObject.toString());
        sendP2PResult(jSONObject, 28);
    }

    @Override // com.xm.sdk.interfaces.av.b
    public void onStartAudioStreamProcResult(JSONObject jSONObject) {
        super.onStartAudioStreamProcResult(jSONObject);
        AppLog.log(jSONObject.toString());
        EventBus.getDefault().post(ABusBase.newInstance("8", jSONObject.toString()));
    }

    @Override // com.xm.sdk.interfaces.av.AVStreamListener
    public void onStartConnect(JSONObject jSONObject) {
        super.onStartConnect(jSONObject);
        AppLog.log("onStartConnect:---->" + jSONObject.toString());
        try {
            if (jSONObject.getString(Constants.JsonKey.JSON_RESULT_KEY).equals(Constants.JsonKey.JSON_OK_KEY)) {
                EventBus.getDefault().post(ABusBase.newInstance(Constants.BUS_SEND_CMD_LIST));
            } else {
                sendP2PResult(jSONObject, 1);
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    @Override // com.xm.sdk.interfaces.av.StreamListener
    public void onDebugModeProcResult(JSONObject jSONObject) {
        super.onDebugModeProcResult(jSONObject);
        sendP2PResult(jSONObject, APPToDevS.xMP2P_CMD_DEVICE_DEBUG);
    }

    @Override // com.xm.sdk.interfaces.av.b
    public void onStartTalkbackProcResult(JSONObject jSONObject) {
        super.onStartTalkbackProcResult(jSONObject);
        AppLog.log(jSONObject.toString());
        EventBus.getDefault().post(ABusBase.newInstance("10", jSONObject.toString()));
    }

    @Override // com.xm.sdk.interfaces.av.b
    public void onStartVideoStreamProcResult(JSONObject jSONObject) {
        super.onStartVideoStreamProcResult(jSONObject);
        AppLog.log(jSONObject.toString());
        EventBus.getDefault().post(ABusBase.newInstance(ExifInterface.GPS_MEASUREMENT_2D, jSONObject.toString()));
    }

    @Override // com.xm.sdk.interfaces.av.b
    public void onStopAudioStreamProcResult(JSONObject jSONObject) {
        super.onStopAudioStreamProcResult(jSONObject);
        AppLog.log(jSONObject.toString());
        EventBus.getDefault().post(ABusBase.newInstance("9", jSONObject.toString()));
    }

    @Override // com.xm.sdk.interfaces.av.StreamListener
    public void onSetVoiceCodeProcResult(JSONObject jSONObject) {
        super.onSetVoiceCodeProcResult(jSONObject);
        AppLog.log(jSONObject.toString());
        sendP2PResult(jSONObject, APPToDevS.xMP2P_CMD_SET_VOICE_CODE);
    }

    @Override // com.xm.sdk.interfaces.av.b
    public void onStopTalkbackProcResult(JSONObject jSONObject) {
        super.onStopTalkbackProcResult(jSONObject);
        AppLog.log(jSONObject.toString());
        EventBus.getDefault().post(ABusBase.newInstance("11", jSONObject.toString()));
    }

    @Override // com.xm.sdk.interfaces.av.StreamListener
    public void onSetVideoQualityProcResult(JSONObject jSONObject) {
        super.onSetVideoQualityProcResult(jSONObject);
        AppLog.log(jSONObject.toString());
        sendP2PResult(jSONObject, APPToDevS.xMP2P_CMD_SET_VIDEORATE);
    }

    @Override // com.xm.sdk.interfaces.av.StreamListener
    public void onSetLightSwitchProcResult(JSONObject jSONObject) {
        super.onSetLightSwitchProcResult(jSONObject);
        AppLog.log(jSONObject.toString());
        sendP2PResult(jSONObject, APPToDevS.xMP2P_CMD_SET_LEDCTRL);
    }

    @Override // com.xm.sdk.interfaces.av.StreamListener
    public void onSetCameraVolumeProcResult(JSONObject jSONObject) {
        super.onSetCameraVolumeProcResult(jSONObject);
        AppLog.log(jSONObject.toString());
        EventBus.getDefault().post(ABusBase.newInstance("367", jSONObject.toString()));
    }

    @Override // com.xm.sdk.interfaces.av.StreamListener
    public void onSetMirrorModeProcResult(JSONObject jSONObject) {
        super.onSetMirrorModeProcResult(jSONObject);
        EventBus.getDefault().post(ABusBase.newInstance("307", jSONObject.toString()));
    }

    @Override // com.xm.sdk.interfaces.av.StreamListener
    public void onSyncDevicetimeProcResult(JSONObject jSONObject) {
        super.onSyncDevicetimeProcResult(jSONObject);
        AppLog.log(jSONObject.toString());
        sendP2PResult(jSONObject, 313);
    }

    @Override // com.xm.sdk.interfaces.av.StreamListener
    public void onSetAlarmSoundStatusProcResult(JSONObject jSONObject) {
        super.onSetAlarmSoundStatusProcResult(jSONObject);
        AppLog.log(jSONObject.toString());
        sendP2PResult(jSONObject, 353);
    }

    @Override // com.xm.sdk.interfaces.av.StreamListener
    public void onGetArmingInfoProcResult(JSONObject jSONObject) {
        super.onGetArmingInfoProcResult(jSONObject);
        AppLog.log(jSONObject.toString());
        sendP2PResult(jSONObject, 107);
    }

    @Override // com.xm.sdk.interfaces.av.StreamListener
    public void onSetWideDynaRangeResult(JSONObject jSONObject) {
        super.onSetWideDynaRangeResult(jSONObject);
        sendP2PResult(jSONObject, 127);
    }

    @Override // com.xm.sdk.interfaces.av.StreamListener
    public void onSendCustomParameterResult(JSONObject jSONObject) {
        AppLog.log("onSendCustomParameterResult" + jSONObject.toString());
    }

    public void setNewFrameRate(int i) {
        this.newFrameRate = i;
    }

    @Override // com.xm.sdk.interfaces.av.StreamListener
    public void onConfigTinkleModeProcResult(JSONObject jSONObject) {
        super.onConfigTinkleModeProcResult(jSONObject);
        EventBus.getDefault().post(ABusBase.newInstance("381", jSONObject.toString()));
    }

    @Override // com.xm.sdk.interfaces.av.StreamListener
    public void onConfigTinkleMusicProcResult(JSONObject jSONObject) {
        super.onConfigTinkleMusicProcResult(jSONObject);
        EventBus.getDefault().post(ABusBase.newInstance("382", jSONObject.toString()));
    }

    @Override // com.xm.sdk.interfaces.av.StreamListener
    public void onSetTinkleVolumeProcResult(JSONObject jSONObject) {
        super.onSetTinkleVolumeProcResult(jSONObject);
        EventBus.getDefault().post(ABusBase.newInstance("383", jSONObject.toString()));
    }

    @Override // com.xm.sdk.interfaces.av.StreamListener
    public void onNotifyTinkleSyncRingProcResult(JSONObject jSONObject) {
        EventBus.getDefault().post(ABusBase.newInstance("384", jSONObject.toString()));
    }

    @Override // com.xm.sdk.interfaces.av.StreamListener
    public void onNotifyTinkleCheckVersionProcResult(JSONObject jSONObject) {
        EventBus.getDefault().post(ABusBase.newInstance("385", jSONObject.toString()));
    }

    @Override // com.xm.sdk.interfaces.av.StreamListener
    public void onCleanTinkleProcResult(JSONObject jSONObject) {
        EventBus.getDefault().post(ABusBase.newInstance("386", jSONObject.toString()));
    }

    @Override // com.xm.sdk.interfaces.av.AVStreamListener
    public void onVideoDataAVStreamHeader(byte[] bArr, int i, AVStreamHeader aVStreamHeader) {
        super.onVideoDataAVStreamHeader(bArr, i, aVStreamHeader);
        if (this.liveView) {
            if (aVStreamHeader.m_VideoType == 1) {
                AppLog.log(" 录像回放文件流 数据");
                return;
            }
        } else if (aVStreamHeader.m_VideoType == 0) {
            AppLog.log(" 实时 数据流");
            return;
        }
        this.videoNum++;
        this.connectVideoNum++;
        H264Frame h264Frame = new H264Frame();
        h264Frame.setFrameNum(this.connectVideoNum);
        h264Frame.setH264(bArr);
        h264Frame.setSize(bArr.length);
        int i2 = this.newFrameRate;
        if (i2 <= 0) {
            i2 = aVStreamHeader.m_AVFrameRate;
        }
        h264Frame.setFrameRate(i2);
        h264Frame.setFrameModel(aVStreamHeader.m_FrameType);
        h264Frame.setDataType(aVStreamHeader.m_VideoType);
        h264Frame.setFrameTimeStamp(aVStreamHeader.m_TimeStamp);
        sendCodecVideo(h264Frame, aVStreamHeader);
    }

    private void sendCodecVideo(H264Frame h264Frame, AVStreamHeader aVStreamHeader) {
        if (this.flag) {
            getCodecInstance().InputMP4H264(h264Frame);
        } else {
            getCodecInstance().InputMediaH264(h264Frame);
        }
        AVStreamHeaderListener aVStreamHeaderListener = this.listener;
        if (aVStreamHeaderListener != null) {
            aVStreamHeaderListener.onVStreamHeader(aVStreamHeader);
        }
    }

    public void playVideo() {
        getCodecInstance().play();
    }

    public void releaseAudio() {
        getCodecInstance().releaseAudio();
    }

    public void sendP2PResult(JSONObject jSONObject, int i) {
        AppLog.log("paramJSONObject = " + jSONObject + ", paramInt = " + i);
        try {
            if (jSONObject.getString(Constants.JsonKey.JSON_RESULT_KEY).equals(Constants.JsonKey.JSON_OK_KEY)) {
                EventBus.getDefault().post(ABusBase.newInstance(i + "", jSONObject.toString()));
                return;
            }
            if (jSONObject.getInt(Constants.JsonKey.JSON_ERRNO_KEY) != 116) {
                EventBus.getDefault().post(ABusBase.newInstance(Constants.BUS_ERROR_MESSAGE, jSONObject.toString()));
                AppLog.log("----->BUS_ERROR_MESSAGE");
            } else {
                EventBus.getDefault().post(ABusBase.newInstance(Constants.BUS_SEND_CMD_LIST));
                AppLog.log("----->BUS_SEND_CMD_LIST");
            }
        } catch (JSONException e) {
            e.printStackTrace();
            AppLog.log("----->BUS_ERROR_MESSAGE");
            EventBus.getDefault().post(ABusBase.newInstance(Constants.BUS_ERROR_MESSAGE, jSONObject.toString()));
        }
    }

    public void setAVStreamHeaderListener(AVStreamHeaderListener aVStreamHeaderListener) {
        this.listener = aVStreamHeaderListener;
    }

    public void setSurfaceView(SurfaceView surfaceView) {
        getCodecInstance().setSurfaceView(surfaceView);
    }

    public void stopCodec() {
        this.fileOutputStream = null;
        if (getCodecInstance().isRecord()) {
            getCodecInstance().stopRecordToMP4();
        }
        getCodecInstance().stop();
        releaseAudio();
    }

    public void stopConnect() {
        this.mCurrentConnectState = false;
        AppLog.log("stopConnect mCurrentConnectNum = " + this.mCurrentConnectNum);
        this.mCurrentConnectNum = 0;
        getInstanceP2P().stopConnectDevice();
        this.handleSession = -1;
        this.currentDid = null;
    }

    private static class SingletonHolder {
        private static XMStreamComCtrl xmStreamComCtrl = new XMStreamComCtrl();
        private static XmMovieViewController codecInstance = new XmMovieViewController();
        private static P2PStreamCall instance = new P2PStreamCall();

        private SingletonHolder() {
        }
    }
}
