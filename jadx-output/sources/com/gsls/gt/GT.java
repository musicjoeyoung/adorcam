package com.gsls.gt;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.ProgressDialog;
import android.content.BroadcastReceiver;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.media.SoundPool;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Base64;
import android.util.Log;
import android.view.Display;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.RotateAnimation;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import android.view.inputmethod.InputMethodManager;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.content.FileProvider;
import androidx.core.internal.view.SupportMenu;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.bigkoo.pickerview.utils.LunarCalendar;
import com.blankj.utilcode.util.AppUtils;
import com.blankj.utilcode.util.AppUtils$$ExternalSyntheticApiModelOutline0;
import com.blankj.utilcode.util.Utils;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.Key;
import com.google.common.base.Ascii;
import com.google.gson.Gson;
import com.lzy.okgo.cache.CacheEntity;
import com.lzy.okgo.callback.StringCallback;
import com.lzy.okgo.request.GetRequest;
import com.lzy.okgo.request.PostRequest;
import com.lzy.okgo.utils.HttpUtils;
import com.prolificinteractive.materialcalendarview.format.DayFormatter;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.g$$ExternalSyntheticApiModelOutline0;
import com.xm.adorcam.utils.DateUtlis;
import com.xm.sdk.struct.APPToDevS;
import dalvik.system.DexClassLoader;
import dalvik.system.PathClassLoader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.annotation.Annotation;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.net.HttpURLConnection;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.Enumeration;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.TimeZone;
import java.util.Timer;
import java.util.TimerTask;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import kotlinx.coroutines.DebugKt;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.FormBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import org.eclipse.paho.client.mqttv3.DisconnectedBufferOptions;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;

/* JADX INFO: loaded from: classes3.dex */
public class GT {
    private static boolean GT_LOG_TF = false;
    private static boolean GT_TOAST_TF = false;
    private static boolean LOG_TF = true;
    private static boolean TOAST_TF = true;
    private static GT gtAndroid = null;
    private static boolean isGTUtil = true;
    private static Toast toast;
    private Context CONTEXT;

    public static class Annotations {

        @Target({ElementType.METHOD})
        @Retention(RetentionPolicy.RUNTIME)
        public @interface Build {
        }

        @Target({ElementType.TYPE})
        @Retention(RetentionPolicy.RUNTIME)
        public @interface GT_Activity {
            int value();
        }

        @Target({ElementType.METHOD})
        @OnClickEvent(listenerSetter = "setOnClickListener", listenerType = View.OnClickListener.class, methodName = "onClick")
        @Retention(RetentionPolicy.RUNTIME)
        public @interface GT_Click {
            int[] value();
        }

        public @interface GT_Collection {

            @Target({ElementType.FIELD})
            @Retention(RetentionPolicy.RUNTIME)
            public @interface GT_List {
                boolean[] valueBoolean() default {};

                byte[] valueByte() default {};

                char[] valueChar() default {};

                Class<?>[] valueClass() default {};

                double[] valueDouble() default {};

                float[] valueFloat() default {};

                int[] valueInt() default {};

                long[] valueLong() default {};

                String[] valueObject() default {};

                short[] valueShort() default {};

                String[] valueString() default {};
            }

            @Target({ElementType.FIELD})
            @Retention(RetentionPolicy.RUNTIME)
            public @interface GT_Map {
                boolean[] valueBoolean() default {};

                byte[] valueByte() default {};

                char[] valueChar() default {};

                Class<?>[] valueClass() default {};

                double[] valueDouble() default {};

                float[] valueFloat() default {};

                int[] valueInt() default {};

                String[] valueKey() default {};

                long[] valueLong() default {};

                String[] valueObject() default {};

                short[] valueShort() default {};

                String[] valueString() default {};
            }

            @Target({ElementType.FIELD})
            @Retention(RetentionPolicy.RUNTIME)
            public @interface GT_Set {
                boolean[] valueBoolean() default {};

                byte[] valueByte() default {};

                char[] valueChar() default {};

                Class<?>[] valueClass() default {};

                double[] valueDouble() default {};

                float[] valueFloat() default {};

                int[] valueInt() default {};

                long[] valueLong() default {};

                String[] valueObject() default {};

                short[] valueShort() default {};

                String[] valueString() default {};
            }
        }

        @Target({ElementType.FIELD})
        @Retention(RetentionPolicy.RUNTIME)
        public @interface GT_Object {

            public interface TYPE {
                public static final String BOOLEAN = "boolean";
                public static final String BOOLEANS = "booleans";
                public static final String BYTE = "byte";
                public static final String BYTES = "bytes";
                public static final String CHAR = "char";
                public static final String CHARS = "chars";
                public static final String DOUBLE = "double";
                public static final String DOUBLES = "doubles";
                public static final String FLOAT = "float";
                public static final String FLOATS = "floats";
                public static final String INT = "int";
                public static final String INTS = "ints";
                public static final String LONG = "long";
                public static final String LONGS = "longs";
                public static final String SHORT = "short";
                public static final String SHORTS = "shorts";
                public static final String STRING = "String";
                public static final String STRINGS = "Strings";
            }

            String function() default "";

            String[] functions() default {};

            String type() default "";

            String[] types() default {};

            boolean valueBoolean() default false;

            boolean[] valueBooleans() default {};

            byte valueByte() default 0;

            byte[] valueBytes() default {};

            char valueChar() default 0;

            char[] valueChars() default {};

            double valueDouble() default 0.0d;

            double[] valueDoubles() default {};

            float valueFloat() default 0.0f;

            float[] valueFloats() default {};

            int valueInt() default 0;

            int[] valueInts() default {};

            long valueLong() default 0;

            long[] valueLongs() default {};

            short valueShort() default 0;

            short[] valueShorts() default {};

            String valueString() default "";

            String[] valueStrings() default {};
        }

        public @interface GT_Res {

            @Target({ElementType.FIELD})
            @Retention(RetentionPolicy.RUNTIME)
            public @interface GT_Animation {
                int value();
            }

            @Target({ElementType.FIELD})
            @Retention(RetentionPolicy.RUNTIME)
            public @interface GT_Color {
                int value();
            }

            @Target({ElementType.FIELD})
            @Retention(RetentionPolicy.RUNTIME)
            public @interface GT_Dimen {
                int value();
            }

            @Target({ElementType.FIELD})
            @Retention(RetentionPolicy.RUNTIME)
            public @interface GT_Drawable {
                int value();
            }

            @Target({ElementType.FIELD})
            @Retention(RetentionPolicy.RUNTIME)
            public @interface GT_IntArray {
                int value();
            }

            @Target({ElementType.FIELD})
            @Retention(RetentionPolicy.RUNTIME)
            public @interface GT_Layout {
                int value();
            }

            @Target({ElementType.FIELD})
            @Retention(RetentionPolicy.RUNTIME)
            public @interface GT_String {
                int value();
            }

            @Target({ElementType.FIELD})
            @Retention(RetentionPolicy.RUNTIME)
            public @interface GT_StringArray {
                int value();
            }
        }

        @Target({ElementType.FIELD})
        @Retention(RetentionPolicy.RUNTIME)
        public @interface GT_View {
            int value();
        }

        @Target({ElementType.ANNOTATION_TYPE})
        @Retention(RetentionPolicy.RUNTIME)
        private @interface OnClickEvent {
            String listenerSetter();

            Class<?> listenerType();

            String methodName();
        }
    }

    public interface CMD {
    }

    private GT() {
    }

    public static GT getGT() {
        if (gtAndroid == null) {
            synchronized (GT.class) {
                if (gtAndroid == null) {
                    gtAndroid = new GT();
                }
            }
        }
        return gtAndroid;
    }

    public Context getCONTEXT() {
        return this.CONTEXT;
    }

    public Boolean getLogTf() {
        return Boolean.valueOf(LOG_TF);
    }

    public void setLogTf(Boolean bool) {
        LOG_TF = bool.booleanValue();
    }

    public Boolean getToastTf() {
        return Boolean.valueOf(TOAST_TF);
    }

    public void setToastTf(Boolean bool) {
        TOAST_TF = bool.booleanValue();
    }

    public void build(Context context) {
        this.CONTEXT = context;
        initGTUtilActivity();
    }

    public void build(Object obj, View view) {
        initGTUtilFragment(obj, view);
    }

    public void build(Context context, Object obj, View view) {
        this.CONTEXT = context;
        initGTUtilFragment(obj, view);
    }

    public Boolean getGtLogTf() {
        return Boolean.valueOf(GT_LOG_TF);
    }

    public void setGtLogTf(Boolean bool) {
        GT_LOG_TF = bool.booleanValue();
    }

    public Boolean getGtToastTf() {
        return Boolean.valueOf(GT_TOAST_TF);
    }

    public void setGtToastTf(Boolean bool) {
        GT_TOAST_TF = bool.booleanValue();
    }

    public boolean isAnnotation() {
        return isGTUtil;
    }

    public static void setIsGTUtil(boolean z) {
        isGTUtil = z;
    }

    private void initGTUtilActivity() {
        AnnotationAssist.initAll((Activity) this.CONTEXT);
        if (isGTUtil) {
            Utils.init(this.CONTEXT);
        }
    }

    private void initGTUtilFragment(Object obj, View view) {
        AnnotationAssist.initAll(obj, view);
        if (isGTUtil) {
            Utils.init(this.CONTEXT);
        }
    }

    public static void log(Object obj) {
        if (LOG_TF) {
            Log.i("GT_i", "------- " + obj);
        }
    }

    public static void err(Object obj) {
        if (LOG_TF) {
            Log.e("GT_e", "------- " + obj);
        }
    }

    public static void log(Object obj, Object obj2) {
        if (LOG_TF) {
            Log.i("GT_i", "------- Run\n\n---------------------" + obj + "------------------------\n                   " + obj2 + "\n---------------------" + obj + "-----------------------\n\n------- Close");
        }
    }

    public static void err(Object obj, Object obj2) {
        if (LOG_TF) {
            Log.e("GT_e", "------- Run\n\n---------------------" + obj + "------------------------\n                   " + obj2 + "\n---------------------" + obj + "-----------------------\n\n------- Close");
        }
    }

    public static String getLineInfo() {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        return "报错的文件  " + stackTraceElement.getFileName() + "  行号 " + stackTraceElement.getLineNumber();
    }

    public static void toast_s(Object obj) {
        if (TOAST_TF) {
            if (getGT().CONTEXT != null) {
                Toast.makeText(getGT().CONTEXT, String.valueOf(obj), 0).show();
            } else if (LOG_TF) {
                err("GT_bug", "消息框错误日志：你没有为 Context 进行赋值 ，却引用了 Toast 导致该功能无法实现。解决措施 在调用 toast 代码之前添加：GT.getGT().setCONTEXT(activity);");
            }
        }
    }

    public static void toast_time(Object obj, long j) {
        if (TOAST_TF) {
            if (getGT().CONTEXT != null) {
                final Toast toastMakeText = Toast.makeText(getGT().CONTEXT, String.valueOf(obj), 1);
                final Timer timer = new Timer();
                timer.schedule(new TimerTask() { // from class: com.gsls.gt.GT.1
                    @Override // java.util.TimerTask, java.lang.Runnable
                    public void run() {
                        toastMakeText.show();
                    }
                }, 0L, 3000L);
                new Timer().schedule(new TimerTask() { // from class: com.gsls.gt.GT.2
                    @Override // java.util.TimerTask, java.lang.Runnable
                    public void run() {
                        toastMakeText.cancel();
                        timer.cancel();
                    }
                }, j);
                return;
            }
            if (LOG_TF) {
                err("GT_bug", "消息框错误日志：你没有为 Context 进行赋值 ，却引用了 Toast 导致该功能无法实现。解决措施 在调用 toast 代码之前添加：GT.getGT().setCONTEXT(activity);");
            }
        }
    }

    public static void toast_s(Context context, Object obj) {
        if (TOAST_TF) {
            Toast.makeText(context, String.valueOf(obj), 0).show();
        }
    }

