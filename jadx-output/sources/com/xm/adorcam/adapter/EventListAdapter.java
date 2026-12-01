package com.xm.adorcam.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.xm.adorcam.R;
import com.xm.adorcam.common.Constants;
import com.xm.adorcam.entity.ItemEventInfo;
import com.xm.adorcam.utils.AppLog;
import com.xm.adorcam.utils.DBUtils;
import com.xm.adorcam.utils.DateUtlis;
import com.xm.adorcam.utils.cache.GlideUrlUtils;
import com.xm.adorcam.utils.cache.MMKVUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class EventListAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public static final int LOADING = 1;
    public static final int LOADING_COMPLETE = 2;
    public static final int LOADING_END = 3;
    private boolean edit;
    EventListener listener;
    private Context mContext;
    private EventPositionCall positionCall;
    private final int TYPE_FOOTER = 2;
    private final int TYPE_ITEM = 1;
    private int loadState = 2;
    private ArrayList<ItemEventInfo> mList = new ArrayList<>();

    public interface EventListener {
        void empty(boolean z);
    }

    public interface EventPositionCall {
        void onPosition(ItemEventInfo itemEventInfo, int i);

        void onSelectPosition(List<ItemEventInfo> list);
    }

    public EventListAdapter(Context context, EventPositionCall eventPositionCall) {
        this.mContext = context;
        this.positionCall = eventPositionCall;
    }

    public void cleanList() {
        this.mList.clear();
        notifyDataSetChanged();
    }

    public void setEdite(boolean z) {
        this.edit = z;
        if (!z) {
            for (ItemEventInfo itemEventInfo : this.mList) {
                if (itemEventInfo.getDeleteState() == 1) {
                    itemEventInfo.setDeleteState(0);
                }
            }
        }
        notifyDataSetChanged();
    }

    public void selectAll(boolean z) {
        if (z) {
            for (ItemEventInfo itemEventInfo : this.mList) {
                if (itemEventInfo.getDeleteState() == 0 && itemEventInfo.getShareLevel() != 3) {
                    itemEventInfo.setDeleteState(1);
                }
            }
        } else {
            for (ItemEventInfo itemEventInfo2 : this.mList) {
                if (itemEventInfo2.getDeleteState() == 1) {
                    itemEventInfo2.setDeleteState(0);
                }
            }
        }
        EventPositionCall eventPositionCall = this.positionCall;
        if (eventPositionCall != null) {
            eventPositionCall.onSelectPosition(this.mList);
        }
        notifyDataSetChanged();
    }

    public ArrayList<ItemEventInfo> getEventDataList() {
        return this.mList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        ArrayList<ItemEventInfo> arrayList = this.mList;
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, final int i) {
        VerticalViewHolder verticalViewHolder = (VerticalViewHolder) viewHolder;
        final ItemEventInfo itemEventInfo = this.mList.get(i);
        viewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.xm.adorcam.adapter.EventListAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (EventListAdapter.this.edit) {
                    if (itemEventInfo.getDeleteState() == 0) {
                        itemEventInfo.setDeleteState(1);
                    } else {
                        itemEventInfo.setDeleteState(0);
                    }
                    EventListAdapter.this.notifyItemChanged(i);
                    if (EventListAdapter.this.positionCall != null) {
                        EventListAdapter.this.positionCall.onSelectPosition(EventListAdapter.this.mList);
                        return;
                    }
                    return;
                }
                if (EventListAdapter.this.positionCall != null) {
                    EventListAdapter.this.positionCall.onPosition(itemEventInfo, i);
                }
            }
        });
        if (this.edit) {
            verticalViewHolder.deleteIcon.setVisibility(0);
            if (itemEventInfo.getShareLevel() == 3) {
                verticalViewHolder.deleteIcon.setImageResource(R.drawable.adapter_security_check_box_up);
            } else if (itemEventInfo.getDeleteState() == 0) {
                verticalViewHolder.deleteIcon.setImageResource(R.drawable.oval_up);
            } else if (itemEventInfo.getDeleteState() == 1) {
                verticalViewHolder.deleteIcon.setImageResource(R.drawable.adapter_security_check_box_green);
            }
        } else {
            verticalViewHolder.deleteIcon.setVisibility(8);
        }
        if (itemEventInfo.getThumbUrl() != null) {
            Glide.with(this.mContext).load((Object) new GlideUrlUtils(itemEventInfo.getThumbUrl())).error(R.drawable.device_home_thump).into(verticalViewHolder.icon);
        } else {
            Glide.with(this.mContext).load(Integer.valueOf(R.drawable.device_home_thump)).into(verticalViewHolder.icon);
        }
        if (MMKVUtils.getNewEventNumInstant().getLong(Constants.MMKV_ALL_READ, 0L) <= itemEventInfo.getStartTime()) {
            MMKVUtils.getEventKVInstant().getBoolean(itemEventInfo.getEventId() + "", false);
        }
        verticalViewHolder.cameraName.setText(DBUtils.getInstance().getDeviceInfo(itemEventInfo.getCameraSn()).getName());
        AppLog.log("itemEventInfo = " + itemEventInfo);
        if (itemEventInfo.getFileName() != null && itemEventInfo.getFileName().length() >= 6) {
            verticalViewHolder.fileTime.setText(itemEventInfo.getFileName().substring(0, 2) + com.xiaomi.mipush.sdk.Constants.COLON_SEPARATOR + itemEventInfo.getFileName().substring(2, 4) + com.xiaomi.mipush.sdk.Constants.COLON_SEPARATOR + itemEventInfo.getFileName().substring(4, 6));
            verticalViewHolder.playIcon.setVisibility(0);
            verticalViewHolder.totalTime.setVisibility(0);
            String formatTime = getFormatTime(itemEventInfo.getStartTime(), itemEventInfo.getEndTime());
            verticalViewHolder.totalTime.setText(formatTime);
            itemEventInfo.setTotalTime(formatTime);
            verticalViewHolder.type.setText(this.mContext.getString(R.string.event_video_clip));
            return;
        }
        verticalViewHolder.fileTime.setText(DateUtlis.LongToString(itemEventInfo.getStartTime(), "HH:mm:ss"));
        verticalViewHolder.type.setText(this.mContext.getString(R.string.event_photo));
        verticalViewHolder.totalTime.setVisibility(8);
        verticalViewHolder.playIcon.setVisibility(8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new VerticalViewHolder(LayoutInflater.from(this.mContext).inflate(R.layout.adapter_event_list_item, viewGroup, false));
    }

    public void setEventDataList(ArrayList<ItemEventInfo> arrayList) {
        int size = this.mList.size() > 0 ? this.mList.size() : 0;
        if (arrayList != null && arrayList.size() > 0) {
            this.mList.addAll(size, arrayList);
        }
        if (this.mList.size() == 0) {
            EventListener eventListener = this.listener;
            if (eventListener != null) {
                eventListener.empty(true);
            }
        } else {
            EventListener eventListener2 = this.listener;
            if (eventListener2 != null) {
                eventListener2.empty(false);
            }
        }
        this.loadState = 3;
        notifyDataSetChanged();
    }

    public void refreshRemoveData() {
        EventListener eventListener;
        if (this.mList.size() == 0 && (eventListener = this.listener) != null) {
            eventListener.empty(true);
        }
        notifyDataSetChanged();
    }

    public void setEventListener(EventListener eventListener) {
        this.listener = eventListener;
    }

    public void setLoadState(int i) {
        this.loadState = i;
        notifyDataSetChanged();
    }

    private String getFormatTime(long j, long j2) {
        StringBuilder sb = new StringBuilder();
        int i = (int) ((j2 - j) / 1000);
        int i2 = i / 60;
        int i3 = i % 60;
        if (i2 > 9) {
            sb.append(i2);
        } else {
            sb.append("0");
            sb.append(i2);
        }
        sb.append(com.xiaomi.mipush.sdk.Constants.COLON_SEPARATOR);
        if (i3 > 9) {
            sb.append(i3);
        } else {
            sb.append("0");
            sb.append(i3);
        }
        return sb.toString();
    }

    public class VerticalViewHolder extends RecyclerView.ViewHolder {
        TextView cameraName;
        ImageView deleteIcon;
        TextView fileTime;
        ImageView icon;
        ImageView playIcon;
        TextView totalTime;
        TextView tvNum;
        TextView type;

        public VerticalViewHolder(View view) {
            super(view);
            this.cameraName = (TextView) view.findViewById(R.id.a_event_item_camera_name);
            this.icon = (ImageView) view.findViewById(R.id.a_event_item_thump_icon);
            this.playIcon = (ImageView) view.findViewById(R.id.a_event_item_play_icon);
            this.type = (TextView) view.findViewById(R.id.a_event_item_camera_type);
            this.fileTime = (TextView) view.findViewById(R.id.a_event_item_file_time);
            this.totalTime = (TextView) view.findViewById(R.id.a_event_item_file_total);
            this.deleteIcon = (ImageView) view.findViewById(R.id.a_event_item_delete_select);
        }
    }
}
