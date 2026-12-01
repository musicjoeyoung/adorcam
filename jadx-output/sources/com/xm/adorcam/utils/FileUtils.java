package com.xm.adorcam.utils;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.MimeTypeMap;
import androidx.core.content.FileProvider;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.xm.sdk.log.XMLog;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public class FileUtils {
    public static final String DIR_IMAGE = "Image";
    public static final String DIR_VIDEO = "Video";
    private static String Folder_Down = "/download";
    private static String Folder_Event = "/event";
    private static String Folder_Lastpicture = "/lastPicture";
    public static String Folder_Path = "/Adorcam";
    public static String Folder_Path_PIC = "/AdorcamPicDir";
    private static String Folder_Record = "/record";
    private static String Folder_Record_Video = "/AdorcamVideoDir/";
    private static String Folder_Screenshot = "/screenshot";
    private static String Folder_Share = "/share";
    public static String Folder_TempImage = "/tempImage";
    public static String Folder_format = "/tempImage/format";
    public static final String IMAGE_TYPE = "image/*";
    private static final String TAG = "FileUtils";
    public static final String VIDEOS_TYPE = "video/*";
    public static final String VIDEO_TYPE = "video/mp4";
    private static MediaScannerConnection mScanner;

    public static String getAppPath(Context context) {
        if (Build.VERSION.SDK_INT < 29) {
            if (Environment.getExternalStorageState().equals("mounted")) {
                String str = Environment.getExternalStorageDirectory().toString() + Folder_Path;
                File file = new File(str);
                if (!file.exists()) {
                    file.mkdirs();
                }
                return str;
            }
            return "";
        }
        File externalFilesDir = context.getExternalFilesDir(Folder_Path);
        if (!externalFilesDir.exists()) {
            externalFilesDir.mkdirs();
        }
        return externalFilesDir.getAbsolutePath();
    }

    public static String getTempImagePath(Context context) {
        if (Build.VERSION.SDK_INT < 29) {
            if (Environment.getExternalStorageState().equals("mounted")) {
                String str = Environment.getExternalStorageDirectory().toString() + Folder_Path + Folder_TempImage;
                File file = new File(str);
                if (!file.exists()) {
                    file.mkdirs();
                }
                return str;
            }
            return "";
        }
        File externalFilesDir = context.getExternalFilesDir(Folder_Path + Folder_TempImage);
        if (!externalFilesDir.exists()) {
            externalFilesDir.mkdirs();
        }
        return externalFilesDir.getAbsolutePath();
    }

    public static String getLastpicturePath(Context context) {
        if (Build.VERSION.SDK_INT < 29) {
            if (!Environment.getExternalStorageState().equals("mounted")) {
                return "";
            }
            String str = Environment.getExternalStorageDirectory().toString() + Folder_Path + Folder_Lastpicture;
            File file = new File(str);
            if (!file.exists()) {
                file.mkdirs();
            }
            return str;
        }
        File externalFilesDir = context.getExternalFilesDir(Folder_Path + Folder_Lastpicture);
        if (externalFilesDir == null) {
            return "";
        }
        if (!externalFilesDir.exists()) {
            externalFilesDir.mkdirs();
        }
        return externalFilesDir.getAbsolutePath();
    }

    public static String getRecordPath(Context context) {
        if (Build.VERSION.SDK_INT < 29) {
            if (Environment.getExternalStorageState().equals("mounted")) {
                String str = Environment.getExternalStorageDirectory().toString() + Folder_Record_Video;
                File file = new File(str);
                if (!file.exists()) {
                    XMLog.log(2, "------>创建目录");
                    file.mkdirs();
                } else {
                    XMLog.log(2, "------>存在了");
                }
                return str;
            }
            return "";
        }
        File externalFilesDir = context.getExternalFilesDir(Folder_Record_Video);
        if (!externalFilesDir.exists()) {
            externalFilesDir.mkdirs();
        }
        return externalFilesDir.getAbsolutePath();
    }

    public static String getScreenshotPath(Context context) {
        if (Build.VERSION.SDK_INT < 29) {
            if (!Environment.getExternalStorageState().equals("mounted")) {
                return "";
            }
            String str = Environment.getExternalStorageDirectory().toString() + Folder_Path_PIC + "/";
            File file = new File(str);
            if (!file.exists()) {
                XMLog.log(2, "------>创建目录");
                file.mkdirs();
            }
            return str;
        }
        File externalFilesDir = context.getExternalFilesDir(Folder_Path_PIC + "/");
        if (externalFilesDir == null) {
            return "";
        }
        if (!externalFilesDir.exists()) {
            externalFilesDir.mkdirs();
        }
        return externalFilesDir.getAbsolutePath();
    }

    public static boolean deleteDir(File file) {
        if (file.isDirectory()) {
            for (String str : file.list()) {
                if (!deleteDir(new File(file, str))) {
                    return false;
                }
            }
        }
        return file.delete();
    }

    public static boolean deleteFile(File file) {
        if (file != null) {
            return file.delete();
        }
        return false;
    }

    public static void deleteCacheAllFile(File file) {
        String str = TAG;
        Log.i(str, "delete file path=" + file.getAbsolutePath());
        if (file.exists()) {
            if (file.isFile()) {
                file.delete();
            } else if (file.isDirectory()) {
                for (File file2 : file.listFiles()) {
                    deleteFile(file2);
                }
            }
            file.delete();
            return;
        }
        Log.e(str, "delete file no exists " + file.getAbsolutePath());
    }

    public static boolean shareFile(Context context, String str, String str2) {
        Uri uriFromFile;
        File file = new File(str);
        if (!file.exists()) {
            return false;
        }
        Intent intent = new Intent("android.intent.action.SEND");
        if (Build.VERSION.SDK_INT >= 24) {
            uriFromFile = FileProvider.getUriForFile(context, "com.xm.adorcam.fileProvider", file);
        } else {
            uriFromFile = Uri.fromFile(file);
        }
        intent.putExtra("android.intent.extra.STREAM", uriFromFile);
        intent.setType(str2);
        context.startActivity(Intent.createChooser(intent, "分享"));
        return true;
    }

    public static File getCacheDirectory(Context context, String str, String str2) {
        return new File(getCacheDirectory(context, str) + File.separator + str2);
    }

    public static File getCacheDirectory(Context context, String str) {
        File externalCacheDirectory = getExternalCacheDirectory(context, str);
        if (externalCacheDirectory == null) {
            externalCacheDirectory = getInternalCacheDirectory(context, str);
        }
        if (externalCacheDirectory == null) {
            Log.e("getCacheDirectory", "getCacheDirectory fail ,the reason is mobile phone unknown exception !");
        } else if (!externalCacheDirectory.exists() && !externalCacheDirectory.mkdirs()) {
            Log.e("getCacheDirectory", "getCacheDirectory fail ,the reason is make directory fail !");
        }
        return externalCacheDirectory;
    }

    private static File getExternalCacheDirectory(Context context, String str) {
        File externalFilesDir;
        AppLog.log("storageState = " + Environment.getExternalStorageState());
        if (!"mounted".equals(Environment.getExternalStorageState())) {
            return null;
        }
        if (TextUtils.isEmpty(str)) {
            externalFilesDir = context.getExternalCacheDir();
        } else {
            externalFilesDir = context.getExternalFilesDir(str);
        }
        if (externalFilesDir == null) {
            externalFilesDir = new File(Environment.getExternalStorageDirectory(), "Android/data/" + context.getPackageName() + "/cache/" + str);
        }
        if (externalFilesDir == null || externalFilesDir.exists()) {
            return externalFilesDir;
        }
        externalFilesDir.mkdirs();
        return externalFilesDir;
    }

    private static File getInternalCacheDirectory(Context context, String str) {
        File file;
        if (TextUtils.isEmpty(str)) {
            file = context.getCacheDir();
        } else {
            file = new File(context.getFilesDir(), str);
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public static File uriToFileApiQ(Uri uri, Context context) {
        File file = null;
        if (uri == null) {
            return null;
        }
        if (uri.getScheme().equals("file")) {
            return new File(uri.getPath());
        }
        if (!uri.getScheme().equals(FirebaseAnalytics.Param.CONTENT)) {
            return null;
        }
        ContentResolver contentResolver = context.getContentResolver();
        String str = (System.currentTimeMillis() + Math.round((Math.random() + 1.0d) * 1000.0d)) + "." + MimeTypeMap.getSingleton().getExtensionFromMimeType(contentResolver.getType(uri));
        try {
            InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uri);
            File file2 = new File(context.getExternalFilesDir(Environment.DIRECTORY_PICTURES).getAbsolutePath(), str);
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            copy(inputStreamOpenInputStream, fileOutputStream);
            try {
                fileOutputStream.close();
                inputStreamOpenInputStream.close();
                return file2;
            } catch (IOException e) {
                e = e;
                file = file2;
                e.printStackTrace();
                return file;
            }
        } catch (IOException e2) {
            e = e2;
        }
    }

    private static void copy(InputStream inputStream, FileOutputStream fileOutputStream) throws IOException {
        byte[] bArr = new byte[1024];
        while (true) {
            int i = inputStream.read(bArr);
            if (-1 == i) {
                return;
            } else {
                fileOutputStream.write(bArr, 0, i);
            }
        }
    }

    public static void updateMedia(Context context, final String str, final String str2) {
        if (Build.VERSION.SDK_INT >= 29) {
            saveVideo(context, str, new File(str).getName());
            return;
        }
        if (mScanner == null) {
            MediaScannerConnection mediaScannerConnection = new MediaScannerConnection(context, new MediaScannerConnection.MediaScannerConnectionClient() { // from class: com.xm.adorcam.utils.FileUtils.1
                @Override // android.media.MediaScannerConnection.MediaScannerConnectionClient
                public void onMediaScannerConnected() {
                    FileUtils.mScanner.scanFile(str, str2);
                }

                @Override // android.media.MediaScannerConnection.OnScanCompletedListener
                public void onScanCompleted(String str3, Uri uri) {
                    if (str3.equals(str)) {
                        FileUtils.mScanner.disconnect();
                        FileUtils.mScanner = null;
                    }
                }
            });
            try {
                mediaScannerConnection.connect();
            } catch (Exception e) {
                e.printStackTrace();
            }
            mScanner = mediaScannerConnection;
        }
    }

    private static void saveVideo(Context context, String str, String str2) {
        context.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", insertFileIntoMediaStore(context, str2, str)));
        AppLog.log("刷新标志 ---》 222");
    }

    private static Uri insertFileIntoMediaStore(Context context, String str, String str2) throws Throwable {
        ContentResolver contentResolver = context.getContentResolver();
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", str);
        contentValues.put("description", str);
        contentValues.put("mime_type", VIDEO_TYPE);
        if (Build.VERSION.SDK_INT >= 29) {
            contentValues.put("relative_path", "Movies/");
        }
        Uri uriInsert = contentResolver.insert(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, contentValues);
        saveFile(uriInsert, contentResolver, str2);
        return uriInsert;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x007b A[Catch: IOException -> 0x0077, TRY_LEAVE, TryCatch #2 {IOException -> 0x0077, blocks: (B:50:0x0073, B:54:0x007b), top: B:61:0x0073 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [android.net.Uri] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.io.OutputStream] */
    private static void saveFile(Uri uri, ContentResolver contentResolver, String str) throws Throwable {
        if (uri == 0) {
            return;
        }
        uri.toString();
        FileInputStream fileInputStream = null;
        try {
            try {
                try {
                    uri = contentResolver.openOutputStream(uri);
                    if (uri == 0) {
                        if (uri != 0) {
                            try {
                                uri.flush();
                                uri.close();
                                return;
                            } catch (IOException e) {
                                e.printStackTrace();
                                return;
                            }
                        }
                        return;
                    }
                    try {
                        File file = new File(str);
                        if (file.exists()) {
                            FileInputStream fileInputStream2 = new FileInputStream(file);
                            try {
                                byte[] bArr = new byte[1024];
                                while (true) {
                                    int i = fileInputStream2.read(bArr);
                                    if (i == -1) {
                                        break;
                                    } else {
                                        uri.write(bArr, 0, i);
                                    }
                                }
                                fileInputStream = fileInputStream2;
                            } catch (Exception e2) {
                                e = e2;
                                fileInputStream = fileInputStream2;
                                e.printStackTrace();
                                if (fileInputStream != null) {
                                    fileInputStream.close();
                                }
                                if (uri != 0) {
                                    uri.flush();
                                    uri.close();
                                    return;
                                }
                                return;
                            } catch (Throwable th) {
                                th = th;
                                fileInputStream = fileInputStream2;
                            }
                        }
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        if (uri != 0) {
                            uri.flush();
                            uri.close();
                            return;
                        }
                        return;
                    } catch (Exception e3) {
                        e = e3;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e4) {
                e = e4;
                uri = 0;
            } catch (Throwable th3) {
                th = th3;
                uri = 0;
            }
            if (fileInputStream != null) {
                try {
                    fileInputStream.close();
                    if (uri != 0) {
                        uri.flush();
                        uri.close();
                    }
                } catch (IOException e5) {
                    e5.printStackTrace();
                }
            } else if (uri != 0) {
                uri.flush();
                uri.close();
            }
            throw th;
        } catch (IOException e6) {
            e6.printStackTrace();
        }
    }

    public static void copyStringClipboard(Context context, String str, String str2) {
        if (str2 == null || context == null || str == null) {
            return;
        }
        ((ClipboardManager) context.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(str, str2));
    }
}
