package com.xm.adorcam.adapter;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.xm.adorcam.R;
import com.xm.adorcam.entity.TimeZoneInfo;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class TimeZoneAdapter extends BaseAdapter {
    private Context context;
    private List<TimeZoneInfo> list;
    private int selectedPosition = -1;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    private TimeZoneAdapter() {
    }

    public TimeZoneAdapter(List<TimeZoneInfo> list, Context context) {
        this.list = list;
        this.context = context;
    }

    public void setSelectedPosition(int i) {
        this.selectedPosition = i;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<TimeZoneInfo> list = this.list;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.list.get(i);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        ViewHolder viewHolder;
        if (view == null) {
            view = View.inflate(this.context, R.layout.adapter_time_zone, null);
            viewHolder = new ViewHolder();
            viewHolder.context = (TextView) view.findViewById(R.id.a_time_zone_region);
            viewHolder.gmt = (TextView) view.findViewById(R.id.a_time_zone_gmt);
            viewHolder.box = (ImageView) view.findViewById(R.id.a_time_zone_select);
            view.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) view.getTag();
        }
        TimeZoneInfo timeZoneInfo = this.list.get(i);
        viewHolder.context.setText(timeZoneInfo.getRegion());
        viewHolder.gmt.setText(timeZoneInfo.getZoneName());
        if (this.selectedPosition == i) {
            viewHolder.box.setVisibility(0);
            viewHolder.context.setTextColor(Color.parseColor("#2CCAB1"));
            viewHolder.gmt.setTextColor(Color.parseColor("#2CCAB1"));
        } else {
            viewHolder.box.setVisibility(8);
            viewHolder.context.setTextColor(Color.parseColor("#000000"));
            viewHolder.gmt.setTextColor(Color.parseColor("#999999"));
        }
        return view;
    }

    class ViewHolder {
        ImageView box;
        TextView context;
        TextView gmt;

        ViewHolder() {
        }
    }
}
