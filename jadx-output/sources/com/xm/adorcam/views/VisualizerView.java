package com.xm.adorcam.views;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.media.audiofx.Visualizer;
import android.util.AttributeSet;
import android.view.View;
import com.xm.adorcam.R;
import com.xm.adorcam.utils.ThreadPoolUtils;
import com.xm.sdk.log.XMLog;
import java.util.Random;

/* JADX INFO: loaded from: classes2.dex */
public class VisualizerView extends View implements Visualizer.OnDataCaptureListener {
    protected static final int CYLINDER_NUM = 25;
    private static final int DN_H = 180;
    private static final int DN_SL = 15;
    private static final int DN_SW = 5;
    private static final int DN_W = 470;
    protected static final int MAX_LEVEL = 5;
    String T;
    float h;
    private int hgap;
    private int levelStep;
    protected byte[] mData;
    boolean mDataEn;
    protected Paint mPaint;
    protected Visualizer mVisualizer;
    boolean m_EnableThread;
    Runnable m_Runnable;
    private float strokeLength;
    private float strokeWidth;
    private int vgap;
    float w;
    float xr;
    float yr;

    @Override // android.media.audiofx.Visualizer.OnDataCaptureListener
    public void onWaveFormDataCapture(Visualizer visualizer, byte[] bArr, int i) {
    }

    public VisualizerView(Context context) {
        super(context);
        this.hgap = 0;
        this.vgap = 0;
        this.levelStep = 0;
        this.strokeWidth = 0.0f;
        this.strokeLength = 0.0f;
        this.mVisualizer = null;
        this.mPaint = null;
        this.mDataEn = true;
        this.T = "宽高度";
        initView();
    }

    public VisualizerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        initView();
    }

    public VisualizerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.hgap = 0;
        this.vgap = 0;
        this.levelStep = 0;
        this.strokeWidth = 0.0f;
        this.strokeLength = 0.0f;
        this.mVisualizer = null;
        this.mPaint = null;
        this.mDataEn = true;
        this.T = "宽高度";
        initView();
    }

    private void initView() {
        Paint paint = new Paint();
        this.mPaint = paint;
        paint.setAntiAlias(true);
        this.mPaint.setColor(getResources().getColor(R.color.colorAccent));
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float f = i3 - i;
        this.w = f;
        float f2 = i4 - i2;
        this.h = f2;
        this.mData = new byte[(int) (f / 10.0f)];
        float f3 = f / 470.0f;
        this.xr = f3;
        float f4 = f2 / 180.0f;
        this.yr = f4;
        this.strokeWidth = f4 * 5.0f;
        float f5 = f3 * 15.0f;
        this.strokeLength = f5;
        this.hgap = (int) ((f - (f5 * 25.0f)) / 26.0f);
        this.vgap = (int) (f2 / 7.0f);
        this.mPaint.setStrokeWidth(5.0f);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        float f;
        int i = (int) (this.w / 10.0f);
        float f2 = 0.0f;
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = this.mData[i2] % 5;
            if (i3 == 0) {
                f = 0.4f;
            } else if (i3 == 1) {
                f = 0.3f;
            } else if (i3 != 2) {
                f = i3 != 3 ? 0.0f : 0.1f;
            } else {
                f = 0.2f;
            }
            float f3 = f2 + 5.0f;
            float f4 = this.h;
            canvas.drawLine(f3, f4 * f, f3, f4 * (1.0f - f), this.mPaint);
            f2 += this.w / i;
        }
    }

    public void startRandom() {
        this.m_EnableThread = true;
        MyRunnable myRunnable = new MyRunnable();
        this.m_Runnable = myRunnable;
        ThreadPoolUtils.execute(myRunnable);
    }

    public void stopRandom() {
        this.m_EnableThread = false;
    }

    class MyRunnable implements Runnable {
        MyRunnable() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Random random = new Random();
            while (VisualizerView.this.m_EnableThread) {
                if (VisualizerView.this.mData != null) {
                    for (int i = 0; i < VisualizerView.this.mData.length; i++) {
                        VisualizerView.this.mData[i] = (byte) random.nextInt(5);
                    }
                    VisualizerView.this.postInvalidate();
                }
                try {
                    Thread.sleep(150L);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
            XMLog.log(2, "随机退出");
        }
    }

    public void setVisualizer(Visualizer visualizer) {
        if (visualizer != null) {
            if (!visualizer.getEnabled()) {
                visualizer.setCaptureSize(Visualizer.getCaptureSizeRange()[0]);
            }
            this.levelStep = 25;
            visualizer.setDataCaptureListener(this, Visualizer.getMaxCaptureRate() / 2, false, true);
        } else {
            Visualizer visualizer2 = this.mVisualizer;
            if (visualizer2 != null) {
                visualizer2.setEnabled(false);
                this.mVisualizer.release();
            }
        }
        this.mVisualizer = visualizer;
    }

    @Override // android.media.audiofx.Visualizer.OnDataCaptureListener
    public void onFftDataCapture(Visualizer visualizer, byte[] bArr, int i) {
        int i2 = 2;
        byte[] bArr2 = new byte[(bArr.length / 2) + 1];
        if (this.mDataEn) {
            bArr2[0] = (byte) Math.abs((int) bArr[1]);
            int i3 = 1;
            while (i2 < bArr.length) {
                bArr2[i3] = (byte) Math.hypot(bArr[i2], bArr[i2 + 1]);
                i2 += 2;
                i3++;
            }
        } else {
            for (int i4 = 0; i4 < 25; i4++) {
                bArr2[i4] = 0;
            }
        }
        for (int i5 = 0; i5 < 25; i5++) {
            byte bAbs = (byte) (Math.abs((int) bArr2[25 - i5]) / this.levelStep);
            byte[] bArr3 = this.mData;
            byte b = bArr3[i5];
            if (bAbs > b) {
                bArr3[i5] = bAbs;
            } else if (b > 0) {
                bArr3[i5] = (byte) (b - 1);
            }
        }
        postInvalidate();
    }
}
