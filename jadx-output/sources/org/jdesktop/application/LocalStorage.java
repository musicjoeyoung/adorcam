package org.jdesktop.application;

import android.support.v4.media.session.PlaybackStateCompat;
import com.google.firebase.ktx.BuildConfig;
import java.awt.Rectangle;
import java.beans.DefaultPersistenceDelegate;
import java.beans.ExceptionListener;
import java.beans.XMLDecoder;
import java.beans.XMLEncoder;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.jnlp.BasicService;
import javax.jnlp.FileContents;
import javax.jnlp.PersistenceService;
import javax.jnlp.ServiceManager;
import javax.jnlp.UnavailableServiceException;
import org.jdesktop.application.utils.AppHelper;
import org.jdesktop.application.utils.PlatformType;

/* JADX INFO: loaded from: classes2.dex */
public class LocalStorage extends AbstractBean {
    private static Logger f = Logger.getLogger(LocalStorage.class.getName());
    private static boolean g = false;
    private final ApplicationContext b;
    private LocalIO c = null;
    private final File d;
    private File e;

    private static class AbortExceptionListener implements ExceptionListener {
        public Exception a;

        private AbortExceptionListener() {
            this.a = null;
        }
    }

    private final class LocalFileIO extends LocalIO {
        private LocalFileIO() {
            super();
        }

        private File b(String str) throws IOException {
            if (str != null) {
                return new File(LocalStorage.this.d(), str);
            }
            throw new IOException("name is not set");
        }

        @Override // org.jdesktop.application.LocalStorage.LocalIO
        public InputStream a(String str) throws IOException {
            try {
                return new BufferedInputStream(new FileInputStream(b(str)));
            } catch (IOException e) {
                throw new IOException("couldn't open input file \"" + str + "\"", e);
            }
        }

        @Override // org.jdesktop.application.LocalStorage.LocalIO
        public OutputStream a(String str, boolean z) throws IOException {
            try {
                File fileB = b(str);
                File parentFile = fileB.getParentFile();
                if (!parentFile.isDirectory() && !parentFile.mkdirs()) {
                    throw new IOException("couldn't create directory " + parentFile);
                }
                return new BufferedOutputStream(new FileOutputStream(fileB, z));
            } catch (SecurityException e) {
                throw new IOException("could not write to entry: " + str, e);
            }
        }
    }

    private abstract class LocalIO {
        private LocalIO(LocalStorage localStorage) {
        }

        public abstract InputStream a(String str);

        public abstract OutputStream a(String str, boolean z);
    }

    private final class PersistenceServiceIO extends LocalIO {
        private BasicService a;
        private PersistenceService b;

        PersistenceServiceIO(LocalStorage localStorage) {
            super();
            try {
                this.a = (BasicService) ServiceManager.lookup("javax.jnlp.BasicService");
                this.b = (PersistenceService) ServiceManager.lookup("javax.jnlp.PersistenceService");
            } catch (UnavailableServiceException e) {
                LocalStorage.f.log(Level.SEVERE, d("ServiceManager.lookup"), e);
                this.a = null;
                this.b = null;
            }
        }

        private void b(String str) throws IOException {
            if (this.a == null || this.b == null) {
                throw new IOException(d(str));
            }
        }

        private URL c(String str) throws IOException {
            if (str == null) {
                throw new IOException("name is not set");
            }
            try {
                return new URL(this.a.getCodeBase(), str);
            } catch (MalformedURLException e) {
                throw new IOException("invalid filename \"" + str + "\"", e);
            }
        }

        private String d(String str) {
            return PersistenceServiceIO.class.getName() + " initialization failed: " + str;
        }

        @Override // org.jdesktop.application.LocalStorage.LocalIO
        public InputStream a(String str) throws IOException {
            b("openInputFile");
            try {
                return new BufferedInputStream(this.b.get(c(str)).getInputStream());
            } catch (Exception e) {
                throw new IOException("openInputFile \"" + str + "\" failed", e);
            }
        }

        @Override // org.jdesktop.application.LocalStorage.LocalIO
        public OutputStream a(String str, boolean z) throws IOException {
            FileContents fileContents;
            b("openOutputFile");
            URL urlC = c(str);
            try {
                try {
                    fileContents = this.b.get(urlC);
                } catch (FileNotFoundException unused) {
                    fileContents = this.b.create(urlC, PlaybackStateCompat.ACTION_PREPARE_FROM_URI) >= PlaybackStateCompat.ACTION_PREPARE_FROM_URI ? this.b.get(urlC) : null;
                }
                if (fileContents == null || !fileContents.canWrite()) {
                    throw new IOException("unable to create FileContents object");
                }
                return new BufferedOutputStream(fileContents.getOutputStream(!z));
            } catch (Exception e) {
                throw new IOException("openOutputFile \"" + str + "\" failed", e);
            }
        }
    }

    private static class RectanglePD extends DefaultPersistenceDelegate {
        public RectanglePD() {
            super(new String[]{"x", "y", "width", "height"});
        }
    }

