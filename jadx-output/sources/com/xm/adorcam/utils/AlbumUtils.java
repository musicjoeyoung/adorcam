package com.xm.adorcam.utils;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Log;
import com.xm.adorcam.views.AlertView;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes2.dex */
public class AlbumUtils {
    public static boolean saveImageWithAndroidQ(Context context, File file, String str, String str2) throws Throwable {
        BufferedInputStream bufferedInputStream;
        ContentValues contentValues = new ContentValues();
        contentValues.put("description", "This is an image");
        contentValues.put("_display_name", str);
        contentValues.put("mime_type", "image/png");
        contentValues.put(AlertView.TITLE, "Image.png");
        contentValues.put("relative_path", "Pictures/" + str2);
        Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        ContentResolver contentResolver = context.getContentResolver();
        Uri uriInsert = contentResolver.insert(uri, contentValues);
        OutputStream outputStreamOpenOutputStream = null;
        try {
            bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            if (uriInsert != null) {
                try {
                    outputStreamOpenOutputStream = contentResolver.openOutputStream(uriInsert);
                } catch (IOException unused) {
                    if (outputStreamOpenOutputStream != null) {
                        try {
                            outputStreamOpenOutputStream.close();
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                    }
                    if (bufferedInputStream == null) {
                        return false;
                    }
                    try {
                        bufferedInputStream.close();
                        return false;
                    } catch (IOException e2) {
                        e2.printStackTrace();
                        return false;
                    }
                } catch (Throwable th) {
                    th = th;
                    if (outputStreamOpenOutputStream != null) {
                        try {
                            outputStreamOpenOutputStream.close();
                        } catch (IOException e3) {
                            e3.printStackTrace();
                        }
                    }
                    if (bufferedInputStream != null) {
                        try {
                            bufferedInputStream.close();
                            throw th;
                        } catch (IOException e4) {
                            e4.printStackTrace();
                            throw th;
                        }
                    }
                    throw th;
                }
            }
            if (outputStreamOpenOutputStream != null) {
                byte[] bArr = new byte[4096];
                while (true) {
                    int i = bufferedInputStream.read(bArr);
                    if (i == -1) {
                        break;
                    }
                    outputStreamOpenOutputStream.write(bArr, 0, i);
                }
                outputStreamOpenOutputStream.flush();
            }
            if (outputStreamOpenOutputStream != null) {
                try {
                    outputStreamOpenOutputStream.close();
                } catch (IOException e5) {
                    e5.printStackTrace();
                }
            }
            try {
                bufferedInputStream.close();
            } catch (IOException e6) {
                e6.printStackTrace();
            }
            return true;
        } catch (IOException unused2) {
            bufferedInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            bufferedInputStream = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.io.FileOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r7v0, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v14, types: [java.io.BufferedInputStream] */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.io.BufferedInputStream] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.io.BufferedInputStream] */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    public static String saveBitmap(Context context, Bitmap bitmap, String str) throws Throwable {
        ?? r7;
        ?? r8;
        ?? r0;
        OutputStream outputStreamOpenOutputStream;
        ?? file = "aaa->";
        ?? fileOutputStream = "is: ";
        ?? r3 = 0;
        r3 = 0;
        try {
            try {
                File file2 = new File(context.getExternalFilesDir(Environment.DIRECTORY_PICTURES) + "/" + context.getPackageName() + "/photo/");
                StringBuilder sb = new StringBuilder(" filePath:");
                sb.append(file2.getPath());
                sb.append(" fileAbsolutePath:");
                sb.append(file2.getAbsolutePath());
                Log.e("aaa->", sb.toString());
                if (!file2.exists()) {
                    Log.e("aaa->", "is: " + file2.mkdirs());
                }
                file = new File(file2, (String) str);
                try {
                    fileOutputStream = new FileOutputStream((File) file);
                    try {
                        bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                        fileOutputStream.flush();
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("description", "This is an image");
                        contentValues.put("_display_name", (String) str);
                        contentValues.put("mime_type", "image/png");
                        contentValues.put(AlertView.TITLE, "Image.png");
                        contentValues.put("relative_path", "Pictures/");
                        Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                        ContentResolver contentResolver = context.getContentResolver();
                        Uri uriInsert = contentResolver.insert(uri, contentValues);
                        str = new BufferedInputStream(new FileInputStream((File) file));
                        if (uriInsert != null) {
                            try {
                                outputStreamOpenOutputStream = contentResolver.openOutputStream(uriInsert);
                            } catch (Exception e) {
                                e = e;
                                outputStreamOpenOutputStream = null;
                                e.printStackTrace();
                                try {
                                    fileOutputStream.close();
                                    outputStreamOpenOutputStream.close();
                                    str.close();
                                    file.delete();
                                } catch (IOException e2) {
                                    e2.printStackTrace();
                                }
                                return null;
                            } catch (Throwable th) {
                                th = th;
                                bitmap = 0;
                                r3 = fileOutputStream;
                                r0 = file;
                                r7 = bitmap;
                                r8 = str;
                                try {
                                    r3.close();
                                    r7.close();
                                    r8.close();
                                    r0.delete();
                                } catch (IOException e3) {
                                    e3.printStackTrace();
                                }
                                throw th;
                            }
                        } else {
                            outputStreamOpenOutputStream = null;
                        }
                        if (outputStreamOpenOutputStream != null) {
                            try {
                                byte[] bArr = new byte[4096];
                                while (true) {
                                    int i = str.read(bArr);
                                    if (i == -1) {
                                        break;
                                    }
                                    outputStreamOpenOutputStream.write(bArr, 0, i);
                                }
                                outputStreamOpenOutputStream.flush();
                            } catch (Exception e4) {
                                e = e4;
                                e.printStackTrace();
                                fileOutputStream.close();
                                outputStreamOpenOutputStream.close();
                                str.close();
                                file.delete();
                                return null;
                            }
                        }
                        context.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.fromFile(file)));
                        String path = file.getPath();
                        try {
                            fileOutputStream.close();
                            outputStreamOpenOutputStream.close();
                            str.close();
                            file.delete();
                        } catch (IOException e5) {
                            e5.printStackTrace();
                        }
                        return path;
                    } catch (Exception e6) {
                        e = e6;
                        outputStreamOpenOutputStream = null;
                        str = 0;
                    } catch (Throwable th2) {
                        th = th2;
                        bitmap = 0;
                        str = 0;
                    }
                } catch (Exception e7) {
                    e = e7;
                    outputStreamOpenOutputStream = null;
                    str = 0;
                    fileOutputStream = 0;
                } catch (Throwable th3) {
                    th = th3;
                    r7 = 0;
                    r8 = 0;
                    r0 = file;
                    r3.close();
                    r7.close();
                    r8.close();
                    r0.delete();
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Exception e8) {
            e = e8;
            outputStreamOpenOutputStream = null;
            str = 0;
            file = 0;
            fileOutputStream = 0;
        } catch (Throwable th5) {
            th = th5;
            r7 = 0;
            r8 = 0;
            r0 = 0;
        }
    }
}
