package com.xm.adorcam.activity.device.guide;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.xm.adorcam.R;
import com.xm.adorcam.utils.AppLog;

/* JADX INFO: loaded from: classes2.dex */
public class AddDeviceHelpFragment extends GuideBase {
    private TextView helpTV;
    private View rootView;
    private TextView titleView;
    private ViewPager viewPager;

    @Override // com.xm.adorcam.activity.device.guide.GuideBase
    public void cleanData() {
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        if (this.rootView == null) {
            View viewInflate = layoutInflater.inflate(R.layout.guide_not_voice_prompt, viewGroup, false);
            this.rootView = viewInflate;
            initView(viewInflate);
        }
        return this.rootView;
    }

    public void nextPager() {
        ViewPager viewPager = this.viewPager;
        viewPager.setCurrentItem(viewPager.getCurrentItem() + 1);
    }

    @Override // com.xm.adorcam.activity.device.guide.GuideBase
    public void setViewPager(ViewPager viewPager) {
        this.viewPager = viewPager;
    }

    @Override // com.xm.adorcam.activity.device.guide.GuideBase
    public void setTitleTextView(TextView textView) {
        this.titleView = textView;
    }

    @Override // com.xm.adorcam.activity.device.guide.GuideBase
    public void fetchData() {
        AppLog.log("AddDeviceHelpFragment----->fetchData");
        TextView textView = this.titleView;
        if (textView != null) {
            textView.setText(R.string.add_device_guide_help);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        AppLog.log("AddDeviceHelpFragment----->onResume");
    }

    private void initView(View view) {
        this.helpTV = (TextView) view.findViewById(R.id.add_device_guide_help_tv);
        this.helpTV.setText(getString(R.string.add_device_guide_help_message_1) + "\n\n" + getString(R.string.add_device_guide_help_message_2) + "\n\n" + getString(R.string.add_device_guide_help_message_3) + "\n\n" + getString(R.string.add_device_guide_help_message_4) + "\n\n" + getString(R.string.add_device_guide_help_message_5) + "\n\n" + getString(R.string.add_device_guide_help_message_6) + "\n\n" + getString(R.string.add_device_guide_help_message_7));
    }
}
