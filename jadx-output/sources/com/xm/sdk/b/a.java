package com.xm.sdk.b;

import com.google.common.net.HttpHeaders;
import com.xm.adorcam.common.Constants;
import com.xm.sdk.bean.p2p.c;
import com.xm.sdk.log.XMLog;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.URL;
import java.security.SecureRandom;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    /* JADX WARN: Code duplicated, block: B:70:0x0145  */
    /* JADX WARN: Code duplicated, block: B:72:0x014a  */
    /* JADX WARN: Code duplicated, block: B:74:0x014f  */
    /* JADX WARN: Code duplicated, block: B:76:0x0154  */
    public static String a(c cVar) throws Throwable {
        OutputStream outputStream;
        InputStream inputStream;
        InputStreamReader inputStreamReader;
        BufferedReader bufferedReader;
        Exception e;
        InputStream inputStream2;
        InputStream inputStream3;
        InputStream inputStream4;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(Constants.JsonKey.JSON_SIGN_TS_KEY, cVar.d());
            jSONObject.put(Constants.JsonKey.JSON_APP_KEY_KEY, cVar.a());
            jSONObject.put(Constants.JsonKey.JSON_SIGN_KEY, cVar.c());
            jSONObject.put(Constants.JsonKey.JSON_SN_KEY, cVar.e());
            jSONObject.put("did", cVar.b());
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        String string = jSONObject.toString();
        SSLContext sSLContext = SSLContext.getInstance("SSL");
        InputStream inputStream5 = null;
        InputStreamReader inputStreamReader2 = null;
        sSLContext.init(null, null, new SecureRandom());
        SSLSocketFactory socketFactory = sSLContext.getSocketFactory();
        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) new URL(cVar.f()).openConnection();
        httpsURLConnection.setSSLSocketFactory(socketFactory);
        httpsURLConnection.setDoOutput(true);
        httpsURLConnection.setDoInput(true);
        httpsURLConnection.setUseCaches(false);
        httpsURLConnection.setRequestMethod("POST");
        httpsURLConnection.setRequestProperty(HttpHeaders.ACCEPT_CHARSET, "utf-8");
        httpsURLConnection.setRequestProperty("Content-Length", String.valueOf(string.length()));
        httpsURLConnection.setRequestProperty("Content-Type", "application/json");
        httpsURLConnection.connect();
        if (string != null) {
            try {
                outputStream = httpsURLConnection.getOutputStream();
                try {
                    try {
                        outputStream.write(string.getBytes("utf-8"));
                        outputStream.close();
                    } catch (Throwable th) {
                        th = th;
                        inputStreamReader = null;
                        bufferedReader = null;
                        if (outputStream != null) {
                            outputStream.close();
                        }
                        if (inputStream5 != null) {
                            inputStream5.close();
                        }
                        if (inputStreamReader != null) {
                            inputStreamReader.close();
                        }
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                        throw th;
                    }
                } catch (Exception e3) {
                    e = e3;
                    inputStream = null;
                    e = e;
                    inputStream2 = inputStream;
                    bufferedReader = null;
                    try {
                        throw e;
                    } catch (Throwable th2) {
                        inputStream3 = inputStream2;
                        th = th2;
                        InputStreamReader inputStreamReader3 = inputStreamReader2;
                        inputStream5 = inputStream3;
                        inputStreamReader = inputStreamReader3;
                        if (outputStream != null) {
                            outputStream.close();
                        }
                        if (inputStream5 != null) {
                            inputStream5.close();
                        }
                        if (inputStreamReader != null) {
                            inputStreamReader.close();
                        }
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                        throw th;
                    }
                }
            } catch (Exception e4) {
                e = e4;
                inputStream = null;
                outputStream = null;
            } catch (Throwable th3) {
                th = th3;
                outputStream = null;
            }
        } else {
            outputStream = null;
        }
        try {
            if (httpsURLConnection.getResponseCode() >= 300) {
                throw new Exception("https post failed, response code " + httpsURLConnection.getResponseCode());
            }
            XMLog.log("response wake " + httpsURLConnection.getResponseCode());
            inputStream2 = httpsURLConnection.getInputStream();
            try {
                inputStreamReader = new InputStreamReader(inputStream2, "utf-8");
                try {
                    bufferedReader = new BufferedReader(inputStreamReader);
                    try {
                        StringBuffer stringBuffer = new StringBuffer();
                        while (true) {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            stringBuffer.append(line);
                        }
                        if (outputStream != null) {
                            outputStream.close();
                        }
                        if (inputStream2 != null) {
                            inputStream2.close();
                        }
                        inputStreamReader.close();
                        bufferedReader.close();
                        return stringBuffer.toString();
                    } catch (Exception e5) {
                        e = e5;
                        inputStreamReader2 = inputStreamReader;
                        throw e;
                    } catch (Throwable th4) {
                        inputStreamReader2 = inputStreamReader;
                        inputStream3 = inputStream2;
                        th = th4;
                        InputStreamReader inputStreamReader4 = inputStreamReader2;
                        inputStream5 = inputStream3;
                        inputStreamReader = inputStreamReader4;
                        if (outputStream != null) {
                            outputStream.close();
                        }
                        if (inputStream5 != null) {
                            inputStream5.close();
                        }
                        if (inputStreamReader != null) {
                            inputStreamReader.close();
                        }
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                        throw th;
                    }
                } catch (Exception e6) {
                    e = e6;
                    bufferedReader = null;
                } catch (Throwable th5) {
                    inputStream5 = inputStream2;
                    th = th5;
                    bufferedReader = null;
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    if (inputStream5 != null) {
                        inputStream5.close();
                    }
                    if (inputStreamReader != null) {
                        inputStreamReader.close();
                    }
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                    throw th;
                }
            } catch (Exception e7) {
                inputStream = inputStream2;
                e = e7;
                e = e;
                inputStream2 = inputStream;
                bufferedReader = null;
                throw e;
            } catch (Throwable th6) {
                inputStream4 = inputStream2;
                th = th6;
                bufferedReader = null;
                inputStream5 = inputStream4;
                inputStreamReader = null;
                if (outputStream != null) {
                    outputStream.close();
                }
                if (inputStream5 != null) {
                    inputStream5.close();
                }
                if (inputStreamReader != null) {
                    inputStreamReader.close();
                }
                if (bufferedReader != null) {
                    bufferedReader.close();
                }
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
            inputStream4 = null;
        }
    }
}
