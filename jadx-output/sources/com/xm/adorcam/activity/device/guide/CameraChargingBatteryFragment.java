package com.xm.adorcam.activity.device.guide;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.xm.adorcam.R;
import com.xm.adorcam.activity.device.AddGuideActivity;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class CameraChargingBatteryFragment extends GuideBase {
    Button nextBT;
    private View rootView;
    TextView title;
    private ViewPager viewPager;

    @Override // com.xm.adorcam.activity.device.guide.GuideBase
    public void cleanData() {
    }

    @Override // com.xm.adorcam.activity.device.guide.GuideBase
    public void fetchData() {
        TextView textView = this.title;
        if (textView == null) {
            return;
        }
        textView.setText(getString(R.string.add_device_guide_charging_charging_method));
    }

    public void nextPager() {
        AddGuideActivity addGuideActivity = (AddGuideActivity) getActivity();
        ArrayList<GuideBase> list = addGuideActivity.fragmentAdapter.getList();
        if (this.viewPager.getCurrentItem() != list.size() - 1) {
            while (this.viewPager.getCurrentItem() != list.size() - 1) {
                list.remove(list.size() - 1);
            }
        }
        MountCameraFragment mountCameraFragment = new MountCameraFragment();
        list.add(mountCameraFragment);
        mountCameraFragment.setViewPager(this.viewPager);
        mountCameraFragment.setTitleTextView(this.title);
        addGuideActivity.fragmentAdapter.setList(list);
        ViewPager viewPager = this.viewPager;
        viewPager.setCurrentItem(viewPager.getCurrentItem() + 1);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        if (this.rootView == null) {
            View viewInflate = layoutInflater.inflate(R.layout.guide_charging_battery, viewGroup, false);
            this.rootView = viewInflate;
            Button button = (Button) viewInflate.findViewById(R.id.guide_charging_battery_next_bt);
            this.nextBT = button;
            button.setOnClickListener(new View.OnClickListener() { // from class: com.xm.adorcam.activity.device.guide.CameraChargingBatteryFragment.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    CameraChargingBatteryFragment.this.nextPager();
                }
            });
        }
        return this.rootView;
    }

    @Override // com.xm.adorcam.activity.device.guide.GuideBase
    public void setTitleTextView(TextView textView) {
        this.title = textView;
    }

    @Override // com.xm.adorcam.activity.device.guide.GuideBase
    public void setViewPager(ViewPager viewPager) {
        this.viewPager = viewPager;
    }
}
