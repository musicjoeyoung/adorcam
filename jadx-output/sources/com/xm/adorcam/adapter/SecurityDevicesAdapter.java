package com.xm.adorcam.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.recyclerview.widget.RecyclerView;
import com.xm.adorcam.R;
import com.xm.adorcam.activity.home.FragmentSettingActivity;
import com.xm.adorcam.common.Constants;
import com.xm.adorcam.entity.DeviceInfo;
import com.xm.adorcam.entity.resp.scene.RespScene;
import com.xm.adorcam.entity.resp.scene.RespSceneState;
import com.xm.adorcam.utils.AppLog;
import com.xm.adorcam.utils.CameraUtils;
import com.xm.adorcam.utils.DBUtils;
import com.xm.adorcam.utils.SnackBarUtils;
import com.xm.adorcam.utils.cache.MMKVUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class SecurityDevicesAdapter extends RecyclerView.Adapter<DeviceViewHolder> {
    private Context mContext;
    private List<DeviceInfo> mList;
    private List<RespScene> scene_list;

    public SecurityDevicesAdapter(Context context, List<DeviceInfo> list) {
        ArrayList arrayList = new ArrayList();
        this.mList = arrayList;
        arrayList.clear();
        this.mContext = context;
        this.mList = list;
        RespSceneState scenMode = DBUtils.getInstance().getScenMode();
        if (scenMode != null) {
            this.scene_list = scenMode.getScene_list();
        }
    }

    public void notifyDataSetChangedData() {
        RespSceneState scenMode = DBUtils.getInstance().getScenMode();
        if (scenMode != null) {
            this.scene_list = scenMode.getScene_list();
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public DeviceViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new DeviceViewHolder(LayoutInflater.from(this.mContext).inflate(R.layout.adapter_security_devices, viewGroup, false), i);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x012d  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(final DeviceViewHolder deviceViewHolder, final int i) {
        int i2;
        String string;
        final int i3;
        if (i == 0) {
            deviceViewHolder.relativeLayout.setBackgroundResource(R.drawable.shape_corner_security_up);
        } else if (i > 0 && this.mList.size() - 1 != i) {
            deviceViewHolder.relativeLayout.setBackgroundResource(R.drawable.shape_corner_security);
        } else {
            deviceViewHolder.relativeLayout.setBackgroundResource(R.drawable.shape_corner_security_down);
        }
        final DeviceInfo deviceInfo = this.mList.get(i);
        AppLog.log("deviceInfo = " + deviceInfo);
        if (deviceInfo == null) {
            return;
        }
        if (deviceInfo.getDeviceType() == 1) {
            deviceViewHolder.icon.setImageResource(R.drawable.add_type_item_home_base);
        } else {
            String deviceModel = deviceInfo.getDeviceModel();
            AppLog.log("model = " + deviceModel);
            deviceViewHolder.icon.setImageResource(CameraUtils.getModeImage(deviceModel, deviceViewHolder.context));
        }
        deviceViewHolder.cameraName.setText(deviceInfo.getName());
        if (deviceInfo.getDeviceType() == 1) {
            List<DeviceInfo> deviceItems = deviceInfo.getDeviceItems();
            if (deviceItems == null || deviceItems.size() == 0) {
                i2 = 1;
            } else {
                i2 = MMKVUtils.getSceneMode().getInt("scene_mode" + deviceItems.get(0).getDeviceSn(), 0);
            }
        } else {
            i2 = MMKVUtils.getSceneMode().getInt("scene_mode" + deviceInfo.getDeviceSn(), 0);
        }
        AppLog.log(deviceInfo.getName() + "获取--->" + i2);
        if (i2 == 1) {
            string = this.mContext.getString(R.string.tab_security_home_mode);
        } else {
            if (i2 == 2) {
                string = this.mContext.getString(R.string.tab_security_away_mode);
                i3 = 1;
            } else if (i2 != 0) {
                string = "";
            } else {
                string = this.mContext.getString(R.string.tab_security_disarmed_mode);
                i3 = 2;
            }
            deviceViewHolder.modeName.setText(string);
            if (deviceInfo.getShareLevel() == 1) {
                deviceViewHolder.shareName.setVisibility(8);
            }
            deviceViewHolder.relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.xm.adorcam.adapter.SecurityDevicesAdapter.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (deviceInfo.getShareLevel() == 3) {
                        Toast.makeText(SecurityDevicesAdapter.this.mContext, SecurityDevicesAdapter.this.mContext.getString(R.string.does_not_support_settings), 0).show();
                        return;
                    }
                    if (deviceInfo.getDeviceType() == 1 && SecurityDevicesAdapter.this.isDeviceHaveItems(deviceInfo)) {
                        SnackBarUtils.topWarnMessage(deviceViewHolder.view, deviceViewHolder.context.getString(R.string.security_mode_not_set_str));
                        return;
                    }
                    Intent intent = new Intent(SecurityDevicesAdapter.this.mContext, (Class<?>) FragmentSettingActivity.class);
                    intent.putExtra("index", i);
                    intent.putExtra("mode", i3);
                    AppLog.log("mode--->" + i3);
                    intent.putExtra(Constants.Intent.INTENT_KEY, 1);
                    SecurityDevicesAdapter.this.mContext.startActivity(intent);
                }
            });
        }
        i3 = 0;
        deviceViewHolder.modeName.setText(string);
        if (deviceInfo.getShareLevel() == 1) {
            deviceViewHolder.shareName.setVisibility(8);
        }
        deviceViewHolder.relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.xm.adorcam.adapter.SecurityDevicesAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (deviceInfo.getShareLevel() == 3) {
                    Toast.makeText(SecurityDevicesAdapter.this.mContext, SecurityDevicesAdapter.this.mContext.getString(R.string.does_not_support_settings), 0).show();
                    return;
                }
                if (deviceInfo.getDeviceType() == 1 && SecurityDevicesAdapter.this.isDeviceHaveItems(deviceInfo)) {
                    SnackBarUtils.topWarnMessage(deviceViewHolder.view, deviceViewHolder.context.getString(R.string.security_mode_not_set_str));
                    return;
                }
                Intent intent = new Intent(SecurityDevicesAdapter.this.mContext, (Class<?>) FragmentSettingActivity.class);
                intent.putExtra("index", i);
                intent.putExtra("mode", i3);
                AppLog.log("mode--->" + i3);
                intent.putExtra(Constants.Intent.INTENT_KEY, 1);
                SecurityDevicesAdapter.this.mContext.startActivity(intent);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<DeviceInfo> list = this.mList;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isDeviceHaveItems(DeviceInfo deviceInfo) {
        List<DeviceInfo> deviceItems = deviceInfo.getDeviceItems();
        return deviceItems == null || deviceItems.size() == 0;
    }

    public class DeviceViewHolder extends RecyclerView.ViewHolder {
        private TextView cameraName;
        private Context context;
        private ImageView icon;
        private TextView modeName;
        private RelativeLayout relativeLayout;
        private TextView shareName;
        private View view;

        public DeviceViewHolder(View view, int i) {
            super(view);
            this.view = view;
            this.context = view.getContext();
            this.relativeLayout = (RelativeLayout) view.findViewById(R.id.a_security_device_item);
            this.icon = (ImageView) view.findViewById(R.id.a_security_item_icon);
            this.cameraName = (TextView) view.findViewById(R.id.a_security_device_name);
            this.shareName = (TextView) view.findViewById(R.id.a_security_device_share_name);
            this.modeName = (TextView) view.findViewById(R.id.a_security_mode_name);
        }
    }
}
