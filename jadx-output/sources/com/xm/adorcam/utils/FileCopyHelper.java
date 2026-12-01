package com.xm.adorcam.utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public class FileCopyHelper {
    private boolean isCopyState = false;
    private FileInputStream mFileInputStream;
    private FileOutputStream mFileOutputStream;

    public FileCopyHelper(String str, String str2) {
        copyFile(str, str2);
    }

    public FileCopyHelper(File file, File file2) {
        copyFile(file, file2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean copyFile(String str, String str2) {
        try {
            File file = new File(str);
            if (!file.exists()) {
                AppLog.log("copyFile:  oldFile not exist.");
                return false;
            }
            if (!file.isFile()) {
                AppLog.log("copyFile:  oldFile not file.");
                return false;
            }
            if (!file.canRead()) {
                AppLog.log("copyFile:  oldFile cannot read.");
                return false;
            }
            AppLog.log("copyFile:  oldPath$Name = " + str + ", newPath$Name = " + str2);
            this.isCopyState = true;
            this.mFileInputStream = new FileInputStream(str);
            this.mFileOutputStream = new FileOutputStream(str2);
            byte[] bArr = new byte[1024];
            while (true) {
                int i = this.mFileInputStream.read(bArr);
                if (-1 == i) {
                    break;
                }
                this.mFileOutputStream.write(bArr, 0, i);
            }
            this.isCopyState = false;
            return true;
        } catch (Exception e) {
            AppLog.log("copyFile: " + e.toString());
            this.isCopyState = false;
            return false;
        } finally {
            AppLog.log("copyFile: finally");
            try {
                this.mFileInputStream.close();
                this.mFileOutputStream.flush();
                this.mFileOutputStream.close();
                this.mFileInputStream = null;
                this.mFileOutputStream = null;
                this.isCopyState = false;
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean copyFile(File file, File file2) {
        try {
            if (!file.exists()) {
                AppLog.log("copyFile:  oldFile not exist.");
                return false;
            }
            if (!file.isFile()) {
                AppLog.log("copyFile:  oldFile not file.");
                return false;
            }
            if (!file.canRead()) {
                AppLog.log("copyFile:  oldFile cannot read.");
                return false;
            }
            AppLog.log("copyFile:  \noldFile = " + file + "\nnewFile = " + file2);
            this.isCopyState = true;
            this.mFileInputStream = new FileInputStream(file);
            this.mFileOutputStream = new FileOutputStream(file2);
            byte[] bArr = new byte[1024];
            while (true) {
                int i = this.mFileInputStream.read(bArr);
                if (-1 == i) {
                    break;
                }
                this.mFileOutputStream.write(bArr, 0, i);
            }
            this.isCopyState = false;
            return true;
        } catch (Exception e) {
            AppLog.log("copyFile: " + e.toString());
            this.isCopyState = false;
            return false;
        } finally {
            AppLog.log("copyFile: finally");
            try {
                this.mFileInputStream.close();
                this.mFileOutputStream.flush();
                this.mFileOutputStream.close();
                this.mFileInputStream = null;
                this.mFileOutputStream = null;
                this.isCopyState = false;
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        }
    }

    public void stopCopyFile() {
        FileInputStream fileInputStream = this.mFileInputStream;
        if (fileInputStream == null || this.mFileOutputStream == null || !this.isCopyState) {
            return;
        }
        try {
            fileInputStream.close();
            this.mFileOutputStream.flush();
            this.mFileOutputStream.close();
            this.mFileInputStream = null;
            this.mFileOutputStream = null;
            this.isCopyState = false;
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
