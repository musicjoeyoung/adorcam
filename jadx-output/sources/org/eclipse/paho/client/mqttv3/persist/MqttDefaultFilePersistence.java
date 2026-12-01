package org.eclipse.paho.client.mqttv3.persist;

import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileInputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Vector;
import org.eclipse.paho.client.mqttv3.MqttClientPersistence;
import org.eclipse.paho.client.mqttv3.MqttPersistable;
import org.eclipse.paho.client.mqttv3.MqttPersistenceException;
import org.eclipse.paho.client.mqttv3.internal.FileLock;
import org.eclipse.paho.client.mqttv3.internal.MqttPersistentData;

/* JADX INFO: loaded from: classes2.dex */
public class MqttDefaultFilePersistence implements MqttClientPersistence {
    private static FilenameFilter FILENAME_FILTER = null;
    private static final String LOCK_FILENAME = ".lck";
    private static final String MESSAGE_BACKUP_FILE_EXTENSION = ".bup";
    private static final String MESSAGE_FILE_EXTENSION = ".msg";
    private File clientDir;
    private File dataDir;
    private FileLock fileLock;

    private static FilenameFilter getFilenameFilter() {
        if (FILENAME_FILTER == null) {
            FILENAME_FILTER = new PersistanceFileNameFilter(MESSAGE_FILE_EXTENSION);
        }
        return FILENAME_FILTER;
    }

    public MqttDefaultFilePersistence() {
        this(System.getProperty("user.dir"));
    }

    public MqttDefaultFilePersistence(String str) {
        this.clientDir = null;
        this.fileLock = null;
        this.dataDir = new File(str);
    }

    @Override // org.eclipse.paho.client.mqttv3.MqttClientPersistence
    public void open(String str, String str2) throws MqttPersistenceException {
        if (this.dataDir.exists() && !this.dataDir.isDirectory()) {
            throw new MqttPersistenceException();
        }
        if (!this.dataDir.exists() && !this.dataDir.mkdirs()) {
            throw new MqttPersistenceException();
        }
        if (!this.dataDir.canWrite()) {
            throw new MqttPersistenceException();
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (isSafeChar(cCharAt)) {
                stringBuffer.append(cCharAt);
            }
        }
        stringBuffer.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        for (int i2 = 0; i2 < str2.length(); i2++) {
            char cCharAt2 = str2.charAt(i2);
            if (isSafeChar(cCharAt2)) {
                stringBuffer.append(cCharAt2);
            }
        }
        synchronized (this) {
            if (this.clientDir == null) {
                File file = new File(this.dataDir, stringBuffer.toString());
                this.clientDir = file;
                if (!file.exists()) {
                    this.clientDir.mkdir();
                }
            }
            try {
                FileLock fileLock = this.fileLock;
                if (fileLock != null) {
                    fileLock.release();
                }
                this.fileLock = new FileLock(this.clientDir, LOCK_FILENAME);
            } catch (Exception unused) {
            }
            restoreBackups(this.clientDir);
        }
    }

    private void checkIsOpen() throws MqttPersistenceException {
        if (this.clientDir == null) {
            throw new MqttPersistenceException();
        }
    }

