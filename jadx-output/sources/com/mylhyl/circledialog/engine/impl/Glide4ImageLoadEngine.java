package com.mylhyl.circledialog.engine.impl;

import android.content.Context;
import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.Priority;
import com.bumptech.glide.request.RequestOptions;
import com.mylhyl.circledialog.engine.ImageLoadEngine;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class Glide4ImageLoadEngine implements ImageLoadEngine {
    @Override // com.mylhyl.circledialog.engine.ImageLoadEngine
    public void loadImage(Context context, ImageView imageView, String str) {
        Glide.with(context).load(str).apply(new RequestOptions().priority(Priority.HIGH).fitCenter()).into(imageView);
    }
}
