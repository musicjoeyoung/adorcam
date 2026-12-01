package com.xm.adorcam.views;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class WhewView extends View {
    private List<String> alphaList;
    private boolean isStarting;
    private int maxWidth;
    private Paint paint;
    private List<String> startWidthList;

    public WhewView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.maxWidth = TypedValues.PositionType.TYPE_POSITION_TYPE;
        this.isStarting = false;
        this.alphaList = new ArrayList();
        this.startWidthList = new ArrayList();
        init();
    }

    public WhewView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.maxWidth = TypedValues.PositionType.TYPE_POSITION_TYPE;
        this.isStarting = false;
        this.alphaList = new ArrayList();
        this.startWidthList = new ArrayList();
        init();
    }

    public WhewView(Context context) {
        super(context);
        this.maxWidth = TypedValues.PositionType.TYPE_POSITION_TYPE;
        this.isStarting = false;
        this.alphaList = new ArrayList();
        this.startWidthList = new ArrayList();
        init();
    }

    private void init() {
        Paint paint = new Paint();
        this.paint = paint;
        paint.setColor(5885173);
        this.alphaList.add("255");
        this.startWidthList.add("0");
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        setBackgroundColor(0);
        for (int i = 0; i < this.alphaList.size(); i++) {
            int i2 = Integer.parseInt(this.alphaList.get(i));
            int i3 = Integer.parseInt(this.startWidthList.get(i));
            this.paint.setAlpha(i2);
            canvas.drawCircle(getWidth() / 2, getHeight() / 2, i3 + 50, this.paint);
            if (this.isStarting && i2 > 0 && i3 < this.maxWidth) {
                List<String> list = this.alphaList;
                StringBuilder sb = new StringBuilder();
                sb.append(i2 - 1);
                sb.append("");
                list.set(i, sb.toString());
                this.startWidthList.set(i, (i3 + 1) + "");
            }
        }
        if (this.isStarting) {
            List<String> list2 = this.startWidthList;
            if (Integer.parseInt(list2.get(list2.size() - 1)) == this.maxWidth / 2) {
                this.alphaList.add("255");
                this.startWidthList.add("0");
            }
        }
        if (this.isStarting && this.startWidthList.size() == 3) {
            this.startWidthList.remove(0);
            this.alphaList.remove(0);
        }
        invalidate();
    }

    public void start() {
        this.isStarting = true;
    }

    public void stop() {
        this.isStarting = false;
    }

    public boolean isStarting() {
        return this.isStarting;
    }
}
