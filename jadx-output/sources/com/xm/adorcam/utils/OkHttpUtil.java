package com.xm.adorcam.utils;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.google.common.net.HttpHeaders;
import com.google.gson.Gson;
import com.xm.adorcam.activity.user.LoginActivity;
import com.xm.adorcam.common.AccountURLCommon;
import com.xm.adorcam.entity.HttpErrorInfo;
import com.xm.adorcam.entity.Result;
import com.xm.adorcam.entity.resp.DownNetCall;
import com.xm.adorcam.service.MyMqttClient;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.X509TrustManager;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.logging.HttpLoggingInterceptor;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class OkHttpUtil {
    public static final int CONNECT_TIMEOUT = 10;
    public static final MediaType JSON = MediaType.parse("application/json; charset=utf-8");
    private static final byte[] LOCKER = new byte[0];
    public static final int READ_TIMEOUT = 30;
    public static final int WRITE_TIMEOUT = 30;
    private static OkHttpUtil mInstance;
    private Context context;
    private boolean isInvalid = false;
    private OkHttpClient mOkHttpClient;
    private String userAgent;

    public interface NetCall {
        void error(HttpErrorInfo httpErrorInfo);

        void failed(Call call, IOException iOException);

        void success(Result result, Call call, String str);
    }

    private OkHttpUtil() {
        HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor();
        httpLoggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY);
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        builder.readTimeout(30L, TimeUnit.SECONDS);
        builder.connectTimeout(10L, TimeUnit.SECONDS);
        builder.writeTimeout(30L, TimeUnit.SECONDS);
        if (AppLog.DEBUG) {
            builder.addInterceptor(httpLoggingInterceptor);
        }
        this.mOkHttpClient = builder.build();
    }

    public static OkHttpUtil getInstance() {
        if (mInstance == null) {
            synchronized (LOCKER) {
                if (mInstance == null) {
                    mInstance = new OkHttpUtil();
                }
            }
        }
        return mInstance;
    }

    public void init(Context context) {
        this.context = context;
    }

    public Call getDataAsyn(String str, final NetCall netCall) {
        AppLog.log("url = " + str);
        Request.Builder builder = new Request.Builder();
        if (isNeedToken(str)) {
            builder.addHeader(HttpHeaders.AUTHORIZATION, getToken());
        }
        Call callNewCall = this.mOkHttpClient.newCall(builder.get().url(str).removeHeader("User-Agent").addHeader("User-Agent", getUserAgent(this.context)).build());
        callNewCall.enqueue(new Callback() { // from class: com.xm.adorcam.utils.OkHttpUtil.1
            @Override // okhttp3.Callback
            public void onFailure(Call call, IOException iOException) {
                try {
                    HttpErrorInfo httpErrorInfo = new HttpErrorInfo();
                    httpErrorInfo.setNetworkAvailable(NetWorkUtils.getInstance().isNetworkAvailable());
                    netCall.failed(call, iOException);
                    netCall.error(httpErrorInfo);
                } catch (Exception unused) {
                    iOException.printStackTrace();
                }
            }

            @Override // okhttp3.Callback
            public void onResponse(Call call, Response response) throws IOException {
                try {
                    String strString = response.body().string();
                    netCall.success(OkHttpUtil.this.getResult(strString, response.code()), call, strString);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        return callNewCall;
    }

    public void setInvalid(boolean z) {
        this.isInvalid = z;
    }

    public static String getLocalVersionName(Context context) {
        try {
            return context.getApplicationContext().getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return "";
        }
    }

    private String getUserAgent(Context context) {
        String str = this.userAgent;
        if (str != null) {
            return str;
        }
        String localVersionName = getLocalVersionName(context);
        String systemModel = SystemUtil.getSystemModel();
        String systemVersion = SystemUtil.getSystemVersion();
        String str2 = "Android/" + localVersionName + "/" + SystemUtil.getDeviceBrand() + "/" + systemModel + "/" + systemVersion;
        this.userAgent = str2;
        return str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Result getResult(String str, int i) {
        Result result = new Result();
        if (i == 401) {
            if (!this.isInvalid) {
                this.isInvalid = true;
                DBUtils.getInstance().removeHeaderToken();
                if (this.context != null) {
                    MyMqttClient.getInstance().stopService();
                    Intent intent = new Intent(this.context, (Class<?>) LoginActivity.class);
                    intent.setFlags(268468224);
                    intent.putExtra("invalid", 1);
                    this.context.startActivity(intent);
                }
            }
        } else if (i < 500) {
            try {
                result = (Result) new Gson().fromJson(str, Result.class);
            } catch (Exception e) {
                AppLog.log(e.toString());
            }
        }
        if (result == null) {
            return new Result();
        }
        if (result.getCode() == 100401 && !this.isInvalid) {
            this.isInvalid = true;
            DBUtils.getInstance().removeHeaderToken();
            if (this.context != null) {
                MyMqttClient.getInstance().stopService();
                Intent intent2 = new Intent(this.context, (Class<?>) LoginActivity.class);
                intent2.setFlags(268468224);
                intent2.putExtra("invalid", 1);
                this.context.startActivity(intent2);
            }
        }
        return result;
    }

    public Call downFile(String str, final String str2, final NetCall netCall) {
        AppLog.log("url = " + str + "\n filePath = " + str2);
        Call callNewCall = this.mOkHttpClient.newCall(new Request.Builder().get().url(str).build());
        callNewCall.enqueue(new Callback() { // from class: com.xm.adorcam.utils.OkHttpUtil.2
            @Override // okhttp3.Callback
            public void onFailure(Call call, IOException iOException) {
                try {
                    HttpErrorInfo httpErrorInfo = new HttpErrorInfo();
                    httpErrorInfo.setNetworkAvailable(NetWorkUtils.getInstance().isNetworkAvailable());
                    netCall.failed(call, iOException);
                    netCall.error(httpErrorInfo);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override // okhttp3.Callback
            public void onResponse(Call call, Response response) throws IOException {
                try {
                    Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(response.body().byteStream());
                    if (bitmapDecodeStream != null) {
                        File file = new File(str2);
                        file.createNewFile();
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                        bitmapDecodeStream.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                        fileOutputStream.flush();
                        fileOutputStream.close();
                    }
                    Result result = new Result();
                    result.setResult(true);
                    netCall.success(result, call, "");
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        return callNewCall;
    }

    public Call deleteDateAsyn(String str, final NetCall netCall) {
        AppLog.log("url = " + str);
        Request.Builder builder = new Request.Builder();
        if (isNeedToken(str)) {
            builder.addHeader(HttpHeaders.AUTHORIZATION, getToken());
        }
        Call callNewCall = this.mOkHttpClient.newCall(builder.delete().url(str).removeHeader("User-Agent").addHeader("User-Agent", getUserAgent(this.context)).build());
        callNewCall.enqueue(new Callback() { // from class: com.xm.adorcam.utils.OkHttpUtil.3
            @Override // okhttp3.Callback
            public void onFailure(Call call, IOException iOException) {
                try {
                    HttpErrorInfo httpErrorInfo = new HttpErrorInfo();
                    httpErrorInfo.setNetworkAvailable(NetWorkUtils.getInstance().isNetworkAvailable());
                    netCall.failed(call, iOException);
                    netCall.error(httpErrorInfo);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override // okhttp3.Callback
            public void onResponse(Call call, Response response) throws IOException {
                try {
                    String strString = response.body().string();
                    AppLog.log(response.code() + "---->code");
                    netCall.success(OkHttpUtil.this.getResult(strString, response.code()), call, strString);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        return callNewCall;
    }

    public Call deleteDateAsyn(String str, JSONObject jSONObject, final NetCall netCall) {
        AppLog.log("url = " + str + "\n json = " + jSONObject);
        RequestBody requestBodyCreate = RequestBody.create(JSON, jSONObject.toString());
        Request.Builder builder = new Request.Builder();
        if (isNeedToken(str)) {
            builder.addHeader(HttpHeaders.AUTHORIZATION, getToken());
        }
        Call callNewCall = this.mOkHttpClient.newCall(builder.delete(requestBodyCreate).url(str).removeHeader("User-Agent").addHeader("User-Agent", getUserAgent(this.context)).build());
        callNewCall.enqueue(new Callback() { // from class: com.xm.adorcam.utils.OkHttpUtil.4
            @Override // okhttp3.Callback
            public void onFailure(Call call, IOException iOException) {
                try {
                    HttpErrorInfo httpErrorInfo = new HttpErrorInfo();
                    httpErrorInfo.setNetworkAvailable(NetWorkUtils.getInstance().isNetworkAvailable());
                    netCall.failed(call, iOException);
                    netCall.error(httpErrorInfo);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override // okhttp3.Callback
            public void onResponse(Call call, Response response) throws IOException {
                try {
                    String strString = response.body().string();
                    AppLog.log(response.code() + "---->code");
                    netCall.success(OkHttpUtil.this.getResult(strString, response.code()), call, strString);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        return callNewCall;
    }

    public Call deleteDateAsyn(String str, String str2, final NetCall netCall) {
        AppLog.log("url = " + str + "\n json = " + str2);
        RequestBody requestBodyCreate = RequestBody.create(JSON, str2);
        Request.Builder builder = new Request.Builder();
        if (isNeedToken(str)) {
            builder.addHeader(HttpHeaders.AUTHORIZATION, getToken());
        }
        Call callNewCall = this.mOkHttpClient.newCall(builder.delete(requestBodyCreate).url(str).removeHeader("User-Agent").addHeader("User-Agent", getUserAgent(this.context)).build());
        callNewCall.enqueue(new Callback() { // from class: com.xm.adorcam.utils.OkHttpUtil.5
            @Override // okhttp3.Callback
            public void onFailure(Call call, IOException iOException) {
                try {
                    HttpErrorInfo httpErrorInfo = new HttpErrorInfo();
                    httpErrorInfo.setNetworkAvailable(NetWorkUtils.getInstance().isNetworkAvailable());
                    netCall.failed(call, iOException);
                    netCall.error(httpErrorInfo);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override // okhttp3.Callback
            public void onResponse(Call call, Response response) throws IOException {
                try {
                    String strString = response.body().string();
                    AppLog.log(response.code() + "---->code");
                    netCall.success(OkHttpUtil.this.getResult(strString, response.code()), call, strString);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        return callNewCall;
    }

    public Call putFileUpload(String str, String str2, final NetCall netCall) {
        AppLog.log("url = " + str + "\n filePath = " + str2);
        Call callNewCall = this.mOkHttpClient.newCall(new Request.Builder().url(str).put(RequestBody.create(MediaType.parse(FileUtils.IMAGE_TYPE), new File(str2))).build());
        callNewCall.enqueue(new Callback() { // from class: com.xm.adorcam.utils.OkHttpUtil.6
            @Override // okhttp3.Callback
            public void onFailure(Call call, IOException iOException) {
                try {
                    HttpErrorInfo httpErrorInfo = new HttpErrorInfo();
                    httpErrorInfo.setNetworkAvailable(NetWorkUtils.getInstance().isNetworkAvailable());
                    netCall.failed(call, iOException);
                    netCall.error(httpErrorInfo);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override // okhttp3.Callback
            public void onResponse(Call call, Response response) throws IOException {
                try {
                    netCall.success(null, call, response.body().string());
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        return callNewCall;
    }

    public Call postJsonAsyn(String str, String str2, final NetCall netCall) {
        AppLog.log("url = " + str + "\n json = " + str2);
        RequestBody requestBodyCreate = RequestBody.create(JSON, str2);
        Request.Builder builder = new Request.Builder();
        if (isNeedToken(str)) {
            builder.addHeader(HttpHeaders.AUTHORIZATION, getToken());
        }
        Call callNewCall = this.mOkHttpClient.newCall(builder.post(requestBodyCreate).url(str).removeHeader("User-Agent").addHeader("User-Agent", getUserAgent(this.context)).build());
        callNewCall.enqueue(new Callback() { // from class: com.xm.adorcam.utils.OkHttpUtil.7
            @Override // okhttp3.Callback
            public void onFailure(Call call, IOException iOException) {
                try {
                    HttpErrorInfo httpErrorInfo = new HttpErrorInfo();
                    httpErrorInfo.setNetworkAvailable(NetWorkUtils.getInstance().isNetworkAvailable());
                    netCall.failed(call, iOException);
                    netCall.error(httpErrorInfo);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override // okhttp3.Callback
            public void onResponse(Call call, Response response) throws IOException {
                try {
                    String strString = response.body().string();
                    AppLog.log(response.code() + "---->code");
                    netCall.success(OkHttpUtil.this.getResult(strString, response.code()), call, strString);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        return callNewCall;
    }

    public Call putJsonAsyn(String str, JSONObject jSONObject, final NetCall netCall) {
        AppLog.log("url = " + str + "\n json = " + jSONObject);
        RequestBody requestBodyCreate = RequestBody.create(JSON, jSONObject.toString());
        Request.Builder builder = new Request.Builder();
        if (isNeedToken(str)) {
            builder.addHeader(HttpHeaders.AUTHORIZATION, getToken());
        }
        Call callNewCall = this.mOkHttpClient.newCall(builder.put(requestBodyCreate).url(str).removeHeader("User-Agent").addHeader("User-Agent", getUserAgent(this.context)).build());
        callNewCall.enqueue(new Callback() { // from class: com.xm.adorcam.utils.OkHttpUtil.8
            @Override // okhttp3.Callback
            public void onFailure(Call call, IOException iOException) {
                try {
                    HttpErrorInfo httpErrorInfo = new HttpErrorInfo();
                    httpErrorInfo.setNetworkAvailable(NetWorkUtils.getInstance().isNetworkAvailable());
                    netCall.failed(call, iOException);
                    netCall.error(httpErrorInfo);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override // okhttp3.Callback
            public void onResponse(Call call, Response response) throws IOException {
                try {
                    String strString = response.body().string();
                    AppLog.log(response.code() + "---->code");
                    netCall.success(OkHttpUtil.this.getResult(strString, response.code()), call, strString);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        return callNewCall;
    }

    public Call postJsonAsyn(String str, JSONObject jSONObject, final NetCall netCall) {
        AppLog.log("url = " + str + "\n json = " + jSONObject);
        RequestBody requestBodyCreate = RequestBody.create(JSON, jSONObject.toString());
        Request.Builder builder = new Request.Builder();
        if (isNeedToken(str)) {
            builder.addHeader(HttpHeaders.AUTHORIZATION, getToken());
        }
        Call callNewCall = this.mOkHttpClient.newCall(builder.post(requestBodyCreate).url(str).removeHeader("User-Agent").addHeader("User-Agent", getUserAgent(this.context)).build());
        callNewCall.enqueue(new Callback() { // from class: com.xm.adorcam.utils.OkHttpUtil.9
            @Override // okhttp3.Callback
            public void onFailure(Call call, IOException iOException) {
                try {
                    HttpErrorInfo httpErrorInfo = new HttpErrorInfo();
                    httpErrorInfo.setNetworkAvailable(NetWorkUtils.getInstance().isNetworkAvailable());
                    netCall.failed(call, iOException);
                    netCall.error(httpErrorInfo);
                } catch (Exception unused) {
                    iOException.printStackTrace();
                }
            }

            @Override // okhttp3.Callback
            public void onResponse(Call call, Response response) throws IOException {
                try {
                    AppLog.log(response.toString());
                    String strString = response.body().string();
                    AppLog.log(strString);
                    netCall.success(OkHttpUtil.this.getResult(strString, response.code()), call, strString);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        return callNewCall;
    }

    public Call putFileAsyn(String str, String str2, final NetCall netCall) {
        AppLog.log("url = " + str + "\n filePath = " + str2);
        Call callNewCall = this.mOkHttpClient.newCall(new Request.Builder().url(str).put(RequestBody.create(MediaType.parse("text/*"), new File(str2))).build());
        callNewCall.enqueue(new Callback() { // from class: com.xm.adorcam.utils.OkHttpUtil.10
            @Override // okhttp3.Callback
            public void onFailure(Call call, IOException iOException) {
                try {
                    HttpErrorInfo httpErrorInfo = new HttpErrorInfo();
                    httpErrorInfo.setNetworkAvailable(NetWorkUtils.getInstance().isNetworkAvailable());
                    netCall.failed(call, iOException);
                    netCall.error(httpErrorInfo);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override // okhttp3.Callback
            public void onResponse(Call call, Response response) throws IOException {
                try {
                    String strString = response.body().string();
                    Result result = OkHttpUtil.this.getResult(strString, response.code());
                    if (response.code() == 200) {
                        result.setResult(true);
                    }
                    netCall.success(result, call, strString);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        return callNewCall;
    }

    public Call downVideo(String str, final String str2, final DownNetCall downNetCall) {
        AppLog.log("url = " + str + "\n filePath = " + str2);
        Call callNewCall = this.mOkHttpClient.newCall(new Request.Builder().get().url(str).build());
        callNewCall.enqueue(new Callback() { // from class: com.xm.adorcam.utils.OkHttpUtil.11
            @Override // okhttp3.Callback
            public void onFailure(Call call, IOException iOException) {
                try {
                    HttpErrorInfo httpErrorInfo = new HttpErrorInfo();
                    httpErrorInfo.setNetworkAvailable(NetWorkUtils.getInstance().isNetworkAvailable());
                    downNetCall.failed(call, iOException);
                    downNetCall.error(httpErrorInfo);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            /* JADX WARN: Code duplicated, block: B:48:0x00a3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:54:0x009c A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:65:? A[SYNTHETIC] */
            @Override // okhttp3.Callback
            public void onResponse(Call call, Response response) throws Throwable {
                FileOutputStream fileOutputStream;
                byte[] bArr = new byte[2048];
                AppLog.log("存储下载目录：" + str2);
                downNetCall.onDownStart();
                InputStream inputStream = null;
                try {
                    InputStream inputStreamByteStream = response.body().byteStream();
                    try {
                        long jContentLength = response.body().contentLength();
                        File file = new File(str2);
                        AppLog.log("最终路径：" + file);
                        fileOutputStream = new FileOutputStream(file);
                        long j = 0;
                        while (true) {
                            try {
                                int i = inputStreamByteStream.read(bArr);
                                if (i == -1) {
                                    break;
                                }
                                fileOutputStream.write(bArr, 0, i);
                                j += (long) i;
                                downNetCall.onDownProgress((int) (((j * 1.0f) / jContentLength) * 100.0f));
                            } catch (Exception unused) {
                                inputStream = inputStreamByteStream;
                                try {
                                    downNetCall.onDownFail();
                                    if (inputStream != null) {
                                        try {
                                            inputStream.close();
                                        } catch (IOException unused2) {
                                        }
                                    }
                                    if (fileOutputStream == null) {
                                        return;
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    if (inputStream != null) {
                                        try {
                                            inputStream.close();
                                        } catch (IOException unused3) {
                                        }
                                    }
                                    if (fileOutputStream != null) {
                                        try {
                                            fileOutputStream.close();
                                            throw th;
                                        } catch (IOException unused4) {
                                            throw th;
                                        }
                                    }
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                inputStream = inputStreamByteStream;
                                if (inputStream != null) {
                                    inputStream.close();
                                }
                                if (fileOutputStream != null) {
                                    fileOutputStream.close();
                                    throw th;
                                }
                                throw th;
                            }
                        }
                        fileOutputStream.flush();
                        downNetCall.onDownDone();
                        if (inputStreamByteStream != null) {
                            try {
                                inputStreamByteStream.close();
                            } catch (IOException unused5) {
                            }
                        }
                    } catch (Exception unused6) {
                        fileOutputStream = null;
                    } catch (Throwable th3) {
                        th = th3;
                        fileOutputStream = null;
                    }
                } catch (Exception unused7) {
                    fileOutputStream = null;
                } catch (Throwable th4) {
                    th = th4;
                    fileOutputStream = null;
                }
                try {
                    fileOutputStream.close();
                } catch (IOException unused8) {
                }
            }
        });
        return callNewCall;
    }

    class TrustAllCerts implements X509TrustManager {
        @Override // javax.net.ssl.X509TrustManager
        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        }

        TrustAllCerts() {
        }

        @Override // javax.net.ssl.X509TrustManager
        public X509Certificate[] getAcceptedIssuers() {
            return new X509Certificate[0];
        }
    }

    public boolean isNeedToken(String str) {
        return (str.endsWith(AccountURLCommon.REGISTER_EMAIL) || str.endsWith(AccountURLCommon.LOGIN) || str.endsWith(AccountURLCommon.REGISTER) || str.endsWith(AccountURLCommon.FORGOT) || str.endsWith(AccountURLCommon.GET_SERVER_URL) || str.endsWith(AccountURLCommon.GET_LIVE_CHAT_URL) || str.endsWith(AccountURLCommon.REGISTER_EMAIL_VERIFY) || str.endsWith(AccountURLCommon.FORGOT_VERIFICATION_CODE)) ? false : true;
    }

    public String getToken() {
        return DBUtils.getInstance().getReqHeaderToken() + "";
    }

    public void setHeaderToken(String str) {
        DBUtils.getInstance().saveReqHeaderToken(str);
    }
}
