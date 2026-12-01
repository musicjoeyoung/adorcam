package com.xm.adorcam.utils;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import com.xm.adorcam.views.AlertView;
import com.yuv.display.MyBitmapFactory;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes2.dex */
public class ImageUtils {
    public static boolean viewCaptureClick(String str, int[] iArr, int i, int i2, int i3) {
        BufferedOutputStream bufferedOutputStream = null;
        try {
            Bitmap bitmapCreateMyBitmap = MyBitmapFactory.createMyBitmap(iArr, i, i2);
            BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(new File(str)));
            try {
                bitmapCreateMyBitmap.compress(Bitmap.CompressFormat.JPEG, i3, bufferedOutputStream2);
                bufferedOutputStream2.flush();
                bufferedOutputStream2.close();
                bitmapCreateMyBitmap.recycle();
                return true;
            } catch (Exception e) {
                e = e;
                bufferedOutputStream = bufferedOutputStream2;
                e.printStackTrace();
                if (bufferedOutputStream == null) {
                    return false;
                }
                try {
                    bufferedOutputStream.close();
                    return false;
                } catch (IOException e2) {
                    e2.printStackTrace();
                    return false;
                }
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    public static boolean viewCaptureClick(Context context, Bitmap bitmap, String str) {
        if (context == null || bitmap == null || str == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT < 29) {
            return saveImageToGallery(context, bitmap, str);
        }
        return saveImageToGallery2(context, bitmap, str, "image/jpeg");
    }

    public static void saveVideo(Context context, String str, String str2) {
        context.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", insertFileIntoMediaStore(context, str2, str)));
        AppLog.log("刷新标志 ---》 222");
    }

    private static Uri insertFileIntoMediaStore(Context context, String str, String str2) throws Throwable {
        ContentResolver contentResolver = context.getContentResolver();
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", str);
        contentValues.put("description", str);
        contentValues.put("mime_type", FileUtils.VIDEO_TYPE);
        if (Build.VERSION.SDK_INT >= 29) {
            contentValues.put("relative_path", "Movies/");
        }
        Uri uriInsert = contentResolver.insert(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, contentValues);
        saveFile(context, uriInsert, contentResolver, str2);
        return uriInsert;
    }

    private static Uri insertFileIntoMediaStoreImage(Context context, String str, String str2) throws Throwable {
        if (Build.VERSION.SDK_INT < 29) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long lValueOf = Long.valueOf(jCurrentTimeMillis);
        ContentValues contentValues = new ContentValues();
        contentValues.put("relative_path", "Pictures/");
        contentValues.put("_display_name", str);
        contentValues.put("mime_type", "image/jpeg");
        lValueOf.getClass();
        long j = jCurrentTimeMillis / 1000;
        contentValues.put("date_added", Long.valueOf(j));
        lValueOf.getClass();
        contentValues.put("date_modified", Long.valueOf(j));
        lValueOf.getClass();
        contentValues.put("date_expires", Long.valueOf((jCurrentTimeMillis + 86400000) / 1000));
        contentValues.put("is_pending", (Integer) 1);
        ContentResolver contentResolver = context.getContentResolver();
        Uri uriInsert = contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
        saveFile(context, uriInsert, contentResolver, str2);
        contentValues.clear();
        contentValues.put("is_pending", (Integer) 0);
        contentValues.putNull("date_expires");
        contentResolver.update(uriInsert, contentValues, null, null);
        AppLog.log("update ---> uri");
        return uriInsert;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0081 A[Catch: IOException -> 0x007d, TRY_LEAVE, TryCatch #6 {IOException -> 0x007d, blocks: (B:50:0x0079, B:54:0x0081), top: B:64:0x0079 }] */
    private static void saveFile(Context context, Uri uri, ContentResolver contentResolver, String str) throws Throwable {
        FileInputStream fileInputStream;
        Throwable th;
        OutputStream outputStreamOpenOutputStream;
        Exception e;
        if (uri == null) {
            return;
        }
        uri.toString();
        FileInputStream fileInputStream2 = null;
        try {
            try {
                outputStreamOpenOutputStream = contentResolver.openOutputStream(uri);
                if (outputStreamOpenOutputStream == null) {
                    if (outputStreamOpenOutputStream != null) {
                        try {
                            outputStreamOpenOutputStream.flush();
                            outputStreamOpenOutputStream.close();
                            return;
                        } catch (IOException e2) {
                            e2.printStackTrace();
                            return;
                        }
                    }
                    return;
                }
                try {
                    File file = new File(str);
                    if (file.exists()) {
                        fileInputStream = new FileInputStream(file);
                        try {
                            try {
                                byte[] bArr = new byte[1024];
                                while (true) {
                                    int i = fileInputStream.read(bArr);
                                    if (i == -1) {
                                        break;
                                    } else {
                                        outputStreamOpenOutputStream.write(bArr, 0, i);
                                    }
                                    th = th;
                                    if (fileInputStream != null) {
                                        try {
                                            fileInputStream.close();
                                            if (outputStreamOpenOutputStream != null) {
                                                outputStreamOpenOutputStream.flush();
                                                outputStreamOpenOutputStream.close();
                                            }
                                        } catch (IOException e3) {
                                            e3.printStackTrace();
                                        }
                                    } else if (outputStreamOpenOutputStream != null) {
                                        outputStreamOpenOutputStream.flush();
                                        outputStreamOpenOutputStream.close();
                                    }
                                    throw th;
                                }
                                fileInputStream2 = fileInputStream;
                            } catch (Exception e4) {
                                e = e4;
                                e.printStackTrace();
                                if (fileInputStream != null) {
                                    fileInputStream.close();
                                }
                                if (outputStreamOpenOutputStream != null) {
                                    outputStreamOpenOutputStream.flush();
                                    outputStreamOpenOutputStream.close();
                                    return;
                                }
                                return;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                    if (fileInputStream2 != null) {
                        fileInputStream2.close();
                    }
                    if (outputStreamOpenOutputStream != null) {
                        outputStreamOpenOutputStream.flush();
                        outputStreamOpenOutputStream.close();
                    }
                } catch (Exception e5) {
                    fileInputStream = null;
                    e = e5;
                } catch (Throwable th3) {
                    fileInputStream = null;
                    th = th3;
                }
            } catch (IOException e6) {
                e6.printStackTrace();
            }
        } catch (Exception e7) {
            fileInputStream = null;
            e = e7;
            outputStreamOpenOutputStream = null;
        } catch (Throwable th4) {
            fileInputStream = null;
            th = th4;
            outputStreamOpenOutputStream = null;
        }
    }

    public static boolean saveImageToGallery2(Context context, Bitmap bitmap, String str, String str2) {
        if (bitmap == null) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long lValueOf = Long.valueOf(jCurrentTimeMillis);
        ContentValues contentValues = new ContentValues();
        contentValues.put("relative_path", "Pictures/");
        contentValues.put("_display_name", str);
        contentValues.put("mime_type", str2);
        lValueOf.getClass();
        long j = jCurrentTimeMillis / 1000;
        contentValues.put("date_added", Long.valueOf(j));
        lValueOf.getClass();
        contentValues.put("date_modified", Long.valueOf(j));
        lValueOf.getClass();
        contentValues.put("date_expires", Long.valueOf((jCurrentTimeMillis + 86400000) / 1000));
        contentValues.put("is_pending", (Integer) 1);
        ContentResolver contentResolver = context.getContentResolver();
        if (contentResolver != null) {
            Uri uriInsert = contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
            if (str2.equals("image/jpeg")) {
                try {
                    OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uriInsert);
                    try {
                        if (!bitmap.compress(Bitmap.CompressFormat.PNG, 100, outputStreamOpenOutputStream)) {
                            throw new IOException("Failed to compress");
                        }
                        if (outputStreamOpenOutputStream != null) {
                            outputStreamOpenOutputStream.close();
                        }
                        contentValues.clear();
                        contentValues.put("is_pending", (Integer) 0);
                        contentValues.putNull("date_expires");
                        contentResolver.update(uriInsert, contentValues, null, null);
                        return true;
                    } catch (Throwable th) {
                        if (outputStreamOpenOutputStream != null) {
                            try {
                                outputStreamOpenOutputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                } catch (IOException unused) {
                    contentResolver.delete(uriInsert, null);
                }
                contentResolver.delete(uriInsert, null);
            } else {
                str2.equals(FileUtils.VIDEO_TYPE);
            }
        }
        return false;
    }

    public static Bitmap rgbToBitmap(int[] iArr, int i, int i2) {
        return MyBitmapFactory.createMyBitmap(iArr, i, i2);
    }

    public static boolean saveImageToGallery(Context context, Bitmap bitmap, String str) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(str));
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            refreshPhone(context, str);
            return true;
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return false;
        } catch (IOException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public static void downFileSaveImages(final Context context, String str) {
        Bitmap bitmapDecodeFile;
        if (Build.VERSION.SDK_INT < 29) {
            MediaScannerConnection.scanFile(context, new String[]{str}, null, new MediaScannerConnection.OnScanCompletedListener() { // from class: com.xm.adorcam.utils.ImageUtils.1
                @Override // android.media.MediaScannerConnection.OnScanCompletedListener
                public void onScanCompleted(String str2, Uri uri) {
                    Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
                    AppLog.log(uri.getPath());
                    intent.setData(uri);
                    context.sendBroadcast(intent);
                }
            });
            return;
        }
        if (str == null) {
            return;
        }
        try {
            File file = new File(str);
            if (file.exists() && (bitmapDecodeFile = BitmapFactory.decodeFile(str)) != null) {
                saveImageToGallery2(context, bitmapDecodeFile, file.getName(), "image/jpeg");
                if (bitmapDecodeFile == null) {
                    return;
                }
                bitmapDecodeFile.recycle();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void refreshPhone(final Context context, String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            saveVideo(context, str, new File(str).getName());
        } else {
            MediaScannerConnection.scanFile(context, new String[]{str}, null, new MediaScannerConnection.OnScanCompletedListener() { // from class: com.xm.adorcam.utils.ImageUtils.2
                @Override // android.media.MediaScannerConnection.OnScanCompletedListener
                public void onScanCompleted(String str2, Uri uri) {
                    AppLog.log("scanFile");
                    Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
                    intent.setData(uri);
                    context.sendBroadcast(intent);
                }
            });
        }
    }

    public static void insertIntoMediaStore(Context context, boolean z, File file, long j) {
        Uri uri;
        ContentResolver contentResolver = context.getContentResolver();
        if (j == 0) {
            j = System.currentTimeMillis();
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put(AlertView.TITLE, file.getName());
        contentValues.put("_display_name", file.getName());
        contentValues.put("datetaken", Long.valueOf(j));
        contentValues.put("date_modified", Long.valueOf(System.currentTimeMillis()));
        contentValues.put("date_added", Long.valueOf(System.currentTimeMillis()));
        if (!z) {
            contentValues.put("orientation", (Integer) 0);
        }
        contentValues.put("_data", file.getAbsolutePath());
        contentValues.put("_size", Long.valueOf(file.length()));
        contentValues.put("mime_type", z ? getVideoMimeType(file.getAbsolutePath()) : "image/jpeg");
        if (z) {
            uri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
        } else {
            uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        }
        contentResolver.insert(uri, contentValues);
        Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
        intent.setData(Uri.fromFile(file.getAbsoluteFile()));
        context.sendBroadcast(intent);
    }

    private static String getVideoMimeType(String str) {
        String lowerCase = str.toLowerCase();
        return (lowerCase.endsWith("mp4") || lowerCase.endsWith("mpeg4") || !lowerCase.endsWith("3gp")) ? FileUtils.VIDEO_TYPE : "video/3gp";
    }
}
