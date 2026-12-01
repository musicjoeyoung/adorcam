package com.xm.adorcam.activity.device.guide;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.xm.adorcam.R;
import com.xm.adorcam.activity.device.AddGuideActivity;
import com.xm.adorcam.utils.Format;

/* JADX INFO: loaded from: classes2.dex */
public class ChangeNameFragment extends GuideBase {
    private Button continueBT;
    private TextWatcher editclick = new TextWatcher() { // from class: com.xm.adorcam.activity.device.guide.ChangeNameFragment.2
        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            ChangeNameFragment.this.nameIsEmpty();
        }
    };
    private EditText nameET;
    private View rootView;
    TextView title;
    private ViewPager viewPager;

    @Override // com.xm.adorcam.activity.device.guide.GuideBase
    public void cleanData() {
    }

    public void nextPager() {
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        if (this.rootView == null) {
            View viewInflate = layoutInflater.inflate(R.layout.guide_device_name, viewGroup, false);
            this.rootView = viewInflate;
            EditText editText = (EditText) viewInflate.findViewById(R.id.guide_change_name_et);
            this.nameET = editText;
            Format.setEditTextInhibitInputSpaChat(editText);
            Button button = (Button) this.rootView.findViewById(R.id.guide_change_name_continue);
            this.continueBT = button;
            button.setOnClickListener(new View.OnClickListener() { // from class: com.xm.adorcam.activity.device.guide.ChangeNameFragment.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    ChangeNameFragment changeNameFragment = ChangeNameFragment.this;
                    changeNameFragment.changeCameraName(changeNameFragment.nameET.getText().toString());
                }
            });
            this.rootView.findViewById(R.id.camera_motion_title_bar).setVisibility(8);
        }
        this.nameET.addTextChangedListener(this.editclick);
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
        this.title.setText(getString(R.string.add_device_guide_camera_device_name));
        nameIsEmpty();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void changeCameraName(String str) {
        AddGuideActivity addGuideActivity = (AddGuideActivity) getActivity();
        addGuideActivity.installName = str;
        addGuideActivity.closeFragment();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void nameIsEmpty() {
        if (this.nameET.getText().toString().isEmpty()) {
            this.continueBT.setBackgroundResource(R.drawable.guide_not_next_icon);
            this.continueBT.setClickable(false);
        } else {
            this.continueBT.setBackgroundResource(R.drawable.bt_green_selector_duf);
            this.continueBT.setClickable(true);
        }
    }
}
