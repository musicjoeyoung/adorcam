package com.xm.adorcam.activity.device;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.wuhenzhizao.titlebar.widget.CommonTitleBar;
import com.xm.adorcam.R;
import com.xm.adorcam.activity.BaseActivity;
import com.xm.adorcam.entity.DeviceInfo;
import com.xm.adorcam.utils.DBUtils;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class GatewayPairedDeviceActivity extends BaseActivity {
    private DeviceInfo mDeviceInfo;
    private RecyclerView mDeviceRv;
    private List<DeviceInfo> mItemList;
    private TextView mNameTv;
    private CommonTitleBar mTitleBar;

    @Override // com.xm.adorcam.activity.BaseActivity
    protected int initLayout() {
        return R.layout.activity_gateway_paired_device;
    }

    @Override // com.xm.adorcam.activity.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mDeviceInfo = DBUtils.getInstance().getDeviceInfo(getIntent().getStringExtra("device_sn"));
        initView();
    }

    private void initView() {
        CommonTitleBar commonTitleBar = (CommonTitleBar) findViewById(R.id.gateway_paired_device_title_bar);
        this.mTitleBar = commonTitleBar;
        commonTitleBar.setListener(new CommonTitleBar.OnTitleBarListener() { // from class: com.xm.adorcam.activity.device.GatewayPairedDeviceActivity.1
            @Override // com.wuhenzhizao.titlebar.widget.CommonTitleBar.OnTitleBarListener
            public void onClicked(View view, int i, String str) {
                if (i == 2) {
                    GatewayPairedDeviceActivity.this.finish();
                }
            }
        });
        this.mDeviceRv = (RecyclerView) findViewById(R.id.gateway_paired_device_rv);
        TextView textView = (TextView) findViewById(R.id.gateway_paired_device_name_tv);
        this.mNameTv = textView;
        DeviceInfo deviceInfo = this.mDeviceInfo;
        if (deviceInfo != null) {
            textView.setText(deviceInfo.getName());
            this.mItemList = this.mDeviceInfo.getDeviceItems();
        }
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(1);
        this.mDeviceRv.setLayoutManager(linearLayoutManager);
        if (this.mDeviceInfo == null) {
            return;
        }
        this.mDeviceRv.setAdapter(new MyAdapter(this.mDeviceInfo));
    }

    class MyAdapter extends RecyclerView.Adapter<MyViewHolder> {
        private List<DeviceInfo> mDeviceItemList;

        MyAdapter(DeviceInfo deviceInfo) {
            this.mDeviceItemList = deviceInfo.getDeviceItems();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public MyViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            return new MyViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.gateway_paired_device_item, viewGroup, false));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public void onBindViewHolder(MyViewHolder myViewHolder, int i) {
            myViewHolder.mNameTv.setText(this.mDeviceItemList.get(i).getName());
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            List<DeviceInfo> list = this.mDeviceItemList;
            if (list == null) {
                return 0;
            }
            return list.size();
        }

        class MyViewHolder extends RecyclerView.ViewHolder {
            private TextView mNameTv;

            public MyViewHolder(View view) {
                super(view);
                this.mNameTv = (TextView) view.findViewById(R.id.item_gateway_paired_device_name_tv);
            }
        }
    }
}
