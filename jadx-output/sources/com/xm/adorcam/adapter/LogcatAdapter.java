package com.xm.adorcam.adapter;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import androidx.core.internal.view.SupportMenu;
import com.xm.adorcam.R;
import com.xm.sdk.log.XMLog;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class LogcatAdapter extends BaseAdapter {
    private Context context;
    boolean m_Is;

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean areAllItemsEnabled() {
        return false;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean isEnabled(int i) {
        return false;
    }

    public void setAdapterData(ArrayList<String> arrayList, ArrayList<String> arrayList2, ArrayList<String> arrayList3) {
    }

    public LogcatAdapter(Context context) {
        this.context = context;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return XMLog.logHead.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return XMLog.logHead.get(i);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0027 A[Catch: Exception -> 0x0046, TryCatch #0 {Exception -> 0x0046, blocks: (B:3:0x0002, B:4:0x0011, B:6:0x0027, B:7:0x0034), top: B:12:0x0002 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0034 A[Catch: Exception -> 0x0046, TRY_LEAVE, TryCatch #0 {Exception -> 0x0046, blocks: (B:3:0x0002, B:4:0x0011, B:6:0x0027, B:7:0x0034), top: B:12:0x0002 }] */
    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        ViewHolder viewHolder;
        if (view == null) {
            try {
                view = View.inflate(this.context, R.layout.adapter_logcat_layout, null);
                new ViewHolder(view);
                viewHolder = (ViewHolder) view.getTag();
                if (XMLog.logGrade.get(i).equals("Error")) {
                    viewHolder.title.setTextColor(SupportMenu.CATEGORY_MASK);
                    viewHolder.msg.setTextColor(SupportMenu.CATEGORY_MASK);
                } else {
                    viewHolder.title.setTextColor(-1);
                    viewHolder.msg.setTextColor(Color.parseColor("#55A6FF"));
                }
            } catch (Exception e) {
                XMLog.log(e);
            }
        } else {
            viewHolder = (ViewHolder) view.getTag();
            if (XMLog.logGrade.get(i).equals("Error")) {
                viewHolder.title.setTextColor(SupportMenu.CATEGORY_MASK);
                viewHolder.msg.setTextColor(SupportMenu.CATEGORY_MASK);
            } else {
                viewHolder.title.setTextColor(-1);
                viewHolder.msg.setTextColor(Color.parseColor("#55A6FF"));
            }
        }
        return view;
    }

    class ViewHolder {
        TextView msg;
        TextView title;

        public ViewHolder(View view) {
            this.title = (TextView) view.findViewById(R.id.logcat_title_tv);
            this.msg = (TextView) view.findViewById(R.id.logcat_msg_tv);
            view.setTag(this);
        }
    }
}
