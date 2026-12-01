package com.xm.adorcam.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.xm.adorcam.R;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class FeedbackThumbAdapter extends BaseAdapter {
    private List<ThumbInfo> list;
    private Context mContext;
    private int selectPosition = -1;
    ThumbListener thumbListener;

    public interface ThumbListener {
        void onDeleteThumb(int i);

        void onThumb();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return null;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public static class ThumbInfo {
        private int index;
        private String path;

        public String getPath() {
            return this.path;
        }

        public void setPath(String str) {
            this.path = str;
        }

        public int getIndex() {
            return this.index;
        }

        public void setIndex(int i) {
            this.index = i;
        }
    }

    public FeedbackThumbAdapter(Context context) {
        this.mContext = context.getApplicationContext();
    }

    public void setList(List<ThumbInfo> list) {
        this.list = list;
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<ThumbInfo> list = this.list;
        if (list == null || list.size() == 0) {
            return 1;
        }
        if (this.list.size() < 4) {
            return this.list.size() + 1;
        }
        return this.list.size();
    }

    @Override // android.widget.Adapter
    public View getView(final int i, View view, ViewGroup viewGroup) {
        ViewHolder viewHolder;
        if (view == null) {
            view = LayoutInflater.from(this.mContext).inflate(R.layout.adapter_feedback_thumb, viewGroup, false);
            viewHolder = new ViewHolder();
            viewHolder.itemImg = (ImageView) view.findViewById(R.id.feedback_thumb_image);
            viewHolder.itemDelete = (ImageView) view.findViewById(R.id.feedback_thumb_delete);
            viewHolder.itemAdd = (ImageView) view.findViewById(R.id.feedback_thumb_add);
            view.setTag(viewHolder);
        } else {
            viewHolder = (ViewHolder) view.getTag();
        }
        List<ThumbInfo> list = this.list;
        if (list == null || list.size() == 0) {
            viewHolder.itemDelete.setVisibility(8);
            viewHolder.itemImg.setVisibility(8);
            viewHolder.itemAdd.setVisibility(0);
        } else if (i >= this.list.size() && this.list.size() != 4) {
            viewHolder.itemDelete.setVisibility(8);
            viewHolder.itemImg.setVisibility(8);
            viewHolder.itemAdd.setVisibility(0);
        } else {
            viewHolder.itemDelete.setVisibility(0);
            viewHolder.itemImg.setVisibility(0);
            viewHolder.itemAdd.setVisibility(8);
            Glide.with(this.mContext).load("file://" + this.list.get(i).getPath()).skipMemoryCache(true).diskCacheStrategy(DiskCacheStrategy.NONE).into(viewHolder.itemImg);
        }
        viewHolder.itemAdd.setOnClickListener(new View.OnClickListener() { // from class: com.xm.adorcam.adapter.FeedbackThumbAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (FeedbackThumbAdapter.this.thumbListener != null) {
                    FeedbackThumbAdapter.this.thumbListener.onThumb();
                }
            }
        });
        viewHolder.itemDelete.setOnClickListener(new View.OnClickListener() { // from class: com.xm.adorcam.adapter.FeedbackThumbAdapter.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (FeedbackThumbAdapter.this.thumbListener != null) {
                    FeedbackThumbAdapter.this.thumbListener.onDeleteThumb(i);
                }
            }
        });
        return view;
    }

    public void setThumbListener(ThumbListener thumbListener) {
        this.thumbListener = thumbListener;
    }

    public void setSelectPosition(int i) {
        this.selectPosition = i;
        notifyDataSetChanged();
    }

    class ViewHolder {
        ImageView itemAdd;
        ImageView itemDelete;
        ImageView itemImg;

        ViewHolder() {
        }
    }
}
