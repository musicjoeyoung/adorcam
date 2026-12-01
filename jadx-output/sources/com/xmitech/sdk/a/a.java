package com.xmitech.sdk.a;

import android.content.Context;
import com.coremedia.iso.IsoFile;
import com.coremedia.iso.boxes.Container;
import com.coremedia.iso.boxes.TrackBox;
import com.googlecode.mp4parser.FileDataSourceImpl;
import com.googlecode.mp4parser.authoring.Movie;
import com.googlecode.mp4parser.authoring.Mp4TrackImpl;
import com.googlecode.mp4parser.authoring.builder.DefaultMp4Builder;
import com.googlecode.mp4parser.authoring.tracks.AACTrackImpl;
import com.googlecode.mp4parser.authoring.tracks.H264TrackImpl;
import com.googlecode.mp4parser.util.Matrix;
import com.xmitech.sdk.MP4Info;
import com.xmitech.sdk.interfaces.AVFilterListener;
import com.xmitech.sdk.interfaces.VideoPackagedListener;
import com.xmitech.sdk.utlis.g;
import com.xmitech.sdk.utlis.h;
import com.xmitech.sdk.utlis.j;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static Context i;
    private FileOutputStream a;
    private FileOutputStream b;
    String c;
    private String d;
    private int e;
    private int f;
    private VideoPackagedListener g;
    AVFilterListener h;

    /* JADX INFO: renamed from: com.xmitech.sdk.a.a$a, reason: collision with other inner class name */
    class RunnableC0084a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ String b;

        RunnableC0084a(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            MP4Info mP4InfoA = a.this.a(this.a, this.b);
            if (a.this.g != null) {
                a.this.g.onStopPackaged(mP4InfoA);
            }
            AVFilterListener aVFilterListener = a.this.h;
            if (aVFilterListener != null) {
                aVFilterListener.onCodecNotify(100, mP4InfoA);
            }
        }
    }

    class b implements Runnable {
        final /* synthetic */ boolean a;
        final /* synthetic */ MP4Info b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;

        b(boolean z, MP4Info mP4Info, String str, String str2) {
            this.a = z;
            this.b = mP4Info;
            this.c = str;
            this.d = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.a) {
                if (a.this.g != null) {
                    a.this.g.onStopPackaged(this.b);
                }
                AVFilterListener aVFilterListener = a.this.h;
                if (aVFilterListener != null) {
                    aVFilterListener.onCodecNotify(100, this.b);
                    return;
                }
                return;
            }
            MP4Info mP4InfoA = a.this.a(this.c, this.d);
            if (a.this.g != null) {
                a.this.g.onStopPackaged(mP4InfoA);
            }
            AVFilterListener aVFilterListener2 = a.this.h;
            if (aVFilterListener2 != null) {
                aVFilterListener2.onCodecNotify(100, mP4InfoA);
            }
        }
    }

    private static class c {
        private static a a = new a(null);
    }

    private a() {
        this.c = null;
    }

    /* synthetic */ a(RunnableC0084a runnableC0084a) {
        this();
    }

    public static a a() {
        return c.a;
    }

    private String a(String str) {
        return g.a(i) + "/" + str;
    }

    public static void a(Context context) {
        i = context;
    }

    private void a(FileOutputStream fileOutputStream) {
        if (fileOutputStream != null) {
            try {
                fileOutputStream.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    private void a(String str, String str2, MP4Info mP4Info) {
        try {
            IsoFile isoFile = new IsoFile(str);
            Movie movie = new Movie();
            List<TrackBox> listA = isoFile.j().a(TrackBox.class);
            Matrix matrix = Matrix.j;
            int i2 = this.f;
            if (i2 == 90) {
                matrix = Matrix.k;
            } else if (i2 == 180) {
                matrix = Matrix.l;
            } else if (i2 == 270) {
                matrix = Matrix.m;
            }
            for (TrackBox trackBox : listA) {
                trackBox.n().a(matrix);
                movie.a(new Mp4TrackImpl(trackBox, new IsoFile[0]));
            }
            File file = new File(str2);
            if (!file.exists()) {
                file.createNewFile();
            }
            Container containerA = new DefaultMp4Builder().a(movie);
            FileChannel channel = new FileOutputStream(file).getChannel();
            containerA.b(channel);
            channel.close();
            mP4Info.setResult(true);
        } catch (IOException e) {
            e.printStackTrace();
            mP4Info.setResult(false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00f2  */
    public MP4Info a(String str, String str2) {
        File file;
        boolean z;
        MP4Info mP4Info = new MP4Info();
        mP4Info.setFilePath(str);
        File file2 = new File(str);
        File file3 = new File(a(str2 + "cache.xmv"));
        File file4 = new File(a(str2 + "cache.xma"));
        int i2 = this.f;
        if (i2 == 90 || i2 == 180 || i2 == 270) {
            file = new File(a(str2 + "cache.mp4"));
        } else {
            file = null;
        }
        try {
            try {
                if (file3.exists() && file3.isFile() && file3.length() <= 0) {
                    mP4Info.setResult(false);
                } else {
                    Movie movie = new Movie();
                    if (file3.exists() && file3.isFile() && file3.length() > 0) {
                        new FileDataSourceImpl(file3);
                        File file5 = new File(a(str2 + "cache.xmv"));
                        if (file5.exists() && file5.isFile()) {
                            movie.a(new H264TrackImpl(new FileDataSourceImpl(file5), "eng", this.e, 1));
                        }
                    }
                    if (file4.exists() && file4.isFile() && file4.length() > 0) {
                        movie.a(new AACTrackImpl(new FileDataSourceImpl(file4)));
                    }
                    Container containerA = new DefaultMp4Builder().a(movie);
                    if (file != null) {
                        FileChannel channel = new FileOutputStream(file).getChannel();
                        containerA.b(channel);
                        channel.close();
                        a(a(str2 + "cache.mp4"), str, mP4Info);
                    } else {
                        FileChannel channel2 = new FileOutputStream(file2).getChannel();
                        containerA.b(channel2);
                        channel2.close();
                        mP4Info.setResult(true);
                    }
                }
            } catch (FileNotFoundException e) {
                e.printStackTrace();
                z = false;
                mP4Info.setResult(z);
            } catch (IOException e2) {
                e2.printStackTrace();
                z = false;
                mP4Info.setResult(z);
            } catch (Exception e3) {
                e3.printStackTrace();
                z = false;
                mP4Info.setResult(z);
            }
        } catch (Throwable unused) {
        }
        h.a(g.a(i));
        return mP4Info;
    }

    public void a(int i2) {
        this.e = i2;
    }

    public void a(AVFilterListener aVFilterListener) {
        this.h = aVFilterListener;
    }

    public void a(VideoPackagedListener videoPackagedListener) {
        this.g = videoPackagedListener;
    }

    public synchronized void a(String str, int i2, int i3) {
        this.e = i2;
        this.f = i3;
        this.c = System.currentTimeMillis() + "";
        try {
            this.b = new FileOutputStream(a(this.c + "cache.xma"));
            this.a = new FileOutputStream(a(this.c + "cache.xmv"));
            this.d = str;
            VideoPackagedListener videoPackagedListener = this.g;
            if (videoPackagedListener != null) {
                videoPackagedListener.onStartedPackaged();
            }
        } catch (Exception unused) {
        }
    }

    public synchronized void a(boolean z) {
        a(this.a);
        this.a = null;
        a(this.b);
        this.b = null;
        MP4Info mP4Info = new MP4Info();
        String str = this.d;
        if (str == null) {
            VideoPackagedListener videoPackagedListener = this.g;
            if (videoPackagedListener != null) {
                videoPackagedListener.onStopPackaged(mP4Info);
            }
        } else {
            String str2 = new String(str);
            String str3 = new String(this.c);
            this.d = null;
            j.a(new b(z, mP4Info, str2, str3));
        }
    }

    public synchronized void a(byte[] bArr) {
        try {
            FileOutputStream fileOutputStream = this.b;
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.write(bArr);
                    this.b.flush();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void b() {
        a(this.a);
        this.a = null;
        a(this.b);
        this.b = null;
        MP4Info mP4Info = new MP4Info();
        String str = this.d;
        if (str == null) {
            VideoPackagedListener videoPackagedListener = this.g;
            if (videoPackagedListener != null) {
                videoPackagedListener.onStopPackaged(mP4Info);
            }
        } else {
            String str2 = new String(str);
            String str3 = new String(this.c);
            this.d = null;
            j.a(new RunnableC0084a(str2, str3));
        }
    }

    public synchronized void b(byte[] bArr) {
        FileOutputStream fileOutputStream = this.a;
        if (fileOutputStream != null) {
            try {
                fileOutputStream.write(bArr);
                this.a.flush();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
