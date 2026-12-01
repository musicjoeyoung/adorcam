package com.mylhyl.circledialog.view.listener;

import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: loaded from: classes3.dex */
public interface ItemsView {
    View getView();

    void refreshItems();

    void regOnItemClickListener(AdapterView.OnItemClickListener onItemClickListener);

    void regOnItemClickListener(OnRvItemClickListener onRvItemClickListener);
}