    @Override // org.eclipse.paho.client.mqttv3.MqttClientPersistence, java.lang.AutoCloseable
    public void close() throws MqttPersistenceException {
        synchronized (this) {
            FileLock fileLock = this.fileLock;
            if (fileLock != null) {
                fileLock.release();
            }
            if (getFiles().length == 0) {
                this.clientDir.delete();
            }
            this.clientDir = null;
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0096 */
    @Override // org.eclipse.paho.client.mqttv3.MqttClientPersistence
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void put(java.lang.String r6, org.eclipse.paho.client.mqttv3.MqttPersistable r7) throws org.eclipse.paho.client.mqttv3.MqttPersistenceException {
        /*
            r5 = this;
            r5.checkIsOpen()
            java.io.File r0 = new java.io.File
            java.io.File r1 = r5.clientDir
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = java.lang.String.valueOf(r6)
            r2.<init>(r3)
            java.lang.String r3 = ".msg"
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r0.<init>(r1, r2)
            java.io.File r1 = new java.io.File
            java.io.File r2 = r5.clientDir
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r6 = java.lang.String.valueOf(r6)
            r3.<init>(r6)
            java.lang.String r6 = ".msg.bup"
            r3.append(r6)
            java.lang.String r6 = r3.toString()
            r1.<init>(r2, r6)
            boolean r6 = r0.exists()
            if (r6 == 0) goto L47
            boolean r6 = r0.renameTo(r1)
            if (r6 != 0) goto L47
            r1.delete()
            r0.renameTo(r1)
        L47:
            java.io.FileOutputStream r6 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L96 java.io.IOException -> L98
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L96 java.io.IOException -> L98
            byte[] r2 = r7.getHeaderBytes()     // Catch: java.lang.Throwable -> L96 java.io.IOException -> L98
            int r3 = r7.getHeaderOffset()     // Catch: java.lang.Throwable -> L96 java.io.IOException -> L98
            int r4 = r7.getHeaderLength()     // Catch: java.lang.Throwable -> L96 java.io.IOException -> L98
            r6.write(r2, r3, r4)     // Catch: java.lang.Throwable -> L96 java.io.IOException -> L98
            byte[] r2 = r7.getPayloadBytes()     // Catch: java.lang.Throwable -> L96 java.io.IOException -> L98
            if (r2 == 0) goto L70
            byte[] r2 = r7.getPayloadBytes()     // Catch: java.lang.Throwable -> L96 java.io.IOException -> L98
            int r3 = r7.getPayloadOffset()     // Catch: java.lang.Throwable -> L96 java.io.IOException -> L98
            int r7 = r7.getPayloadLength()     // Catch: java.lang.Throwable -> L96 java.io.IOException -> L98
            r6.write(r2, r3, r7)     // Catch: java.lang.Throwable -> L96 java.io.IOException -> L98
        L70:
            java.io.FileDescriptor r7 = r6.getFD()     // Catch: java.lang.Throwable -> L96 java.io.IOException -> L98
            r7.sync()     // Catch: java.lang.Throwable -> L96 java.io.IOException -> L98
            r6.close()     // Catch: java.lang.Throwable -> L96 java.io.IOException -> L98
            boolean r6 = r1.exists()     // Catch: java.lang.Throwable -> L96 java.io.IOException -> L98
            if (r6 == 0) goto L83
            r1.delete()     // Catch: java.lang.Throwable -> L96 java.io.IOException -> L98
        L83:
            boolean r6 = r1.exists()
            if (r6 == 0) goto L95
            boolean r6 = r1.renameTo(r0)
            if (r6 != 0) goto L95
            r0.delete()
            r1.renameTo(r0)
        L95:
            return
        L96:
            r6 = move-exception
            goto L9f
        L98:
            r6 = move-exception
            org.eclipse.paho.client.mqttv3.MqttPersistenceException r7 = new org.eclipse.paho.client.mqttv3.MqttPersistenceException     // Catch: java.lang.Throwable -> L96
            r7.<init>(r6)     // Catch: java.lang.Throwable -> L96
            throw r7     // Catch: java.lang.Throwable -> L96
        L9f:
            boolean r7 = r1.exists()
            if (r7 == 0) goto Lb1
            boolean r7 = r1.renameTo(r0)
            if (r7 != 0) goto Lb1
            r0.delete()
            r1.renameTo(r0)
        Lb1:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.paho.client.mqttv3.persist.MqttDefaultFilePersistence.put(java.lang.String, org.eclipse.paho.client.mqttv3.MqttPersistable):void");
    }

    @Override // org.eclipse.paho.client.mqttv3.MqttClientPersistence
    public MqttPersistable get(String str) throws MqttPersistenceException {
        checkIsOpen();
        try {
            FileInputStream fileInputStream = new FileInputStream(new File(this.clientDir, String.valueOf(str) + MESSAGE_FILE_EXTENSION));
            int iAvailable = fileInputStream.available();
            byte[] bArr = new byte[iAvailable];
            for (int i = 0; i < iAvailable; i += fileInputStream.read(bArr, i, iAvailable - i)) {
            }
            fileInputStream.close();
            return new MqttPersistentData(str, bArr, 0, iAvailable, null, 0, 0);
        } catch (IOException e) {
            throw new MqttPersistenceException(e);
        }
    }

    @Override // org.eclipse.paho.client.mqttv3.MqttClientPersistence
    public void remove(String str) throws MqttPersistenceException {
        checkIsOpen();
        File file = new File(this.clientDir, String.valueOf(str) + MESSAGE_FILE_EXTENSION);
        if (file.exists()) {
            file.delete();
        }
    }

    @Override // org.eclipse.paho.client.mqttv3.MqttClientPersistence
    public Enumeration<String> keys() throws MqttPersistenceException {
        checkIsOpen();
        File[] files = getFiles();
        Vector vector = new Vector(files.length);
        for (File file : files) {
            String name = file.getName();
            vector.addElement(name.substring(0, name.length() - 4));
        }
        return vector.elements();
    }

    private File[] getFiles() throws MqttPersistenceException {
        checkIsOpen();
        File[] fileArrListFiles = this.clientDir.listFiles(getFilenameFilter());
        if (fileArrListFiles != null) {
            return fileArrListFiles;
        }
        throw new MqttPersistenceException();
    }

    private boolean isSafeChar(char c) {
        return Character.isJavaIdentifierPart(c) || c == '-';
    }

    private void restoreBackups(File file) throws MqttPersistenceException {
        File[] fileArrListFiles = file.listFiles(new PersistanceFileFilter(MESSAGE_BACKUP_FILE_EXTENSION));
        if (fileArrListFiles == null) {
            throw new MqttPersistenceException();
        }
        for (File file2 : fileArrListFiles) {
            File file3 = new File(file, file2.getName().substring(0, file2.getName().length() - 4));
            if (!file2.renameTo(file3)) {
                file3.delete();
                file2.renameTo(file3);
            }
        }
    }

    @Override // org.eclipse.paho.client.mqttv3.MqttClientPersistence
    public boolean containsKey(String str) throws MqttPersistenceException {
        checkIsOpen();
        return new File(this.clientDir, String.valueOf(str) + MESSAGE_FILE_EXTENSION).exists();
    }

    @Override // org.eclipse.paho.client.mqttv3.MqttClientPersistence
    public void clear() throws MqttPersistenceException {
        checkIsOpen();
        for (File file : getFiles()) {
            file.delete();
        }
        this.clientDir.delete();
    }
}
