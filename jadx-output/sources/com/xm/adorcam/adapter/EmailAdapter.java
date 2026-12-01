package com.xm.adorcam.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.gson.Gson;
import com.xm.adorcam.R;
import com.xm.adorcam.utils.DBUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class EmailAdapter extends BaseAdapter {
    private List<String> list = new ArrayList();
    private OnClickItemListener mListener;

    public interface OnClickItemListener {
        void onClickItem(String str);

        void onDeleteItem(String str);

        void onEmpty();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public EmailAdapter(OnClickItemListener onClickItemListener) {
        this.mListener = onClickItemListener;
    }

    public void notifyDataSetChanged(List<String> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        this.list.clear();
        this.list.addAll(list);
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.list.size();
    }

    @Override // android.widget.Adapter
    public String getItem(int i) {
        return this.list.get(i);
    }

    @Override // android.widget.Adapter
    public View getView(final int i, View view, ViewGroup viewGroup) {
        ViewHolder viewHolder;
        if (view == null) {
            view = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.adapter_email, (ViewGroup) null);
            viewHolder = new ViewHolder();
            viewHolder.delete = (ImageView) view.findViewById(R.id.a_email_delete);
            viewHolder.email = (TextView) view.findViewById(R.id.a_email);
            view.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) view.getTag();
        }
        viewHolder.email.setText(this.list.get(i));
        view.setOnClickListener(new View.OnClickListener() { // from class: com.xm.adorcam.adapter.EmailAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                EmailAdapter.this.mListener.onClickItem(EmailAdapter.this.getItem(i));
            }
        });
        viewHolder.delete.setOnClickListener(new View.OnClickListener() { // from class: com.xm.adorcam.adapter.EmailAdapter.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                String item = EmailAdapter.this.getItem(i);
                EmailAdapter.this.list.remove(item);
                if (EmailAdapter.this.getCount() == 0) {
                    EmailAdapter.this.mListener.onEmpty();
                    DBUtils.getInstance().saveUserEmail("", true);
                } else {
                    EmailAdapter.this.mListener.onDeleteItem(item);
                    DBUtils.getInstance().saveUserEmail(new Gson().toJson(EmailAdapter.this.list), true);
                }
                EmailAdapter.this.notifyDataSetChanged();
            }
        });
        return view;
    }

    class ViewHolder {
        ImageView delete;
        TextView email;

        ViewHolder() {
        }
    }
}