    public static void toast_time(Context context, Object obj, int i) {
        if (TOAST_TF) {
            final Toast toastMakeText = Toast.makeText(context, String.valueOf(obj), 1);
            final Timer timer = new Timer();
            timer.schedule(new TimerTask() { // from class: com.gsls.gt.GT.3
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    toastMakeText.show();
                }
            }, 0L, 3000L);
            new Timer().schedule(new TimerTask() { // from class: com.gsls.gt.GT.4
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    toastMakeText.cancel();
                    timer.cancel();
                }
            }, i);
        }
    }

    public static void toast(Object obj) {
        if (getGT().getCONTEXT() != null) {
            Toast toast2 = toast;
            if (toast2 == null) {
                toast = Toast.makeText(getGT().getCONTEXT(), obj.toString(), 0);
            } else {
                toast2.setText(obj.toString());
            }
            toast.show();
            return;
        }
        log(getLineInfo(), "当前没有赋值 Context 无法显示 Toast ");
    }

    public static void toast(Context context, Object obj) {
        Toast toast2 = toast;
        if (toast2 == null) {
            toast = Toast.makeText(context, obj.toString(), 0);
        } else {
            toast2.setText(obj.toString());
        }
        toast.show();
    }

    public static class ToastView {
        private static Toast toast;
        private View view;

        public Toast getToast() {
            return toast;
        }

        public void ShowToast() {
            toast.show();
        }

        public View getView() {
            return this.view;
        }

        public ToastView initLayout(int i) {
            if (GT.TOAST_TF) {
                if (GT.getGT().CONTEXT != null) {
                    this.view = LayoutInflater.from(GT.getGT().CONTEXT).inflate(i, (ViewGroup) null);
                    Toast toast2 = new Toast(GT.getGT().CONTEXT);
                    toast = toast2;
                    toast2.setView(this.view);
                } else if (GT.LOG_TF) {
                    GT.err("GT_bug", "消息框错误日志：你没有为 Context 进行赋值 ，却引用了 Toast 导致该功能无法实现。解决措施 在调用 toast 代码之前添加：GT.getGT().setCONTEXT(activity);");
                }
            }
            return this;
        }

        public ToastView initLayout(int i, Context context) {
            if (GT.TOAST_TF) {
                if (context == null) {
                    if (GT.LOG_TF) {
                        GT.err("GT_bug", "消息框错误日志：你没有为 Context 进行赋值 ，却引用了 Toast 导致该功能无法实现。解决措施 在调用 toast 代码之前添加：GT.getGT().setCONTEXT(activity);");
                    }
                } else {
                    this.view = LayoutInflater.from(context).inflate(i, (ViewGroup) null);
                    Toast toast2 = new Toast(context);
                    toast = toast2;
                    toast2.setView(this.view);
                }
            }
            return this;
        }

        public ToastView initLayout(int i, int i2) {
            if (GT.TOAST_TF) {
                if (GT.getGT().CONTEXT != null) {
                    this.view = LayoutInflater.from(GT.getGT().CONTEXT).inflate(i, (ViewGroup) null);
                    Toast toast2 = new Toast(GT.getGT().CONTEXT);
                    toast = toast2;
                    if (i2 != 0) {
                        toast2.setGravity(i2, 0, 0);
                    }
                    toast.setView(this.view);
                } else if (GT.LOG_TF) {
                    GT.err("GT_bug", "消息框错误日志：你没有为 Context 进行赋值 ，却引用了 Toast 导致该功能无法实现。解决措施 在调用 toast 代码之前添加：GT.getGT().setCONTEXT(activity);");
                }
            }
            return this;
        }

        public ToastView initLayout(int i, int i2, Context context) {
            if (GT.TOAST_TF) {
                if (context == null) {
                    if (GT.LOG_TF) {
                        GT.err("GT_bug", "消息框错误日志：你没有为 Context 进行赋值 ，却引用了 Toast 导致该功能无法实现。解决措施 在调用 toast 代码之前添加：GT.getGT().setCONTEXT(activity);");
                    }
                } else {
                    this.view = LayoutInflater.from(context).inflate(i, (ViewGroup) null);
                    Toast toast2 = new Toast(context);
                    toast = toast2;
                    if (i2 != 0) {
                        toast2.setGravity(i2, 0, 0);
                    }
                    toast.setView(this.view);
                }
            }
            return this;
        }
    }

    public static class GT_AlertDialog extends AlertDialog.Builder {
        public GT_AlertDialog(Context context) {
            super(context);
        }

        public AlertDialog.Builder dialogButton(int i, String str, String str2, String str3, DialogInterface.OnClickListener onClickListener) {
            setTitle(str).setIcon(i).setMessage(str2);
            if (str3 != null && onClickListener != null) {
                setNegativeButton(str3, onClickListener);
            }
            return this;
        }

        public AlertDialog.Builder dialogList(int i, String str, String[] strArr, DialogInterface.OnClickListener onClickListener) {
            setIcon(i).setTitle(str);
            if (strArr != null && onClickListener != null) {
                setItems(strArr, onClickListener);
            }
            return this;
        }

        public AlertDialog.Builder dialogSingleChoiceList(int i, String str, String[] strArr, DialogInterface.OnClickListener onClickListener) {
            setIcon(i).setTitle(str);
            if (strArr != null && onClickListener != null) {
                setSingleChoiceItems(strArr, 0, onClickListener);
            }
            return this;
        }

        public AlertDialog.Builder dialogMultiChoice(int i, String str, String[] strArr, DialogInterface.OnMultiChoiceClickListener onMultiChoiceClickListener) {
            int length = strArr.length;
            boolean[] zArr = new boolean[length];
            for (int i2 = 0; i2 < length; i2++) {
                zArr[i2] = false;
            }
            setIcon(i).setTitle(str);
            if (strArr != null && onMultiChoiceClickListener != null) {
                setMultiChoiceItems(strArr, zArr, onMultiChoiceClickListener);
            }
            return this;
        }

        public static class ViewDialog {
            private Dialog dialog;
            private View view;

            public Dialog getDialog() {
                return this.dialog;
            }

            public View getView() {
                return this.view;
            }

            public ViewDialog allWindow(Activity activity) {
                Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
                WindowManager.LayoutParams attributes = this.dialog.getWindow().getAttributes();
                attributes.width = defaultDisplay.getWidth();
                attributes.height = defaultDisplay.getHeight();
                this.dialog.getWindow().setAttributes(attributes);
                return this;
            }

            public ViewDialog initLayout(Context context, int i) {
                this.dialog = new Dialog(context);
                View viewInflate = LayoutInflater.from(context).inflate(i, (ViewGroup) null);
                this.view = viewInflate;
                this.dialog.setContentView(viewInflate);
                return this;
            }

            public ViewDialog initLayout(Context context, int i, int i2) {
                this.dialog = new Dialog(context);
                this.dialog = new Dialog(context, i2);
                View viewInflate = LayoutInflater.from(context).inflate(i, (ViewGroup) null);
                this.view = viewInflate;
                this.dialog.setContentView(viewInflate);
                return this;
            }

            public ViewDialog initLayout(Context context, int i, int i2, boolean z, int i3, int i4, int i5) {
                if (i2 != 0) {
                    this.dialog = new Dialog(context, i2);
                } else {
                    this.dialog = new Dialog(context);
                }
                this.dialog.setCancelable(z);
                View viewInflate = LayoutInflater.from(context).inflate(i, (ViewGroup) null);
                this.view = viewInflate;
                this.dialog.setContentView(viewInflate);
                if (i3 != -1) {
                    this.dialog.getWindow().setDimAmount(i3);
                }
                android.view.Window window = this.dialog.getWindow();
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.x = i4;
                attributes.y = i5;
                window.setAttributes(attributes);
                return this;
            }
        }

        public static abstract class Loading_view extends ProgressDialog {
            public abstract int initLayout();

            protected abstract void loadLayout(Context context);

            public Loading_view(Context context) {
                super(context);
            }

            public Loading_view(Context context, int i) {
                super(context, i);
            }

            @Override // android.app.ProgressDialog, android.app.AlertDialog, android.app.Dialog
            protected void onCreate(Bundle bundle) {
                super.onCreate(bundle);
                init(getContext());
            }

            private void init(Context context) {
                setCancelable(true);
                setCanceledOnTouchOutside(false);
                setContentView(initLayout());
                loadLayout(context);
                WindowManager.LayoutParams attributes = getWindow().getAttributes();
                attributes.width = -2;
                attributes.height = -2;
                getWindow().setAttributes(attributes);
            }

            @Override // android.app.Dialog
            public void show() {
                super.show();
            }

            @Override // android.app.Dialog, android.content.DialogInterface
            public void dismiss() {
                super.dismiss();
            }
        }
    }

    public static class GT_Notification {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private Activity activity;
        private static int NOTIFYID = 6551;
        private static String CHANEL_ID = "com.gsls.king";
        private static String CHANEL_DESCRIPTION = "GT 描述";
        private static String CHANEL_NAME = "GT_Android复习";

        public GT_Notification setNotifyId(int i) {
            NOTIFYID = i;
            return this;
        }

        public GT_Notification setChanelId(String str) {
            CHANEL_ID = str;
            return this;
        }

        public GT_Notification setChanelDescription(String str) {
            CHANEL_DESCRIPTION = str;
            return this;
        }

        public GT_Notification setChanelName(String str) {
            CHANEL_NAME = str;
            return this;
        }

        public GT_Notification(Activity activity) {
            this.activity = activity;
        }

        public NotificationManagerCompat sendingNotice(int i, String str, String str2, int i2, boolean z, boolean z2, Class<?> cls) {
            NotificationCompat.Builder builder = new NotificationCompat.Builder(this.activity, createNotificationChannel(this.activity.getApplicationContext()));
            builder.setSmallIcon(i);
            builder.setAutoCancel(z2);
            builder.setContentTitle(str);
            builder.setContentText(str2);
            if (i2 == 0) {
                builder.setWhen(System.currentTimeMillis());
            } else {
                builder.setWhen(i2);
            }
            if (z) {
                builder.setDefaults(3);
            }
            if (cls != null) {
                builder.setContentIntent(PendingIntent.getActivity(this.activity, 0, new Intent(this.activity, cls), 268435456));
            }
            NotificationManagerCompat notificationManagerCompatFrom = NotificationManagerCompat.from(this.activity.getApplicationContext());
            notificationManagerCompatFrom.notify(NOTIFYID, builder.build());
            return notificationManagerCompatFrom;
        }

        private String createNotificationChannel(Context context) {
            if (context == null || Build.VERSION.SDK_INT < 26) {
                return null;
            }
            g$$ExternalSyntheticApiModelOutline0.m903m();
            NotificationChannel notificationChannelM = AppUtils$$ExternalSyntheticApiModelOutline0.m(CHANEL_ID, CHANEL_NAME, 3);
            notificationChannelM.setDescription(CHANEL_DESCRIPTION);
            ((NotificationManager) context.getSystemService("notification")).createNotificationChannel(notificationChannelM);
            return CHANEL_ID;
        }
    }

    public static void startAct(Class cls) {
        if (getGT().CONTEXT != null) {
            getGT().CONTEXT.startActivity(new Intent(getGT().CONTEXT, (Class<?>) cls));
        } else {
            err(getLineInfo(), "跳转 Activity 失败，CONTEXT 为 null 无法进行相应的 Activity 跳转");
        }
    }

    public static void startAct(Intent intent) {
        if (getGT().CONTEXT != null && intent != null) {
            getGT().CONTEXT.startActivity(intent);
        } else {
            err(getLineInfo(), "跳转 Activity 失败，CONTEXT 或 Intent为 null 无法进行相应的 Activity 跳转");
        }
    }

    public static void startAct(Context context, Class cls) {
        if (context != null) {
            context.startActivity(new Intent(context, (Class<?>) cls));
        }
    }

    public static class GT_SharedPreferences {
        public static final int PRIVATE = 0;
        public static final int PROTECTED = 1;
        public static final int PUBLIC = 2;
        private boolean commit;
        private Context context;
        private Gson gson = new Gson();
        private SharedPreferences sp;
        private SharedPreferences.Editor sp_e;

        public void commit() {
            this.sp_e.apply();
        }

        public void clear() {
            this.sp_e.clear();
            this.sp_e.commit();
        }

        public SharedPreferences getSharedPreferences() {
            return this.sp;
        }

        public SharedPreferences.Editor getEditor() {
            return this.sp_e;
        }

        public GT_SharedPreferences(Context context, String str, int i, boolean z) {
            this.commit = false;
            this.context = context;
            this.commit = z;
            SharedPreferences sharedPreferences = context.getSharedPreferences(str, i);
            this.sp = sharedPreferences;
            this.sp_e = sharedPreferences.edit();
        }

        public GT_SharedPreferences save(String str, Object obj) {
            if (obj instanceof String) {
                this.sp_e.putString(str, obj.toString());
            } else if (obj instanceof Integer) {
                this.sp_e.putInt(str, ((Integer) obj).intValue());
            } else if (obj instanceof Long) {
                this.sp_e.putLong(str, ((Long) obj).longValue());
            } else if (obj instanceof Float) {
                this.sp_e.putFloat(str, ((Float) obj).floatValue());
            } else if (obj instanceof Boolean) {
                this.sp_e.putBoolean(str, ((Boolean) obj).booleanValue());
            } else if (!(obj instanceof Set)) {
                if (GT.GT_LOG_TF) {
                    GT.log(this.context, "进行对象保存");
                }
                String json = new Gson().toJson(obj);
                String string = obj.getClass().toString();
                this.sp_e.putString(str, json);
                this.sp_e.putString(str + "_class", string);
            } else {
                this.sp_e.putStringSet(str, (Set) obj);
            }
            if (this.commit) {
                this.sp_e.apply();
            }
            return this;
        }

        public SharedPreferences.Editor delete(String str) {
            if (query(str) == null) {
                if (GT.GT_LOG_TF) {
                    GT.log("删除失败  当前 sp 中无此 key");
                }
            } else {
                this.sp_e.remove(str);
                if (this.commit) {
                    this.sp_e.apply();
                }
            }
            return this.sp_e;
        }

        public GT_SharedPreferences updata(String str, Object obj) {
            if (query(str) != null) {
                if (GT.GT_LOG_TF) {
                    GT.log(this.context, "进入到 updata 查询的数据不为null");
                }
                save(str, obj);
            }
            return this;
        }

        public Object query(String str) {
            try {
                return Integer.valueOf(this.sp.getInt(str, 0));
            } catch (ClassCastException unused) {
                if (GT.GT_LOG_TF) {
                    GT.log(this.context, "Int 数据装换异常");
                }
                try {
                    String string = this.sp.getString(str + "_class", null);
                    String string2 = this.sp.getString(str, null);
                    if (string == null) {
                        return string2;
                    }
                    return this.gson.fromJson(string2, (Class) getObj(string).getClass());
                } catch (ClassCastException unused2) {
                    if (GT.GT_LOG_TF) {
                        GT.log(this.context, "String 数据装换异常");
                    }
                    try {
                        return Long.valueOf(this.sp.getLong(str, 0L));
                    } catch (ClassCastException unused3) {
                        if (GT.GT_LOG_TF) {
                            GT.log(this.context, "Long 数据装换异常");
                        }
                        try {
                            return Float.valueOf(this.sp.getFloat(str, 0.0f));
                        } catch (ClassCastException unused4) {
                            if (GT.GT_LOG_TF) {
                                GT.log(this.context, "Float 数据装换异常");
                            }
                            try {
                                return Boolean.valueOf(this.sp.getBoolean(str, false));
                            } catch (ClassCastException unused5) {
                                if (GT.GT_LOG_TF) {
                                    GT.log(this.context, "Boolean 数据装换异常");
                                }
                                try {
                                    return this.sp.getStringSet(str, null);
                                } catch (ClassCastException unused6) {
                                    if (GT.GT_LOG_TF) {
                                        GT.log(this.context, "StringSet 数据装换异常");
                                    }
                                    return null;
                                }
                            }
                        }
                    }
                }
            }
        }

        public Object queryList(String str, Type type) {
            String string = this.sp.getString(str + "_class", null);
            String string2 = this.sp.getString(str, null);
            if (string == null || !string.equals("class java.util.ArrayList")) {
                return null;
            }
            return this.gson.fromJson(string2, type);
        }

        private Object getObj(String str) {
            String str2 = str.split(" ")[1];
            Class<?> cls = getClass();
            try {
                cls = Class.forName(str2);
            } catch (ClassNotFoundException e) {
                e.printStackTrace();
            }
            try {
                return cls.newInstance();
            } catch (IllegalAccessException e2) {
                e2.printStackTrace();
                return null;
            } catch (InstantiationException e3) {
                e3.printStackTrace();
                return null;
            }
        }

        public Map<String, ?> queryAll() {
            return this.sp.getAll();
        }
    }

    public static class GT_IO {
        private Context context;

        public GT_IO(Context context) {
            this.context = context;
        }

        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x002f -> B:30:0x0032). Please report as a decompilation issue!!! */
        public GT_IO save(String str, String str2) {
            FileOutputStream fileOutputStreamOpenFileOutput = null;
            try {
                try {
                    try {
                        fileOutputStreamOpenFileOutput = this.context.openFileOutput(str2, 0);
                        fileOutputStreamOpenFileOutput.write(str.getBytes());
                        fileOutputStreamOpenFileOutput.flush();
                        if (fileOutputStreamOpenFileOutput != null) {
                            fileOutputStreamOpenFileOutput.close();
                        }
                    } catch (Throwable th) {
                        if (fileOutputStreamOpenFileOutput != null) {
                            try {
                                fileOutputStreamOpenFileOutput.close();
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (FileNotFoundException e2) {
                    e2.printStackTrace();
                    if (fileOutputStreamOpenFileOutput != null) {
                        fileOutputStreamOpenFileOutput.close();
                    }
                } catch (IOException e3) {
                    e3.printStackTrace();
                    if (fileOutputStreamOpenFileOutput != null) {
                        fileOutputStreamOpenFileOutput.close();
                    }
                }
            } catch (IOException e4) {
                e4.printStackTrace();
            }
            return this;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v21 */
        /* JADX WARN: Type inference failed for: r5v22 */
        /* JADX WARN: Type inference failed for: r5v23 */
        /* JADX WARN: Type inference failed for: r5v24 */
        /* JADX WARN: Type inference failed for: r5v25 */
        /* JADX WARN: Type inference failed for: r5v6 */
        public String query(String str) throws Throwable {
            byte[] bArr;
            String str2;
            String str3 = null;
            str = null;
            str = null;
            String str4 = null;
            try {
                try {
                    try {
                        str = this.context.openFileInput(str);
                        try {
                            bArr = new byte[str.available()];
                            try {
                                str.read(bArr);
                                str = str;
                                if (str != 0) {
                                    str.close();
                                    str2 = new String(bArr);
                                    str3 = str2;
                                    str4 = str3;
                                    str = str2;
                                }
                            } catch (FileNotFoundException e) {
                                e = e;
                                e.printStackTrace();
                                str = str;
                                if (str != 0) {
                                    str.close();
                                    str2 = new String(bArr);
                                }
                                return str4;
                            } catch (IOException e2) {
                                e = e2;
                                e.printStackTrace();
                                str = str;
                                if (str != 0) {
                                    str.close();
                                    str2 = new String(bArr);
                                }
                                return str4;
                            }
                        } catch (FileNotFoundException e3) {
                            e = e3;
                            bArr = null;
                        } catch (IOException e4) {
                            e = e4;
                            bArr = null;
                        } catch (Throwable th) {
                            bArr = null;
                            th = th;
                            if (str != 0) {
                                try {
                                    str.close();
                                    new String(bArr);
                                } catch (IOException e5) {
                                    e5.printStackTrace();
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (FileNotFoundException e6) {
                    e = e6;
                    str = 0;
                    bArr = null;
                } catch (IOException e7) {
                    e = e7;
                    str = 0;
                    bArr = null;
                } catch (Throwable th3) {
                    bArr = null;
                    th = th3;
                    str = 0;
                }
            } catch (IOException e8) {
                e8.printStackTrace();
                str4 = str3;
                str = e8;
            }
            return str4;
        }
    }

    public static class GT_File {
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x006d -> B:39:0x0070). Please report as a decompilation issue!!! */
        public void save(String str, String str2, String str3) throws Throwable {
            File file = new File(Environment.getExternalStorageDirectory() + str2);
            if (!file.exists()) {
                file.mkdirs();
            }
            FileOutputStream fileOutputStream = null;
            try {
                try {
                    try {
                        FileOutputStream fileOutputStream2 = new FileOutputStream(new File(Environment.getExternalStorageDirectory() + str2, str3));
                        try {
                            fileOutputStream2.write(str.getBytes());
                            fileOutputStream2.flush();
                            fileOutputStream2.close();
                        } catch (FileNotFoundException e) {
                            e = e;
                            fileOutputStream = fileOutputStream2;
                            e.printStackTrace();
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                        } catch (IOException e2) {
                            e = e2;
                            fileOutputStream = fileOutputStream2;
                            e.printStackTrace();
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                        } catch (Throwable th) {
                            th = th;
                            fileOutputStream = fileOutputStream2;
                            if (fileOutputStream != null) {
                                try {
                                    fileOutputStream.close();
                                } catch (IOException e3) {
                                    e3.printStackTrace();
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (FileNotFoundException e4) {
                    e = e4;
                } catch (IOException e5) {
                    e = e5;
                }
            } catch (IOException e6) {
                e6.printStackTrace();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v20 */
        /* JADX WARN: Type inference failed for: r0v21 */
        /* JADX WARN: Type inference failed for: r0v22 */
        /* JADX WARN: Type inference failed for: r0v9 */
        /* JADX WARN: Type inference failed for: r6v14 */
        /* JADX WARN: Type inference failed for: r6v21 */
        /* JADX WARN: Type inference failed for: r6v22 */
        /* JADX WARN: Type inference failed for: r6v23 */
        public String query(String str, String str2) throws Throwable {
            byte[] bArr;
            String str3;
            byte[] bArr2;
            File file = new File(Environment.getExternalStorageDirectory() + str);
            if (!file.exists()) {
                file.mkdirs();
            }
            byte[] file2 = new File(Environment.getExternalStorageDirectory() + str, str2);
            String str4 = null;
            str4 = null;
            str4 = null;
            try {
                try {
                    try {
                        str2 = new FileInputStream(file2);
                        try {
                            bArr = new byte[str2.available()];
                            try {
                                str2.read(bArr);
                                str2.close();
                                String str5 = new String(bArr);
                                bArr2 = bArr;
                                str3 = str5;
                            } catch (FileNotFoundException e) {
                                e = e;
                                e.printStackTrace();
                                file2 = bArr;
                                str2 = str2;
                                if (str2 != 0) {
                                    str2.close();
                                    String str6 = new String(bArr);
                                    bArr2 = bArr;
                                    str3 = str6;
                                }
                                return str4;
                            } catch (IOException e2) {
                                e = e2;
                                e.printStackTrace();
                                file2 = bArr;
                                str2 = str2;
                                if (str2 != 0) {
                                    str2.close();
                                    String str7 = new String(bArr);
                                    bArr2 = bArr;
                                    str3 = str7;
                                }
                                return str4;
                            }
                        } catch (FileNotFoundException e3) {
                            e = e3;
                            bArr = null;
                        } catch (IOException e4) {
                            e = e4;
                            bArr = null;
                        } catch (Throwable th) {
                            file2 = 0;
                            th = th;
                            if (str2 != 0) {
                                try {
                                    str2.close();
                                    new String(file2);
                                } catch (IOException e5) {
                                    e5.printStackTrace();
                                }
                            }
                            throw th;
                        }
                    } catch (IOException e6) {
                        e6.printStackTrace();
                    }
                } catch (FileNotFoundException e7) {
                    e = e7;
                    str2 = 0;
                    bArr = null;
                } catch (IOException e8) {
                    e = e8;
                    str2 = 0;
                    bArr = null;
                } catch (Throwable th2) {
                    file2 = 0;
                    th = th2;
                    str2 = 0;
                }
                str4 = str3;
                file2 = bArr2;
                str4 = str4;
                str2 = str3;
                return str4;
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    public static class Hibernate {
        private static final String DATABASE = "GT_DATABASE";
        private Context context;
        private Object password;
        private SharedPreferences sp;
        private SharedPreferences.Editor sp_e;
        private Map<Object, Object> sqlMap = new HashMap();

        public void dropDatabase(String str) {
        }

        public void openDatabase(String str, Object obj) {
        }

        public Hibernate(Context context) {
            this.context = context;
            SharedPreferences sharedPreferences = context.getSharedPreferences(DATABASE, 2);
            this.sp = sharedPreferences;
            this.sp_e = sharedPreferences.edit();
        }

        public void createDatabase(String str, Object obj) {
            this.sqlMap.put(str, new HashMap());
            String json = new Gson().toJson(this.sqlMap);
            GT.err("创建数据库的 json 数据", json);
            GT.err("加密后的数据库 json 数据", json);
            this.sp_e.putString(str, json);
            this.sp_e.apply();
        }

        public void alterDatabase(String str, String str2, Object obj) {
            if (this.sp.getString("formerName", null) == null && GT.GT_LOG_TF) {
                GT.err("修改数据库 失败！ 原由：暂未找到需要修改的数据库名称");
            }
        }
    }

    public static class CleanDataUtils {
        public static String getTotalCacheSize(Context context) throws Exception {
            long folderSize = getFolderSize(context.getCacheDir());
            if (Environment.getExternalStorageState().equals("mounted")) {
                folderSize += getFolderSize(context.getExternalCacheDir());
            }
            return getFormatSize(folderSize);
        }

        public static void clearAllCache(Context context) {
            deleteDir(context.getCacheDir());
            if (Environment.getExternalStorageState().equals("mounted")) {
                deleteDir(context.getExternalCacheDir());
            }
        }

        private static boolean deleteDir(File file) {
            if (file != null && file.isDirectory()) {
                for (String str : file.list()) {
                    if (!deleteDir(new File(file, str))) {
                        return false;
                    }
                }
            }
            return file.delete();
        }

        public static void cleanInternalCache(Context context) {
            deleteFilesByDirectory(context.getCacheDir());
        }

        public static void cleanDatabases(Context context) {
            deleteFilesByDirectory(new File("/data/data/" + context.getPackageName() + "/databases"));
        }

        public static void cleanSharedPreference(Context context) {
            deleteFilesByDirectory(new File("/data/data/" + context.getPackageName() + "/shared_prefs"));
        }

        public static void cleanDatabaseByName(Context context, String str) {
            context.deleteDatabase(str);
        }

        public static void cleanFiles(Context context) {
            deleteFilesByDirectory(context.getFilesDir());
        }

        public static void cleanExternalCache(Context context) {
            if (Environment.getExternalStorageState().equals("mounted")) {
                deleteFilesByDirectory(context.getExternalCacheDir());
            }
        }

        public static void cleanCustomCache(String str) {
            deleteFilesByDirectory(new File(str));
        }

        public static void cleanApplicationData(Context context, String... strArr) {
            cleanInternalCache(context);
            cleanExternalCache(context);
            cleanDatabases(context);
            cleanSharedPreference(context);
            cleanFiles(context);
            if (strArr == null) {
                return;
            }
            for (String str : strArr) {
                cleanCustomCache(str);
            }
        }

        private static void deleteFilesByDirectory(File file) {
            if (file != null && file.exists() && file.isDirectory()) {
                for (File file2 : file.listFiles()) {
                    file2.delete();
                }
            }
        }

        public static long getFolderSize(File file) throws Exception {
            long length;
            long j = 0;
            try {
                File[] fileArrListFiles = file.listFiles();
                for (int i = 0; i < fileArrListFiles.length; i++) {
                    if (fileArrListFiles[i].isDirectory()) {
                        length = getFolderSize(fileArrListFiles[i]);
                    } else {
                        length = fileArrListFiles[i].length();
                    }
                    j += length;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return j;
        }

        public static void deleteFolderFile(String str, boolean z) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            try {
                File file = new File(str);
                if (file.isDirectory()) {
                    for (File file2 : file.listFiles()) {
                        deleteFolderFile(file2.getAbsolutePath(), true);
                    }
                }
                if (z) {
                    if (!file.isDirectory()) {
                        file.delete();
                    } else if (file.listFiles().length == 0) {
                        file.delete();
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        public static String getFormatSize(double d) {
            double d2 = d / 1024.0d;
            double d3 = d2 / 1024.0d;
            if (d3 < 1.0d) {
                return new BigDecimal(Double.toString(d2)).setScale(2, 4).toPlainString() + "K";
            }
            double d4 = d3 / 1024.0d;
            if (d4 < 1.0d) {
                return new BigDecimal(Double.toString(d3)).setScale(2, 4).toPlainString() + "M";
            }
            double d5 = d4 / 1024.0d;
            if (d5 < 1.0d) {
                return new BigDecimal(Double.toString(d4)).setScale(2, 4).toPlainString() + "G";
            }
            return new BigDecimal(d5).setScale(2, 4).toPlainString() + ExifInterface.GPS_DIRECTION_TRUE;
        }

        public static String getCacheSize(File file) throws Exception {
            return getFormatSize(getFolderSize(file));
        }
    }

    public static class Network {
        public static boolean netWorkStatus(Context context) {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager.getActiveNetworkInfo() != null) {
                return connectivityManager.getActiveNetworkInfo().isAvailable();
            }
            return false;
        }

        public static String getIPAddress(Context context) {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                if (activeNetworkInfo.getType() == 0) {
                    try {
                        Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
                        while (networkInterfaces.hasMoreElements()) {
                            Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                            while (inetAddresses.hasMoreElements()) {
                                InetAddress inetAddressNextElement = inetAddresses.nextElement();
                                if (!inetAddressNextElement.isLoopbackAddress() && (inetAddressNextElement instanceof Inet4Address)) {
                                    return inetAddressNextElement.getHostAddress();
                                }
                            }
                        }
                        return null;
                    } catch (SocketException e) {
                        e.printStackTrace();
                        return null;
                    }
                }
                if (activeNetworkInfo.getType() != 1) {
                    return null;
                }
                int ipAddress = ((WifiManager) context.getSystemService("wifi")).getConnectionInfo().getIpAddress();
                return (ipAddress & 255) + "." + ((ipAddress >> 8) & 255) + "." + ((ipAddress >> 16) & 255) + "." + ((ipAddress >> 24) & 255);
            }
            GT.toast_s("当前无网络");
            return null;
        }

        public static boolean isInternet(Context context) {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            return connectivityManager.getActiveNetworkInfo() != null && connectivityManager.getBackgroundDataSetting();
        }

        public static int getNetworkState(Context context) {
            return IntenetUtil.getNetworkState(context);
        }

        private static class IntenetUtil {
            public static final int NETWORN_2G = 2;
            public static final int NETWORN_3G = 3;
            public static final int NETWORN_4G = 4;
            public static final int NETWORN_MOBILE = 5;
            public static final int NETWORN_NONE = 0;
            public static final int NETWORN_WIFI = 1;

            private IntenetUtil() {
            }

            public static int getNetworkState(Context context) {
                NetworkInfo activeNetworkInfo;
                NetworkInfo.State state;
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                if (connectivityManager != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null && activeNetworkInfo.isAvailable()) {
                    NetworkInfo networkInfo = connectivityManager.getNetworkInfo(1);
                    if (networkInfo != null && (state = networkInfo.getState()) != null && (state == NetworkInfo.State.CONNECTED || state == NetworkInfo.State.CONNECTING)) {
                        return 1;
                    }
                    NetworkInfo networkInfo2 = connectivityManager.getNetworkInfo(0);
                    if (networkInfo2 != null) {
                        NetworkInfo.State state2 = networkInfo2.getState();
                        String subtypeName = networkInfo2.getSubtypeName();
                        if (state2 != null && (state2 == NetworkInfo.State.CONNECTED || state2 == NetworkInfo.State.CONNECTING)) {
                            switch (activeNetworkInfo.getSubtype()) {
                                case 1:
                                case 2:
                                case 4:
                                case 7:
                                case 11:
                                    return 2;
                                case 3:
                                case 5:
                                case 6:
                                case 8:
                                case 9:
                                case 10:
                                case 12:
                                case 14:
                                case 15:
                                    return 3;
                                case 13:
                                    return 4;
                                default:
                                    return (subtypeName.equalsIgnoreCase("TD-SCDMA") || subtypeName.equalsIgnoreCase("WCDMA") || subtypeName.equalsIgnoreCase("CDMA2000")) ? 3 : 5;
                            }
                        }
                    }
                }
                return 0;
            }
        }
    }

    public static class JSON {
        private JSONArray jsonArray;
        private JSONObject jsonObject;
        private String string;

        public JSON(String str) {
            this.string = str;
            try {
                new JSONObject(str);
            } catch (JSONException unused) {
                if (GT.GT_LOG_TF) {
                    GT.log("当前 JSON 数据中有些节点并不存在,请谨慎使用!  【" + GT.getLineInfo() + "】");
                }
            }
        }

        public JSON() {
        }

        public Object getBean(Class<?> cls) {
            try {
                return new Gson().fromJson(this.string, (Class) cls);
            } catch (Exception unused) {
                GT.err(GT.getLineInfo(), "你的 JSON 解析类型不匹配，请检查  " + cls + "  是否与请求的Json数据一致！");
                return null;
            }
        }

        public JSON initBeanData(String str) {
            try {
                this.jsonObject = new JSONObject(str);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            return this;
        }

        public Object get(String str) {
            Object obj;
            JSONObject jSONObject = this.jsonObject;
            if (jSONObject != null) {
                try {
                    obj = jSONObject.get(str);
                } catch (JSONException e) {
                    e.printStackTrace();
                    obj = null;
                }
                return rplStr(obj.toString(), "\\", "");
            }
            GT.err(GT.getLineInfo(), "没有初始化 JSON 数据，无法进行 无 bean 数据解析");
            obj = null;
            return rplStr(obj.toString(), "\\", "");
        }

        public String rplStr(String str, String str2, String str3) {
            String str4 = "";
            int length = 0;
            while (true) {
                int iIndexOf = str.indexOf(str2, length);
                if (iIndexOf == -1) {
                    return str4 + str.substring(length);
                }
                str4 = (str4 + str.substring(length, iIndexOf)) + str3;
                length = str2.length() + iIndexOf;
            }
        }

        public JSONArray getJSONArray(String str) {
            try {
                this.jsonArray = new JSONArray(str);
            } catch (JSONException unused) {
                GT.err(GT.getLineInfo(), "没有初始化 JSON 数据，无法进行 无 bean 数据解析");
            }
            return this.jsonArray;
        }

        public Object getJSONObject(JSONArray jSONArray, String str, int i) {
            try {
                return ((JSONObject) jSONArray.get(i)).get(str);
            } catch (JSONException unused) {
                GT.err(GT.getLineInfo(), "JSON 数据解析异常，无法通过 没有初始化的 JSON 数据进行解析节点");
                return null;
            }
        }

        public static JSONArray addJSONArray(JSONArray jSONArray, JSONArray jSONArray2) {
            for (int i = 0; i < jSONArray2.length(); i++) {
                try {
                    jSONArray.put(jSONArray.get(i));
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
            return jSONArray;
        }

        public static JSONArray clear(JSONArray jSONArray) {
            JSONObject jSONObject;
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                try {
                    jSONObject = jSONArray.getJSONObject(i);
                } catch (JSONException e) {
                    e.printStackTrace();
                    jSONObject = null;
                }
                jSONObject.remove(CacheEntity.KEY);
            }
            return jSONArray;
        }
    }

    public static class OkGo {
        private Map<String, String> map;
        private String url;

        public OkGo addParameter(String str, String str2) {
            Map<String, String> map = this.map;
            if (map == null) {
                this.map = new HashMap();
            } else if (!map.containsKey(str)) {
                this.map.put(str, str2);
            }
            return this;
        }

        public OkGo(String str, Map<String, String> map) {
            this.url = str;
            this.map = map;
        }

        public OkGo(String str) {
            this.url = str;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void loadDataPost(StringCallback stringCallback) {
            if (this.map == null) {
                com.lzy.okgo.OkGo.post(this.url).execute(stringCallback);
            } else {
                ((PostRequest) com.lzy.okgo.OkGo.post(this.url).params(this.map, new boolean[0])).execute(stringCallback);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void loadDataGet(StringCallback stringCallback) {
            if (this.map == null) {
                com.lzy.okgo.OkGo.get(this.url).execute(stringCallback);
            } else {
                ((GetRequest) com.lzy.okgo.OkGo.get(this.url).params(this.map, new boolean[0])).execute(stringCallback);
            }
        }
    }

    public static class OkHttp {
        private Call call;
        private OkHttpClient mOkHttpClient;
        private Map<String, String> map;
        private String url;

        public OkHttp(String str, Map<String, String> map) {
            this.mOkHttpClient = null;
            this.call = null;
            this.url = null;
            this.map = null;
            this.mOkHttpClient = new OkHttpClient();
            this.url = str;
            this.map = map;
        }

        public OkHttp(String str) {
            this.mOkHttpClient = null;
            this.call = null;
            this.url = null;
            this.map = null;
            this.mOkHttpClient = new OkHttpClient();
            this.url = str;
        }

        public void loadData(Callback callback) {
            Request requestBuild;
            if (this.url != null) {
                Map<String, String> map = this.map;
                if (map != null && map.size() > 0) {
                    FormBody.Builder builder = new FormBody.Builder();
                    for (String str : this.map.keySet()) {
                        builder.add(str, this.map.get(str));
                    }
                    requestBuild = new Request.Builder().url(this.url).post(builder.build()).build();
                } else {
                    requestBuild = new Request.Builder().url(this.url).build();
                }
                Call callNewCall = this.mOkHttpClient.newCall(requestBuild);
                this.call = callNewCall;
                callNewCall.enqueue(callback);
            }
        }
    }

    public static class HttpUtil {
        static final String ENCODE = "utf-8";
        static final String GET = "GET";
        static final String POST = "POST";

        public interface OnLoadData {
            void onError(String str);

            void onSuccess(String str);
        }

        public static void getRequest(final String str, final Map<String, String> map, final String str2, final OnLoadData onLoadData) {
            Thread.runJava(new Runnable() { // from class: com.gsls.gt.GT.HttpUtil.1
                @Override // java.lang.Runnable
                public void run() {
                    StringBuffer stringBuffer = new StringBuffer(str);
                    stringBuffer.append("?");
                    Map map2 = map;
                    if (map2 == null || map2.isEmpty()) {
                        return;
                    }
                    for (Map.Entry entry : map.entrySet()) {
                        stringBuffer.append((String) entry.getKey()).append("=").append((String) entry.getValue()).append("&");
                    }
                    stringBuffer.deleteCharAt(stringBuffer.length() - 1);
                    if (onLoadData != null) {
                        try {
                            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(stringBuffer.toString()).openConnection();
                            httpURLConnection.setRequestMethod(HttpUtil.GET);
                            httpURLConnection.setConnectTimeout(3000);
                            httpURLConnection.setDoOutput(true);
                            httpURLConnection.setDoInput(true);
                            OutputStream outputStream = httpURLConnection.getOutputStream();
                            outputStream.write(stringBuffer.toString().getBytes(str2));
                            outputStream.close();
                            if (httpURLConnection.getResponseCode() == 200) {
                                HttpUtil.onSuccess(str2, onLoadData, httpURLConnection);
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                            HttpUtil.onError(onLoadData, e);
                        }
                    }
                }
            });
        }

        public static void getRequest(final String str, final OnLoadData onLoadData) {
            Thread.runJava(new Runnable() { // from class: com.gsls.gt.GT.HttpUtil.2
                @Override // java.lang.Runnable
                public void run() {
                    if (onLoadData != null) {
                        try {
                            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                            httpURLConnection.setRequestMethod(HttpUtil.GET);
                            httpURLConnection.setConnectTimeout(3000);
                            httpURLConnection.setDoOutput(true);
                            httpURLConnection.setDoInput(true);
                            OutputStream outputStream = httpURLConnection.getOutputStream();
                            outputStream.write(str.getBytes(HttpUtil.ENCODE));
                            outputStream.close();
                            if (httpURLConnection.getResponseCode() == 200) {
                                HttpUtil.onSuccess(HttpUtil.ENCODE, onLoadData, httpURLConnection);
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                            HttpUtil.onError(onLoadData, e);
                        }
                    }
                }
            });
        }

        public static void postRequest(final String str, final Map<String, String> map, final String str2, final OnLoadData onLoadData) {
            Thread.runJava(new Runnable() { // from class: com.gsls.gt.GT.HttpUtil.3
                @Override // java.lang.Runnable
                public void run() {
                    StringBuffer stringBuffer = new StringBuffer();
                    Map map2 = map;
                    if (map2 != null && !map2.isEmpty()) {
                        for (Map.Entry entry : map.entrySet()) {
                            stringBuffer.append((String) entry.getKey()).append("=").append((String) entry.getValue()).append("&");
                        }
                        stringBuffer.deleteCharAt(stringBuffer.length() - 1);
                    }
                    if (onLoadData != null) {
                        try {
                            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                            httpURLConnection.setRequestMethod(HttpUtil.POST);
                            httpURLConnection.setConnectTimeout(3000);
                            httpURLConnection.setDoOutput(true);
                            httpURLConnection.setDoInput(true);
                            byte[] bytes = stringBuffer.toString().getBytes();
                            OutputStream outputStream = httpURLConnection.getOutputStream();
                            outputStream.write(bytes);
                            outputStream.close();
                            if (httpURLConnection.getResponseCode() == 200) {
                                HttpUtil.onSuccess(str2, onLoadData, httpURLConnection);
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                            HttpUtil.onError(onLoadData, e);
                        }
                    }
                }
            });
        }

        public static void postRequest(final String str, final OnLoadData onLoadData) {
            Thread.runJava(new Runnable() { // from class: com.gsls.gt.GT.HttpUtil.4
                @Override // java.lang.Runnable
                public void run() {
                    if (onLoadData != null) {
                        try {
                            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                            httpURLConnection.setRequestMethod(HttpUtil.POST);
                            httpURLConnection.setConnectTimeout(3000);
                            httpURLConnection.setDoOutput(true);
                            httpURLConnection.setDoInput(true);
                            byte[] bytes = str.getBytes();
                            OutputStream outputStream = httpURLConnection.getOutputStream();
                            outputStream.write(bytes);
                            outputStream.close();
                            if (httpURLConnection.getResponseCode() == 200) {
                                HttpUtil.onSuccess(HttpUtil.ENCODE, onLoadData, httpURLConnection);
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                            HttpUtil.onError(onLoadData, e);
                        }
                    }
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void onError(final OnLoadData onLoadData, final Exception exc) {
            Thread.runAndroid(new Runnable() { // from class: com.gsls.gt.GT.HttpUtil.5
                @Override // java.lang.Runnable
                public void run() {
                    onLoadData.onError(exc.toString());
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void onSuccess(String str, final OnLoadData onLoadData, HttpURLConnection httpURLConnection) throws IOException {
            InputStream inputStream = httpURLConnection.getInputStream();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            if (inputStream == null) {
                return;
            }
            while (true) {
                int i = inputStream.read(bArr);
                if (i != -1) {
                    byteArrayOutputStream.write(bArr, 0, i);
                } else {
                    final String str2 = new String(byteArrayOutputStream.toByteArray(), str);
                    Thread.runAndroid(new Runnable() { // from class: com.gsls.gt.GT.HttpUtil.6
                        @Override // java.lang.Runnable
                        public void run() {
                            onLoadData.onSuccess(str2);
                        }
                    });
                    return;
                }
            }
        }
    }

    public static class HtmlFormat {
        public static String getNewContent(String str) {
            Document document = Jsoup.parse(str);
            Iterator<Element> it = document.getElementsByTag("img").iterator();
            while (it.hasNext()) {
                it.next().attr("width", "100%").attr("height", DebugKt.DEBUG_PROPERTY_VALUE_AUTO);
            }
            return document.toString();
        }
    }

    public static class WebApi {
        public static String getHtmlData(String str) throws Exception {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.setConnectTimeout(DisconnectedBufferOptions.DISCONNECTED_BUFFER_SIZE_DEFAULT);
            return new String(readInputStream(httpURLConnection.getInputStream()), Key.STRING_CHARSET_NAME);
        }

        private static byte[] readInputStream(InputStream inputStream) throws Exception {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int i = inputStream.read(bArr);
                if (i != -1) {
                    byteArrayOutputStream.write(bArr, 0, i);
                } else {
                    inputStream.close();
                    return byteArrayOutputStream.toByteArray();
                }
            }
        }
    }

    public static class loadPCHtml {
        public static void setWebViewLoadPC(WebView webView, String str) {
            if (webView != null) {
                webView.getSettings().setCacheMode(2);
                webView.getSettings().setJavaScriptEnabled(true);
                webView.getSettings().setUserAgentString("Mozilla/5.0 (Windows NT 6.1; WOW64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/43.0.2357.134 Safari/537.36");
                webView.getSettings().setUseWideViewPort(true);
                webView.getSettings().setLoadWithOverviewMode(true);
                webView.getSettings().setBuiltInZoomControls(true);
                webView.getSettings().setSupportZoom(true);
                webView.requestFocusFromTouch();
                webView.setWebViewClient(new MyWeb());
                webView.loadUrl(str);
            }
        }

        private static class MyWeb extends WebViewClient {
            private MyWeb() {
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                webView.loadUrl(str);
                return false;
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                super.onReceivedError(webView, webResourceRequest, webResourceError);
            }
        }
    }

    public static class GT_Date {
        private String[] hms;
        private Lunar lunar;
        private String time;
        private String[] times;
        private String[] ymd;

        public Lunar getLunar() {
            return this.lunar;
        }

        public void setLunar(Lunar lunar) {
            this.lunar = lunar;
        }

        public GT_Date() {
            this.lunar = null;
            String str = new SimpleDateFormat(DateUtlis.FORMAT_24_HOUR).format(new Date());
            this.time = str;
            String[] strArrSplit = str.split(" ");
            this.times = strArrSplit;
            this.ymd = strArrSplit[0].split(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            this.hms = this.times[1].split(Constants.COLON_SEPARATOR);
        }

        public GT_Date(long j) {
            this.lunar = null;
            String str = new SimpleDateFormat(DateUtlis.FORMAT_24_HOUR).format(new Date());
            this.time = str;
            String[] strArrSplit = str.split(" ");
            this.times = strArrSplit;
            this.ymd = strArrSplit[0].split(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            this.hms = this.times[1].split(Constants.COLON_SEPARATOR);
            this.lunar = new Lunar(j);
        }

        public String getWeekOfDateString() {
            String[] strArr = {"星期日", "星期一", "星期二", "星期三", "星期四", "星期五", "星期六"};
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(new Date());
            int i = calendar.get(7) - 1;
            if (i < 0) {
                i = 0;
            }
            return strArr[i];
        }

        public int getWeekOfDateInt() {
            int[] iArr = {0, 1, 2, 3, 4, 5, 6};
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(new Date());
            int i = calendar.get(7) - 1;
            if (i < 0) {
                i = 0;
            }
            return iArr[i];
        }

        public String getTime() {
            return this.time;
        }

        public String getYearMonthDay() {
            return this.times[0];
        }

        public String getYear() {
            return this.ymd[0];
        }

        public String getMonth() {
            return this.ymd[1];
        }

        public String getDay() {
            return this.ymd[2];
        }

        public String getHourMinuteSecond() {
            return this.times[1];
        }

        public String getHour() {
            return this.hms[0];
        }

        public String getMinute() {
            return this.hms[1];
        }

        public String getSecond() {
            return this.hms[2];
        }

        public String toTime(String str) {
            return new SimpleDateFormat(DateUtlis.FORMAT_24_HOUR, Locale.getDefault()).format(new Date(new Long(Long.parseLong(str) * 1000).longValue()));
        }

        public String toTime_hms(String str) {
            String str2 = new SimpleDateFormat(DateUtlis.FORMAT_24_HOUR, Locale.getDefault()).format(new Date(new Long(Long.parseLong(str) * 1000).longValue()));
            return str2.substring(str2.length() - 8, str2.length());
        }

        public String toPastTime(String str) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(DateUtlis.FORMAT_24_HOUR, Locale.getDefault());
            Date date = new Date(new Long(Long.parseLong(str) * 1000).longValue());
            String str2 = simpleDateFormat.format(date);
            String strSubstring = str2.substring(str2.length() - 8, str2.length()).substring(0, 2);
            String hour = getHour();
            int i = Integer.parseInt(strSubstring);
            int i2 = Integer.parseInt(hour);
            int i3 = i2 < i ? i2 + (24 - i) : i2 - i;
            if (i3 > 0) {
                return i3 + "小时前";
            }
            String str3 = simpleDateFormat.format(date);
            int i4 = Integer.parseInt(getMinute()) - Integer.parseInt(str3.substring(str3.length() - 8, str3.length()).substring(3, 5));
            if (i4 > 0) {
                return i4 + "分钟前";
            }
            return "刚刚";
        }

        public String toYearMonthDay(String str) {
            return new SimpleDateFormat("yy-MM-dd", Locale.getDefault()).format(new Date(new Long(Long.parseLong(str) * 1000).longValue()));
        }

        public String toBeijingTime(String str) {
            return new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date(new Long(Long.parseLong(str) * 1000).longValue()));
        }

        public static class Lunar {
            private boolean isLeap;
            private boolean isLeapYear;
            private int lunarDay;
            private int lunarMonth;
            private int lunarYear;
            private Calendar solar;
            private int solarDay;
            private int solarMonth;
            private int solarYear;
            private static final int[] lunarInfo = {19416, 19168, 42352, 21717, 53856, 55632, 21844, 22191, 39632, 21970, 19168, 42422, 42192, 53840, 53909, 46415, 54944, 44450, 38320, 18807, 18815, 42160, 46261, 27216, 27968, 43860, 11119, 38256, 21234, 18800, 25958, 54432, 59984, 27285, 23263, 11104, 34531, 37615, 51415, 51551, 54432, 55462, 46431, 22176, 42420, 9695, 37584, 53938, 43344, 46423, 27808, 46416, 21333, 19887, 42416, 17779, 21183, 43432, 59728, 27296, 44710, 43856, 19296, 43748, 42352, 21088, 62051, 55632, 23383, 22176, 38608, 19925, 19152, 42192, 54484, 53840, 54616, 46400, 46752, 38310, 38335, 18864, 43380, 42160, 45690, 27216, 27968, 44870, 43872, 38256, 19189, 18800, 25776, 29859, 59984, 27480, 23232, 43872, 38613, 37600, 51552, 55636, 54432, 55888, 30034, 22176, 43959, 9680, 37584, 51893, 43344, 46240, 47780, 44368, 21977, 19360, 42416, 20854, 21183, 43312, 31060, 27296, 44368, 23378, 19296, 42726, 42208, 53856, 60005, 54576, 23200, 30371, 38608, 19195, 19152, 42192, 53430, 53855, 54560, 56645, 46496, 22224, 21938, 18864, 42359, 42160, 43600, 45653, 27951, 44448, 19299, 37759, 18936, 18800, 25776, 26790, 59999, 27424, 42692, 43759, 37600, 53987, 51552, 54615, 54432, 55888, 23893, 22176, 42704, 21972, 21200, 43448, 43344, 46240, 46758, 44368, 21920, 43940, 42416, 21168, 45683, 26928, 29495, 27296, 44368, 19285, 19311, 42352, 21732, 53856, 59752, 54560, 55968, 27302, 22239, 19168, 43476, 42192, 53584, 62034, 54560};
            private static final int[] solarTermInfo = {0, 21208, 42467, 63836, 85337, 107014, 128867, 150921, 173149, 195551, 218072, 240693, 263343, 285989, 308563, 331033, 353350, 375494, 397447, 419210, 440795, 462224, 483532, 504758};
            public static final String[] Tianan = {"甲", "乙", "丙", "丁", "戊", "己", "庚", "辛", "壬", "癸"};
            public static final String[] Deqi = {"子", "丑", "寅", "卯", "辰", "巳", "午", "未", "申", "酉", "戌", "亥"};
            public static final String[] Animals = {"鼠", "牛", "虎", "兔", "龙", "蛇", "马", "羊", "猴", "鸡", "狗", "猪"};
            public static final String[] solarTerm = {"小寒", "大寒", "立春", "雨水", "惊蛰", "春分", "清明", "谷雨", "立夏", "小满", "芒种", "夏至", "小暑", "大暑", "立秋", "处暑", "白露", "秋分", "寒露", "霜降", "立冬", "小雪", "大雪", "冬至"};
            public static final String[] lunarString1 = {"零", "一", "二", "三", "四", "五", "六", "七", "八", "九"};
            public static final String[] lunarString2 = {"初", "十", "廿", "卅", "正", "腊", "冬", "闰"};
            private static final String[] sFtv = {"0101*元旦", "0214 情人节", "0308 妇女节", "0312 植树节", "0315 消费者权益日", "0401 愚人节", "0501*劳动节", "0504 青年节", "0509 郝维节", "0512 护士节", "0601 儿童节", "0701 建党节 香港回归纪念", "0801 建军节", "0808 父亲节", "0816 燕衔泥节", "0909 毛泽东逝世纪念", "0910 教师节", "0928 孔子诞辰", "1001*国庆节", "1006 老人节", "1024 联合国日", "1111 光棍节", "1112 孙中山诞辰纪念", "1220 澳门回归纪念", "1225 圣诞节", "1226 毛泽东诞辰纪念"};
            private static final String[] lFtv = {"0101*春节、弥勒佛诞", "0106 定光佛诞", "0115 元宵节", "0208 释迦牟尼佛出家", "0215 释迦牟尼佛涅槃", "0209 海空上师诞", "0219 观世音菩萨诞", "0221 普贤菩萨诞", "0316 准提菩萨诞", "0404 文殊菩萨诞", "0408 释迦牟尼佛诞", "0415 佛吉祥日——释迦牟尼佛诞生、成道、涅槃三期同一庆(即南传佛教国家的卫塞节)", "0505 端午节", "0513 伽蓝菩萨诞", "0603 护法韦驮尊天菩萨诞", "0619 观世音菩萨成道——此日放生、念佛，功德殊胜", "0707 七夕情人节", "0713 大势至菩萨诞", "0715 中元节", "0724 龙树菩萨诞", "0730 地藏菩萨诞", "0815 中秋节", "0822 燃灯佛诞", "0909 重阳节", "0919 观世音菩萨出家纪念日", "0930 药师琉璃光如来诞", "1005 达摩祖师诞", "1107 阿弥陀佛诞", "1208 释迦如来成道日，腊八节", "1224 小年", "1229 华严菩萨诞", "0100*除夕"};
            private static String[] wFtv = {"0520 母亲节", "0716 合作节", "0730 被奴役国家周"};
            private static final Pattern sFreg = Pattern.compile("^(\\d{2})(\\d{2})([\\s\\*])(.+)$");
            private static final Pattern wFreg = Pattern.compile("^(\\d{2})(\\d)(\\d)([\\s\\*])(.+)$");
            private static GregorianCalendar utcCal = null;
            private boolean isFinded = false;
            private boolean isSFestival = false;
            private boolean isLFestival = false;
            private String sFestivalName = "";
            private String lFestivalName = "";
            private String description = "";
            private boolean isHoliday = false;
            private int cyclicalYear = 0;
            private int cyclicalMonth = 0;
            private int cyclicalDay = 0;
            private int maxDayInMonth = 29;

            public static long getbeforesolarTerm(int i, Date date) {
                return MyDate.DateDays(date, Alljieqi(i).get(getnearsolarTerm(i, date)[0]));
            }

            public static long getaftersolarTerm(int i, Date date) {
                return MyDate.DateDays(date, Alljieqi(i).get(getnearsolarTerm(i, date)[1]));
            }

            public static List<Date> Alljieqi(int i) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(Arrays.asList(jieqilist(i - 1)));
                arrayList.addAll(Arrays.asList(jieqilist(i)));
                arrayList.addAll(Arrays.asList(jieqilist(i + 1)));
                return arrayList;
            }

            public static int[] getnearsolarTerm(int i, Date date) {
                List<Date> listAlljieqi = Alljieqi(i);
                int[] iArr = new int[2];
                for (int i2 = 0; i2 < listAlljieqi.size(); i2++) {
                    if (date.getTime() <= listAlljieqi.get(i2).getTime()) {
                        if (i2 % 2 == 0) {
                            iArr[0] = i2 - 2;
                            iArr[1] = i2;
                            break;
                        }
                        iArr[0] = i2 - 1;
                        iArr[1] = i2 + 1;
                        break;
                    }
                }
                return iArr;
            }

            public static Date[] jieqilist(int i) {
                Date[] dateArr = new Date[solarTerm.length];
                for (int i2 = 0; i2 < solarTerm.length; i2++) {
                    dateArr[i2] = getSolarTermCalendar(i, i2);
                }
                return dateArr;
            }

            private static int toInt(String str) {
                try {
                    return Integer.parseInt(str);
                } catch (Exception unused) {
                    return -1;
                }
            }

            private synchronized void findFestival() {
                String str;
                System.out.println("进入节日获取");
                int solarMonth = getSolarMonth();
                int solarDay = getSolarDay();
                int lunarMonth = getLunarMonth();
                int lunarDay = getLunarDay();
                int solarYear = getSolarYear();
                int i = 0;
                int i2 = 0;
                while (true) {
                    String[] strArr = sFtv;
                    if (i2 >= strArr.length) {
                        break;
                    }
                    Matcher matcher = sFreg.matcher(strArr[i2]);
                    if (matcher.find() && solarMonth == toInt(matcher.group(1)) && solarDay == toInt(matcher.group(2))) {
                        this.isSFestival = true;
                        this.sFestivalName = matcher.group(4);
                        if (!"*".equals(matcher.group(3))) {
                            break;
                        }
                        this.isHoliday = true;
                        break;
                    }
                    i2++;
                }
                int i3 = 0;
                while (true) {
                    String[] strArr2 = lFtv;
                    if (i3 >= strArr2.length) {
                        break;
                    }
                    Matcher matcher2 = sFreg.matcher(strArr2[i3]);
                    if (matcher2.find() && lunarMonth == toInt(matcher2.group(1)) && lunarDay == toInt(matcher2.group(2))) {
                        this.isLFestival = true;
                        this.lFestivalName = matcher2.group(4);
                        if (!"*".equals(matcher2.group(3))) {
                            break;
                        }
                        this.isHoliday = true;
                        break;
                    }
                    i3++;
                }
                while (true) {
                    String[] strArr3 = wFtv;
                    if (i >= strArr3.length) {
                        break;
                    }
                    Matcher matcher3 = wFreg.matcher(strArr3[i]);
                    if (matcher3.find() && getSolarMonth() == toInt(matcher3.group(1))) {
                        int i4 = toInt(matcher3.group(2));
                        int i5 = toInt(matcher3.group(3));
                        if (this.solar.get(4) == i4 && this.solar.get(7) == i5) {
                            this.isSFestival = true;
                            this.sFestivalName += "|" + matcher3.group(5);
                            if ("*".equals(matcher3.group(4))) {
                                this.isHoliday = true;
                            }
                        }
                    }
                    i++;
                }
                if (solarYear > 1874 && solarYear < 1909) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("光绪");
                    int i6 = solarYear - 1874;
                    if (i6 == 1) {
                        str = "元";
                    } else {
                        str = "" + i6;
                    }
                    sb.append(str);
                    this.description = sb.toString();
                }
                if (solarYear > 1908 && solarYear < 1912) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("宣统");
                    int i7 = solarYear - 1908;
                    sb2.append(i7 == 1 ? "元" : String.valueOf(i7));
                    this.description = sb2.toString();
                }
                if (solarYear > 1911 && solarYear < 1950) {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("民国");
                    int i8 = solarYear - 1911;
                    sb3.append(i8 == 1 ? "元" : String.valueOf(i8));
                    this.description = sb3.toString();
                }
                if (solarYear > 1949) {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append("共和国");
                    int i9 = solarYear - 1949;
                    sb4.append(i9 == 1 ? "元" : String.valueOf(i9));
                    this.description = sb4.toString();
                }
                this.description += "年";
                this.sFestivalName = this.sFestivalName.replaceFirst("^\\|", "");
                this.isFinded = true;
            }

            private static int getLunarLeapMonth(int i) {
                int i2 = lunarInfo[i - 1900] & 15;
                if (i2 == 15) {
                    return 0;
                }
                return i2;
            }

            private static int getLunarLeapDays(int i) {
                if (getLunarLeapMonth(i) > 0) {
                    return (lunarInfo[i + (-1899)] & 15) == 15 ? 30 : 29;
                }
                return 0;
            }

            private static int getLunarYearDays(int i) {
                int i2 = APPToDevS.xMP2P_CMD_GET_LIGHTMODE;
                for (int i3 = 32768; i3 > 8; i3 >>= 1) {
                    i2 += (lunarInfo[i + (-1900)] & i3) != 0 ? 1 : 0;
                }
                return i2 + getLunarLeapDays(i);
            }

            private static int getLunarMonthDays(int i, int i2) {
                return (lunarInfo[i + (-1900)] & (65536 >> i2)) != 0 ? 30 : 29;
            }

            public static synchronized int getUTCDay(Date date) {
                int i;
                makeUTCCalendar();
                synchronized (utcCal) {
                    utcCal.clear();
                    utcCal.setTimeInMillis(date.getTime());
                    i = utcCal.get(5);
                }
                return i;
            }

            private static synchronized void makeUTCCalendar() {
                if (utcCal == null) {
                    utcCal = new GregorianCalendar(TimeZone.getTimeZone("UTC"));
                }
            }

            public static synchronized long UTC(int i, int i2, int i3, int i4, int i5, int i6) {
                long timeInMillis;
                makeUTCCalendar();
                synchronized (utcCal) {
                    utcCal.clear();
                    utcCal.set(i, i2, i3, i4, i5, i6);
                    timeInMillis = utcCal.getTimeInMillis();
                }
                return timeInMillis;
            }

            private static int getSolarTermDay(int i, int i2) {
                return getUTCDay(getSolarTermCalendar(i, i2));
            }

            public static Date getSolarTermCalendar(int i, int i2) {
                return new Date((((long) (i - 1900)) * 31556925974L) + (((long) solarTermInfo[i2]) * com.lzy.okgo.OkGo.DEFAULT_MILLISECONDS) + UTC(LunarCalendar.MIN_YEAR, 0, 6, 2, 5, 0));
            }

            public Lunar(Date date) {
                init((date == null ? new Date() : date).getTime());
            }

            public Lunar(long j) {
                init(j);
            }

            private void init(long j) {
                int i;
                Calendar calendar = Calendar.getInstance();
                this.solar = calendar;
                calendar.setTimeInMillis(j);
                boolean z = false;
                long timeInMillis = (j - new GregorianCalendar(LunarCalendar.MIN_YEAR, 0, 31).getTimeInMillis()) / 86400000;
                this.lunarYear = LunarCalendar.MIN_YEAR;
                int lunarYearDays = getLunarYearDays(LunarCalendar.MIN_YEAR);
                while (true) {
                    i = this.lunarYear;
                    if (i >= 2100) {
                        break;
                    }
                    long j2 = lunarYearDays;
                    if (timeInMillis < j2) {
                        break;
                    }
                    timeInMillis -= j2;
                    int i2 = i + 1;
                    this.lunarYear = i2;
                    lunarYearDays = getLunarYearDays(i2);
                }
                int lunarLeapMonth = getLunarLeapMonth(i);
                this.isLeapYear = lunarLeapMonth > 0;
                int i3 = 1;
                boolean z2 = false;
                boolean z3 = false;
                int lunarMonthDays = 0;
                while (i3 < 13 && timeInMillis > 0) {
                    if (z2 && z3) {
                        lunarMonthDays = getLunarLeapDays(this.lunarYear);
                        z3 = false;
                    } else {
                        lunarMonthDays = getLunarMonthDays(this.lunarYear, i3);
                    }
                    long j3 = lunarMonthDays;
                    if (timeInMillis < j3) {
                        break;
                    }
                    timeInMillis -= j3;
                    if (lunarLeapMonth != i3 || z2) {
                        i3++;
                    } else {
                        z2 = true;
                        z3 = true;
                    }
                }
                this.maxDayInMonth = lunarMonthDays;
                this.lunarMonth = i3;
                if (i3 == lunarLeapMonth && z2) {
                    z = true;
                }
                this.isLeap = z;
                this.lunarDay = ((int) timeInMillis) + 1;
                getCyclicalData();
            }

            private void getCyclicalData() {
                int i;
                int i2;
                this.solarYear = this.solar.get(1);
                this.solarMonth = this.solar.get(2);
                this.solarDay = this.solar.get(5);
                int solarTermDay = getSolarTermDay(this.solarYear, 2);
                int i3 = this.solarMonth;
                if (i3 < 1 || (i3 == 1 && this.solarDay < solarTermDay)) {
                    i = (this.solarYear - 1865) % 60;
                } else {
                    i = (this.solarYear - 1864) % 60;
                }
                int solarTermDay2 = getSolarTermDay(this.solarYear, i3 * 2);
                int i4 = this.solarDay;
                if (i4 < solarTermDay2) {
                    i2 = ((((this.solarYear - 1900) * 12) + this.solarMonth) + 12) % 60;
                } else {
                    i2 = ((((this.solarYear - 1900) * 12) + this.solarMonth) + 13) % 60;
                }
                int iUTC = ((int) ((UTC(this.solarYear, this.solarMonth, i4, 0, 0, 0) / 86400000) + 25577)) % 60;
                this.cyclicalYear = i;
                this.cyclicalMonth = i2;
                this.cyclicalDay = iUTC;
            }

            public String getAnimalString() {
                return Animals[(this.lunarYear - 4) % 12];
            }

            public String getTermString() {
                if (getSolarTermDay(this.solarYear, this.solarMonth * 2) == this.solarDay) {
                    return solarTerm[this.solarMonth * 2];
                }
                if (getSolarTermDay(this.solarYear, (this.solarMonth * 2) + 1) != this.solarDay) {
                    return "";
                }
                return solarTerm[(this.solarMonth * 2) + 1];
            }

            public String getCyclicalDateString() {
                return getCyclicaYear() + "年" + getCyclicaMonth() + "月" + getCyclicaDay() + "日";
            }

            public int getTiananY() {
                return getTianan(this.cyclicalYear);
            }

            public int getTiananM() {
                return getTianan(this.cyclicalMonth);
            }

            public int getTiananD() {
                return getTianan(this.cyclicalDay);
            }

            public int getDeqiY() {
                return getDeqi(this.cyclicalYear);
            }

            public int getDeqiM() {
                return getDeqi(this.cyclicalMonth);
            }

            public int getDeqiD() {
                return getDeqi(this.cyclicalDay);
            }

            public String getCyclicaYear() {
                return getCyclicalString(this.cyclicalYear);
            }

            public String getCyclicaMonth() {
                return getCyclicalString(this.cyclicalMonth);
            }

            public String getCyclicaDay() {
                return getCyclicalString(this.cyclicalDay);
            }

            public String getLunarDayString() {
                return getLunarDayString(this.lunarDay);
            }

            public String getLunarMonthString() {
                StringBuilder sb = new StringBuilder();
                sb.append(isLeap() ? "闰" : "");
                sb.append(getLunarMonthString(this.lunarMonth));
                return sb.toString();
            }

            public String getLunarYearString() {
                return getLunarYearString(this.lunarYear);
            }

            public String getLunarDateString() {
                return getLunarYearString() + "年" + getLunarMonthString() + "月" + getLunarDayString() + "日";
            }

            public boolean isLeap() {
                return this.isLeap;
            }

            public boolean isLeapYear() {
                return this.isLeapYear;
            }

            public boolean isBigMonth() {
                return getMaxDayInMonth() > 29;
            }

            public int getMaxDayInMonth() {
                return this.maxDayInMonth;
            }

            public int getLunarDay() {
                return this.lunarDay;
            }

            public int getLunarMonth() {
                return this.lunarMonth;
            }

            public int getLunarYear() {
                return this.lunarYear;
            }

            public int getSolarDay() {
                return this.solarDay;
            }

            public int getSolarMonth() {
                return this.solarMonth + 1;
            }

            public int getSolarYear() {
                return this.solarYear;
            }

            public int getDayOfWeek() {
                return this.solar.get(7);
            }

            public boolean isBlackFriday() {
                return getSolarDay() == 13 && this.solar.get(7) == 6;
            }

            public boolean isToday() {
                Calendar calendar = Calendar.getInstance();
                return calendar.get(1) == this.solarYear && calendar.get(2) == this.solarMonth && calendar.get(5) == this.solarDay;
            }

            public String getSFestivalName() {
                return this.sFestivalName;
            }

            public String getLFestivalName() {
                return this.lFestivalName;
            }

            public boolean isLFestival() {
                if (!this.isFinded) {
                    findFestival();
                }
                return this.isLFestival;
            }

            public boolean isSFestival() {
                if (!this.isFinded) {
                    findFestival();
                }
                return this.isSFestival;
            }

            public boolean isFestival() {
                return isSFestival() || isLFestival();
            }

            public boolean isHoliday() {
                if (!this.isFinded) {
                    findFestival();
                }
                return this.isHoliday;
            }

            public String getDescription() {
                if (!this.isFinded) {
                    findFestival();
                }
                return this.description;
            }

            private static String getCyclicalString(int i) {
                return Tianan[getTianan(i)] + Deqi[getDeqi(i)];
            }

            private static int getDeqi(int i) {
                return i % 12;
            }

            private static int getTianan(int i) {
                return i % 10;
            }

            private static String getLunarYearString(int i) {
                return getCyclicalString(i - 1864);
            }

            private static String getLunarMonthString(int i) {
                String str;
                if (i == 1) {
                    return lunarString2[4];
                }
                if (i <= 9) {
                    str = "";
                } else {
                    str = "" + lunarString2[1];
                }
                int i2 = i % 10;
                if (i2 <= 0) {
                    return str;
                }
                return str + lunarString1[i2];
            }

            private static String getLunarDayString(int i) {
                if (i < 1 || i > 30) {
                    return "";
                }
                int i2 = i % 10;
                String[] strArr = lunarString2;
                String str = strArr[i / 10];
                String str2 = lunarString1[i2];
                if (i < 11) {
                    str = strArr[0];
                }
                if (i2 == 0) {
                    str2 = strArr[1];
                }
                return str + str2;
            }

            private static class MyDate {
                private static final int[] dayMonth = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
                public int day;
                public int dayCyl;
                public boolean isLeap;
                public int monCyl;
                public int month;
                public int year;
                public int yearCyl;

                public MyDate() {
                }

                public MyDate(int i, int i2, int i3) {
                    this.year = i;
                    this.month = i2;
                    this.day = i3;
                }

                public static int GetNumDayOfMonth(int i, int i2) {
                    int i3 = dayMonth[i2 - 1];
                    return (IsBigYear(i) && i2 == 2) ? i3 + 1 : i3;
                }

                public static boolean IsBigYear(int i) {
                    if (i % 400 == 0) {
                        return true;
                    }
                    return i % 4 == 0 && i % 100 != 0;
                }

                public static long DateDays(Date date, Date date2) {
                    long time = date.getTime() / 1000;
                    long time2 = date2.getTime() / 1000;
                    if (time > time2) {
                        return (time - time2) / 86400;
                    }
                    return (time2 - time) / 86400;
                }

                public static long DateDays(String str, String str2) throws ParseException {
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
                    long time = simpleDateFormat.parse(str).getTime() / 1000;
                    long time2 = simpleDateFormat.parse(str2).getTime() / 1000;
                    if (time > time2) {
                        return (time - time2) / 86400;
                    }
                    return (time2 - time) / 86400;
                }

                public static long DateDays2(int i, int i2, int i3, int i4, int i5, int i6) throws ParseException {
                    String str = i + Constants.ACCEPT_TIME_SEPARATOR_SERVER + i2 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + i3;
                    String str2 = i4 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + i5 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + i6;
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
                    long time = simpleDateFormat.parse(str).getTime() / 1000;
                    long time2 = simpleDateFormat.parse(str2).getTime() / 1000;
                    if (time > time2) {
                        return (time - time2) / 86400;
                    }
                    return (time2 - time) / 86400;
                }

                public int GetNumDayFrom19000101() {
                    try {
                        return (int) DateDays2(this.year, this.month, this.day, LunarCalendar.MIN_YEAR, 1, 1);
                    } catch (ParseException e) {
                        System.out.println(e.getMessage());
                        return 0;
                    }
                }

                public long GetSFrom19000101() {
                    return (((long) GetNumDayFrom19000101()) + 1) * 86400;
                }
            }
        }
    }

    public static class ImageOptimize {
        private Activity activity;

        public ImageOptimize() {
        }

        public ImageOptimize(Activity activity) {
            this.activity = activity;
        }

        public static void loadImage(Context context, Object obj, ImageView imageView) {
            Glide.with(context).asDrawable().load(obj).into(imageView);
        }
    }

    public static class ScreenOperation {

        public static class AutoTouch {
            private static int height;
            private static int width;

            public static void autoClickRatio(Activity activity, final double d, final double d2) {
                width = activity.getWindowManager().getDefaultDisplay().getWidth();
                height = activity.getWindowManager().getDefaultDisplay().getHeight();
                Thread.runJava(new Runnable() { // from class: com.gsls.gt.GT.ScreenOperation.AutoTouch.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Thread.sleep(300L);
                        int i = (int) (((double) AutoTouch.width) * d);
                        try {
                            new ProcessBuilder("input", "tap", "" + i, "" + ((int) (((double) AutoTouch.height) * d2))).start();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    }
                });
            }

            public static void autoClickPos(Activity activity, double d, double d2) {
                width = activity.getWindowManager().getDefaultDisplay().getWidth();
                height = activity.getWindowManager().getDefaultDisplay().getHeight();
                try {
                    new ProcessBuilder("input", "tap", "" + d, "" + d2).start();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public static class ApplicationUtils {
        public void senText(Activity activity, String str, String str2) {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.SEND");
            intent.setType("text/plain");
            intent.putExtra("android.intent.extra.TEXT", str2);
            activity.startActivity(Intent.createChooser(intent, str));
        }

        public void shareFile(Activity activity, String str, String str2) {
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("*/*");
            intent.putExtra("android.intent.extra.STREAM", Uri.fromFile(new File(str2)));
            intent.addFlags(1);
            activity.startActivity(Intent.createChooser(intent, str));
        }

        public static void editKeyboard(EditText editText, Activity activity) {
            InputMethodManager inputMethodManager = (InputMethodManager) activity.getSystemService("input_method");
            inputMethodManager.showSoftInput(editText, 2);
            inputMethodManager.toggleSoftInput(2, 1);
            editText.requestFocus();
        }

        public static void editKeyShrink(EditText editText, Activity activity) {
            ((InputMethodManager) activity.getSystemService("input_method")).hideSoftInputFromWindow(editText.getWindowToken(), 0);
        }

        public static void copyToClipboard(Context context, String str) {
            ((ClipboardManager) context.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("text", str));
        }

        public static void saveImage(Context context, View view, String str) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
            view.draw(new Canvas(bitmapCreateBitmap));
            String str2 = "sdcard/" + str + ".png";
            File file = new File(str2);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(str2);
                bitmapCreateBitmap.compress(Bitmap.CompressFormat.PNG, 90, fileOutputStream);
                fileOutputStream.flush();
                fileOutputStream.close();
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            } catch (IOException e2) {
                e2.printStackTrace();
            }
            Intent intent = new Intent();
            intent.setAction("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
            intent.setData(Uri.fromFile(file));
            context.sendBroadcast(intent);
        }

        public static String getAppName(Activity activity) {
            return activity.getResources().getString(R.string.app_name);
        }

        public static int getVersionCode(Context context) {
            try {
                return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
            } catch (PackageManager.NameNotFoundException e) {
                e.printStackTrace();
                return 0;
            }
        }

        public static String getVerName(Context context) {
            try {
                return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            } catch (PackageManager.NameNotFoundException e) {
                e.printStackTrace();
                return "";
            }
        }

        public static void unzipFile(String str, String str2, boolean z) throws IOException {
            File file = new File(str2);
            if (!file.exists()) {
                file.mkdirs();
            }
            ZipInputStream zipInputStream = new ZipInputStream(new FileInputStream(str));
            byte[] bArr = new byte[1048576];
            for (ZipEntry nextEntry = zipInputStream.getNextEntry(); nextEntry != null; nextEntry = zipInputStream.getNextEntry()) {
                if (!nextEntry.isDirectory()) {
                    String name = nextEntry.getName();
                    File file2 = new File(str2 + File.separator + name.substring(name.lastIndexOf("/") + 1));
                    file2.createNewFile();
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    while (true) {
                        int i = zipInputStream.read(bArr);
                        if (i <= 0) {
                            break;
                        } else {
                            fileOutputStream.write(bArr, 0, i);
                        }
                    }
                    fileOutputStream.close();
                }
            }
            zipInputStream.close();
            if (z) {
                new File(str).delete();
            }
        }

        public static List<String> getFilesAllName(String str) {
            File[] fileArrListFiles = new File(str).listFiles();
            if (fileArrListFiles == null) {
                Log.e(com.google.firebase.messaging.Constants.IPC_BUNDLE_KEY_SEND_ERROR, "空目录");
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (File file : fileArrListFiles) {
                arrayList.add(file.getAbsolutePath());
            }
            return arrayList;
        }

        public static void deleteAllFile(File file, boolean z) {
            if (file.isDirectory()) {
                for (File file2 : file.listFiles()) {
                    deleteAllFile(file2, z);
                }
                if (z) {
                    return;
                }
                file.delete();
                return;
            }
            if (file.exists()) {
                file.delete();
            }
        }

        public static String getAppDirectory() {
            return Environment.getExternalStorageDirectory().toString();
        }

        public static String getPackageName(Context context) {
            try {
                return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).packageName;
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }
    }

    public static class AppIteration {

        public static class UpdateApp {
            public static void downloadFile(final String str, final String str2) {
                Thread.runJava(new Runnable() { // from class: com.gsls.gt.GT.AppIteration.UpdateApp.1
                    @Override // java.lang.Runnable
                    public void run() {
                        File file = new File(Environment.getExternalStorageDirectory().getAbsolutePath() + "/" + str2);
                        file.getParentFile().mkdir();
                        try {
                            file.createNewFile();
                            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                            httpURLConnection.connect();
                            if (httpURLConnection.getResponseCode() == 200) {
                                InputStream inputStream = httpURLConnection.getInputStream();
                                FileOutputStream fileOutputStream = new FileOutputStream(file);
                                byte[] bArr = new byte[1024];
                                for (int i = inputStream.read(bArr); i != -1; i = inputStream.read(bArr)) {
                                    fileOutputStream.write(bArr, 0, i);
                                    fileOutputStream.flush();
                                }
                                fileOutputStream.close();
                                inputStream.close();
                                httpURLConnection.disconnect();
                            }
                        } catch (Exception e) {
                            if (GT.getGT().getGtLogTf().booleanValue()) {
                                GT.err(GT.getLineInfo(), "网络下载文件报错： " + e);
                            }
                        }
                    }
                });
            }

            public static void installNewApk(Activity activity, String str) {
                Uri uriFromFile;
                String str2 = Environment.getExternalStorageDirectory().getAbsolutePath() + "/" + str;
                Intent intent = new Intent("android.intent.action.VIEW");
                if (Build.VERSION.SDK_INT >= 24) {
                    uriFromFile = FileProvider.getUriForFile(activity, activity.getPackageName() + ".fileprovider", new File(str2));
                } else {
                    uriFromFile = Uri.fromFile(new File(str2));
                }
                if (Build.VERSION.SDK_INT >= 24) {
                    intent.addFlags(3);
                }
                intent.setDataAndType(uriFromFile, "application/vnd.android.package-archive");
                activity.getApplication().startActivity(intent);
            }
        }

        public static class RepairAPP {
            private static final String APK_SUFFIX = ".apk";
            private static final String DEX_DIR = "odex";
            private static final String DEX_SUFFIX = ".dex";
            private static final String JAR_SUFFIX = ".jar";
            private static final String OPTIMIZE_DEX_DIR = "optimize_dex";
            private static final String ZIP_SUFFIX = ".zip";
            private static HashSet<File> loadedDex = null;
            private static String repairBugFilePath = null;
            private static String repairFileFolderName = "thermalRemediation";
            private static String repairFileName;
            private static String repairFilePath;

            public static String getRepairFileName() {
                return repairFileName;
            }

            public static String getRepairFilePath() {
                return repairFilePath;
            }

            public static void setRepairFileName(String str) {
                repairFileName = str;
            }

            public static void setRepairFilePath(String str) {
                repairFilePath = str;
            }

            public static String getRepairFileFolderName() {
                return repairFileFolderName;
            }

            public static void setRepairFileFolderName(String str) {
                repairFileFolderName = str;
            }

            static {
                HashSet<File> hashSet = new HashSet<>();
                loadedDex = hashSet;
                hashSet.clear();
            }

            public static void init(Context context) {
                if (repairFilePath == null) {
                    repairFilePath = ApplicationUtils.getPackageName(context) + "/" + repairFileFolderName;
                }
                if (repairFileName == null) {
                    repairFileName = ApplicationUtils.getVerName(context);
                }
            }

            public static void startRepair(Context context) {
                File file;
                init(context);
                File externalStorageDirectory = Environment.getExternalStorageDirectory();
                if (externalStorageDirectory != null) {
                    file = new File(externalStorageDirectory, repairFilePath);
                } else {
                    file = new File(context.getFilesDir(), DEX_DIR);
                }
                if (!file.exists()) {
                    file.mkdirs();
                }
                repairBugFilePath = getRepairAppDirectory(context);
                if (isGoingToFix(context)) {
                    loadFixedDex(context, Environment.getExternalStorageDirectory());
                    Iterator<String> it = ApplicationUtils.getFilesAllName(repairBugFilePath).iterator();
                    while (it.hasNext()) {
                        if (it.next().indexOf("oat") != -1) {
                            repairBugFilePath += "/oat";
                            ApplicationUtils.deleteAllFile(new File(repairBugFilePath), false);
                        }
                    }
                }
            }

            public static String getRepairAppDirectory(Context context) {
                if (getRepairFilePath() == null) {
                    init(context);
                }
                return Environment.getExternalStorageDirectory() + "/" + getRepairFilePath() + "/";
            }

            public static void loadFixedDex(Context context) {
                loadFixedDex(context, null);
            }

            public static void loadFixedDex(Context context, File file) {
                doDexInject(context, loadedDex);
            }

            public static boolean isGoingToFix(Context context) {
                File file;
                File externalStorageDirectory = Environment.getExternalStorageDirectory();
                if (externalStorageDirectory != null) {
                    file = new File(externalStorageDirectory, repairFilePath);
                } else {
                    file = new File(context.getFilesDir(), DEX_DIR);
                }
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles == null) {
                    return false;
                }
                boolean z = false;
                for (File file2 : fileArrListFiles) {
                    if (file2.getName().startsWith(repairFileName) && (file2.getName().endsWith(DEX_SUFFIX) || file2.getName().endsWith(APK_SUFFIX) || file2.getName().endsWith(JAR_SUFFIX) || file2.getName().endsWith(ZIP_SUFFIX))) {
                        loadedDex.add(file2);
                        z = true;
                    }
                }
                return z;
            }

            public static void downloadZipServicePack(final Context context, final String str) {
                final String str2 = getRepairAppDirectory(context) + "thermalRemediation.zip";
                File file = new File(getRepairAppDirectory(context));
                if (!file.exists()) {
                    file.mkdirs();
                }
                Thread.runJava(new Runnable() { // from class: com.gsls.gt.GT.AppIteration.RepairAPP.1
                    @Override // java.lang.Runnable
                    public void run() {
                        File file2 = new File(str2);
                        file2.getParentFile().mkdir();
                        try {
                            file2.createNewFile();
                            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                            httpURLConnection.connect();
                            if (httpURLConnection.getResponseCode() == 200) {
                                InputStream inputStream = httpURLConnection.getInputStream();
                                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                                byte[] bArr = new byte[1024];
                                for (int i = inputStream.read(bArr); i != -1; i = inputStream.read(bArr)) {
                                    fileOutputStream.write(bArr, 0, i);
                                    fileOutputStream.flush();
                                }
                                fileOutputStream.close();
                                inputStream.close();
                                httpURLConnection.disconnect();
                            }
                        } catch (Exception e) {
                            if (GT.getGT().getGtLogTf().booleanValue()) {
                                GT.log(GT.getLineInfo(), "网络下载app报错： " + e);
                            }
                        }
                        try {
                            ApplicationUtils.unzipFile(str2, RepairAPP.getRepairAppDirectory(context), true);
                        } catch (IOException e2) {
                            if (GT.getGT().getGtLogTf().booleanValue()) {
                                GT.log(GT.getLineInfo(), "解压失败： " + e2);
                            }
                            e2.printStackTrace();
                        }
                        RepairAPP.startRepair(context);
                    }
                });
            }

            private static void doDexInject(Context context, HashSet<File> hashSet) {
                File file = new File(context.getFilesDir().getAbsolutePath() + File.separator + OPTIMIZE_DEX_DIR);
                if (!file.exists()) {
                    file.mkdirs();
                }
                try {
                    PathClassLoader pathClassLoader = (PathClassLoader) context.getClassLoader();
                    Iterator<File> it = hashSet.iterator();
                    while (it.hasNext()) {
                        Object objCombineArray = combineArray(getDexElements(getPathList(new DexClassLoader(it.next().getAbsolutePath(), file.getAbsolutePath(), null, pathClassLoader))), getDexElements(getPathList(pathClassLoader)));
                        Object pathList = getPathList(pathClassLoader);
                        setField(pathList, pathList.getClass(), "dexElements", objCombineArray);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            private static void setField(Object obj, Class<?> cls, String str, Object obj2) throws IllegalAccessException, NoSuchFieldException {
                Field declaredField = cls.getDeclaredField(str);
                declaredField.setAccessible(true);
                declaredField.set(obj, obj2);
            }

            private static Object getField(Object obj, Class<?> cls, String str) throws IllegalAccessException, NoSuchFieldException {
                Field declaredField = cls.getDeclaredField(str);
                declaredField.setAccessible(true);
                return declaredField.get(obj);
            }

            private static Object getPathList(Object obj) throws IllegalAccessException, NoSuchFieldException, ClassNotFoundException {
                return getField(obj, Class.forName("dalvik.system.BaseDexClassLoader"), "pathList");
            }

            private static Object getDexElements(Object obj) throws IllegalAccessException, NoSuchFieldException {
                return getField(obj, obj.getClass(), "dexElements");
            }

            private static Object combineArray(Object obj, Object obj2) {
                Class<?> componentType = obj.getClass().getComponentType();
                int length = Array.getLength(obj);
                int length2 = Array.getLength(obj2);
                Object objNewInstance = Array.newInstance(componentType, length + length2);
                System.arraycopy(obj, 0, objNewInstance, 0, length);
                System.arraycopy(obj2, 0, objNewInstance, length, length2);
                return objNewInstance;
            }
        }
    }

    public static class AppDataPool {

        public static class Interior {
            private static final Map<Object, Object> interiorDataPool = new HashMap();

            public static boolean saveDataPool(Object obj, Object obj2, Object obj3) {
                String idKey = getIdKey(obj, obj2);
                Map<Object, Object> map = interiorDataPool;
                if (!map.containsKey(idKey)) {
                    map.put(idKey, obj3);
                    return true;
                }
                if (!GT.getGT().getGtLogTf().booleanValue()) {
                    return false;
                }
                GT.log(GT.getLineInfo(), "App内部存储池，保存数据失败！当前数据池中存在该值");
                return false;
            }

            public static boolean deleteDataPool(Object obj, Object obj2) {
                String idKey = getIdKey(obj, obj2);
                Map<Object, Object> map = interiorDataPool;
                if (map.containsKey(idKey)) {
                    map.remove(idKey);
                    return true;
                }
                if (!GT.getGT().getGtLogTf().booleanValue()) {
                    return false;
                }
                GT.log(GT.getLineInfo(), "App内部存储池，删除数据失败！当前数据池中不存在该值");
                return false;
            }

            public static Object queryDataPool(Object obj, Object obj2) {
                String idKey = getIdKey(obj, obj2);
                Map<Object, Object> map = interiorDataPool;
                if (map.containsKey(idKey)) {
                    return map.get(idKey);
                }
                if (!GT.getGT().getGtLogTf().booleanValue()) {
                    return null;
                }
                GT.log(GT.getLineInfo(), "App内部存储池，查询数据失败！当前数据池中不存在该值");
                return null;
            }

            public static boolean updateDataPool(Object obj, Object obj2, Object obj3) {
                String idKey = getIdKey(obj, obj2);
                Map<Object, Object> map = interiorDataPool;
                if (map.containsKey(idKey)) {
                    map.put(idKey, obj3);
                    return true;
                }
                if (!GT.getGT().getGtLogTf().booleanValue()) {
                    return false;
                }
                GT.log(GT.getLineInfo(), "App内部存储池，修改数据失败！当前数据池中不存在该值");
                return false;
            }

            public static boolean clearData() {
                Map<Object, Object> map = interiorDataPool;
                if (map != null) {
                    try {
                        map.clear();
                        return true;
                    } catch (Exception unused) {
                    }
                }
                return false;
            }

            private static String getIdKey(Object obj, Object obj2) {
                return obj.getClass().getName().replace(".", "/") + ".java 【" + obj2 + "】";
            }
        }

        public static class External {
            private static Map<Object, Object> externalDataPool;
            private static String fileName;
            private static String filePath;
            private static String fileSaveDataPath;
            private static Gson gson;
            private static GT_File gt_file;
            private static Object passWord;

            public static void init(Activity activity, Object obj) {
                AppAuthorityManagement.readWritePermission(activity);
                passWord = Encryption.MD5.encryptMD5(AppUtils.getAppPackageName() + obj);
                gt_file = new GT_File();
                gson = new Gson();
                fileSaveDataPath = "/Android/data/com.gsls.gtlibrary/AppDataPool/";
                fileName = ApplicationUtils.getAppName(activity) + ".GT";
                if (!new File(ApplicationUtils.getAppDirectory() + fileSaveDataPath + AppUtils.getAppPackageName() + "/" + fileName).exists()) {
                    externalDataPool = new HashMap();
                    return;
                }
                List<String> filesAllName = ApplicationUtils.getFilesAllName(ApplicationUtils.getAppDirectory() + fileSaveDataPath + AppUtils.getAppPackageName());
                if (filesAllName == null || filesAllName.size() <= 0) {
                    return;
                }
                String str = filesAllName.get(0);
                String strSubstring = str.substring(str.lastIndexOf("/") + 1, str.length());
                externalDataPool = (Map) gson.fromJson(Encryption.DES.decryptPassword(gt_file.query(fileSaveDataPath + AppUtils.getAppPackageName(), strSubstring), passWord), HashMap.class);
            }

            public static boolean saveDataPool(Object obj, Object obj2) throws Throwable {
                Map<Object, Object> map = externalDataPool;
                if (map != null && !map.containsKey(obj)) {
                    externalDataPool.put(obj, obj2);
                    String strEncryptPassword = Encryption.DES.encryptPassword(externalDataPool, passWord);
                    gt_file.save(strEncryptPassword, fileSaveDataPath + AppUtils.getAppPackageName(), fileName);
                    return true;
                }
                if (!GT.getGT().getGtLogTf().booleanValue()) {
                    return false;
                }
                GT.log(GT.getLineInfo(), "当前保存 外部数据池出错，数据池 中已存在该 Key 保存失败");
                return false;
            }

            public static Object queryDataPool(Object obj) {
                if (!new File(ApplicationUtils.getAppDirectory() + fileSaveDataPath + AppUtils.getAppPackageName() + "/" + fileName).exists()) {
                    externalDataPool = new HashMap();
                } else {
                    List<String> filesAllName = ApplicationUtils.getFilesAllName(ApplicationUtils.getAppDirectory() + fileSaveDataPath + AppUtils.getAppPackageName());
                    if (filesAllName != null && filesAllName.size() > 0) {
                        String str = filesAllName.get(0);
                        String strSubstring = str.substring(str.lastIndexOf("/") + 1, str.length());
                        Map<Object, Object> map = (Map) gson.fromJson(Encryption.DES.decryptPassword(gt_file.query(fileSaveDataPath + AppUtils.getAppPackageName(), strSubstring), passWord), HashMap.class);
                        externalDataPool = map;
                        if (map != null && map.containsKey(obj)) {
                            return externalDataPool.get(obj);
                        }
                        if (GT.getGT().getGtLogTf().booleanValue()) {
                            GT.log(GT.getLineInfo(), "当前查询 内部数据池出错，数据池 中已存在该 Key 查询失败");
                        }
                    }
                }
                return null;
            }

            public static Object queryDataPool(Object obj, Object obj2, Object obj3) throws Throwable {
                if (new File(ApplicationUtils.getAppDirectory() + fileSaveDataPath + obj + "/" + fileName).exists()) {
                    String strDecryptPassword = Encryption.DES.decryptPassword(gt_file.query(fileSaveDataPath + obj, fileName), Encryption.MD5.encryptMD5(obj.toString() + obj2));
                    new HashMap();
                    Map map = (Map) gson.fromJson(strDecryptPassword, HashMap.class);
                    if (map.containsKey(obj3)) {
                        return map.get(obj3);
                    }
                    if (GT.getGT().getGtLogTf().booleanValue()) {
                        GT.log(GT.getLineInfo(), "当前查询 外部数据池出错，数据池 中不存在该 Key 查询失败");
                    }
                    return null;
                }
                if (GT.getGT().getGtLogTf().booleanValue()) {
                    GT.log(GT.getLineInfo(), "当前查询 外部数据池出错，数据池 中不存在该 app包名 的数据池 查询失败");
                }
                return null;
            }

            public static boolean updateDataPool(Object obj, Object obj2) throws Throwable {
                Map<Object, Object> map = externalDataPool;
                if (map != null && map.containsKey(obj)) {
                    externalDataPool.put(obj, obj2);
                    String strEncryptPassword = Encryption.DES.encryptPassword(externalDataPool, passWord);
                    gt_file.save(strEncryptPassword, fileSaveDataPath + AppUtils.getAppPackageName(), fileName);
                    return true;
                }
                if (!GT.getGT().getGtLogTf().booleanValue()) {
                    return false;
                }
                GT.log(GT.getLineInfo(), "当前修改 外部数据池出错，数据池 中不已存在该 Key 修改失败");
                return false;
            }

            public static boolean deleteDataPool(Object obj) throws Throwable {
                Map<Object, Object> map = externalDataPool;
                if (map != null && map.containsKey(obj)) {
                    externalDataPool.remove(obj);
                    String strEncryptPassword = Encryption.DES.encryptPassword(externalDataPool, passWord);
                    gt_file.save(strEncryptPassword, fileSaveDataPath + AppUtils.getAppPackageName(), fileName);
                    return true;
                }
                if (!GT.getGT().getGtLogTf().booleanValue()) {
                    return false;
                }
                GT.log(GT.getLineInfo(), "当前删除 外部数据池出错，数据池 中不已存在该 Key 删除失败");
                return false;
            }

            public static boolean clearDataPool(Object obj, Object obj2) throws Throwable {
                Map<Object, Object> map = externalDataPool;
                if (map != null && !map.containsKey(obj)) {
                    externalDataPool.clear();
                    String strEncryptPassword = Encryption.DES.encryptPassword(externalDataPool, passWord);
                    gt_file.save(strEncryptPassword, fileSaveDataPath + AppUtils.getAppPackageName(), fileName);
                    return true;
                }
                if (!GT.getGT().getGtLogTf().booleanValue()) {
                    return false;
                }
                GT.log(GT.getLineInfo(), "当前清空 外部数据池出错，数据池 中不已存在该 Key 清空失败");
                return false;
            }
        }
    }

    public static class Encryption {

        public static class MD5 {
            private static final String[] hexDigIts = {"0", "1", ExifInterface.GPS_MEASUREMENT_2D, ExifInterface.GPS_MEASUREMENT_3D, "4", "5", "6", "7", "8", "9", "a", "b", com.xm.adorcam.common.Constants.JsonKey.JSON_C_KEY, DayFormatter.DEFAULT_FORMAT, "e", "f"};

            public static String encryptMD5(String str) {
                String str2 = null;
                try {
                    String str3 = new String(str);
                    try {
                        return byteArrayToHexString(MessageDigest.getInstance("MD5").digest(str3.getBytes(Key.STRING_CHARSET_NAME)));
                    } catch (Exception unused) {
                        str2 = str3;
                        return str2;
                    }
                } catch (Exception unused2) {
                }
            }

            public static String byteArrayToHexString(byte[] bArr) {
                StringBuffer stringBuffer = new StringBuffer();
                for (byte b : bArr) {
                    stringBuffer.append(byteToHexString(b));
                }
                return stringBuffer.toString();
            }

            public static String byteToHexString(byte b) {
                int i = b;
                if (b < 0) {
                    i = b + 256;
                }
                StringBuilder sb = new StringBuilder();
                String[] strArr = hexDigIts;
                sb.append(strArr[i / 16]);
                sb.append(strArr[i % 16]);
                return sb.toString();
            }
        }

        public static class DES {
            public static String encryptPassword(Object obj, Object obj2) {
                try {
                    SecretKey secretKeyGenerateSecret = SecretKeyFactory.getInstance("DES").generateSecret(new DESKeySpec(String.valueOf(obj2).getBytes(StandardCharsets.UTF_8)));
                    Cipher cipher = Cipher.getInstance("DES");
                    cipher.init(1, secretKeyGenerateSecret);
                    return Base64.encodeToString(cipher.doFinal(String.valueOf(obj).getBytes(StandardCharsets.UTF_8)), 0);
                } catch (Exception e) {
                    e.printStackTrace();
                    return String.valueOf(obj);
                }
            }

            public static String decryptPassword(Object obj, Object obj2) {
                try {
                    SecretKey secretKeyGenerateSecret = SecretKeyFactory.getInstance("DES").generateSecret(new DESKeySpec(String.valueOf(obj2).getBytes(StandardCharsets.UTF_8)));
                    byte[] bArrDecode = Base64.decode(String.valueOf(obj), 0);
                    Cipher cipher = Cipher.getInstance("DES");
                    cipher.init(2, secretKeyGenerateSecret);
                    return new String(cipher.doFinal(bArrDecode));
                } catch (Exception e) {
                    e.printStackTrace();
                    return String.valueOf(obj);
                }
            }
        }
    }

    public static class AppAuthorityManagement {
        public static void readWritePermission(Activity activity) {
            String[] strArr = {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"};
            try {
                if (ActivityCompat.checkSelfPermission(activity, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                    if (GT.getGT().getLogTf().booleanValue()) {
                        GT.err(GT.getLineInfo(), "读写获取权限失败");
                    }
                    ActivityCompat.requestPermissions(activity, strArr, 1);
                }
            } catch (Exception e) {
                if (GT.getGT().getLogTf().booleanValue()) {
                    GT.err(GT.getLineInfo(), "读写获取权限报错");
                }
                e.printStackTrace();
            }
        }
    }

    public static class GT_Animation {
        public GT_Animation translate_F(float f, float f2, float f3, float f4, long j, boolean z, int i, boolean z2, View view) {
            TranslateAnimation translateAnimation = new TranslateAnimation(f, f2, f3, f4);
            translateAnimation.setDuration(j);
            translateAnimation.setFillAfter(z);
            translateAnimation.setFillBefore(!z);
            if (i == -1) {
                translateAnimation.setRepeatCount(-1);
            } else {
                translateAnimation.setRepeatCount(i);
            }
            if (z2) {
                translateAnimation.setRepeatMode(1);
            }
            view.startAnimation(translateAnimation);
            return this;
        }

        public Animation translat_Item_F(float f, float f2, float f3, float f4, long j, boolean z, int i, boolean z2) {
            TranslateAnimation translateAnimation = new TranslateAnimation(f, f2, f3, f4);
            translateAnimation.setDuration(j);
            translateAnimation.setFillAfter(z);
            translateAnimation.setFillBefore(!z);
            if (i == -1) {
                translateAnimation.setRepeatCount(-1);
            } else {
                translateAnimation.setRepeatCount(i);
            }
            if (z2) {
                translateAnimation.setRepeatMode(1);
            }
            return translateAnimation;
        }

        public GT_Animation translateX_T(float f, float f2, long j, int i, boolean z, View view) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", f, f2);
            objectAnimatorOfFloat.setDuration(j);
            if (i == -1) {
                objectAnimatorOfFloat.setRepeatCount(-1);
            } else {
                objectAnimatorOfFloat.setRepeatCount(i);
            }
            if (z) {
                objectAnimatorOfFloat.setRepeatMode(2);
            }
            objectAnimatorOfFloat.start();
            return this;
        }

        public ObjectAnimator translateX_Item_T(float f, float f2, long j, int i, boolean z, View view) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", f, f2);
            objectAnimatorOfFloat.setDuration(j);
            if (i == -1) {
                objectAnimatorOfFloat.setRepeatCount(-1);
            } else {
                objectAnimatorOfFloat.setRepeatCount(i);
            }
            if (z) {
                objectAnimatorOfFloat.setRepeatMode(2);
            }
            return objectAnimatorOfFloat;
        }

        public GT_Animation translateY_T(float f, float f2, long j, int i, boolean z, View view) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationY", f, f2);
            objectAnimatorOfFloat.setDuration(j);
            if (i == -1) {
                objectAnimatorOfFloat.setRepeatCount(-1);
            } else {
                objectAnimatorOfFloat.setRepeatCount(i);
            }
            if (z) {
                objectAnimatorOfFloat.setRepeatMode(2);
            }
            objectAnimatorOfFloat.start();
            return this;
        }

        public ObjectAnimator translateY_Item_T(float f, float f2, long j, int i, boolean z, View view) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationY", f, f2);
            objectAnimatorOfFloat.setDuration(j);
            if (i == -1) {
                objectAnimatorOfFloat.setRepeatCount(-1);
            } else {
                objectAnimatorOfFloat.setRepeatCount(i);
            }
            if (z) {
                objectAnimatorOfFloat.setRepeatMode(2);
            }
            return objectAnimatorOfFloat;
        }

        public GT_Animation translate_T(float f, float f2, float f3, float f4, long j, int i, boolean z, View view) {
            AnimatorSet animatorSet = new AnimatorSet();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", f, f2);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "translationY", f3, f4);
            objectAnimatorOfFloat.setDuration(j);
            objectAnimatorOfFloat2.setDuration(j);
            if (i == -1) {
                objectAnimatorOfFloat.setRepeatCount(-1);
                objectAnimatorOfFloat2.setRepeatCount(-1);
            } else {
                objectAnimatorOfFloat.setRepeatCount(i);
                objectAnimatorOfFloat2.setRepeatCount(i);
            }
            if (z) {
                objectAnimatorOfFloat.setRepeatMode(2);
                objectAnimatorOfFloat2.setRepeatMode(2);
            }
            animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
            animatorSet.start();
            return this;
        }

        public AnimatorSet translate_Item_T(float f, float f2, float f3, float f4, long j, int i, boolean z, View view) {
            AnimatorSet animatorSet = new AnimatorSet();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", f, f2);
            ObjectAnimator duration = ObjectAnimator.ofFloat(view, "translationY", f3, f4).setDuration(j);
            objectAnimatorOfFloat.setDuration(j);
            duration.setDuration(j);
            if (i == -1) {
                objectAnimatorOfFloat.setRepeatCount(-1);
                duration.setRepeatCount(-1);
            } else {
                objectAnimatorOfFloat.setRepeatCount(i);
                duration.setRepeatCount(i);
            }
            if (z) {
                objectAnimatorOfFloat.setRepeatMode(2);
                duration.setRepeatMode(2);
            }
            animatorSet.play(objectAnimatorOfFloat).with(duration);
            return animatorSet;
        }

        public GT_Animation scale_F(float f, float f2, float f3, float f4, long j, boolean z, int i, boolean z2, View view) {
            ScaleAnimation scaleAnimation = new ScaleAnimation(f, f2, f3, f4, 1, 0.5f, 1, 0.5f);
            scaleAnimation.setDuration(j);
            scaleAnimation.setFillAfter(z);
            scaleAnimation.setFillBefore(!z);
            if (i == -1) {
                scaleAnimation.setRepeatCount(-1);
            } else {
                scaleAnimation.setRepeatCount(i);
            }
            if (z2) {
                scaleAnimation.setRepeatMode(1);
            }
            view.startAnimation(scaleAnimation);
            return this;
        }

        public Animation scales_F(float f, float f2, float f3, float f4, long j, boolean z, int i, boolean z2) {
            ScaleAnimation scaleAnimation = new ScaleAnimation(f, f2, f3, f4, 1, 0.5f, 1, 0.5f);
            scaleAnimation.setDuration(j);
            scaleAnimation.setFillAfter(z);
            scaleAnimation.setFillBefore(!z);
            if (i == -1) {
                scaleAnimation.setRepeatCount(-1);
            } else {
                scaleAnimation.setRepeatCount(i);
            }
            if (z2) {
                scaleAnimation.setRepeatMode(1);
            }
            return scaleAnimation;
        }

        public GT_Animation scaleX_T(float f, float f2, long j, boolean z, int i, boolean z2, View view) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "scaleX", f, f2);
            objectAnimatorOfFloat.setDuration(j);
            if (i == -1) {
                objectAnimatorOfFloat.setRepeatCount(-1);
            } else {
                objectAnimatorOfFloat.setRepeatCount(i);
            }
            if (z2) {
                objectAnimatorOfFloat.setRepeatMode(2);
            }
            objectAnimatorOfFloat.start();
            return this;
        }

        public ObjectAnimator scaleX_item_T(float f, float f2, long j, boolean z, int i, boolean z2, View view) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "scaleX", f, f2);
            objectAnimatorOfFloat.setDuration(j);
            if (i == -1) {
                objectAnimatorOfFloat.setRepeatCount(-1);
            } else {
                objectAnimatorOfFloat.setRepeatCount(i);
            }
            if (z2) {
                objectAnimatorOfFloat.setRepeatMode(2);
            }
            return objectAnimatorOfFloat;
        }

        public GT_Animation scaleY_T(float f, float f2, long j, boolean z, int i, boolean z2, View view) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "scaleY", f, f2);
            objectAnimatorOfFloat.setDuration(j);
            if (i == -1) {
                objectAnimatorOfFloat.setRepeatCount(-1);
            } else {
                objectAnimatorOfFloat.setRepeatCount(i);
            }
            if (z2) {
                objectAnimatorOfFloat.setRepeatMode(2);
            }
            objectAnimatorOfFloat.start();
            return this;
        }

        public ObjectAnimator scaleY_item_T(float f, float f2, long j, boolean z, int i, boolean z2, View view) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "scaleY", f, f2);
            objectAnimatorOfFloat.setDuration(j);
            if (i == -1) {
                objectAnimatorOfFloat.setRepeatCount(-1);
            } else {
                objectAnimatorOfFloat.setRepeatCount(i);
            }
            if (z2) {
                objectAnimatorOfFloat.setRepeatMode(2);
            }
            return objectAnimatorOfFloat;
        }

        public GT_Animation scale_T(float f, float f2, float f3, float f4, long j, int i, boolean z, View view) {
            AnimatorSet animatorSet = new AnimatorSet();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "scaleX", f, f2);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "scaleY", f3, f4);
            objectAnimatorOfFloat.setDuration(j);
            objectAnimatorOfFloat2.setDuration(j);
            if (i == -1) {
                objectAnimatorOfFloat.setRepeatCount(-1);
                objectAnimatorOfFloat2.setRepeatCount(-1);
            } else {
                objectAnimatorOfFloat.setRepeatCount(i);
                objectAnimatorOfFloat2.setRepeatCount(i);
            }
            if (z) {
                objectAnimatorOfFloat.setRepeatMode(2);
                objectAnimatorOfFloat2.setRepeatMode(2);
            }
            animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
            animatorSet.start();
            return this;
        }

        public AnimatorSet scale_item_T(float f, float f2, float f3, float f4, long j, int i, boolean z, View view) {
            AnimatorSet animatorSet = new AnimatorSet();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "scaleX", f, f2);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "scaleY", f3, f4);
            objectAnimatorOfFloat.setDuration(j);
            objectAnimatorOfFloat2.setDuration(j);
            if (i == -1) {
                objectAnimatorOfFloat.setRepeatCount(-1);
                objectAnimatorOfFloat2.setRepeatCount(-1);
            } else {
                objectAnimatorOfFloat.setRepeatCount(i);
                objectAnimatorOfFloat2.setRepeatCount(i);
            }
            if (z) {
                objectAnimatorOfFloat.setRepeatMode(2);
                objectAnimatorOfFloat2.setRepeatMode(2);
            }
            animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
            return animatorSet;
        }

        public GT_Animation rotate_F(float f, float f2, long j, boolean z, int i, boolean z2, View view) {
            RotateAnimation rotateAnimation = new RotateAnimation(f, f2, 1, 0.5f, 1, 0.5f);
            rotateAnimation.setDuration(j);
            rotateAnimation.setFillAfter(z);
            rotateAnimation.setFillBefore(!z);
            if (i == -1) {
                rotateAnimation.setRepeatCount(-1);
            } else {
                rotateAnimation.setRepeatCount(i);
            }
            if (z2) {
                rotateAnimation.setRepeatMode(1);
            }
            view.startAnimation(rotateAnimation);
            return this;
        }

        public Animation rotates_F(float f, float f2, long j, boolean z, int i, boolean z2) {
            RotateAnimation rotateAnimation = new RotateAnimation(f, f2, 1, 0.5f, 1, 0.5f);
            rotateAnimation.setDuration(j);
            rotateAnimation.setFillAfter(z);
            rotateAnimation.setFillBefore(!z);
            if (i == -1) {
                rotateAnimation.setRepeatCount(-1);
            } else {
                rotateAnimation.setRepeatCount(i);
            }
            if (z2) {
                rotateAnimation.setRepeatMode(1);
            }
            return rotateAnimation;
        }

        public GT_Animation rotatesX_T(float f, float f2, long j, int i, boolean z, View view) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "rotationX", f, f2);
            objectAnimatorOfFloat.setDuration(j);
            if (i == -1) {
                objectAnimatorOfFloat.setRepeatCount(-1);
            } else {
                objectAnimatorOfFloat.setRepeatCount(i);
            }
            if (z) {
                objectAnimatorOfFloat.setRepeatMode(2);
            }
            objectAnimatorOfFloat.start();
            return this;
        }

        public ObjectAnimator rotatesX_Item_T(float f, float f2, long j, int i, boolean z, View view) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "rotationX", f, f2);
            objectAnimatorOfFloat.setDuration(j);
            if (i == -1) {
                objectAnimatorOfFloat.setRepeatCount(-1);
            } else {
                objectAnimatorOfFloat.setRepeatCount(i);
            }
            if (z) {
                objectAnimatorOfFloat.setRepeatMode(2);
            }
            objectAnimatorOfFloat.start();
            return objectAnimatorOfFloat;
        }

        public GT_Animation rotatesY_T(float f, float f2, long j, int i, boolean z, View view) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "rotationY", f, f2);
            objectAnimatorOfFloat.setDuration(j);
            if (i == -1) {
                objectAnimatorOfFloat.setRepeatCount(-1);
            } else {
                objectAnimatorOfFloat.setRepeatCount(i);
            }
            if (z) {
                objectAnimatorOfFloat.setRepeatMode(2);
            }
            objectAnimatorOfFloat.start();
            return this;
        }

        public ObjectAnimator rotatesY_Item_T(float f, float f2, long j, int i, boolean z, View view) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "rotationY", f, f2);
            objectAnimatorOfFloat.setDuration(j);
            if (i == -1) {
                objectAnimatorOfFloat.setRepeatCount(-1);
            } else {
                objectAnimatorOfFloat.setRepeatCount(i);
            }
            if (z) {
                objectAnimatorOfFloat.setRepeatMode(2);
            }
            return objectAnimatorOfFloat;
        }

        public GT_Animation rotatesZ_T(float f, float f2, long j, int i, boolean z, View view) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, androidx.constraintlayout.motion.widget.Key.ROTATION, f, f2);
            objectAnimatorOfFloat.setDuration(j);
            if (i == -1) {
                objectAnimatorOfFloat.setRepeatCount(-1);
            } else {
                objectAnimatorOfFloat.setRepeatCount(i);
            }
            if (z) {
                objectAnimatorOfFloat.setRepeatMode(2);
            }
            objectAnimatorOfFloat.start();
            return this;
        }

        public ObjectAnimator rotatesZ_item_T(float f, float f2, long j, int i, boolean z, View view) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, androidx.constraintlayout.motion.widget.Key.ROTATION, f, f2);
            objectAnimatorOfFloat.setDuration(j);
            if (i == -1) {
                objectAnimatorOfFloat.setRepeatCount(-1);
            } else {
                objectAnimatorOfFloat.setRepeatCount(i);
            }
            if (z) {
                objectAnimatorOfFloat.setRepeatMode(2);
            }
            return objectAnimatorOfFloat;
        }

        public GT_Animation alpha_F(float f, float f2, long j, boolean z, int i, boolean z2, View view) {
            AlphaAnimation alphaAnimation = new AlphaAnimation(f, f2);
            alphaAnimation.setDuration(j);
            alphaAnimation.setFillAfter(z);
            alphaAnimation.setFillBefore(!z);
            if (i == -1) {
                alphaAnimation.setRepeatCount(-1);
            } else {
                alphaAnimation.setRepeatCount(i);
            }
            if (z2) {
                alphaAnimation.setRepeatMode(1);
            }
            view.startAnimation(alphaAnimation);
            return this;
        }

        public Animation alphas_F(float f, float f2, long j, boolean z, int i, boolean z2) {
            AlphaAnimation alphaAnimation = new AlphaAnimation(f, f2);
            alphaAnimation.setDuration(j);
            alphaAnimation.setFillAfter(z);
            alphaAnimation.setFillBefore(!z);
            if (i == -1) {
                alphaAnimation.setRepeatCount(-1);
            } else {
                alphaAnimation.setRepeatCount(i);
            }
            if (z2) {
                alphaAnimation.setRepeatMode(1);
            }
            return alphaAnimation;
        }

        public GT_Animation alpha_T(float f, float f2, long j, int i, boolean z, View view) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", f, f2);
            objectAnimatorOfFloat.setDuration(j);
            if (i == -1) {
                objectAnimatorOfFloat.setRepeatCount(-1);
            } else {
                objectAnimatorOfFloat.setRepeatCount(i);
            }
            if (z) {
                objectAnimatorOfFloat.setRepeatMode(2);
            }
            objectAnimatorOfFloat.start();
            return this;
        }

        public ObjectAnimator alpha_item_T(float f, float f2, long j, int i, boolean z, View view) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", f, f2);
            objectAnimatorOfFloat.setDuration(j);
            if (i == -1) {
                objectAnimatorOfFloat.setRepeatCount(-1);
            } else {
                objectAnimatorOfFloat.setRepeatCount(i);
            }
            if (z) {
                objectAnimatorOfFloat.setRepeatMode(2);
            }
            return objectAnimatorOfFloat;
        }

        public GT_Animation animationSet_F(List<Animation> list, View view) {
            AnimationSet animationSet = new AnimationSet(true);
            if (list != null && list.size() > 1) {
                Iterator<Animation> it = list.iterator();
                while (it.hasNext()) {
                    animationSet.addAnimation(it.next());
                }
            }
            view.startAnimation(animationSet);
            return this;
        }

        public AnimationSet animationSets_F(List<Animation> list) {
            AnimationSet animationSet = new AnimationSet(true);
            if (list != null && list.size() > 1) {
                Iterator<Animation> it = list.iterator();
                while (it.hasNext()) {
                    animationSet.addAnimation(it.next());
                }
            }
            return animationSet;
        }
    }

    public static abstract class Window {
        public static void light(Activity activity) {
            activity.getWindow().addFlags(128);
        }

        public static void fullScreen(Activity activity) {
            activity.requestWindowFeature(1);
            activity.getWindow().setFlags(1024, 1024);
        }

        public static void Close_virtualButton(Activity activity) {
            activity.getWindow().getDecorView().setSystemUiVisibility(4102);
        }

        public static void setHideVirtualKey(android.view.Window window) {
            window.getDecorView().setSystemUiVisibility(5894);
        }

        public static int getWindowWidth(AppCompatActivity appCompatActivity) {
            return appCompatActivity.getWindowManager().getDefaultDisplay().getWidth();
        }

        public static int getWindowHeight(AppCompatActivity appCompatActivity) {
            return appCompatActivity.getWindowManager().getDefaultDisplay().getHeight();
        }

        public static void hideStatusBar(AppCompatActivity appCompatActivity) {
            appCompatActivity.getWindow().getDecorView().setSystemUiVisibility(4);
        }

        public static void hideActionBar(AppCompatActivity appCompatActivity) {
            ActionBar supportActionBar = appCompatActivity.getSupportActionBar();
            if (appCompatActivity != null) {
                supportActionBar.hide();
            }
        }

        public static void hideNavigationBar(Activity activity) {
            activity.getWindow().getDecorView().setSystemUiVisibility(4610);
        }

        public static void lucencyStatusBar(Activity activity) {
            activity.getWindow().getDecorView().setSystemUiVisibility(1280);
            activity.getWindow().setStatusBarColor(0);
        }

        public static void lucencyNavigationBar(Activity activity) {
            activity.getWindow().getDecorView().setSystemUiVisibility(512);
            activity.getWindow().setNavigationBarColor(0);
            activity.getWindow().setStatusBarColor(0);
        }

        public static void immersionMode(Activity activity) {
            activity.getWindow().getDecorView().setSystemUiVisibility(5894);
        }

        public static boolean isLandscapeAndPortrait(Activity activity) {
            return activity.getResources().getConfiguration().orientation == 2;
        }

        public static void AutoLandscapeAndPortrait(Activity activity, int i) {
            switch (i) {
                case 0:
                    activity.setRequestedOrientation(0);
                    break;
                case 1:
                    activity.setRequestedOrientation(8);
                    break;
                case 2:
                    activity.setRequestedOrientation(1);
                    break;
                case 3:
                    activity.setRequestedOrientation(10);
                    break;
                case 4:
                    activity.setRequestedOrientation(13);
                    break;
                case 5:
                    activity.setRequestedOrientation(4);
                    break;
                case 6:
                    activity.setRequestedOrientation(6);
                    break;
            }
        }
    }

    public static class ViewTouchMagnify {
        private int viewHeight;
        private int viewWidth;

        public void touchZoomInView(final View view) {
            view.setOnTouchListener(new View.OnTouchListener() { // from class: com.gsls.gt.GT.ViewTouchMagnify.1
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view2, MotionEvent motionEvent) {
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if (motionEvent.getAction() == 0) {
                        ViewTouchMagnify.this.viewWidth = view.getWidth();
                        ViewTouchMagnify.this.viewHeight = view.getHeight();
                        layoutParams.width = ViewTouchMagnify.this.viewWidth + 20;
                        layoutParams.height = ViewTouchMagnify.this.viewHeight + 10;
                    } else if (motionEvent.getAction() == 1) {
                        layoutParams.width = ViewTouchMagnify.this.viewWidth;
                        layoutParams.height = ViewTouchMagnify.this.viewHeight;
                    }
                    view.setLayoutParams(layoutParams);
                    return false;
                }
            });
        }
    }

    public static class GT_Fragment {
        private static GT_Fragment gt_fragment;
        private static Map<String, Object> mapSQL;
        private Activity activity;
        private FragmentManager fm;
        private int fragmentLayoutId;
        private Bundle savedInstanceState;
        private Object topFragment;
        private List<String> topList;
        private FragmentTransaction transaction;

        private GT_Fragment() {
        }

        public static GT_Fragment getGT_fragment() {
            synchronized (GT_Fragment.class) {
                if (gt_fragment == null) {
                    gt_fragment = new GT_Fragment();
                }
            }
            return gt_fragment;
        }

        public static abstract class BaseFragments extends Fragment {
            protected Activity activity;

            public void createView(View view) {
            }

            protected void function() {
            }

            protected abstract void initView(View view, Bundle bundle);

            protected abstract int loadLayout();

            public GT getGT() {
                return getGT();
            }

            @Override // androidx.fragment.app.Fragment
            public void onAttach(Context context) {
                super.onAttach(context);
                this.activity = (Activity) context;
            }

            public GT_Fragment getGT_Fragment() {
                return GT_Fragment.gt_fragment;
            }

            public void finish() {
                if (GT_Fragment.gt_fragment != null) {
                    GT_Fragment.gt_fragment.finish();
                }
            }

            public void startFragment(Fragment fragment) {
                if (GT_Fragment.gt_fragment != null) {
                    GT_Fragment.gt_fragment.startFragment(fragment);
                }
            }

            public void initBaseFragment(View view) {
                if (GT_Fragment.getGT_fragment() != null) {
                    GT_Fragment.getGT_fragment().initBaseFragment(view);
                }
            }

            @Override // androidx.fragment.app.Fragment
            public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
                View viewInflate = layoutInflater.inflate(loadLayout(), viewGroup, false);
                createView(viewInflate);
                return viewInflate;
            }

            @Override // androidx.fragment.app.Fragment
            public void onViewCreated(View view, Bundle bundle) {
                super.onViewCreated(view, bundle);
                initBaseFragment(view);
                initView(view, bundle);
                function();
            }

            protected void build(Object obj, View view) {
                GT.getGT().build(obj, view);
            }

            protected void startActivity(Class cls) {
                GT.startAct(cls);
            }

            protected void log(Object obj) {
                GT.log(obj);
            }

            protected void log(Object obj, Object obj2) {
                GT.log(obj, obj2);
            }

            protected void err(Object obj) {
                GT.err(obj);
            }

            protected void err(Object obj, Object obj2) {
                GT.err(obj, obj2);
            }

            protected void toast(Object obj) {
                GT.toast_s(obj);
            }

            protected void toast(Context context, Object obj) {
                GT.toast_s(context, obj);
            }

            protected void toast(long j, Object obj) {
                GT.toast_time(obj, j);
            }
        }

        public static abstract class BaseDialogFragments extends DialogFragment {
            public void createView(View view) {
            }

            protected void function() {
            }

            protected abstract void initView(View view, Bundle bundle);

            protected boolean isShow() {
                return false;
            }

            protected abstract int loadLayout();

            public void finish() {
                dismiss();
            }

            public void startDialogFragment(DialogFragment dialogFragment) {
                dialogFragment.show(getFragmentManager(), dialogFragment.getClass().toString());
            }

            @Override // androidx.fragment.app.Fragment
            public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
                View viewInflate = layoutInflater.inflate(loadLayout(), viewGroup, false);
                createView(viewInflate);
                return viewInflate;
            }

            @Override // androidx.fragment.app.Fragment
            public void onViewCreated(View view, Bundle bundle) {
                super.onViewCreated(view, bundle);
                if (isShow()) {
                    getDialog().getWindow().setBackgroundDrawable(new ColorDrawable(0));
                }
                initView(view, bundle);
                function();
            }

            protected void build(Object obj, View view) {
                GT.getGT().build(obj, view);
            }

            protected void startActivity(Class cls) {
                GT.startAct(cls);
            }

            protected void log(Object obj) {
                GT.log(obj);
            }

            protected void log(Object obj, Object obj2) {
                GT.log(obj, obj2);
            }

            protected void err(Object obj) {
                GT.err(obj);
            }

            protected void err(Object obj, Object obj2) {
                GT.err(obj, obj2);
            }

            protected void toast(Object obj) {
                GT.toast_s(obj);
            }

            protected void toast(Context context, Object obj) {
                GT.toast_s(context, obj);
            }

            protected void toast(long j, Object obj) {
                GT.toast_time(obj, j);
            }
        }

        public FragmentManager getFm() {
            return this.fm;
        }

        public Object getTopFragment() {
            return this.topFragment;
        }

        public Activity getActivity() {
            return this.activity;
        }

        public GT_Fragment initFragment(Bundle bundle, Activity activity, FragmentManager fragmentManager) {
            if (activity == null || fragmentManager == null) {
                if (GT.GT_LOG_TF) {
                    GT.log(GT.getLineInfo(), "实例化 GT_Fragment 时， activity 或 FragmentManager 为 null");
                }
            } else {
                this.activity = activity;
                this.fm = fragmentManager;
                this.savedInstanceState = bundle;
                mapSQL = new HashMap();
            }
            return this;
        }

        public GT_Fragment loadFragment(int i, Map<Object, Fragment> map, Object obj) {
            if (this.savedInstanceState == null) {
                if (map == null || map.size() < 1) {
                    if (GT.GT_LOG_TF) {
                        GT.log(GT.getLineInfo(), "初始化 GT_Fragment 时， map 或 FragmentManager 为 null 或 map.size < 1");
                    }
                } else {
                    this.transaction = getTransaction();
                    for (Object obj2 : map.keySet()) {
                        this.transaction.add(i, map.get(obj2), obj2.toString());
                        if (!obj2.equals(obj)) {
                            this.transaction.hide(map.get(obj2));
                        }
                    }
                    this.transaction.commit();
                    this.topFragment = obj;
                    this.fragmentLayoutId = i;
                }
            }
            return this;
        }

        public GT_Fragment loadFragment(int i, Fragment fragment) {
            if (this.savedInstanceState == null) {
                if (fragment == null || i == 0) {
                    if (GT.GT_LOG_TF) {
                        GT.log(GT.getLineInfo(), "初始化 GT_Fragment 时， fragment 为 null 或 fragmentLayoutId = 0");
                    }
                } else {
                    this.transaction = getTransaction();
                    String string = fragment.getClass().toString();
                    this.transaction.add(i, fragment, string);
                    this.transaction.commit();
                    this.topFragment = string;
                    this.fragmentLayoutId = i;
                }
            }
            return this;
        }

        public GT_Fragment loadFragment(int i, List<Fragment> list, int i2) {
            if (this.savedInstanceState == null) {
                if (list == null || list.size() < 1 || i2 > list.size() - 1) {
                    if (GT.GT_LOG_TF) {
                        GT.log(GT.getLineInfo(), "初始化 GT_Fragment 时， map 或 FragmentManager 为 null 或 map.size < 1");
                    }
                } else {
                    this.transaction = getTransaction();
                    String str = null;
                    int i3 = 0;
                    while (i3 < list.size()) {
                        Fragment fragment = list.get(i3);
                        String string = fragment.getClass().toString();
                        this.transaction.add(i, fragment, string);
                        if (i3 != i2) {
                            this.transaction.hide(fragment);
                        }
                        i3++;
                        str = string;
                    }
                    this.transaction.commit();
                    this.topFragment = str;
                    this.fragmentLayoutId = i;
                }
            }
            return this;
        }

        public GT_Fragment addFragment(Object obj, Fragment fragment) {
            if (obj == null || fragment == null) {
                if (GT.GT_LOG_TF) {
                    GT.log(GT.getLineInfo(), "添加 addFragment 时， key 或 FragmentManager 或 NewFragment 为 null");
                }
            } else if (this.fm.findFragmentByTag(obj.toString()) != null) {
                if (GT.GT_LOG_TF) {
                    GT.log(GT.getLineInfo(), "添加 addFragment 时， key 在 fragmentMap 中存在相同的 Key");
                }
            } else {
                FragmentTransaction transaction = getTransaction();
                this.transaction = transaction;
                transaction.add(this.fragmentLayoutId, fragment, obj.toString());
                this.transaction.hide(fragment);
                this.transaction.commit();
            }
            return this;
        }

        public GT_Fragment addFragment(Fragment fragment) {
            if (fragment == null) {
                if (GT.GT_LOG_TF) {
                    GT.log(GT.getLineInfo(), "添加 addFragment 时， key 或 FragmentManager 或 NewFragment 为 null");
                }
            } else if (this.fm.findFragmentByTag(fragment.getClass().toString()) != null) {
                if (GT.GT_LOG_TF) {
                    GT.log(GT.getLineInfo(), "添加 addFragment 时， key 在 fragmentMap 中存在相同的 Key");
                }
            } else {
                FragmentTransaction transaction = getTransaction();
                this.transaction = transaction;
                transaction.add(this.fragmentLayoutId, fragment, fragment.getClass().toString());
                this.transaction.hide(fragment);
                this.transaction.commit();
            }
            return this;
        }

        public GT_Fragment startFragment(Object obj) {
            if (obj.equals(this.topFragment)) {
                if (GT.GT_LOG_TF) {
                    GT.log(GT.getLineInfo(), "切换 Fragment 时， fm 为 null 获取 当前切换的 Fragment 已在最顶层无需切换");
                }
            } else if (this.fm.findFragmentByTag(obj.toString()) == null) {
                if (GT.GT_LOG_TF) {
                    GT.log(GT.getLineInfo(), "切换 Fragment 时， 当前要切换的 Fragment:【" + obj + "】 不在容器中。");
                }
            } else {
                FragmentTransaction transaction = getTransaction();
                this.transaction = transaction;
                transaction.hide(this.fm.findFragmentByTag(this.topFragment.toString()));
                this.transaction.show(this.fm.findFragmentByTag(obj.toString()));
                this.topFragment = obj;
                this.transaction.commit();
            }
            return this;
        }

        public GT_Fragment startFragment(Fragment fragment) {
            if (this.topList == null) {
                this.topList = new ArrayList();
            }
            if (fragment == null || this.fm == null) {
                if (GT.GT_LOG_TF) {
                    GT.log(GT.getLineInfo(), "切换新的 Fragment 时 NewFragment 为 null");
                }
            } else {
                this.transaction = getTransaction();
                String string = fragment.toString();
                this.transaction.add(this.fragmentLayoutId, fragment, string);
                this.transaction.addToBackStack(string);
                this.transaction.commit();
                this.topList.add(string);
            }
            return this;
        }

        public GT_Fragment finish() {
            List<String> list;
            if (this.fm == null || (list = this.topList) == null || list.size() < 1) {
                if (GT.GT_LOG_TF) {
                    GT.log(GT.getLineInfo(), "退回栈bug：fm、topList为 null 或 topListSize == 0");
                }
            } else {
                List<String> list2 = this.topList;
                String str = list2.get(list2.size() - 1);
                this.fm.popBackStack(str, 1);
                this.topList.remove(str);
            }
            return this;
        }

        public FragmentTransaction getTransaction() {
            FragmentManager fragmentManager = this.fm;
            if (fragmentManager == null) {
                if (GT.GT_LOG_TF) {
                    GT.log(GT.getLineInfo(), "fm 管理器为 null");
                }
            } else {
                this.transaction = fragmentManager.beginTransaction();
            }
            return this.transaction;
        }

        public void initBaseFragment(View view) {
            ColorDrawable colorDrawable = (ColorDrawable) view.getBackground();
            if (colorDrawable != null) {
                view.setBackground(colorDrawable);
            } else {
                view.setBackgroundColor(-1);
            }
            view.setOnTouchListener(new View.OnTouchListener() { // from class: com.gsls.gt.GT.GT_Fragment.1
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view2, MotionEvent motionEvent) {
                    return true;
                }
            });
        }

        public void onKeyDown(View view, View.OnKeyListener onKeyListener) {
            view.setFocusableInTouchMode(true);
            view.requestFocus();
            view.setOnKeyListener(onKeyListener);
        }

        public void shieldKey(View view) {
            view.setFocusableInTouchMode(true);
            view.requestFocus();
            view.setOnKeyListener(new View.OnKeyListener() { // from class: com.gsls.gt.GT.GT_Fragment.2
                @Override // android.view.View.OnKeyListener
                public boolean onKey(View view2, int i, KeyEvent keyEvent) {
                    return i == 4 && keyEvent.getAction() == 0;
                }
            });
        }

        public void close() {
            Iterator<String> it = this.topList.iterator();
            while (it.hasNext()) {
                this.fm.popBackStack(it.next(), 1);
            }
            List<String> list = this.topList;
            if (list != null) {
                list.clear();
                this.topList = null;
            }
            if (this.transaction != null) {
                this.transaction = null;
            }
            if (this.fm != null) {
                this.fm = null;
            }
            if (this.activity != null) {
                this.activity = null;
            }
            Map<String, Object> map = mapSQL;
            if (map != null) {
                map.clear();
                mapSQL = null;
            }
        }

        public GT_Fragment setData(Object obj, Object obj2) {
            Map<String, Object> map = mapSQL;
            if (map != null) {
                if (!map.containsKey(obj.toString())) {
                    mapSQL.put(obj.toString(), obj2);
                } else {
                    GT.err(GT.getLineInfo(), "FragmentSQL 报错：添加 数据时 已存在当前 key 建议调用 update 方法进行修改");
                }
            }
            return this;
        }

        public GT_Fragment deData(Object obj) {
            Map<String, Object> map = mapSQL;
            if (map != null) {
                if (map.containsKey(obj.toString())) {
                    mapSQL.remove(obj.toString());
                } else {
                    GT.err(GT.getLineInfo(), "FragmentSQL 报错：删除 数据时 当前 key 不存在，无法进行删除");
                }
            }
            return this;
        }

        public Object getData(Object obj) {
            Map<String, Object> map = mapSQL;
            if (map == null) {
                return null;
            }
            if (map.containsKey(obj.toString())) {
                return mapSQL.get(obj.toString());
            }
            GT.err(GT.getLineInfo(), "FragmentSQL 报错：查询 数据时 当前 key 不存在，无法进行查询");
            return null;
        }

        public GT_Fragment upData(Object obj, Object obj2) {
            Map<String, Object> map = mapSQL;
            if (map != null) {
                if (map.containsKey(obj.toString())) {
                    mapSQL.put(obj.toString(), obj2);
                } else {
                    GT.err(GT.getLineInfo(), "FragmentSQL 报错：修改 数据时 当前 key 不存在，无法进行修改");
                }
            }
            return this;
        }

        public GT_Fragment clearData() {
            Map<String, Object> map = mapSQL;
            if (map != null) {
                map.clear();
            }
            return this;
        }
    }

    public static abstract class BaseActivity extends AppCompatActivity {
        protected void function() {
        }

        protected void initDrawView() {
        }

        protected abstract int initLayout(Bundle bundle);

        protected abstract void initView();

        @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
        protected void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            initDrawView();
            setContentView(initLayout(bundle));
            initView();
            function();
        }

        protected void build(Context context) {
            GT.getGT().build(context);
        }

        protected void startActivity(Class cls) {
            GT.startAct(cls);
        }

        protected void startFragment(Object obj) {
            if (GT_Fragment.getGT_fragment() != null) {
                GT_Fragment.getGT_fragment().startFragment(obj);
            }
        }

        protected void log(Object obj) {
            GT.log(obj);
        }

        protected void log(Object obj, Object obj2) {
            GT.log(obj, obj2);
        }

        protected void err(Object obj) {
            GT.err(obj);
        }

        protected void err(Object obj, Object obj2) {
            GT.err(obj, obj2);
        }

        protected void toast(Object obj) {
            GT.toast_s(obj);
        }

        protected void toast(Context context, Object obj) {
            GT.toast_s(context, obj);
        }

        protected void toast(long j, Object obj) {
            GT.toast_time(obj, j);
        }
    }

    public static abstract class AnnotationActivity extends AppCompatActivity {
        protected void function() {
        }

        protected void initDrawView() {
        }

        protected abstract void initView(Bundle bundle);

        @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
        protected void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            initDrawView();
            initView(bundle);
            function();
        }

        protected void build(Context context) {
            GT.getGT().build(context);
        }

        protected void startActivity(Class cls) {
            GT.startAct(cls);
        }

        protected void startFragment(Object obj) {
            if (GT_Fragment.getGT_fragment() != null) {
                GT_Fragment.getGT_fragment().startFragment(obj);
            }
        }

        protected void log(Object obj) {
            GT.log(obj);
        }

        protected void log(Object obj, Object obj2) {
            GT.log(obj, obj2);
        }

        protected void err(Object obj) {
            GT.err(obj);
        }

        protected void err(Object obj, Object obj2) {
            GT.err(obj, obj2);
        }

        protected void toast(Object obj) {
            GT.toast_s(obj);
        }

        protected void toast(Context context, Object obj) {
            GT.toast_s(context, obj);
        }

        protected void toast(long j, Object obj) {
            GT.toast_time(obj, j);
        }
    }

    public static class Game {
        public static void startGameWindow(Activity activity) {
            try {
                Window.light(activity);
                Window.immersionMode(activity);
                Window.Close_virtualButton(activity);
                Window.hideActionBar((AppCompatActivity) activity);
            } catch (Exception unused) {
                if (GT.getGT().getGtLogTf().booleanValue()) {
                    GT.err(GT.getLineInfo(), "请去掉调用该方法前面所有关于 沉浸式 关闭虚拟按钮 隐藏 ActionBar 等类似的代码");
                }
            }
        }

        public static void startGameWindows(final Activity activity) {
            Thread.runJava(new Runnable() { // from class: com.gsls.gt.GT.Game.1
                @Override // java.lang.Runnable
                public void run() {
                    while (true) {
                        Thread.sleep(1000L);
                        Thread.runAndroid(new Runnable() { // from class: com.gsls.gt.GT.Game.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                Game.startGameWindow(activity);
                            }
                        });
                    }
                }
            });
        }

        public static class RockerView extends View {
            private static final double ANGLE_0 = 0.0d;
            private static final double ANGLE_360 = 360.0d;
            private static final double ANGLE_4D_OF_0P = 0.0d;
            private static final double ANGLE_4D_OF_1P = 90.0d;
            private static final double ANGLE_4D_OF_2P = 180.0d;
            private static final double ANGLE_4D_OF_3P = 270.0d;
            private static final double ANGLE_8D_OF_0P = 22.5d;
            private static final double ANGLE_8D_OF_1P = 67.5d;
            private static final double ANGLE_8D_OF_2P = 112.5d;
            private static final double ANGLE_8D_OF_3P = 157.5d;
            private static final double ANGLE_8D_OF_4P = 202.5d;
            private static final double ANGLE_8D_OF_5P = 247.5d;
            private static final double ANGLE_8D_OF_6P = 292.5d;
            private static final double ANGLE_8D_OF_7P = 337.5d;
            private static final double ANGLE_HORIZONTAL_2D_OF_0P = 90.0d;
            private static final double ANGLE_HORIZONTAL_2D_OF_1P = 270.0d;
            private static final double ANGLE_ROTATE45_4D_OF_0P = 45.0d;
            private static final double ANGLE_ROTATE45_4D_OF_1P = 135.0d;
            private static final double ANGLE_ROTATE45_4D_OF_2P = 225.0d;
            private static final double ANGLE_ROTATE45_4D_OF_3P = 315.0d;
            private static final double ANGLE_VERTICAL_2D_OF_0P = 0.0d;
            private static final double ANGLE_VERTICAL_2D_OF_1P = 180.0d;
            private static final int AREA_BACKGROUND_MODE_COLOR = 1;
            private static final int AREA_BACKGROUND_MODE_DEFAULT = 3;
            private static final int AREA_BACKGROUND_MODE_PIC = 0;
            private static final int AREA_BACKGROUND_MODE_XML = 2;
            private static final int DEFAULT_ROCKER_RADIUS = 50;
            private static final int DEFAULT_SIZE = 400;
            private static final int ROCKER_BACKGROUND_MODE_COLOR = 5;
            private static final int ROCKER_BACKGROUND_MODE_DEFAULT = 7;
            private static final int ROCKER_BACKGROUND_MODE_PIC = 4;
            private static final int ROCKER_BACKGROUND_MODE_XML = 6;
            private int mAreaBackgroundMode;
            private Paint mAreaBackgroundPaint;
            private Bitmap mAreaBitmap;
            private int mAreaColor;
            private int mAreaRadius;
            private CallBackMode mCallBackMode;
            private Point mCenterPoint;
            private DirectionMode mDirectionMode;
            private OnAngleChangeListener mOnAngleChangeListener;
            private OnShakeListener mOnShakeListener;
            private int mRockerBackgroundMode;
            private Bitmap mRockerBitmap;
            private int mRockerColor;
            private Paint mRockerPaint;
            private Point mRockerPosition;
            private int mRockerRadius;
            private Direction tempDirection;

            public enum CallBackMode {
                CALL_BACK_MODE_MOVE,
                CALL_BACK_MODE_STATE_CHANGE
            }

            public enum Direction {
                DIRECTION_LEFT,
                DIRECTION_RIGHT,
                DIRECTION_UP,
                DIRECTION_DOWN,
                DIRECTION_UP_LEFT,
                DIRECTION_UP_RIGHT,
                DIRECTION_DOWN_LEFT,
                DIRECTION_DOWN_RIGHT,
                DIRECTION_CENTER
            }

            public enum DirectionMode {
                DIRECTION_2_HORIZONTAL,
                DIRECTION_2_VERTICAL,
                DIRECTION_4_ROTATE_0,
                DIRECTION_4_ROTATE_45,
                DIRECTION_8
            }

            public interface OnAngleChangeListener {
                void angle(double d);

                void onFinish();

                void onStart();
            }

            public interface OnShakeListener {
                void direction(Direction direction);

                void onFinish();

                void onStart();
            }

            public RockerView(Context context, AttributeSet attributeSet) {
                super(context, attributeSet);
                this.mCallBackMode = CallBackMode.CALL_BACK_MODE_MOVE;
                this.tempDirection = Direction.DIRECTION_CENTER;
                this.mAreaBackgroundMode = 3;
                this.mRockerBackgroundMode = 7;
                initAttribute(context, attributeSet);
                isInEditMode();
                Paint paint = new Paint();
                this.mAreaBackgroundPaint = paint;
                paint.setAntiAlias(true);
                Paint paint2 = new Paint();
                this.mRockerPaint = paint2;
                paint2.setAntiAlias(true);
                this.mCenterPoint = new Point();
                this.mRockerPosition = new Point();
            }

            private void initAttribute(Context context, AttributeSet attributeSet) {
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.RockerView);
                Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(R.styleable.RockerView_areaBackground);
                if (drawable != null) {
                    if (drawable instanceof BitmapDrawable) {
                        this.mAreaBitmap = ((BitmapDrawable) drawable).getBitmap();
                        this.mAreaBackgroundMode = 0;
                    } else if (drawable instanceof GradientDrawable) {
                        this.mAreaBitmap = drawable2Bitmap(drawable);
                        this.mAreaBackgroundMode = 2;
                    } else if (drawable instanceof ColorDrawable) {
                        this.mAreaColor = ((ColorDrawable) drawable).getColor();
                        this.mAreaBackgroundMode = 1;
                    } else {
                        this.mAreaBackgroundMode = 3;
                    }
                } else {
                    this.mAreaBackgroundMode = 3;
                }
                Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(R.styleable.RockerView_rockerBackground);
                if (drawable2 != null) {
                    if (drawable2 instanceof BitmapDrawable) {
                        this.mRockerBitmap = ((BitmapDrawable) drawable2).getBitmap();
                        this.mRockerBackgroundMode = 4;
                    } else if (drawable2 instanceof GradientDrawable) {
                        this.mRockerBitmap = drawable2Bitmap(drawable2);
                        this.mRockerBackgroundMode = 6;
                    } else if (drawable2 instanceof ColorDrawable) {
                        this.mRockerColor = ((ColorDrawable) drawable2).getColor();
                        this.mRockerBackgroundMode = 5;
                    } else {
                        this.mRockerBackgroundMode = 7;
                    }
                } else {
                    this.mRockerBackgroundMode = 7;
                }
                this.mRockerRadius = typedArrayObtainStyledAttributes.getDimensionPixelOffset(R.styleable.RockerView_rockerRadius, 50);
                typedArrayObtainStyledAttributes.recycle();
            }

            @Override // android.view.View
            protected void onMeasure(int i, int i2) {
                int mode = View.MeasureSpec.getMode(i);
                int mode2 = View.MeasureSpec.getMode(i2);
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                if (mode != 1073741824) {
                    size = 400;
                }
                if (mode2 != 1073741824) {
                    size2 = 400;
                }
                setMeasuredDimension(size, size2);
            }

            @Override // android.view.View
            protected void onDraw(Canvas canvas) {
                super.onDraw(canvas);
                int measuredWidth = getMeasuredWidth();
                int measuredHeight = getMeasuredHeight();
                int i = measuredWidth / 2;
                int i2 = measuredHeight / 2;
                this.mCenterPoint.set(i, i2);
                if (measuredWidth > measuredHeight) {
                    i = i2;
                }
                this.mAreaRadius = i;
                if (this.mRockerPosition.x == 0 || this.mRockerPosition.y == 0) {
                    this.mRockerPosition.set(this.mCenterPoint.x, this.mCenterPoint.y);
                }
                int i3 = this.mAreaBackgroundMode;
                if (i3 == 0 || 2 == i3) {
                    canvas.drawBitmap(this.mAreaBitmap, new Rect(0, 0, this.mAreaBitmap.getWidth(), this.mAreaBitmap.getHeight()), new Rect(this.mCenterPoint.x - this.mAreaRadius, this.mCenterPoint.y - this.mAreaRadius, this.mCenterPoint.x + this.mAreaRadius, this.mCenterPoint.y + this.mAreaRadius), this.mAreaBackgroundPaint);
                } else if (1 == i3) {
                    this.mAreaBackgroundPaint.setColor(this.mAreaColor);
                    canvas.drawCircle(this.mCenterPoint.x, this.mCenterPoint.y, this.mAreaRadius, this.mAreaBackgroundPaint);
                } else {
                    this.mAreaBackgroundPaint.setColor(-7829368);
                    canvas.drawCircle(this.mCenterPoint.x, this.mCenterPoint.y, this.mAreaRadius, this.mAreaBackgroundPaint);
                }
                int i4 = this.mRockerBackgroundMode;
                if (4 == i4 || 6 == i4) {
                    canvas.drawBitmap(this.mRockerBitmap, new Rect(0, 0, this.mRockerBitmap.getWidth(), this.mRockerBitmap.getHeight()), new Rect(this.mRockerPosition.x - this.mRockerRadius, this.mRockerPosition.y - this.mRockerRadius, this.mRockerPosition.x + this.mRockerRadius, this.mRockerPosition.y + this.mRockerRadius), this.mRockerPaint);
                } else if (5 == i4) {
                    this.mRockerPaint.setColor(this.mRockerColor);
                    canvas.drawCircle(this.mRockerPosition.x, this.mRockerPosition.y, this.mRockerRadius, this.mRockerPaint);
                } else {
                    this.mRockerPaint.setColor(SupportMenu.CATEGORY_MASK);
                    canvas.drawCircle(this.mRockerPosition.x, this.mRockerPosition.y, this.mRockerRadius, this.mRockerPaint);
                }
            }

            /* JADX WARN: Code duplicated, block: B:10:0x0010  */
            @Override // android.view.View
            public boolean onTouchEvent(MotionEvent motionEvent) {
                int action = motionEvent.getAction();
                if (action != 0) {
                    if (action == 1) {
                        callBackFinish();
                        motionEvent.getX();
                        motionEvent.getY();
                        moveRocker(this.mCenterPoint.x, this.mCenterPoint.y);
                    } else if (action != 2) {
                        if (action == 3) {
                            callBackFinish();
                            motionEvent.getX();
                            motionEvent.getY();
                            moveRocker(this.mCenterPoint.x, this.mCenterPoint.y);
                        }
                    }
                    return true;
                }
                callBackStart();
                Point rockerPositionPoint = getRockerPositionPoint(this.mCenterPoint, new Point((int) motionEvent.getX(), (int) motionEvent.getY()), this.mAreaRadius, this.mRockerRadius);
                this.mRockerPosition = rockerPositionPoint;
                moveRocker(rockerPositionPoint.x, this.mRockerPosition.y);
                return true;
            }

            private Point getRockerPositionPoint(Point point, Point point2, float f, float f2) {
                float f3 = point2.x - point.x;
                float f4 = point2.y - point.y;
                float fSqrt = (float) Math.sqrt((f3 * f3) + (f4 * f4));
                double dAcos = Math.acos(f3 / fSqrt) * ((double) (point2.y < point.y ? -1 : 1));
                callBack(radian2Angle(dAcos));
                if (fSqrt + f2 <= f) {
                    return point2;
                }
                double d = f - f2;
                return new Point((int) (((double) point.x) + (Math.cos(dAcos) * d)), (int) (((double) point.y) + (d * Math.sin(dAcos))));
            }

            private void moveRocker(float f, float f2) {
                this.mRockerPosition.set((int) f, (int) f2);
                invalidate();
            }

            private double radian2Angle(double d) {
                double dRound = Math.round((d / 3.141592653589793d) * 180.0d);
                return dRound >= 0.0d ? dRound : dRound + ANGLE_360;
            }

            private Bitmap drawable2Bitmap(Drawable drawable) {
                int intrinsicWidth = drawable.getIntrinsicWidth();
                int intrinsicHeight = drawable.getIntrinsicHeight();
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, drawable.getOpacity() != -1 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
                drawable.draw(canvas);
                return bitmapCreateBitmap;
            }

            private void callBackStart() {
                this.tempDirection = Direction.DIRECTION_CENTER;
                OnAngleChangeListener onAngleChangeListener = this.mOnAngleChangeListener;
                if (onAngleChangeListener != null) {
                    onAngleChangeListener.onStart();
                }
                OnShakeListener onShakeListener = this.mOnShakeListener;
                if (onShakeListener != null) {
                    onShakeListener.onStart();
                }
            }

            private void callBack(double d) {
                OnAngleChangeListener onAngleChangeListener = this.mOnAngleChangeListener;
                if (onAngleChangeListener != null) {
                    onAngleChangeListener.angle(d);
                }
                if (this.mOnShakeListener != null) {
                    if (CallBackMode.CALL_BACK_MODE_MOVE == this.mCallBackMode) {
                        int i = AnonymousClass5.$SwitchMap$com$gsls$gt$GT$Game$RockerView$DirectionMode[this.mDirectionMode.ordinal()];
                        if (i == 1) {
                            if ((0.0d <= d && 90.0d > d) || (270.0d <= d && ANGLE_360 > d)) {
                                this.mOnShakeListener.direction(Direction.DIRECTION_RIGHT);
                                return;
                            } else {
                                if (90.0d > d || 270.0d <= d) {
                                    return;
                                }
                                this.mOnShakeListener.direction(Direction.DIRECTION_LEFT);
                                return;
                            }
                        }
                        if (i == 2) {
                            if (0.0d <= d && 180.0d > d) {
                                this.mOnShakeListener.direction(Direction.DIRECTION_DOWN);
                                return;
                            } else {
                                if (180.0d > d || ANGLE_360 <= d) {
                                    return;
                                }
                                this.mOnShakeListener.direction(Direction.DIRECTION_UP);
                                return;
                            }
                        }
                        if (i == 3) {
                            if (0.0d <= d && 90.0d > d) {
                                this.mOnShakeListener.direction(Direction.DIRECTION_DOWN_RIGHT);
                                return;
                            }
                            if (90.0d <= d && 180.0d > d) {
                                this.mOnShakeListener.direction(Direction.DIRECTION_DOWN_LEFT);
                                return;
                            }
                            if (180.0d <= d && 270.0d > d) {
                                this.mOnShakeListener.direction(Direction.DIRECTION_UP_LEFT);
                                return;
                            } else {
                                if (270.0d > d || ANGLE_360 <= d) {
                                    return;
                                }
                                this.mOnShakeListener.direction(Direction.DIRECTION_UP_RIGHT);
                                return;
                            }
                        }
                        if (i == 4) {
                            if ((0.0d <= d && ANGLE_ROTATE45_4D_OF_0P > d) || (ANGLE_ROTATE45_4D_OF_3P <= d && ANGLE_360 > d)) {
                                this.mOnShakeListener.direction(Direction.DIRECTION_RIGHT);
                                return;
                            }
                            if (ANGLE_ROTATE45_4D_OF_0P <= d && ANGLE_ROTATE45_4D_OF_1P > d) {
                                this.mOnShakeListener.direction(Direction.DIRECTION_DOWN);
                                return;
                            }
                            if (ANGLE_ROTATE45_4D_OF_1P <= d && ANGLE_ROTATE45_4D_OF_2P > d) {
                                this.mOnShakeListener.direction(Direction.DIRECTION_LEFT);
                                return;
                            } else {
                                if (ANGLE_ROTATE45_4D_OF_2P > d || ANGLE_ROTATE45_4D_OF_3P <= d) {
                                    return;
                                }
                                this.mOnShakeListener.direction(Direction.DIRECTION_UP);
                                return;
                            }
                        }
                        if (i != 5) {
                            return;
                        }
                        if ((0.0d <= d && ANGLE_8D_OF_0P > d) || (ANGLE_8D_OF_7P <= d && ANGLE_360 > d)) {
                            this.mOnShakeListener.direction(Direction.DIRECTION_RIGHT);
                            return;
                        }
                        if (ANGLE_8D_OF_0P <= d && ANGLE_8D_OF_1P > d) {
                            this.mOnShakeListener.direction(Direction.DIRECTION_DOWN_RIGHT);
                            return;
                        }
                        if (ANGLE_8D_OF_1P <= d && ANGLE_8D_OF_2P > d) {
                            this.mOnShakeListener.direction(Direction.DIRECTION_DOWN);
                            return;
                        }
                        if (ANGLE_8D_OF_2P <= d && ANGLE_8D_OF_3P > d) {
                            this.mOnShakeListener.direction(Direction.DIRECTION_DOWN_LEFT);
                            return;
                        }
                        if (ANGLE_8D_OF_3P <= d && ANGLE_8D_OF_4P > d) {
                            this.mOnShakeListener.direction(Direction.DIRECTION_LEFT);
                            return;
                        }
                        if (ANGLE_8D_OF_4P <= d && ANGLE_8D_OF_5P > d) {
                            this.mOnShakeListener.direction(Direction.DIRECTION_UP_LEFT);
                            return;
                        }
                        if (ANGLE_8D_OF_5P <= d && ANGLE_8D_OF_6P > d) {
                            this.mOnShakeListener.direction(Direction.DIRECTION_UP);
                            return;
                        } else {
                            if (ANGLE_8D_OF_6P > d || ANGLE_8D_OF_7P <= d) {
                                return;
                            }
                            this.mOnShakeListener.direction(Direction.DIRECTION_UP_RIGHT);
                            return;
                        }
                    }
                    if (CallBackMode.CALL_BACK_MODE_STATE_CHANGE == this.mCallBackMode) {
                        int i2 = AnonymousClass5.$SwitchMap$com$gsls$gt$GT$Game$RockerView$DirectionMode[this.mDirectionMode.ordinal()];
                        if (i2 == 1) {
                            if (((0.0d <= d && 90.0d > d) || (270.0d <= d && ANGLE_360 > d)) && this.tempDirection != Direction.DIRECTION_RIGHT) {
                                this.tempDirection = Direction.DIRECTION_RIGHT;
                                this.mOnShakeListener.direction(Direction.DIRECTION_RIGHT);
                                return;
                            } else {
                                if (90.0d > d || 270.0d <= d || this.tempDirection == Direction.DIRECTION_LEFT) {
                                    return;
                                }
                                this.tempDirection = Direction.DIRECTION_LEFT;
                                this.mOnShakeListener.direction(Direction.DIRECTION_LEFT);
                                return;
                            }
                        }
                        if (i2 == 2) {
                            if (0.0d <= d && 180.0d > d && this.tempDirection != Direction.DIRECTION_DOWN) {
                                this.tempDirection = Direction.DIRECTION_DOWN;
                                this.mOnShakeListener.direction(Direction.DIRECTION_DOWN);
                                return;
                            } else {
                                if (180.0d > d || ANGLE_360 <= d || this.tempDirection == Direction.DIRECTION_UP) {
                                    return;
                                }
                                this.tempDirection = Direction.DIRECTION_UP;
                                this.mOnShakeListener.direction(Direction.DIRECTION_UP);
                                return;
                            }
                        }
                        if (i2 == 3) {
                            if (0.0d <= d && 90.0d > d && this.tempDirection != Direction.DIRECTION_DOWN_RIGHT) {
                                this.tempDirection = Direction.DIRECTION_DOWN_RIGHT;
                                this.mOnShakeListener.direction(Direction.DIRECTION_DOWN_RIGHT);
                                return;
                            }
                            if (90.0d <= d && 180.0d > d && this.tempDirection != Direction.DIRECTION_DOWN_LEFT) {
                                this.tempDirection = Direction.DIRECTION_DOWN_LEFT;
                                this.mOnShakeListener.direction(Direction.DIRECTION_DOWN_LEFT);
                                return;
                            }
                            if (180.0d <= d && 270.0d > d && this.tempDirection != Direction.DIRECTION_UP_LEFT) {
                                this.tempDirection = Direction.DIRECTION_UP_LEFT;
                                this.mOnShakeListener.direction(Direction.DIRECTION_UP_LEFT);
                                return;
                            } else {
                                if (270.0d > d || ANGLE_360 <= d || this.tempDirection == Direction.DIRECTION_UP_RIGHT) {
                                    return;
                                }
                                this.tempDirection = Direction.DIRECTION_UP_RIGHT;
                                this.mOnShakeListener.direction(Direction.DIRECTION_UP_RIGHT);
                                return;
                            }
                        }
                        if (i2 == 4) {
                            if (((0.0d <= d && ANGLE_ROTATE45_4D_OF_0P > d) || (ANGLE_ROTATE45_4D_OF_3P <= d && ANGLE_360 > d)) && this.tempDirection != Direction.DIRECTION_RIGHT) {
                                this.tempDirection = Direction.DIRECTION_RIGHT;
                                this.mOnShakeListener.direction(Direction.DIRECTION_RIGHT);
                                return;
                            }
                            if (ANGLE_ROTATE45_4D_OF_0P <= d && ANGLE_ROTATE45_4D_OF_1P > d && this.tempDirection != Direction.DIRECTION_DOWN) {
                                this.tempDirection = Direction.DIRECTION_DOWN;
                                this.mOnShakeListener.direction(Direction.DIRECTION_DOWN);
                                return;
                            }
                            if (ANGLE_ROTATE45_4D_OF_1P <= d && ANGLE_ROTATE45_4D_OF_2P > d && this.tempDirection != Direction.DIRECTION_LEFT) {
                                this.tempDirection = Direction.DIRECTION_LEFT;
                                this.mOnShakeListener.direction(Direction.DIRECTION_LEFT);
                                return;
                            } else {
                                if (ANGLE_ROTATE45_4D_OF_2P > d || ANGLE_ROTATE45_4D_OF_3P <= d || this.tempDirection == Direction.DIRECTION_UP) {
                                    return;
                                }
                                this.tempDirection = Direction.DIRECTION_UP;
                                this.mOnShakeListener.direction(Direction.DIRECTION_UP);
                                return;
                            }
                        }
                        if (i2 != 5) {
                            return;
                        }
                        if (((0.0d <= d && ANGLE_8D_OF_0P > d) || (ANGLE_8D_OF_7P <= d && ANGLE_360 > d)) && this.tempDirection != Direction.DIRECTION_RIGHT) {
                            this.tempDirection = Direction.DIRECTION_RIGHT;
                            this.mOnShakeListener.direction(Direction.DIRECTION_RIGHT);
                            return;
                        }
                        if (ANGLE_8D_OF_0P <= d && ANGLE_8D_OF_1P > d && this.tempDirection != Direction.DIRECTION_DOWN_RIGHT) {
                            this.tempDirection = Direction.DIRECTION_DOWN_RIGHT;
                            this.mOnShakeListener.direction(Direction.DIRECTION_DOWN_RIGHT);
                            return;
                        }
                        if (ANGLE_8D_OF_1P <= d && ANGLE_8D_OF_2P > d && this.tempDirection != Direction.DIRECTION_DOWN) {
                            this.tempDirection = Direction.DIRECTION_DOWN;
                            this.mOnShakeListener.direction(Direction.DIRECTION_DOWN);
                            return;
                        }
                        if (ANGLE_8D_OF_2P <= d && ANGLE_8D_OF_3P > d && this.tempDirection != Direction.DIRECTION_DOWN_LEFT) {
                            this.tempDirection = Direction.DIRECTION_DOWN_LEFT;
                            this.mOnShakeListener.direction(Direction.DIRECTION_DOWN_LEFT);
                            return;
                        }
                        if (ANGLE_8D_OF_3P <= d && ANGLE_8D_OF_4P > d && this.tempDirection != Direction.DIRECTION_LEFT) {
                            this.tempDirection = Direction.DIRECTION_LEFT;
                            this.mOnShakeListener.direction(Direction.DIRECTION_LEFT);
                            return;
                        }
                        if (ANGLE_8D_OF_4P <= d && ANGLE_8D_OF_5P > d && this.tempDirection != Direction.DIRECTION_UP_LEFT) {
                            this.tempDirection = Direction.DIRECTION_UP_LEFT;
                            this.mOnShakeListener.direction(Direction.DIRECTION_UP_LEFT);
                            return;
                        }
                        if (ANGLE_8D_OF_5P <= d && ANGLE_8D_OF_6P > d && this.tempDirection != Direction.DIRECTION_UP) {
                            this.tempDirection = Direction.DIRECTION_UP;
                            this.mOnShakeListener.direction(Direction.DIRECTION_UP);
                        } else {
                            if (ANGLE_8D_OF_6P > d || ANGLE_8D_OF_7P <= d || this.tempDirection == Direction.DIRECTION_UP_RIGHT) {
                                return;
                            }
                            this.tempDirection = Direction.DIRECTION_UP_RIGHT;
                            this.mOnShakeListener.direction(Direction.DIRECTION_UP_RIGHT);
                        }
                    }
                }
            }

            private void callBackFinish() {
                this.tempDirection = Direction.DIRECTION_CENTER;
                OnAngleChangeListener onAngleChangeListener = this.mOnAngleChangeListener;
                if (onAngleChangeListener != null) {
                    onAngleChangeListener.onFinish();
                }
                OnShakeListener onShakeListener = this.mOnShakeListener;
                if (onShakeListener != null) {
                    onShakeListener.onFinish();
                }
            }

            public void setCallBackMode(CallBackMode callBackMode) {
                this.mCallBackMode = callBackMode;
            }

            public void setOnAngleChangeListener(OnAngleChangeListener onAngleChangeListener) {
                this.mOnAngleChangeListener = onAngleChangeListener;
            }

            public void setOnShakeListener(DirectionMode directionMode, OnShakeListener onShakeListener) {
                this.mDirectionMode = directionMode;
                this.mOnShakeListener = onShakeListener;
            }
        }
    }

    /* JADX INFO: renamed from: com.gsls.gt.GT$5, reason: invalid class name */
    static /* synthetic */ class AnonymousClass5 {
        static final /* synthetic */ int[] $SwitchMap$com$gsls$gt$GT$Game$RockerView$DirectionMode;

        static {
            int[] iArr = new int[Game.RockerView.DirectionMode.values().length];
            $SwitchMap$com$gsls$gt$GT$Game$RockerView$DirectionMode = iArr;
            try {
                iArr[Game.RockerView.DirectionMode.DIRECTION_2_HORIZONTAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$gsls$gt$GT$Game$RockerView$DirectionMode[Game.RockerView.DirectionMode.DIRECTION_2_VERTICAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$gsls$gt$GT$Game$RockerView$DirectionMode[Game.RockerView.DirectionMode.DIRECTION_4_ROTATE_0.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$gsls$gt$GT$Game$RockerView$DirectionMode[Game.RockerView.DirectionMode.DIRECTION_4_ROTATE_45.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$gsls$gt$GT$Game$RockerView$DirectionMode[Game.RockerView.DirectionMode.DIRECTION_8.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static class DeviceListening {

        public static class MobilePhoneAttribute {
            public String getModel() {
                return Build.MODEL;
            }

            public String getSDK() {
                return Build.VERSION.SDK;
            }

            public String getRELEASE() {
                return Build.VERSION.RELEASE;
            }
        }

        public static class GT_AudioManager {
            private Activity activity;
            private int current;
            private AudioManager mAudioManager;
            private int max;

            public GT_AudioManager(Activity activity) {
                this.activity = activity;
                this.mAudioManager = (AudioManager) activity.getSystemService("audio");
            }

            public int getVoiceCall() {
                int streamVolume = this.mAudioManager.getStreamVolume(0);
                this.current = streamVolume;
                return streamVolume;
            }

            public int getVoiceCallMax() {
                int streamMaxVolume = this.mAudioManager.getStreamMaxVolume(0);
                this.max = streamMaxVolume;
                return streamMaxVolume;
            }

            public void setVoiceCallValue(int i) {
                this.mAudioManager.setStreamVolume(0, i, 4);
            }

            public int getVoiceSystem() {
                this.max = this.mAudioManager.getStreamMaxVolume(1);
                int streamVolume = this.mAudioManager.getStreamVolume(1);
                this.current = streamVolume;
                return streamVolume;
            }

            public int getVoiceSystemMax() {
                int streamMaxVolume = this.mAudioManager.getStreamMaxVolume(1);
                this.max = streamMaxVolume;
                return streamMaxVolume;
            }

            public void setVoiceSystemValue(int i) {
                this.mAudioManager.setStreamVolume(1, i, 4);
            }

            public int getVoiceRing() {
                int streamVolume = this.mAudioManager.getStreamVolume(2);
                this.current = streamVolume;
                return streamVolume;
            }

            public int getVoiceRingMax() {
                int streamMaxVolume = this.mAudioManager.getStreamMaxVolume(2);
                this.max = streamMaxVolume;
                return streamMaxVolume;
            }

            public void setVoiceRingValue(int i) {
                this.mAudioManager.setStreamVolume(2, i, 4);
            }

            public int getVoiceMusic() {
                int streamVolume = this.mAudioManager.getStreamVolume(3);
                this.current = streamVolume;
                return streamVolume;
            }

            public int getVoiceMusicMax() {
                int streamMaxVolume = this.mAudioManager.getStreamMaxVolume(3);
                this.max = streamMaxVolume;
                return streamMaxVolume;
            }

            public void setMusicValue(int i) {
                this.mAudioManager.setStreamVolume(3, i, 4);
            }

            public int getVoiceAlarm() {
                int streamVolume = this.mAudioManager.getStreamVolume(4);
                this.current = streamVolume;
                return streamVolume;
            }

            public int getVoiceAlarmMax() {
                int streamMaxVolume = this.mAudioManager.getStreamMaxVolume(4);
                this.max = streamMaxVolume;
                return streamMaxVolume;
            }

            public void setVoiceAlarmValue(int i) {
                this.mAudioManager.setStreamVolume(4, i, 4);
            }

            public void gemgMusiceNoSet() {
                this.activity.setVolumeControlStream(3);
            }
        }

        public static class ScreenListener {
            private Context context2;
            private ScreenBroadcastReceiver mScreenReceiver = new ScreenBroadcastReceiver();
            private ScreenStateListener mScreenStateListener;

            public interface ScreenStateListener {
                void onScreenOff();

                void onScreenOn();

                void onUserPresent();
            }

            public ScreenListener(Context context) {
                this.context2 = context;
            }

            private void getScreenState() {
                if (((PowerManager) this.context2.getSystemService("power")).isScreenOn()) {
                    ScreenStateListener screenStateListener = this.mScreenStateListener;
                    if (screenStateListener != null) {
                        screenStateListener.onScreenOn();
                        return;
                    }
                    return;
                }
                ScreenStateListener screenStateListener2 = this.mScreenStateListener;
                if (screenStateListener2 != null) {
                    screenStateListener2.onScreenOff();
                }
            }

            private class ScreenBroadcastReceiver extends BroadcastReceiver {
                private String action;

                private ScreenBroadcastReceiver() {
                    this.action = null;
                }

                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    String action = intent.getAction();
                    this.action = action;
                    if ("android.intent.action.SCREEN_ON".equals(action)) {
                        ScreenListener.this.mScreenStateListener.onScreenOn();
                    } else if ("android.intent.action.SCREEN_OFF".equals(this.action)) {
                        ScreenListener.this.mScreenStateListener.onScreenOff();
                    } else if ("android.intent.action.USER_PRESENT".equals(this.action)) {
                        ScreenListener.this.mScreenStateListener.onUserPresent();
                    }
                }
            }

            public void begin(ScreenStateListener screenStateListener) {
                this.mScreenStateListener = screenStateListener;
                registerListener();
                getScreenState();
            }

            private void registerListener() {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.SCREEN_ON");
                intentFilter.addAction("android.intent.action.SCREEN_OFF");
                intentFilter.addAction("android.intent.action.USER_PRESENT");
                this.context2.registerReceiver(this.mScreenReceiver, intentFilter);
            }

            public void unregisterListener() {
                this.context2.unregisterReceiver(this.mScreenReceiver);
            }
        }

        public static class GT_HeadsetPlugReceiver {
            private static boolean headset_TF;
            private Activity activity;
            private HeadsetPlugReceiver headsetPlugReceiver;

            public boolean isHeadset_TF() {
                registerHeadsetPlugReceiver();
                return headset_TF;
            }

            public GT_HeadsetPlugReceiver(Activity activity) {
                this.activity = activity;
            }

            public void unregisterListener() {
                this.activity.unregisterReceiver(this.headsetPlugReceiver);
            }

            public void registerHeadsetPlugReceiver() {
                this.headsetPlugReceiver = new HeadsetPlugReceiver();
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.HEADSET_PLUG");
                this.activity.registerReceiver(this.headsetPlugReceiver, intentFilter);
            }

            private static class HeadsetPlugReceiver extends BroadcastReceiver {
                private HeadsetPlugReceiver() {
                }

                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    if (intent.hasExtra("state")) {
                        if (intent.getIntExtra("state", 0) == 0) {
                            if (GT.GT_LOG_TF) {
                                GT.log("耳机测试: 没插入耳机");
                            }
                            boolean unused = GT_HeadsetPlugReceiver.headset_TF = false;
                        } else if (intent.getIntExtra("state", 0) == 1) {
                            if (GT.GT_LOG_TF) {
                                GT.log("耳机测试: 插入耳机");
                            }
                            boolean unused2 = GT_HeadsetPlugReceiver.headset_TF = true;
                        }
                    }
                }
            }
        }

        public static abstract class Spiritleve implements SensorEventListener {
            public static final int FHP = -1;
            public static final int FSP = -2;
            public static final int HANDSTAND = 5;
            public static final int LEFT_STANDING = 3;
            public static final int LIE_LOW = 0;
            public static final int SLEEPER = 1;
            public static final int STAND = 4;
            public static final int STAND_RIGHT = 2;
            public static final int ZHP = 1;
            public static final int ZSP = 2;
            float[] acceleromterValues = new float[3];
            float[] magneticValues = new float[3];
            private SensorManager sensorManager;

            public int getMobilePosition(float f, float f2) {
                int i = (int) f;
                int i2 = (int) f2;
                if (i >= -10 && i <= 10 && i2 >= -10 && i2 <= 10) {
                    return 0;
                }
                if (i >= -10 && i <= 10 && i2 >= 170 && i2 <= 179) {
                    return 1;
                }
                if (i >= 0 && i <= 2 && i2 >= 11 && i2 <= 90) {
                    return 2;
                }
                if (i >= 0 && i <= 2 && i2 <= -1 && i2 >= -90) {
                    return 3;
                }
                if (i > -50 || i < -90) {
                    return (i < 50 || i > 90) ? 1 : 5;
                }
                return 4;
            }

            protected void getPosition(float f, float f2) {
            }

            public int getScreenPosition(float f, float f2) {
                int i = (int) f;
                int i2 = (int) f2;
                if (i >= -30 && i <= 0 && i2 <= -40 && i2 >= -179) {
                    return 1;
                }
                if (i >= -30 && i <= 0 && i2 >= 40 && i2 <= 179) {
                    return -1;
                }
                if (i < -90 || i > -10 || i2 < -39 || i2 > 179) {
                    return (i > 90 || i < 10 || i2 > 39 || i2 < -179) ? -181 : -2;
                }
                return 2;
            }

            @Override // android.hardware.SensorEventListener
            public void onAccuracyChanged(Sensor sensor, int i) {
            }

            public Spiritleve(Context context) {
                SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
                this.sensorManager = sensorManager;
                sensorManager.registerListener(this, sensorManager.getDefaultSensor(2), 1);
                SensorManager sensorManager2 = this.sensorManager;
                sensorManager2.registerListener(this, sensorManager2.getDefaultSensor(1), 1);
            }

            @Override // android.hardware.SensorEventListener
            public void onSensorChanged(SensorEvent sensorEvent) {
                if (sensorEvent.sensor.getType() == 1) {
                    this.acceleromterValues = (float[]) sensorEvent.values.clone();
                } else if (sensorEvent.sensor.getType() == 2) {
                    this.magneticValues = (float[]) sensorEvent.values.clone();
                }
                float[] fArr = new float[9];
                float[] fArr2 = new float[3];
                SensorManager.getRotationMatrix(fArr, null, this.acceleromterValues, this.magneticValues);
                SensorManager.getOrientation(fArr, fArr2);
                getPosition((float) Math.toDegrees(fArr2[1]), (float) Math.toDegrees(fArr2[2]));
            }

            public void close() {
                this.sensorManager.unregisterListener(this);
            }
        }
    }

    public static class GT_MediaPlayer {
        private Activity activity;
        private MediaPlayer mediaPlayer;
        private boolean isPlay = true;
        private int resid = 0;
        private String url = null;

        public MediaPlayer getMediaPlayer() {
            return this.mediaPlayer;
        }

        public GT_MediaPlayer(Activity activity) {
            this.activity = activity;
        }

        public GT_MediaPlayer loadMusic(int i) {
            this.resid = i;
            if (!this.isPlay && this.mediaPlayer.isPlaying()) {
                this.mediaPlayer.stop();
                this.mediaPlayer.release();
            }
            this.mediaPlayer = null;
            this.mediaPlayer = MediaPlayer.create(this.activity, i);
            this.isPlay = true;
            return this;
        }

        public GT_MediaPlayer loadMusic(String str) {
            this.url = str;
            if (!this.isPlay) {
                if (this.mediaPlayer.isPlaying()) {
                    this.mediaPlayer.stop();
                }
                this.mediaPlayer.release();
            }
            this.mediaPlayer = null;
            MediaPlayer mediaPlayer = new MediaPlayer();
            this.mediaPlayer = mediaPlayer;
            try {
                mediaPlayer.setDataSource(str);
                this.mediaPlayer.prepare();
            } catch (IOException unused) {
                GT.err(GT.getLineInfo(), "你的音频资源可能 需要添加 网络或访问SD卡的读取权限，否则无法进行有效的获取资源 url:" + str);
            }
            this.isPlay = true;
            return this;
        }

        public GT_MediaPlayer play() {
            if (this.mediaPlayer != null) {
                recover_play();
                this.mediaPlayer.start();
            }
            return this;
        }

        public GT_MediaPlayer pause() {
            MediaPlayer mediaPlayer = this.mediaPlayer;
            if (mediaPlayer != null) {
                mediaPlayer.pause();
            }
            return this;
        }

        public GT_MediaPlayer play_pause() {
            if (this.mediaPlayer != null) {
                recover_play();
                if (!this.mediaPlayer.isPlaying()) {
                    this.mediaPlayer.start();
                } else {
                    this.mediaPlayer.pause();
                }
            }
            return this;
        }

        public GT_MediaPlayer stop() {
            MediaPlayer mediaPlayer = this.mediaPlayer;
            if (mediaPlayer != null && this.isPlay) {
                this.isPlay = false;
                mediaPlayer.stop();
            }
            return this;
        }

        private GT_MediaPlayer recover_play() {
            MediaPlayer mediaPlayer = this.mediaPlayer;
            if (mediaPlayer != null && !this.isPlay) {
                if (mediaPlayer.isPlaying()) {
                    this.mediaPlayer.stop();
                }
                this.mediaPlayer.release();
                this.mediaPlayer = null;
                int i = this.resid;
                if (i != 0) {
                    this.mediaPlayer = MediaPlayer.create(this.activity, i);
                } else if (this.url != null) {
                    MediaPlayer mediaPlayer2 = new MediaPlayer();
                    this.mediaPlayer = mediaPlayer2;
                    try {
                        mediaPlayer2.setDataSource(this.url);
                        this.mediaPlayer.prepare();
                    } catch (IOException unused) {
                        GT.err(GT.getLineInfo(), "你的音频资源可能 需要添加 网络或访问SD卡的读取权限，否则无法进行有效的获取资源 url:" + this.url);
                    }
                }
                this.isPlay = true;
            }
            return this;
        }

        public void close() {
            MediaPlayer mediaPlayer = this.mediaPlayer;
            if (mediaPlayer != null) {
                if (mediaPlayer.isPlaying()) {
                    this.mediaPlayer.stop();
                }
                this.mediaPlayer.release();
                this.mediaPlayer = null;
            }
        }
    }

    public static class GT_SoundPool {
        private static Map<String, Integer> map = new HashMap();
        private static Map<String, Integer> mapMusic = new HashMap();
        private static SoundPool soundPool;
        private AudioAttributes attr = null;
        private Context context;

        public GT_SoundPool(Context context) {
            this.context = context;
        }

        public GT_SoundPool setAudioAttributes(AudioAttributes audioAttributes) {
            this.attr = audioAttributes;
            return this;
        }

        public GT_SoundPool initMusic(Map<String, Integer> map2) {
            if (map2 != null) {
                map = map2;
                if (this.attr == null) {
                    this.attr = new AudioAttributes.Builder().setUsage(14).setContentType(2).build();
                }
                soundPool = new SoundPool.Builder().setAudioAttributes(this.attr).setMaxStreams(map2.size()).build();
                loadMusic();
            }
            return this;
        }

        public GT_SoundPool addMusic(String str, int i) {
            Map<String, Integer> map2 = map;
            if (map2 != null) {
                if (!map2.containsKey(str)) {
                    map.put(str, Integer.valueOf(i));
                    if (this.attr == null) {
                        this.attr = new AudioAttributes.Builder().setUsage(14).setContentType(2).build();
                    }
                    soundPool = new SoundPool.Builder().setAudioAttributes(this.attr).setMaxStreams(map.size()).build();
                    loadMusic();
                } else {
                    GT.log(GT.getLineInfo(), "添加音频无效，当前已经包含相同的 key，无法再进行装载相同的 key");
                }
            }
            return this;
        }

        private void loadMusic() {
            Map<String, Integer> map2 = map;
            if (map2 == null || mapMusic == null) {
                return;
            }
            for (String str : map2.keySet()) {
                mapMusic.put(str, Integer.valueOf(soundPool.load(this.context, map.get(str).intValue(), 1)));
            }
        }

        public GT_SoundPool removalMusic(Integer num) {
            Map<String, Integer> map2 = map;
            if (map2 != null && mapMusic != null) {
                if (map2.containsKey(num)) {
                    map.remove(num);
                    mapMusic.remove(num);
                    loadMusic();
                } else {
                    GT.log(GT.getLineInfo(), "移除音频失败，当前并不存在此 key:" + num);
                }
            }
            return this;
        }

        public GT_SoundPool clear() {
            Map<String, Integer> map2 = map;
            if (map2 != null && mapMusic != null) {
                map2.clear();
                mapMusic.clear();
            }
            return this;
        }

        public GT_SoundPool updateMusic(String str, Integer num) {
            Map<String, Integer> map2 = map;
            if (map2 != null && mapMusic != null) {
                if (map2.containsKey(str)) {
                    map.put(str, num);
                    mapMusic.put(str, num);
                    loadMusic();
                } else {
                    GT.log(GT.getLineInfo(), "修改音频无效，当前并不存在当前 key，无法进行更新操作");
                }
            }
            return this;
        }

        public GT_SoundPool play(String str, boolean z, float f) {
            SoundPool soundPool2 = soundPool;
            if (soundPool2 != null) {
                soundPool2.play(mapMusic.get(str).intValue(), 1.0f, 1.0f, 0, z ? -1 : 0, f);
            }
            return this;
        }
    }

    public static class GT_Video implements SurfaceHolder.Callback {
        private static boolean isPlay = true;
        private Context context;
        private MediaPlayer mediaPlayer = null;
        private int resId;
        private SurfaceHolder surfaceHolder;
        private SurfaceView surfaceView;

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        }

        public GT_Video(Context context, int i, SurfaceView surfaceView) {
            this.context = context;
            this.surfaceView = surfaceView;
            this.resId = i;
            SurfaceHolder holder = surfaceView.getHolder();
            this.surfaceHolder = holder;
            holder.addCallback(this);
        }

        public GT_Video play() {
            GT.err("mediaPlayer:" + this.mediaPlayer);
            if (this.mediaPlayer != null) {
                recover_play();
                GT.err("播放");
                this.mediaPlayer.start();
            }
            return this;
        }

        public GT_Video pause() {
            if (this.mediaPlayer != null) {
                recover_play();
                this.mediaPlayer.pause();
            }
            return this;
        }

        public GT_Video stop() {
            MediaPlayer mediaPlayer = this.mediaPlayer;
            if (mediaPlayer != null) {
                mediaPlayer.stop();
                isPlay = false;
            }
            return this;
        }

        private MediaPlayer recover_play() {
            if (!isPlay) {
                close();
                this.mediaPlayer = null;
                int i = this.resId;
                if (i != 0) {
                    MediaPlayer mediaPlayerCreate = MediaPlayer.create(this.context, i);
                    this.mediaPlayer = mediaPlayerCreate;
                    mediaPlayerCreate.setAudioStreamType(3);
                    this.mediaPlayer.setDisplay(this.surfaceHolder);
                }
                isPlay = true;
            }
            return this.mediaPlayer;
        }

        public void close() {
            if (this.mediaPlayer.isPlaying()) {
                this.mediaPlayer.stop();
            }
            this.mediaPlayer.release();
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            MediaPlayer mediaPlayerCreate = MediaPlayer.create(this.context, this.resId);
            this.mediaPlayer = mediaPlayerCreate;
            mediaPlayerCreate.setAudioStreamType(3);
            this.mediaPlayer.setDisplay(this.surfaceHolder);
        }
    }

    public static class AnnotationAssist {
        public static void initAll(Object obj, View view) {
            Class<?> cls = obj.getClass();
            initObject(obj, cls);
            initList(obj, cls);
            initMap(obj, cls);
            initSet(obj, cls);
            initView(obj, cls, view);
            initClick(obj, cls, view);
            initAnimation(obj, cls, view);
            initDimen(obj, cls, view);
            initDrawable(obj, cls, view);
            initColor(obj, cls, view);
            initString(obj, cls, view);
            initIntArray(obj, cls, view);
            initStringArray(obj, cls, view);
            initLayout(obj, cls, view);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void initAll(Activity activity) {
            Class<?> cls = activity.getClass();
            initObject(activity, cls);
            initList(activity, cls);
            initMap(activity, cls);
            initSet(activity, cls);
            initActivity(activity, cls);
            initView(activity, cls);
            initClick(activity, cls);
            initAnimation(activity, cls);
            initDimen(activity, cls);
            initDrawable(activity, cls);
            initColor(activity, cls);
            initString(activity, cls);
            initIntArray(activity, cls);
            initStringArray(activity, cls);
            initLayout(activity, cls);
        }

        private static void initObject(Object obj, Class<? extends Object> cls) {
            Object objNewInstance;
            for (Field field : cls.getDeclaredFields()) {
                Annotations.GT_Object gT_Object = (Annotations.GT_Object) field.getAnnotation(Annotations.GT_Object.class);
                if (gT_Object != null) {
                    String[] strArrSplit = field.toString().split(" ");
                    try {
                        objNewInstance = Class.forName(strArrSplit[strArrSplit.length - 2]).newInstance();
                    } catch (ClassNotFoundException e) {
                        e.printStackTrace();
                        objNewInstance = null;
                    } catch (IllegalAccessException e2) {
                        e2.printStackTrace();
                        objNewInstance = null;
                    } catch (InstantiationException e3) {
                        e3.printStackTrace();
                        objNewInstance = null;
                    }
                    String strType = gT_Object.type();
                    String[] strArrTypes = gT_Object.types();
                    ArrayList arrayList = new ArrayList();
                    if (strType.length() != 0) {
                        valueType(strType, arrayList, gT_Object, 0);
                    } else if (strArrTypes.length != 0) {
                        for (int i = 0; i < strArrTypes.length; i++) {
                            valueType(strArrTypes[i], arrayList, gT_Object, i);
                        }
                    }
                    String strFunction = gT_Object.function();
                    String[] strArrFunctions = gT_Object.functions();
                    if (strFunction.length() != 0 && arrayList.size() != 0) {
                        functionValue(field, objNewInstance, strFunction, arrayList, 0);
                    } else if (strArrFunctions.length != 0 && arrayList.size() != 0) {
                        for (int i2 = 0; i2 < strArrFunctions.length; i2++) {
                            functionValue(field, objNewInstance, strArrFunctions[i2], arrayList, i2);
                        }
                    }
                    try {
                        field.setAccessible(true);
                        field.set(obj, objNewInstance);
                    } catch (IllegalAccessException e4) {
                        e4.printStackTrace();
                    }
                }
            }
        }

        private static void initList(Object obj, Class<? extends Object> cls) {
            Field[] fieldArr;
            int i;
            Object objNewInstance;
            Field[] declaredFields = cls.getDeclaredFields();
            int length = declaredFields.length;
            int i2 = 0;
            while (i2 < length) {
                Field field = declaredFields[i2];
                Annotations.GT_Collection.GT_List gT_List = (Annotations.GT_Collection.GT_List) field.getAnnotation(Annotations.GT_Collection.GT_List.class);
                if (gT_List != null) {
                    String[] strArrValueObject = gT_List.valueObject();
                    Class<?>[] clsArrValueClass = gT_List.valueClass();
                    String[] strArrValueString = gT_List.valueString();
                    byte[] bArrValueByte = gT_List.valueByte();
                    short[] sArrValueShort = gT_List.valueShort();
                    int[] iArrValueInt = gT_List.valueInt();
                    long[] jArrValueLong = gT_List.valueLong();
                    float[] fArrValueFloat = gT_List.valueFloat();
                    double[] dArrValueDouble = gT_List.valueDouble();
                    boolean[] zArrValueBoolean = gT_List.valueBoolean();
                    char[] cArrValueChar = gT_List.valueChar();
                    ArrayList arrayList = new ArrayList();
                    fieldArr = declaredFields;
                    i = length;
                    if (strArrValueObject.length != 0) {
                        for (String str : strArrValueObject) {
                            arrayList.add(str);
                        }
                    } else if (clsArrValueClass.length != 0) {
                        for (Class<?> cls2 : clsArrValueClass) {
                            try {
                                objNewInstance = Class.forName(cls2.toString().split(" ")[1]).newInstance();
                            } catch (ClassNotFoundException e) {
                                e.printStackTrace();
                                objNewInstance = null;
                            } catch (IllegalAccessException e2) {
                                e2.printStackTrace();
                                objNewInstance = null;
                            } catch (InstantiationException e3) {
                                e3.printStackTrace();
                                objNewInstance = null;
                            }
                            arrayList.add(objNewInstance);
                        }
                    } else if (strArrValueString.length != 0) {
                        for (String str2 : strArrValueString) {
                            arrayList.add(str2);
                        }
                    } else if (bArrValueByte.length != 0) {
                        for (byte b : bArrValueByte) {
                            arrayList.add(Byte.valueOf(b));
                        }
                    } else if (sArrValueShort.length != 0) {
                        for (short s : sArrValueShort) {
                            arrayList.add(Short.valueOf(s));
                        }
                    } else if (iArrValueInt.length != 0) {
                        for (int i3 : iArrValueInt) {
                            arrayList.add(Integer.valueOf(i3));
                        }
                    } else if (jArrValueLong.length != 0) {
                        for (long j : jArrValueLong) {
                            arrayList.add(Long.valueOf(j));
                        }
                    } else if (fArrValueFloat.length != 0) {
                        for (float f : fArrValueFloat) {
                            arrayList.add(Float.valueOf(f));
                        }
                    } else if (dArrValueDouble.length != 0) {
                        for (double d : dArrValueDouble) {
                            arrayList.add(Double.valueOf(d));
                        }
                    } else if (zArrValueBoolean.length != 0) {
                        for (boolean z : zArrValueBoolean) {
                            arrayList.add(Boolean.valueOf(z));
                        }
                    } else if (cArrValueChar.length != 0) {
                        for (char c : cArrValueChar) {
                            arrayList.add(Character.valueOf(c));
                        }
                    }
                    try {
                        field.setAccessible(true);
                        try {
                            field.set(obj, arrayList);
                        } catch (Exception e4) {
                            e = e4;
                            e.printStackTrace();
                        }
                    } catch (Exception e5) {
                        e = e5;
                    }
                } else {
                    fieldArr = declaredFields;
                    i = length;
                }
                i2++;
                declaredFields = fieldArr;
                length = i;
            }
        }

        private static void initMap(Object obj, Class<? extends Object> cls) {
            Field field;
            Object objNewInstance;
            Field[] declaredFields = cls.getDeclaredFields();
            int length = declaredFields.length;
            int i = 0;
            while (i < length) {
                Field field2 = declaredFields[i];
                Annotations.GT_Collection.GT_Map gT_Map = (Annotations.GT_Collection.GT_Map) field2.getAnnotation(Annotations.GT_Collection.GT_Map.class);
                if (gT_Map != null) {
                    HashMap map = new HashMap();
                    String[] strArrValueKey = gT_Map.valueKey();
                    if (strArrValueKey.length != 0) {
                        String[] strArrValueObject = gT_Map.valueObject();
                        Class<?>[] clsArrValueClass = gT_Map.valueClass();
                        String[] strArrValueString = gT_Map.valueString();
                        byte[] bArrValueByte = gT_Map.valueByte();
                        short[] sArrValueShort = gT_Map.valueShort();
                        int[] iArrValueInt = gT_Map.valueInt();
                        long[] jArrValueLong = gT_Map.valueLong();
                        float[] fArrValueFloat = gT_Map.valueFloat();
                        double[] dArrValueDouble = gT_Map.valueDouble();
                        boolean[] zArrValueBoolean = gT_Map.valueBoolean();
                        char[] cArrValueChar = gT_Map.valueChar();
                        int length2 = strArrValueKey.length;
                        int i2 = 0;
                        while (i2 < length2) {
                            GT.log("key:" + strArrValueKey[i2]);
                            i2++;
                            length2 = length2;
                            field2 = field2;
                            cArrValueChar = cArrValueChar;
                        }
                        char[] cArr = cArrValueChar;
                        Field field3 = field2;
                        if (strArrValueObject.length != 0) {
                            for (int i3 = 0; i3 < strArrValueKey.length; i3++) {
                                map.put(strArrValueKey[i3], strArrValueObject[i3]);
                            }
                        } else if (clsArrValueClass.length != 0) {
                            for (Class<?> cls2 : clsArrValueClass) {
                                try {
                                    objNewInstance = Class.forName(cls2.toString().split(" ")[1]).newInstance();
                                } catch (ClassNotFoundException e) {
                                    e.printStackTrace();
                                    objNewInstance = null;
                                } catch (IllegalAccessException e2) {
                                    e2.printStackTrace();
                                    objNewInstance = null;
                                } catch (InstantiationException e3) {
                                    e3.printStackTrace();
                                    objNewInstance = null;
                                }
                                for (String str : strArrValueKey) {
                                    map.put(str, objNewInstance);
                                }
                            }
                        } else if (strArrValueString.length != 0) {
                            for (int i4 = 0; i4 < strArrValueKey.length; i4++) {
                                map.put(strArrValueKey[i4], strArrValueString[i4]);
                            }
                        } else if (bArrValueByte.length != 0) {
                            for (int i5 = 0; i5 < strArrValueKey.length; i5++) {
                                map.put(strArrValueKey[i5], Byte.valueOf(bArrValueByte[i5]));
                            }
                        } else if (sArrValueShort.length != 0) {
                            for (int i6 = 0; i6 < strArrValueKey.length; i6++) {
                                map.put(strArrValueKey[i6], Short.valueOf(sArrValueShort[i6]));
                            }
                        } else if (iArrValueInt.length != 0) {
                            for (int i7 = 0; i7 < strArrValueKey.length; i7++) {
                                map.put(strArrValueKey[i7], Integer.valueOf(iArrValueInt[i7]));
                            }
                        } else if (jArrValueLong.length != 0) {
                            for (int i8 = 0; i8 < strArrValueKey.length; i8++) {
                                map.put(strArrValueKey[i8], Long.valueOf(jArrValueLong[i8]));
                            }
                        } else if (fArrValueFloat.length != 0) {
                            for (int i9 = 0; i9 < strArrValueKey.length; i9++) {
                                map.put(strArrValueKey[i9], Float.valueOf(fArrValueFloat[i9]));
                            }
                        } else if (dArrValueDouble.length != 0) {
                            for (int i10 = 0; i10 < strArrValueKey.length; i10++) {
                                map.put(strArrValueKey[i10], Double.valueOf(dArrValueDouble[i10]));
                            }
                        } else if (zArrValueBoolean.length != 0) {
                            for (int i11 = 0; i11 < strArrValueKey.length; i11++) {
                                map.put(strArrValueKey[i11], Boolean.valueOf(zArrValueBoolean[i11]));
                            }
                        } else if (cArr.length != 0) {
                            for (int i12 = 0; i12 < strArrValueKey.length; i12++) {
                                map.put(strArrValueKey[i12], Character.valueOf(cArr[i12]));
                            }
                        }
                        field = field3;
                    } else {
                        field = field2;
                    }
                    try {
                        field.setAccessible(true);
                        try {
                            field.set(obj, map);
                        } catch (Exception e4) {
                            e = e4;
                            e.printStackTrace();
                        }
                    } catch (Exception e5) {
                        e = e5;
                    }
                } else {
                    declaredFields = declaredFields;
                    length = length;
                    i = i;
                }
                i++;
                declaredFields = declaredFields;
                length = length;
            }
        }

        private static void initSet(Object obj, Class<? extends Object> cls) {
            Field[] fieldArr;
            int i;
            Object objNewInstance;
            Field[] declaredFields = cls.getDeclaredFields();
            int length = declaredFields.length;
            int i2 = 0;
            while (i2 < length) {
                Field field = declaredFields[i2];
                Annotations.GT_Collection.GT_Set gT_Set = (Annotations.GT_Collection.GT_Set) field.getAnnotation(Annotations.GT_Collection.GT_Set.class);
                if (gT_Set != null) {
                    String[] strArrValueObject = gT_Set.valueObject();
                    Class<?>[] clsArrValueClass = gT_Set.valueClass();
                    String[] strArrValueString = gT_Set.valueString();
                    byte[] bArrValueByte = gT_Set.valueByte();
                    short[] sArrValueShort = gT_Set.valueShort();
                    int[] iArrValueInt = gT_Set.valueInt();
                    long[] jArrValueLong = gT_Set.valueLong();
                    float[] fArrValueFloat = gT_Set.valueFloat();
                    double[] dArrValueDouble = gT_Set.valueDouble();
                    boolean[] zArrValueBoolean = gT_Set.valueBoolean();
                    char[] cArrValueChar = gT_Set.valueChar();
                    HashSet hashSet = new HashSet();
                    fieldArr = declaredFields;
                    i = length;
                    if (strArrValueObject.length != 0) {
                        for (String str : strArrValueObject) {
                            hashSet.add(str);
                        }
                    } else if (clsArrValueClass.length != 0) {
                        for (Class<?> cls2 : clsArrValueClass) {
                            try {
                                objNewInstance = Class.forName(cls2.toString().split(" ")[1]).newInstance();
                            } catch (ClassNotFoundException e) {
                                e.printStackTrace();
                                objNewInstance = null;
                            } catch (IllegalAccessException e2) {
                                e2.printStackTrace();
                                objNewInstance = null;
                            } catch (InstantiationException e3) {
                                e3.printStackTrace();
                                objNewInstance = null;
                            }
                            hashSet.add(objNewInstance);
                        }
                    } else if (strArrValueString.length != 0) {
                        for (String str2 : strArrValueString) {
                            hashSet.add(str2);
                        }
                    } else if (bArrValueByte.length != 0) {
                        for (byte b : bArrValueByte) {
                            hashSet.add(Byte.valueOf(b));
                        }
                    } else if (sArrValueShort.length != 0) {
                        for (short s : sArrValueShort) {
                            hashSet.add(Short.valueOf(s));
                        }
                    } else if (iArrValueInt.length != 0) {
                        for (int i3 : iArrValueInt) {
                            hashSet.add(Integer.valueOf(i3));
                        }
                    } else if (jArrValueLong.length != 0) {
                        for (long j : jArrValueLong) {
                            hashSet.add(Long.valueOf(j));
                        }
                    } else if (fArrValueFloat.length != 0) {
                        for (float f : fArrValueFloat) {
                            hashSet.add(Float.valueOf(f));
                        }
                    } else if (dArrValueDouble.length != 0) {
                        for (double d : dArrValueDouble) {
                            hashSet.add(Double.valueOf(d));
                        }
                    } else if (zArrValueBoolean.length != 0) {
                        for (boolean z : zArrValueBoolean) {
                            hashSet.add(Boolean.valueOf(z));
                        }
                    } else if (cArrValueChar.length != 0) {
                        for (char c : cArrValueChar) {
                            hashSet.add(Character.valueOf(c));
                        }
                    }
                    try {
                        field.setAccessible(true);
                        try {
                            field.set(obj, hashSet);
                        } catch (Exception e4) {
                            e = e4;
                            e.printStackTrace();
                        }
                    } catch (Exception e5) {
                        e = e5;
                    }
                } else {
                    fieldArr = declaredFields;
                    i = length;
                }
                i2++;
                declaredFields = fieldArr;
                length = i;
            }
        }

        private static void initView(Object obj, Class<? extends Object> cls, View view) {
            for (Field field : cls.getDeclaredFields()) {
                Annotations.GT_View gT_View = (Annotations.GT_View) field.getAnnotation(Annotations.GT_View.class);
                if (gT_View != null) {
                    try {
                        View viewFindViewById = view.findViewById(gT_View.value());
                        field.setAccessible(true);
                        field.set(obj, viewFindViewById);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }

        private static void initClick(Object obj, Class<? extends Object> cls, View view) {
            Method[] methodArr;
            int i;
            Method[] methods = cls.getMethods();
            int length = methods.length;
            char c = 0;
            int i2 = 0;
            while (i2 < length) {
                Method method = methods[i2];
                Annotation[] annotations = method.getAnnotations();
                int length2 = annotations.length;
                int i3 = 0;
                while (i3 < length2) {
                    Annotation annotation = annotations[i3];
                    Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
                    Annotations.OnClickEvent onClickEvent = (Annotations.OnClickEvent) clsAnnotationType.getAnnotation(Annotations.OnClickEvent.class);
                    if (onClickEvent != null) {
                        try {
                            int[] iArr = (int[]) clsAnnotationType.getDeclaredMethod("value", null).invoke(annotation, null);
                            Class<?> clsListenerType = onClickEvent.listenerType();
                            String strListenerSetter = onClickEvent.listenerSetter();
                            String strMethodName = onClickEvent.methodName();
                            try {
                                MyInvocationHandler myInvocationHandler = new MyInvocationHandler(obj);
                                myInvocationHandler.setMethodMap(strMethodName, method);
                                ClassLoader classLoader = clsListenerType.getClassLoader();
                                Class[] clsArr = new Class[1];
                                clsArr[c] = clsListenerType;
                                Object objNewProxyInstance = Proxy.newProxyInstance(classLoader, clsArr, myInvocationHandler);
                                int length3 = iArr.length;
                                int i4 = 0;
                                while (i4 < length3) {
                                    try {
                                        View viewFindViewById = view.findViewById(iArr[i4]);
                                        int[] iArr2 = iArr;
                                        Class<?> cls2 = viewFindViewById.getClass();
                                        methodArr = methods;
                                        i = length;
                                        try {
                                            Class<?>[] clsArr2 = new Class[1];
                                            try {
                                                clsArr2[0] = clsListenerType;
                                                cls2.getMethod(strListenerSetter, clsArr2).invoke(viewFindViewById, objNewProxyInstance);
                                                i4++;
                                                length = i;
                                                iArr = iArr2;
                                                methods = methodArr;
                                            } catch (Exception e) {
                                                e = e;
                                                e.printStackTrace();
                                                i3++;
                                                length = i;
                                                methods = methodArr;
                                                c = 0;
                                            }
                                        } catch (Exception e2) {
                                            e = e2;
                                            e.printStackTrace();
                                            i3++;
                                            length = i;
                                            methods = methodArr;
                                            c = 0;
                                        }
                                    } catch (Exception e3) {
                                        e = e3;
                                        methodArr = methods;
                                        i = length;
                                        e.printStackTrace();
                                        i3++;
                                        length = i;
                                        methods = methodArr;
                                        c = 0;
                                    }
                                }
                            } catch (Exception e4) {
                                e = e4;
                                methodArr = methods;
                                i = length;
                                e.printStackTrace();
                                i3++;
                                length = i;
                                methods = methodArr;
                                c = 0;
                            }
                        } catch (Exception e5) {
                            e = e5;
                        }
                    }
                    methodArr = methods;
                    i = length;
                    i3++;
                    length = i;
                    methods = methodArr;
                    c = 0;
                }
                i2++;
                c = 0;
            }
        }

        private static void initAnimation(Object obj, Class<? extends Object> cls, View view) {
            for (Field field : cls.getDeclaredFields()) {
                Annotations.GT_Res.GT_Animation gT_Animation = (Annotations.GT_Res.GT_Animation) field.getAnnotation(Annotations.GT_Res.GT_Animation.class);
                if (gT_Animation != null) {
                    int iValue = gT_Animation.value();
                    try {
                        Context context = view.getContext();
                        if (context != null) {
                            Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, iValue);
                            field.setAccessible(true);
                            field.set(obj, animationLoadAnimation);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }

        private static void initDimen(Object obj, Class<? extends Object> cls, View view) {
            for (Field field : cls.getDeclaredFields()) {
                Annotations.GT_Res.GT_Dimen gT_Dimen = (Annotations.GT_Res.GT_Dimen) field.getAnnotation(Annotations.GT_Res.GT_Dimen.class);
                if (gT_Dimen != null) {
                    try {
                        float dimension = view.getResources().getDimension(gT_Dimen.value());
                        field.setAccessible(true);
                        field.set(obj, Float.valueOf(dimension));
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }

        private static void initDrawable(Object obj, Class<? extends Object> cls, View view) {
            for (Field field : cls.getDeclaredFields()) {
                Annotations.GT_Res.GT_Drawable gT_Drawable = (Annotations.GT_Res.GT_Drawable) field.getAnnotation(Annotations.GT_Res.GT_Drawable.class);
                if (gT_Drawable != null) {
                    try {
                        Drawable drawable = view.getResources().getDrawable(gT_Drawable.value());
                        field.setAccessible(true);
                        field.set(obj, drawable);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }

        private static void initColor(Object obj, Class<? extends Object> cls, View view) {
            for (Field field : cls.getDeclaredFields()) {
                Annotations.GT_Res.GT_Color gT_Color = (Annotations.GT_Res.GT_Color) field.getAnnotation(Annotations.GT_Res.GT_Color.class);
                if (gT_Color != null) {
                    try {
                        int color = view.getResources().getColor(gT_Color.value());
                        field.setAccessible(true);
                        field.set(obj, Integer.valueOf(color));
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }

        private static void initString(Object obj, Class<? extends Object> cls, View view) {
            for (Field field : cls.getDeclaredFields()) {
                Annotations.GT_Res.GT_String gT_String = (Annotations.GT_Res.GT_String) field.getAnnotation(Annotations.GT_Res.GT_String.class);
                if (gT_String != null) {
                    try {
                        String string = view.getResources().getString(gT_String.value());
                        field.setAccessible(true);
                        field.set(obj, string);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }

        private static void initIntArray(Object obj, Class<? extends Object> cls, View view) {
            for (Field field : cls.getDeclaredFields()) {
                Annotations.GT_Res.GT_IntArray gT_IntArray = (Annotations.GT_Res.GT_IntArray) field.getAnnotation(Annotations.GT_Res.GT_IntArray.class);
                if (gT_IntArray != null) {
                    try {
                        int[] intArray = view.getResources().getIntArray(gT_IntArray.value());
                        field.setAccessible(true);
                        field.set(obj, intArray);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }

        private static void initStringArray(Object obj, Class<? extends Object> cls, View view) {
            for (Field field : cls.getDeclaredFields()) {
                Annotations.GT_Res.GT_StringArray gT_StringArray = (Annotations.GT_Res.GT_StringArray) field.getAnnotation(Annotations.GT_Res.GT_StringArray.class);
                if (gT_StringArray != null) {
                    try {
                        String[] stringArray = view.getResources().getStringArray(gT_StringArray.value());
                        field.setAccessible(true);
                        field.set(obj, stringArray);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }

        private static void initLayout(Object obj, Class<? extends Object> cls, View view) {
            for (Field field : cls.getDeclaredFields()) {
                Annotations.GT_Res.GT_Layout gT_Layout = (Annotations.GT_Res.GT_Layout) field.getAnnotation(Annotations.GT_Res.GT_Layout.class);
                if (gT_Layout != null) {
                    int iValue = gT_Layout.value();
                    try {
                        Context context = view.getContext();
                        if (context != null) {
                            View viewInflate = LayoutInflater.from(context).inflate(iValue, (ViewGroup) null);
                            field.setAccessible(true);
                            field.set(obj, viewInflate);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }

        private static void initLayout(Activity activity, Class<? extends Activity> cls) {
            for (Field field : cls.getDeclaredFields()) {
                Annotations.GT_Res.GT_Layout gT_Layout = (Annotations.GT_Res.GT_Layout) field.getAnnotation(Annotations.GT_Res.GT_Layout.class);
                if (gT_Layout != null) {
                    try {
                        View viewInflate = LayoutInflater.from(activity).inflate(gT_Layout.value(), (ViewGroup) null);
                        field.setAccessible(true);
                        field.set(activity, viewInflate);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }

        private static void initIntArray(Activity activity, Class<? extends Activity> cls) {
            for (Field field : cls.getDeclaredFields()) {
                Annotations.GT_Res.GT_IntArray gT_IntArray = (Annotations.GT_Res.GT_IntArray) field.getAnnotation(Annotations.GT_Res.GT_IntArray.class);
                if (gT_IntArray != null) {
                    try {
                        int[] intArray = activity.getResources().getIntArray(gT_IntArray.value());
                        field.setAccessible(true);
                        field.set(activity, intArray);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }

        private static void initStringArray(Activity activity, Class<? extends Activity> cls) {
            for (Field field : cls.getDeclaredFields()) {
                Annotations.GT_Res.GT_StringArray gT_StringArray = (Annotations.GT_Res.GT_StringArray) field.getAnnotation(Annotations.GT_Res.GT_StringArray.class);
                if (gT_StringArray != null) {
                    try {
                        String[] stringArray = activity.getResources().getStringArray(gT_StringArray.value());
                        field.setAccessible(true);
                        field.set(activity, stringArray);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }

        private static void initAnimation(Activity activity, Class<? extends Activity> cls) {
            for (Field field : cls.getDeclaredFields()) {
                Annotations.GT_Res.GT_Animation gT_Animation = (Annotations.GT_Res.GT_Animation) field.getAnnotation(Annotations.GT_Res.GT_Animation.class);
                if (gT_Animation != null) {
                    try {
                        Animation animationLoadAnimation = AnimationUtils.loadAnimation(activity, gT_Animation.value());
                        field.setAccessible(true);
                        field.set(activity, animationLoadAnimation);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }

        private static void initDimen(Activity activity, Class<? extends Activity> cls) {
            for (Field field : cls.getDeclaredFields()) {
                Annotations.GT_Res.GT_Dimen gT_Dimen = (Annotations.GT_Res.GT_Dimen) field.getAnnotation(Annotations.GT_Res.GT_Dimen.class);
                if (gT_Dimen != null) {
                    try {
                        float dimension = activity.getResources().getDimension(gT_Dimen.value());
                        field.setAccessible(true);
                        field.set(activity, Float.valueOf(dimension));
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }

        private static void initDrawable(Activity activity, Class<? extends Activity> cls) {
            for (Field field : cls.getDeclaredFields()) {
                Annotations.GT_Res.GT_Drawable gT_Drawable = (Annotations.GT_Res.GT_Drawable) field.getAnnotation(Annotations.GT_Res.GT_Drawable.class);
                if (gT_Drawable != null) {
                    try {
                        Drawable drawable = activity.getResources().getDrawable(gT_Drawable.value());
                        field.setAccessible(true);
                        field.set(activity, drawable);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }

        private static void initColor(Activity activity, Class<? extends Activity> cls) {
            for (Field field : cls.getDeclaredFields()) {
                Annotations.GT_Res.GT_Color gT_Color = (Annotations.GT_Res.GT_Color) field.getAnnotation(Annotations.GT_Res.GT_Color.class);
                if (gT_Color != null) {
                    try {
                        int color = activity.getResources().getColor(gT_Color.value());
                        field.setAccessible(true);
                        field.set(activity, Integer.valueOf(color));
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }

        private static void initString(Activity activity, Class<? extends Activity> cls) {
            for (Field field : cls.getDeclaredFields()) {
                Annotations.GT_Res.GT_String gT_String = (Annotations.GT_Res.GT_String) field.getAnnotation(Annotations.GT_Res.GT_String.class);
                if (gT_String != null) {
                    try {
                        String string = activity.getResources().getString(gT_String.value());
                        field.setAccessible(true);
                        field.set(activity, string);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }

        private static void functionValue(Field field, Object obj, String str, List<Object> list, int i) {
            if (str.length() == 0 || list.size() == 0) {
                return;
            }
            Class<?> cls = obj.getClass();
            Method[] methods = cls.getMethods();
            for (int length = methods.length - 1; length >= 0; length--) {
                if (methods[length].getName().equals(str)) {
                    try {
                        Method allValueTypeMethod = getAllValueTypeMethod(list.get(i), str, cls);
                        allValueTypeMethod.setAccessible(true);
                        field.setAccessible(true);
                        allValueTypeMethod.invoke(obj, list.get(i));
                    } catch (Exception unused) {
                        if (GT.getGT().getGtLogTf().booleanValue()) {
                            GT.err(GT.getLineInfo(), "注解注入失败 ！");
                        }
                    }
                }
            }
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        private static Method getAllValueTypeMethod(Object obj, String str, Class<?> cls) {
            String string = obj.getClass().toString();
            string.hashCode();
            switch (string) {
                case "class java.lang.Character":
                    try {
                        return cls.getMethod(str, Character.TYPE);
                    } catch (NoSuchMethodException unused) {
                        if (GT.getGT().getGtLogTf().booleanValue()) {
                            GT.err(GT.getLineInfo(), "注解 赋值 Character 类型数据 报错");
                        }
                        break;
                    }
                    break;
                case "class java.lang.Byte":
                    try {
                        return cls.getMethod(str, Byte.TYPE);
                    } catch (NoSuchMethodException unused2) {
                        if (GT.getGT().getGtLogTf().booleanValue()) {
                            GT.err(GT.getLineInfo(), "注解 赋值 byte 类型数据 报错");
                        }
                        break;
                    }
                    break;
                case "class java.lang.Long":
                    try {
                        return cls.getMethod(str, Long.TYPE);
                    } catch (NoSuchMethodException unused3) {
                        if (GT.getGT().getGtLogTf().booleanValue()) {
                            GT.err(GT.getLineInfo(), "注解 赋值 Long 类型数据 报错");
                        }
                        break;
                    }
                    break;
                case "class java.lang.Integer":
                    try {
                        return cls.getMethod(str, Integer.TYPE);
                    } catch (NoSuchMethodException unused4) {
                        if (GT.getGT().getGtLogTf().booleanValue()) {
                            GT.err(GT.getLineInfo(), "注解 赋值 int 类型数据 报错");
                        }
                        break;
                    }
                    break;
                case "class java.lang.Double":
                    try {
                        return cls.getMethod(str, Double.TYPE);
                    } catch (NoSuchMethodException unused5) {
                        if (GT.getGT().getGtLogTf().booleanValue()) {
                            GT.err(GT.getLineInfo(), "注解 赋值 Double 类型数据 报错");
                        }
                        break;
                    }
                    break;
                case "class java.lang.Float":
                    try {
                        return cls.getMethod(str, Float.TYPE);
                    } catch (NoSuchMethodException unused6) {
                        if (GT.getGT().getGtLogTf().booleanValue()) {
                            GT.err(GT.getLineInfo(), "注解 赋值 Float 类型数据 报错");
                        }
                        break;
                    }
                    break;
                case "class java.lang.Short":
                    try {
                        return cls.getMethod(str, Short.TYPE);
                    } catch (NoSuchMethodException unused7) {
                        if (GT.getGT().getGtLogTf().booleanValue()) {
                            GT.err(GT.getLineInfo(), "注解 赋值 Short 类型数据 报错");
                        }
                        break;
                    }
                    break;
                case "class java.lang.String":
                    try {
                        return cls.getMethod(str, String.class);
                    } catch (NoSuchMethodException unused8) {
                        if (GT.getGT().getGtLogTf().booleanValue()) {
                            GT.err(GT.getLineInfo(), "注解 赋值 String 类型数据 报错");
                        }
                        break;
                    }
                    break;
                case "class java.lang.Boolean":
                    try {
                        return cls.getMethod(str, Boolean.TYPE);
                    } catch (NoSuchMethodException unused9) {
                        if (GT.getGT().getGtLogTf().booleanValue()) {
                            GT.err(GT.getLineInfo(), "注解 赋值 Boolean 类型数据 报错");
                        }
                        break;
                    }
                    break;
                default:
                    return null;
            }
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        private static void valueType(String str, List<Object> list, Annotations.GT_Object gT_Object, int i) {
            str.hashCode();
            byte b = -1;
            switch (str.hashCode()) {
                case -1808118735:
                    if (str.equals(Annotations.GT_Object.TYPE.STRING)) {
                        b = 0;
                    }
                    break;
                case -1325958191:
                    if (str.equals(Annotations.GT_Object.TYPE.DOUBLE)) {
                        b = 1;
                    }
                    break;
                case -1271649897:
                    if (str.equals(Annotations.GT_Object.TYPE.FLOATS)) {
                        b = 2;
                    }
                    break;
                case -903148681:
                    if (str.equals(Annotations.GT_Object.TYPE.SHORTS)) {
                        b = 3;
                    }
                    break;
                case -217105822:
                    if (str.equals(Annotations.GT_Object.TYPE.STRINGS)) {
                        b = 4;
                    }
                    break;
                case 104431:
                    if (str.equals(Annotations.GT_Object.TYPE.INT)) {
                        b = 5;
                    }
                    break;
                case 3039496:
                    if (str.equals(Annotations.GT_Object.TYPE.BYTE)) {
                        b = 6;
                    }
                    break;
                case 3052374:
                    if (str.equals(Annotations.GT_Object.TYPE.CHAR)) {
                        b = 7;
                    }
                    break;
                case 3237476:
                    if (str.equals(Annotations.GT_Object.TYPE.INTS)) {
                        b = 8;
                    }
                    break;
                case 3327612:
                    if (str.equals(Annotations.GT_Object.TYPE.LONG)) {
                        b = 9;
                    }
                    break;
                case 64711720:
                    if (str.equals("boolean")) {
                        b = 10;
                    }
                    break;
                case 94224491:
                    if (str.equals(Annotations.GT_Object.TYPE.BYTES)) {
                        b = 11;
                    }
                    break;
                case 94623709:
                    if (str.equals(Annotations.GT_Object.TYPE.CHARS)) {
                        b = 12;
                    }
                    break;
                case 97526364:
                    if (str.equals("float")) {
                        b = 13;
                    }
                    break;
                case 103156087:
                    if (str.equals(Annotations.GT_Object.TYPE.LONGS)) {
                        b = 14;
                    }
                    break;
                case 109413500:
                    if (str.equals(Annotations.GT_Object.TYPE.SHORT)) {
                        b = Ascii.SI;
                    }
                    break;
                case 1844969154:
                    if (str.equals(Annotations.GT_Object.TYPE.DOUBLES)) {
                        b = Ascii.DLE;
                    }
                    break;
                case 2006063435:
                    if (str.equals(Annotations.GT_Object.TYPE.BOOLEANS)) {
                        b = 17;
                    }
                    break;
            }
            switch (b) {
                case 0:
                    list.add(gT_Object.valueString());
                    break;
                case 1:
                    list.add(Double.valueOf(gT_Object.valueDouble()));
                    break;
                case 2:
                    list.add(Float.valueOf(gT_Object.valueFloats()[i]));
                    break;
                case 3:
                    list.add(Short.valueOf(gT_Object.valueShorts()[i]));
                    break;
                case 4:
                    list.add(gT_Object.valueStrings()[i]);
                    break;
                case 5:
                    list.add(Integer.valueOf(gT_Object.valueInt()));
                    break;
                case 6:
                    list.add(Byte.valueOf(gT_Object.valueByte()));
                    break;
                case 7:
                    list.add(Character.valueOf(gT_Object.valueChar()));
                    break;
                case 8:
                    list.add(Integer.valueOf(gT_Object.valueInts()[i]));
                    break;
                case 9:
                    list.add(Long.valueOf(gT_Object.valueLong()));
                    break;
                case 10:
                    list.add(Boolean.valueOf(gT_Object.valueBoolean()));
                    break;
                case 11:
                    for (byte b2 : gT_Object.valueBytes()) {
                        list.add(Byte.valueOf(b2));
                    }
                    break;
                case 12:
                    list.add(Character.valueOf(gT_Object.valueChars()[i]));
                    break;
                case 13:
                    list.add(Float.valueOf(gT_Object.valueFloat()));
                    break;
                case 14:
                    list.add(Long.valueOf(gT_Object.valueLongs()[i]));
                    break;
                case 15:
                    list.add(Short.valueOf(gT_Object.valueShort()));
                    break;
                case 16:
                    list.add(Double.valueOf(gT_Object.valueDoubles()[i]));
                    break;
                case 17:
                    list.add(Boolean.valueOf(gT_Object.valueBooleans()[i]));
                    break;
            }
        }

        private static void initActivity(Activity activity, Class<? extends Activity> cls) {
            Annotations.GT_Activity gT_Activity = (Annotations.GT_Activity) cls.getAnnotation(Annotations.GT_Activity.class);
            if (gT_Activity != null) {
                int iValue = gT_Activity.value();
                try {
                    Method method = cls.getMethod("setContentView", Integer.TYPE);
                    method.setAccessible(true);
                    method.invoke(activity, Integer.valueOf(iValue));
                } catch (IllegalAccessException e) {
                    e.printStackTrace();
                } catch (NoSuchMethodException e2) {
                    e2.printStackTrace();
                } catch (InvocationTargetException e3) {
                    e3.printStackTrace();
                }
            }
        }

        private static void initView(Activity activity, Class<? extends Activity> cls) {
            Class<?> cls2 = activity.getClass();
            for (Field field : cls2.getDeclaredFields()) {
                Annotations.GT_View gT_View = (Annotations.GT_View) field.getAnnotation(Annotations.GT_View.class);
                if (gT_View != null) {
                    int iValue = gT_View.value();
                    try {
                        Method method = cls2.getMethod("findViewById", Integer.TYPE);
                        method.setAccessible(true);
                        field.setAccessible(true);
                        field.set(activity, method.invoke(activity, Integer.valueOf(iValue)));
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }

        private static void initClick(Activity activity, Class<? extends Activity> cls) {
            Method[] methods = cls.getMethods();
            int length = methods.length;
            char c = 0;
            int i = 0;
            while (i < length) {
                Method method = methods[i];
                Annotation[] annotations = method.getAnnotations();
                int length2 = annotations.length;
                int i2 = 0;
                while (i2 < length2) {
                    Annotation annotation = annotations[i2];
                    Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
                    Annotations.OnClickEvent onClickEvent = (Annotations.OnClickEvent) clsAnnotationType.getAnnotation(Annotations.OnClickEvent.class);
                    if (onClickEvent != null) {
                        try {
                            int[] iArr = (int[]) clsAnnotationType.getDeclaredMethod("value", null).invoke(annotation, null);
                            Class<?> clsListenerType = onClickEvent.listenerType();
                            String strListenerSetter = onClickEvent.listenerSetter();
                            String strMethodName = onClickEvent.methodName();
                            MyInvocationHandler myInvocationHandler = new MyInvocationHandler(activity);
                            myInvocationHandler.setMethodMap(strMethodName, method);
                            ClassLoader classLoader = clsListenerType.getClassLoader();
                            Class[] clsArr = new Class[1];
                            clsArr[c] = clsListenerType;
                            Object objNewProxyInstance = Proxy.newProxyInstance(classLoader, clsArr, myInvocationHandler);
                            int length3 = iArr.length;
                            int i3 = 0;
                            while (i3 < length3) {
                                View viewFindViewById = activity.findViewById(iArr[i3]);
                                int[] iArr2 = iArr;
                                Class<?> cls2 = viewFindViewById.getClass();
                                Class<?>[] clsArr2 = new Class[1];
                                try {
                                    clsArr2[0] = clsListenerType;
                                    cls2.getMethod(strListenerSetter, clsArr2).invoke(viewFindViewById, objNewProxyInstance);
                                    i3++;
                                    activity = activity;
                                    iArr = iArr2;
                                } catch (Exception e) {
                                    e = e;
                                    e.printStackTrace();
                                    i2++;
                                    activity = activity;
                                    c = 0;
                                }
                            }
                        } catch (Exception e2) {
                            e = e2;
                        }
                    }
                    i2++;
                    activity = activity;
                    c = 0;
                }
                i++;
                c = 0;
            }
        }

        private static class MyInvocationHandler implements InvocationHandler {
            private Map<String, Method> methodMap = new HashMap(1);
            private Object object;

            public MyInvocationHandler(Object obj) {
                this.object = obj;
            }

            public void setMethodMap(String str, Method method) {
                this.methodMap.put(str, method);
            }

            @Override // java.lang.reflect.InvocationHandler
            public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
                if (this.object == null) {
                    return null;
                }
                Method method2 = this.methodMap.get(method.getName());
                if (method2 != null) {
                    return method2.invoke(this.object, objArr);
                }
                return null;
            }
        }

        public AnnotationAssist(Object obj, Object obj2) {
            if (GT.GT_LOG_TF) {
                GT.log("obj:" + obj);
                GT.log("annotation:" + obj2);
            }
            Object objClassToObject = classToObject(obj);
            Annotation[] annotations = objClassToObject.getClass().getAnnotations();
            if (GT.GT_LOG_TF) {
                GT.log("---------------该类有所的注解---------------------");
            }
            for (Annotation annotation : annotations) {
                if (GT.GT_LOG_TF) {
                    GT.log(annotation);
                }
            }
            if (GT.GT_LOG_TF) {
                GT.log("-------------------close--------------------------");
            }
            Annotation[] declaredAnnotations = objClassToObject.getClass().getDeclaredAnnotations();
            if (GT.GT_LOG_TF) {
                GT.log("被声明式注解标识过:" + declaredAnnotations);
            }
            if (obj2 != null) {
                Annotation annotation2 = objClassToObject.getClass().getAnnotation((Class) obj2);
                if (GT.GT_LOG_TF) {
                    GT.log("该类被 [" + annotation2 + "] 注解过");
                }
            }
        }

        private Object classToObject(Object obj) {
            String str = obj.toString().split(" ")[1];
            Class<?> cls = getClass();
            try {
                cls = Class.forName(str);
            } catch (ClassNotFoundException e) {
                e.printStackTrace();
            }
            try {
                return cls.newInstance();
            } catch (IllegalAccessException e2) {
                e2.printStackTrace();
                return obj;
            } catch (InstantiationException e3) {
                e3.printStackTrace();
                return obj;
            }
        }
    }

    public static class Thread {
        public static GTAsyncTask asyncTask(GTAsyncTask gTAsyncTask) {
            return gTAsyncTask;
        }

        public static void runAndroid(Runnable runnable) {
            HttpUtils.runOnUiThread(runnable);
        }

        public static void runAndroid(View view, Runnable runnable) {
            view.post(runnable);
        }

        public static void runAndroid(Activity activity, Runnable runnable) {
            activity.runOnUiThread(runnable);
        }

        public static void runJava(Runnable runnable) {
            new java.lang.Thread(runnable).start();
        }

        public static void sleep(long j) {
            try {
                java.lang.Thread.sleep(j);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        public static Timer Timer(long j, long j2, TimerTask timerTask) {
            Timer timer = new Timer();
            timer.schedule(timerTask, j, j2);
            return timer;
        }

        public static Timer Timer(TimerTask timerTask) {
            Timer timer = new Timer();
            timer.schedule(timerTask, 0L, 1L);
            return timer;
        }

        public static class GT_Timer {
            private Timer timer = new Timer();
            private TimerTask timerTask;

            public GT_Timer(TimerTask timerTask) {
                this.timerTask = timerTask;
            }

            public GT_Timer start(long j, long j2) {
                TimerTask timerTask;
                Timer timer = this.timer;
                if (timer != null && (timerTask = this.timerTask) != null) {
                    timer.schedule(timerTask, j, j2);
                }
                return this;
            }

            public GT_Timer start() {
                TimerTask timerTask;
                Timer timer = this.timer;
                if (timer != null && (timerTask = this.timerTask) != null) {
                    timer.schedule(timerTask, 0L, 1L);
                }
                return this;
            }

            public void close() {
                Timer timer = this.timer;
                if (timer != null) {
                    timer.cancel();
                    this.timer = null;
                    this.timerTask = null;
                }
            }
        }

        public static GTAsyncTask asyncTask(boolean z, GTAsyncTask gTAsyncTask) {
            if (z) {
                gTAsyncTask.execute(new Object[0]);
            }
            return gTAsyncTask;
        }

        public static class AsyncTask {
            private GTAsyncTask gtAsyncTask;

            public GTAsyncTask getGtAsyncTask() {
                return this.gtAsyncTask;
            }

            public AsyncTask(GTAsyncTask gTAsyncTask) {
                this.gtAsyncTask = gTAsyncTask;
            }

            public void start() {
                GTAsyncTask gTAsyncTask = this.gtAsyncTask;
                if (gTAsyncTask != null) {
                    try {
                        gTAsyncTask.execute(new Object[0]);
                    } catch (IllegalStateException unused) {
                        if (GT.GT_LOG_TF) {
                            GT.log(GT.getLineInfo(), "无法执行任务:任务已在运行。");
                        }
                    }
                }
            }

            public void close() {
                GTAsyncTask gTAsyncTask = this.gtAsyncTask;
                if (gTAsyncTask != null) {
                    gTAsyncTask.cancel(true);
                    this.gtAsyncTask = null;
                }
            }
        }

        public static abstract class GTAsyncTask extends android.os.AsyncTask<Object, Object, Object> {
            @Override // android.os.AsyncTask
            protected Object doInBackground(Object... objArr) {
                return null;
            }

            @Override // android.os.AsyncTask
            protected void onPreExecute() {
                super.onPreExecute();
            }

            @Override // android.os.AsyncTask
            protected void onProgressUpdate(Object... objArr) {
                super.onProgressUpdate(objArr);
            }

            @Override // android.os.AsyncTask
            protected void onPostExecute(Object obj) {
                super.onPostExecute(obj);
            }
        }
    }

    public static class GT_Random {
        private Random random = new Random();

        public int getInt() {
            return (this.random.nextInt(Integer.MAX_VALUE) % 0) - Integer.MIN_VALUE;
        }

        public int getInt(int i, int i2) {
            return (this.random.nextInt(i2) % ((i2 - i) + 1)) + i;
        }
    }
}
