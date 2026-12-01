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
public class MountCameraFragment extends GuideBase {
    TextView messageTV;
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
        if (textView != null) {
            textView.setText(getString(R.string.add_device_guide_mount_camera_title));
        }
    }

    public void nextPager() {
        AddGuideActivity addGuideActivity = (AddGuideActivity) getActivity();
        ArrayList<GuideBase> list = addGuideActivity.fragmentAdapter.getList();
        if (this.viewPager.getCurrentItem() != list.size() - 1) {
            while (this.viewPager.getCurrentItem() != list.size() - 1) {
                list.remove(list.size() - 1);
            }
        }
        PreviewEffectFragment previewEffectFragment = new PreviewEffectFragment();
        list.add(previewEffectFragment);
        previewEffectFragment.setViewPager(this.viewPager);
        previewEffectFragment.setTitleTextView(this.title);
        addGuideActivity.fragmentAdapter.setList(list);
        ViewPager viewPager = this.viewPager;
        viewPager.setCurrentItem(viewPager.getCurrentItem() + 1);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        if (this.rootView == null) {
            View viewInflate = layoutInflater.inflate(R.layout.guide_mount_camera, viewGroup, false);
            this.rootView = viewInflate;
            this.nextBT = (Button) viewInflate.findViewById(R.id.guide_mount_camera_next_bt);
            this.messageTV = (TextView) this.rootView.findViewById(R.id.guide_mount_camera_message);
            this.nextBT.setOnClickListener(new View.OnClickListener() { // from class: com.xm.adorcam.activity.device.guide.MountCameraFragment.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    MountCameraFragment.this.nextPager();
                }
            });
        }
        this.messageTV.setText("1: " + getString(R.string.add_device_guide_mount_camera_tips_1) + "\n\n2: " + getString(R.string.add_device_guide_mount_camera_tips_2) + "\n\n3: " + getString(R.string.add_device_guide_mount_camera_tips_3) + "\n\n4: " + getString(R.string.add_device_guide_mount_camera_tips_4) + "\n\n5: " + getString(R.string.add_device_guide_mount_camera_tips_5) + "\n\n6: " + getString(R.string.add_device_guide_mount_camera_tips_6));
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
