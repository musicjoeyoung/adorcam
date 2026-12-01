package com.xm.adorcam.adapter;

import android.content.Context;
import android.graphics.drawable.AnimationDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import com.xm.adorcam.R;
import com.xm.adorcam.utils.AppLog;

/* JADX INFO: loaded from: classes2.dex */
public class LedAdapter extends BaseAdapter {
    private Context mContext;
    private int[] drawables = {R.drawable.a3_config_led, R.drawable.a3_config_red_quickly, R.drawable.a3_red_led, R.drawable.a3_config_blue, R.drawable.a3_config_blue_quickly, R.drawable.a3_red_blue, R.drawable.a3_led};
    private int selectPosition = -1;

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return null;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public LedAdapter(Context context) {
        this.mContext = context.getApplicationContext();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.drawables.length;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        ViewHolder viewHolder;
        if (view == null) {
            view = LayoutInflater.from(this.mContext).inflate(R.layout.adapter_led_status, viewGroup, false);
            viewHolder = new ViewHolder();
            viewHolder.itemImg = (ImageView) view.findViewById(R.id.a_led_status);
            view.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) view.getTag();
        }
        int i2 = this.drawables[i];
        boolean z = (i == 2 || i == 5 || i == 6) ? false : true;
        viewHolder.itemImg.setImageResource(i2);
        AppLog.log("----->" + i);
        if (z) {
            AnimationDrawable animationDrawable = (AnimationDrawable) viewHolder.itemImg.getDrawable();
            animationDrawable.setOneShot(false);
            if (animationDrawable.isRunning()) {
                animationDrawable.stop();
            }
            animationDrawable.start();
        }
        if (this.selectPosition == i) {
            viewHolder.itemImg.setBackgroundResource(R.drawable.tab_security_adapter_item_down);
        } else {
            viewHolder.itemImg.setBackgroundResource(R.drawable.tab_security_adapter_item_up);
        }
        return view;
    }

    public void setSelectPosition(int i) {
        this.selectPosition = i;
        notifyDataSetChanged();
    }

    public int getSelectPosition() {
        return this.selectPosition;
    }

    class ViewHolder {
        ImageView itemImg;

        ViewHolder() {
        }
    }
}
