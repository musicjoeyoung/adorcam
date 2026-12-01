package com.xm.adorcam.activity.device.guide;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.xm.adorcam.R;

/* JADX INFO: loaded from: classes2.dex */
public class HomeBaseBindingSuccessFragment extends GuideBase {
    private RelativeLayout mBindingSuccessRl;
    private Button mDoneBtn;
    private TextView mTitleTv;
    private TextView mVersionTv;
    private View mView;
    private ViewPager mViewPager;

    @Override // com.xm.adorcam.activity.device.guide.GuideBase
    public void cleanData() {
    }

    @Override // com.xm.adorcam.activity.device.guide.GuideBase
    public void fetchData() {
        this.mTitleTv.setText(R.string.add_device_type_home_base);
    }

    @Override // com.xm.adorcam.activity.device.guide.GuideBase
    public void setTitleTextView(TextView textView) {
        this.mTitleTv = textView;
    }

    @Override // com.xm.adorcam.activity.device.guide.GuideBase
    public void setViewPager(ViewPager viewPager) {
        this.mViewPager = viewPager;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(R.layout.fragment_guide_home_base_binding, viewGroup, false);
        this.mView = viewInflate;
        RelativeLayout relativeLayout = (RelativeLayout) viewInflate.findViewById(R.id.home_base_binding_success_rl);
        this.mBindingSuccessRl = relativeLayout;
        relativeLayout.setVisibility(0);
        this.mVersionTv = (TextView) this.mView.findViewById(R.id.home_base_binding_version_tv);
        this.mVersionTv.setText(getString(R.string.add_device_guide_home_base_add_version) + "2.1.4.0");
        Button button = (Button) this.mView.findViewById(R.id.home_base_binding_success_btn);
        this.mDoneBtn = button;
        button.setOnClickListener(new View.OnClickListener() { // from class: com.xm.adorcam.activity.device.guide.HomeBaseBindingSuccessFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                HomeBaseBindingSuccessFragment.this.getActivity().setResult(200);
                HomeBaseBindingSuccessFragment.this.getActivity().finish();
            }
        });
        return this.mView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
    }
}