    protected LocalStorage(ApplicationContext applicationContext) {
        File file = new File(BuildConfig.VERSION_NAME);
        this.d = file;
        this.e = file;
        if (applicationContext == null) {
            throw new IllegalArgumentException("null context");
        }
        this.b = applicationContext;
    }

    private String a(String str, String str2) {
        Logger logger;
        Level level;
        StringBuilder sb;
        String strA = c().h().a(str, new Object[0]);
        if (strA == null) {
            logger = f;
            level = Level.WARNING;
            sb = new StringBuilder("unspecified resource ");
        } else {
            if (strA.trim().length() != 0) {
                return strA;
            }
            logger = f;
            level = Level.WARNING;
            sb = new StringBuilder("empty resource ");
        }
        sb.append(str);
        sb.append(" using ");
        sb.append(str2);
        logger.log(level, sb.toString());
        return str2;
    }

    private void a(String str) {
        if (str == null) {
            throw new IllegalArgumentException("null fileName");
        }
    }

    private String b() {
        return a("Application.id", c().c().getSimpleName());
    }

    private synchronized LocalIO e() {
        if (this.c == null) {
            LocalIO localIOF = f();
            this.c = localIOF;
            if (localIOF == null) {
                this.c = new LocalFileIO();
            }
        }
        return this.c;
    }

    private LocalIO f() {
        try {
            boolean z = false;
            boolean z2 = false;
            for (String str : (String[]) Class.forName("javax.jnlp.ServiceManager").getMethod("getServiceNames", null).invoke(null, null)) {
                if (str.equals("javax.jnlp.BasicService")) {
                    z = true;
                } else if (str.equals("javax.jnlp.PersistenceService")) {
                    z2 = true;
                }
            }
            if (z && z2) {
                return new PersistenceServiceIO(this);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    private String g() {
        return a("Application.vendorId", "UnknownApplicationVendor");
    }

    public OutputStream a(String str, boolean z) {
        a(str);
        return e().a(str, z);
    }

    public void a(Object obj, String str) throws Throwable {
        XMLEncoder xMLEncoderD = null;
        AbortExceptionListener abortExceptionListener = new AbortExceptionListener();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            XMLEncoder xMLEncoder = new XMLEncoder(byteArrayOutputStream);
            try {
                if (!g) {
                    xMLEncoder.setPersistenceDelegate(Rectangle.class, new RectanglePD());
                    g = true;
                }
                xMLEncoder.setExceptionListener(abortExceptionListener);
                xMLEncoder.writeObject(obj);
                xMLEncoder.close();
                if (abortExceptionListener.a != null) {
                    throw new IOException("save failed \"" + str + "\"", abortExceptionListener.a);
                }
                try {
                    xMLEncoderD = d(str);
                    xMLEncoderD.write(byteArrayOutputStream.toByteArray());
                } finally {
                    if (xMLEncoderD != null) {
                        xMLEncoderD.close();
                    }
                }
            } catch (Throwable th) {
                th = th;
                xMLEncoderD = xMLEncoder;
                if (xMLEncoderD != null) {
                    xMLEncoderD.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public Object b(String str) throws Throwable {
        XMLDecoder xMLDecoder = null;
        try {
            InputStream inputStreamC = c(str);
            AbortExceptionListener abortExceptionListener = new AbortExceptionListener();
            try {
                XMLDecoder xMLDecoder2 = new XMLDecoder(inputStreamC);
                try {
                    xMLDecoder2.setExceptionListener(abortExceptionListener);
                    Object object = xMLDecoder2.readObject();
                    if (abortExceptionListener.a == null) {
                        xMLDecoder2.close();
                        return object;
                    }
                    throw new IOException("load failed \"" + str + "\"", abortExceptionListener.a);
                } catch (Throwable th) {
                    th = th;
                    xMLDecoder = xMLDecoder2;
                    if (xMLDecoder != null) {
                        xMLDecoder.close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException unused) {
            return null;
        }
    }

    public InputStream c(String str) {
        a(str);
        return e().a(str);
    }

    protected final ApplicationContext c() {
        return this.b;
    }

    public File d() {
        String property;
        File file;
        if (this.e == this.d) {
            File file2 = null;
            this.e = null;
            try {
                property = System.getProperty("user.home");
            } catch (SecurityException unused) {
                property = null;
            }
            if (property != null) {
                String strB = b();
                PlatformType platformTypeA = AppHelper.a();
                if (platformTypeA == PlatformType.WINDOWS) {
                    try {
                        String str = System.getenv("APPDATA");
                        if (str != null && str.length() > 0) {
                            file2 = new File(str);
                        }
                    } catch (SecurityException unused2) {
                    }
                    String strG = g();
                    if (file2 == null || !file2.isDirectory()) {
                        file = new File(property, "Application Data\\" + strG + "\\" + strB + "\\");
                    } else {
                        file = new File(file2, strG + "\\" + strB + "\\");
                    }
                } else if (platformTypeA == PlatformType.OS_X) {
                    file = new File(property, "Library/Application Support/" + strB + "/");
                } else {
                    file = new File(property, "." + strB + "/");
                }
                this.e = file;
            }
        }
        return this.e;
    }

    public OutputStream d(String str) {
        return a(str, false);
    }
}
