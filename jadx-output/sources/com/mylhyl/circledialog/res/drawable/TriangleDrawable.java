package com.mylhyl.circledialog.res.drawable;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes3.dex */
public class TriangleDrawable extends Drawable {
    private final int mColor;
    private final int mTriangleDirection;

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    public TriangleDrawable(int i, int i2) {
        this.mTriangleDirection = i;
        this.mColor = i2;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(this.mColor);
        paint.setStyle(Paint.Style.FILL);
        canvas.drawPath(createPath(), paint);
    }

    private Path createPath() {
        Rect bounds = getBounds();
        Path path = new Path();
        int i = this.mTriangleDirection;
        if (i == 3) {
            path.moveTo(bounds.right / 2, bounds.bottom / 2);
            path.lineTo(bounds.right, 0.0f);
            path.lineTo(bounds.right, bounds.bottom);
        } else if (i == 5) {
            path.moveTo(bounds.right / 2, bounds.bottom / 2);
            path.lineTo(0.0f, 0.0f);
            path.lineTo(0.0f, bounds.bottom);
        } else if (i == 48) {
            path.moveTo(bounds.right / 2, bounds.bottom / 2);
            path.lineTo(0.0f, bounds.bottom);
            path.lineTo(bounds.right, bounds.bottom);
        } else if (i == 80) {
            path.moveTo(bounds.right / 2, bounds.bottom / 2);
            path.lineTo(0.0f, 0.0f);
            path.lineTo(bounds.right, 0.0f);
        }
        path.close();
        return path;
    }
}
