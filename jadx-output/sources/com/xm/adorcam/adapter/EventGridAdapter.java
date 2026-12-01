package com.xm.adorcam.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.xm.adorcam.R;
import com.xm.adorcam.entity.EventDevice;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class EventGridAdapter extends RecyclerView.Adapter<ViewHolder> {
    private List<EventDevice> eventDeviceList;
    List<String> list;
    DeleteListener listener;

    public interface DeleteListener {
        void deleteEventDevice(EventDevice eventDevice);
    }

    public EventGridAdapter(List<EventDevice> list) {
        this.eventDeviceList = list;
    }

    public List<EventDevice> getEventDeviceList() {
        return this.eventDeviceList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new ViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.adapter_grid_event_sn, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(ViewHolder viewHolder, final int i) {
        final EventDevice eventDevice = this.eventDeviceList.get(i);
        viewHolder.cameraName.setText(eventDevice.getCameraName());
        viewHolder.close.setOnClickListener(new View.OnClickListener() { // from class: com.xm.adorcam.adapter.EventGridAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (EventGridAdapter.this.listener != null) {
                    EventGridAdapter.this.listener.deleteEventDevice(eventDevice);
                }
                EventGridAdapter.this.eventDeviceList.remove(i);
                EventGridAdapter.this.notifyDataSetChanged();
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.eventDeviceList.size();
    }

    public void setDeleteListener(DeleteListener deleteListener) {
        this.listener = deleteListener;
    }

    class ViewHolder extends RecyclerView.ViewHolder {
        private TextView cameraName;
        private ImageView close;

        public ViewHolder(View view) {
            super(view);
            this.close = (ImageView) view.findViewById(R.id.event_grid_close_iv);
            this.cameraName = (TextView) view.findViewById(R.id.event_grid_sn_tv);
        }
    }
}
