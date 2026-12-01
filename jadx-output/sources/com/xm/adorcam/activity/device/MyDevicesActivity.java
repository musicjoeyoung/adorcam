package com.xm.adorcam.activity.device;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.wuhenzhizao.titlebar.widget.CommonTitleBar;
import com.xm.adorcam.R;
import com.xm.adorcam.activity.BaseActivity;
import com.xm.adorcam.activity.camera.CameraSettingsActivity;
import com.xm.adorcam.adapter.MyDevicesAdapter;
import com.xm.adorcam.entity.DeviceInfo;
import com.xm.adorcam.utils.AppLog;
import com.xm.adorcam.utils.DBUtils;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;

/* JADX INFO: loaded from: classes2.dex */
public class MyDevicesActivity extends BaseActivity {
    private MyDevicesAdapter adapter;
    private View footerView;
    private View headerView;
    private SwipeRefreshLayout mRefreshLayout;
    private SwipeRecyclerView recyclerView;
    private CommonTitleBar titleBar;

    @Override // com.xm.adorcam.activity.BaseActivity
    protected int initLayout() {
        return R.layout.activity_my_devices;
    }

    @Override // com.xm.adorcam.activity.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
    }

    private void initView() {
        CommonTitleBar commonTitleBar = (CommonTitleBar) findViewById(R.id.my_devices_title_bar);
        this.titleBar = commonTitleBar;
        commonTitleBar.getCenterTextView().getPaint().setFakeBoldText(true);
        this.recyclerView = (SwipeRecyclerView) findViewById(R.id.my_devices_recycler_view);
        this.mRefreshLayout = (SwipeRefreshLayout) findViewById(R.id.my_devices_refresh_layout);
        this.titleBar.setListener(new CommonTitleBar.OnTitleBarListener() { // from class: com.xm.adorcam.activity.device.MyDevicesActivity.1
            @Override // com.wuhenzhizao.titlebar.widget.CommonTitleBar.OnTitleBarListener
            public void onClicked(View view, int i, String str) {
                if (i == 2) {
                    MyDevicesActivity.this.finish();
                } else if (i == 4) {
                    MyDevicesActivity.this.startActivity(new Intent(MyDevicesActivity.this, (Class<?>) AddDeviceTypeActivity.class));
                    MyDevicesActivity.this.finish();
                }
            }
        });
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(1);
        this.recyclerView.setLayoutManager(linearLayoutManager);
        this.recyclerView.setHasFixedSize(true);
        MyDevicesAdapter myDevicesAdapter = new MyDevicesAdapter(this, DBUtils.getInstance().getHomeBaseList());
        this.adapter = myDevicesAdapter;
        myDevicesAdapter.setAdapterMyDevicesCall(new MyDevicesAdapter.AdapterMyDevicesCall() { // from class: com.xm.adorcam.activity.device.MyDevicesActivity.2
            @Override // com.xm.adorcam.adapter.MyDevicesAdapter.AdapterMyDevicesCall
            public void onCall(DeviceInfo deviceInfo, boolean z) {
                Intent intent;
                AppLog.log("isGatewayCamera = " + z);
                AppLog.log("deviceInfo = " + deviceInfo);
                if (deviceInfo.getDeviceType() == 1 && !z) {
                    intent = new Intent(MyDevicesActivity.this, (Class<?>) GatewaySettingActivity.class);
                    intent.putExtra("device_sn", deviceInfo.getDeviceSn());
                } else if (deviceInfo.getDeviceType() != 2 && !z) {
                    intent = null;
                } else if (deviceInfo.getShareLevel() == 1 || deviceInfo.getShareLevel() == 2) {
                    intent = new Intent(MyDevicesActivity.this, (Class<?>) CameraSettingsActivity.class);
                    intent.putExtra("device_sn", deviceInfo.getDeviceSn());
                } else {
                    MyDevicesActivity myDevicesActivity = MyDevicesActivity.this;
                    Toast.makeText(myDevicesActivity, myDevicesActivity.getString(R.string.does_not_support_settings), 0).show();
                    return;
                }
                MyDevicesActivity.this.startActivity(intent);
                MyDevicesActivity.this.finish();
            }
        });
        this.recyclerView.setAdapter(this.adapter);
    }
}
