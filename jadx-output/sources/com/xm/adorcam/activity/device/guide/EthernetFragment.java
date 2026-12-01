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
public class EthernetFragment extends GuideBase {
    Button nextBT;
    private TextView powerTV;
    private View rootView;
    private TextView routerTV;
    private TextView title;
    private ViewPager viewPager;

    @Override // com.xm.adorcam.activity.device.guide.GuideBase
    public void cleanData() {
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        if (this.rootView == null) {
            View viewInflate = layoutInflater.inflate(R.layout.guide_ethernet, viewGroup, false);
            this.rootView = viewInflate;
            Button button = (Button) viewInflate.findViewById(R.id.guide_ethernet_bt);
            this.nextBT = button;
            button.setOnClickListener(new View.OnClickListener() { // from class: com.xm.adorcam.activity.device.guide.EthernetFragment.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    EthernetFragment.this.nextPager();
                }
            });
            this.routerTV = (TextView) this.rootView.findViewById(R.id.guide_ethernet_router_tv);
            this.powerTV = (TextView) this.rootView.findViewById(R.id.guide_ethernet_power_tv);
        }
        return this.rootView;
    }

    @Override // com.xm.adorcam.activity.device.guide.GuideBase
    public void setViewPager(ViewPager viewPager) {
        this.viewPager = viewPager;
    }

    @Override // com.xm.adorcam.activity.device.guide.GuideBase
    public void setTitleTextView(TextView textView) {
        this.title = textView;
    }

    @Override // com.xm.adorcam.activity.device.guide.GuideBase
    public void fetchData() {
        this.title.setText(getString(R.string.fragment_homebase_add));
    }

    public void nextPager() {
        AddGuideActivity addGuideActivity = (AddGuideActivity) getActivity();
        ArrayList<GuideBase> list = addGuideActivity.fragmentAdapter.getList();
        if (this.viewPager.getCurrentItem() != list.size() - 1 && this.viewPager.getCurrentItem() != list.size() - 1) {
            list.remove(list.size() - 1);
        }
        PhoneConnectRouterFragment phoneConnectRouterFragment = new PhoneConnectRouterFragment();
        list.add(phoneConnectRouterFragment);
        phoneConnectRouterFragment.setViewPager(this.viewPager);
        phoneConnectRouterFragment.setTitleTextView(this.title);
        addGuideActivity.fragmentAdapter.setList(list);
        ViewPager viewPager = this.viewPager;
        viewPager.setCurrentItem(viewPager.getCurrentItem() + 1);
    }
}
