package com.xm.adorcam.activity.home;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TabHost;
import android.widget.TabWidget;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTabHost;
import com.blankj.utilcode.util.SPUtils;
import com.bumptech.glide.Glide;
import com.google.android.material.navigation.NavigationView;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.wuhenzhizao.titlebar.widget.CommonTitleBar;
import com.xm.adorcam.R;
import com.xm.adorcam.activity.device.MyDevicesActivity;
import com.xm.adorcam.activity.user.AboutActivity;
import com.xm.adorcam.activity.user.AccountSettingActivity;
import com.xm.adorcam.activity.user.AppSettingActivity;
import com.xm.adorcam.activity.user.FamilyAndGuestsActivity;
import com.xm.adorcam.activity.user.HelpActivity;
import com.xm.adorcam.common.Constants;
import com.xm.adorcam.entity.HttpErrorInfo;
import com.xm.adorcam.entity.Result;
import com.xm.adorcam.entity.UserInfo;
import com.xm.adorcam.entity.bus.ABusBase;
import com.xm.adorcam.utils.AndroidBottomSoftBar;
import com.xm.adorcam.utils.AppLog;
import com.xm.adorcam.utils.DBUtils;
import com.xm.adorcam.utils.FileUtils;
import com.xm.adorcam.utils.NetWorkUtils;
import com.xm.adorcam.utils.OkHttpUtil;
import com.xm.adorcam.utils.SnackBarUtils;
import com.xm.adorcam.utils.XMAccountController;
import com.xm.adorcam.utils.XMActivityManager;
import com.xm.adorcam.utils.cache.MMKVUtils;
import com.xm.adorcam.views.NiceImageView;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Locale;
import okhttp3.Call;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;
import q.rorbin.badgeview.QBadgeView;

/* JADX INFO: loaded from: classes2.dex */
public class HomeTabHostActivity extends FragmentActivity implements TabHost.OnTabChangeListener {
    private TextView allReadTv;
    private NiceImageView avatarIcon;
    private TextView deleteTv;
    private DrawerLayout drawerLayout;
    private TextView emailTv;
    String filePath;
    private HomeHandler handler;
    String intentSn;
    public boolean isGift;
    public LayoutInflater layoutInflater;
    QBadgeView mBadgeView;
    private long mExitTime;
    public FragmentTabHost mTabHost;
    private CommonTitleBar menuTitleBar;
    private NavigationView navigationView;
    private TextView niceNameTv;
    boolean openActivity;
    private RelativeLayout relativeLayout;
    private LinearLayout right;
    private TextView selectTv;
    private Class[] fragmentArray = {DevListFragment.class, EventFragment.class, SecurityFragment.class, ExploreFragment.class};
    private int[] mImageViewArray = {R.drawable.tab_devices_selector, R.drawable.tab_events_selector, R.drawable.tab_security_selector, R.drawable.tab_explore_selector};
    private int[] mTextviewArray = {R.string.tab_devices, R.string.tab_events, R.string.tab_security, R.string.tab_explore};

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_tab_host_layout);
        AndroidBottomSoftBar.assistActivity(findViewById(android.R.id.content), this);
        initView();
        int intExtra = getIntent().getIntExtra(NotificationCompat.CATEGORY_EVENT, 0);
        this.handler = new HomeHandler(this);
        AppLog.log("跳转 event----->" + intExtra);
        XMActivityManager.getInstance().addActivity(this);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
    }

    @Override // android.widget.TabHost.OnTabChangeListener
    public void onTabChanged(String str) {
        AppLog.log("TabChanged---->" + str);
        if (str.equals(getString(R.string.tab_events))) {
            MMKVUtils.getNewEventNumInstant().encode(Constants.TAG_BADGE, false);
        } else if (str.equals(getString(R.string.tab_explore))) {
            MMKVUtils.getUserInstant().putBoolean("AnnounceMessage_explore_enable", false);
            this.isGift = false;
        }
        updateTab();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        int intExtra = getIntent().getIntExtra(NotificationCompat.CATEGORY_EVENT, 0);
        this.intentSn = getIntent().getStringExtra("camera_sn");
        AppLog.log(" 跳转 event----->" + intExtra);
        setTab(intExtra);
    }

    public String getIntentSn() {
        return this.intentSn;
    }

    public void setTab(int i) {
        AppLog.log("跳转----》" + i);
        this.mTabHost.setCurrentTab(i);
        updateTab();
    }

    public void updateTab() {
        this.mImageViewArray[3] = this.isGift ? R.drawable.icon_gift : R.drawable.tab_explore_selector;
        TabWidget tabWidget = this.mTabHost.getTabWidget();
        for (int i = 0; i < tabWidget.getChildCount(); i++) {
            View childAt = tabWidget.getChildAt(i);
            ImageView imageView = (ImageView) childAt.findViewById(R.id.imageview);
            if (i == this.mTabHost.getCurrentTab()) {
                ((TextView) childAt.findViewById(R.id.textview)).setTextColor(Color.parseColor("#2CCAB1"));
                imageView.setImageResource(this.mImageViewArray[i]);
                if (i == 1) {
                    if (MMKVUtils.getNewEventNumInstant().getBoolean(Constants.TAG_BADGE, false)) {
                        this.mBadgeView.setBadgeNumber(-1);
                    } else {
                        this.mBadgeView.setBadgeNumber(0);
                    }
                }
            } else {
                ((TextView) childAt.findViewById(R.id.textview)).setTextColor(Color.parseColor("#999999"));
                imageView.setImageResource(this.mImageViewArray[i]);
            }
        }
    }

    public void setRelativeLayoutVisibility(int i) {
        this.relativeLayout.setVisibility(i);
    }

    public void setTabHostVisibility(int i) {
        this.mTabHost.setVisibility(i);
    }

    public TextView getAllReadTv() {
        return this.allReadTv;
    }

    public TextView getDeleteTv() {
        return this.deleteTv;
    }

    public TextView getSelectTv() {
        return this.selectTv;
    }

    private void initView() {
        this.right = (LinearLayout) findViewById(R.id.a_home_right);
        this.layoutInflater = LayoutInflater.from(this);
        this.navigationView = (NavigationView) findViewById(R.id.nav_view);
        this.drawerLayout = (DrawerLayout) findViewById(R.id.activity_na);
        this.avatarIcon = (NiceImageView) findViewById(R.id.user_menu_user_image);
        this.niceNameTv = (TextView) findViewById(R.id.user_menu_user_name);
        this.emailTv = (TextView) findViewById(R.id.user_menu_user_email);
        this.avatarIcon.isCircle(true);
        this.menuTitleBar = (CommonTitleBar) this.navigationView.findViewById(R.id.user_menu_title_bar);
        this.mTabHost = (FragmentTabHost) findViewById(R.id.home_tab_host);
        this.selectTv = (TextView) findViewById(R.id.home_tab_select_num);
        this.deleteTv = (TextView) findViewById(R.id.home_tab_select_delete);
        this.allReadTv = (TextView) findViewById(R.id.home_tab_all_read);
        this.relativeLayout = (RelativeLayout) findViewById(R.id.home_tab_delete);
        this.mTabHost.setup(this, getSupportFragmentManager(), R.id.home_tab_frame_layout);
        int length = this.fragmentArray.length;
        for (int i = 0; i < length; i++) {
            TabHost.TabSpec indicator = this.mTabHost.newTabSpec(getString(this.mTextviewArray[i])).setIndicator(getTabItemView(i));
            Bundle bundle = new Bundle();
            if (i == 2) {
                bundle.putInt(Constants.Intent.INTENT_KEY, 0);
            }
            this.mTabHost.addTab(indicator, this.fragmentArray[i], bundle);
        }
        this.mTabHost.setOnTabChangedListener(this);
        ViewGroup.LayoutParams layoutParams = this.navigationView.getLayoutParams();
        layoutParams.width = (getResources().getDisplayMetrics().widthPixels * 2) / 2;
        this.navigationView.setLayoutParams(layoutParams);
        this.drawerLayout.addDrawerListener(new DrawerLayout.DrawerListener() { // from class: com.xm.adorcam.activity.home.HomeTabHostActivity.1
            @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
            public void onDrawerClosed(View view) {
            }

            @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
            public void onDrawerOpened(View view) {
            }

            @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
            public void onDrawerSlide(View view, float f) {
            }

            @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
            public void onDrawerStateChanged(int i2) {
            }
        });
        this.menuTitleBar.setListener(new CommonTitleBar.OnTitleBarListener() { // from class: com.xm.adorcam.activity.home.HomeTabHostActivity.2
            @Override // com.wuhenzhizao.titlebar.widget.CommonTitleBar.OnTitleBarListener
            public void onClicked(View view, int i2, String str) {
                if (i2 == 2 && HomeTabHostActivity.this.drawerLayout.isDrawerOpen(HomeTabHostActivity.this.navigationView)) {
                    HomeTabHostActivity.this.drawerLayout.closeDrawer(HomeTabHostActivity.this.navigationView);
                }
            }
        });
        try {
            if (getPackageManager().getPackageInfo(getPackageName(), 0).versionCode > 99999) {
                AppLog.log("版本号为数超出，请检查 versionCode 是否正确了，或者动态修改版本号");
                int i2 = 0 / 0;
            }
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }
        this.menuTitleBar.postDelayed(new Runnable() { // from class: com.xm.adorcam.activity.home.HomeTabHostActivity$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m1672xb92804d3();
            }
        }, 10000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: requestNotify, reason: merged with bridge method [inline-methods] */
    public void m1672xb92804d3() {
        if (Build.VERSION.SDK_INT >= 33) {
            try {
                int i = SPUtils.getInstance().getInt("request_notify_count");
                if (i < 3) {
                    if (ContextCompat.checkSelfPermission(this, "android.permission.POST_NOTIFICATIONS") != 0) {
                        requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"}, 0);
                    }
                    SPUtils.getInstance().put("request_notify_count", i + 1);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void newEventMessage(ABusBase aBusBase) {
        QBadgeView qBadgeView;
        String type = aBusBase.getType();
        type.hashCode();
        if (type.equals(Constants.BUS_MQTT_NEW_EVENT) && (qBadgeView = this.mBadgeView) != null && qBadgeView.getBadgeNumber() == 0) {
            this.mBadgeView.setBadgeNumber(-1);
        }
    }

    public FragmentTabHost getTabHost() {
        return this.mTabHost;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        if (this.openActivity) {
            this.drawerLayout.closeDrawer(this.navigationView);
        }
        if (EventBus.getDefault().isRegistered(this)) {
            return;
        }
        EventBus.getDefault().register(this);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        this.openActivity = false;
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
        getUserInfo();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        XMActivityManager.getInstance().finishActivityAllFilter();
    }

    public void onUserMenuInfo(View view) {
        startActivity(new Intent(this, (Class<?>) AccountSettingActivity.class));
        this.openActivity = true;
    }

    public void onUserMenuDevices(View view) {
        startActivity(new Intent(this, (Class<?>) MyDevicesActivity.class));
        this.openActivity = true;
    }

    public void onUserMenuGuests(View view) {
        startActivity(new Intent(this, (Class<?>) FamilyAndGuestsActivity.class));
        this.openActivity = true;
    }

    public void onUserMenuSetting(View view) {
        startActivity(new Intent(this, (Class<?>) AppSettingActivity.class));
        this.openActivity = true;
    }

    public void onUserMenuHelp(View view) {
        startActivity(new Intent(this, (Class<?>) HelpActivity.class));
        this.openActivity = true;
    }

    public void onUserMenuAbout(View view) {
        startActivity(new Intent(this, (Class<?>) AboutActivity.class));
        this.openActivity = true;
    }

    public void clickMenu() {
        if (this.drawerLayout.isDrawerOpen(this.navigationView)) {
            this.drawerLayout.closeDrawer(this.navigationView);
        } else {
            this.drawerLayout.openDrawer(this.navigationView);
        }
    }

    private View getTabItemView(int i) {
        View viewInflate = this.layoutInflater.inflate(R.layout.fragment_tab_item_view, (ViewGroup) null);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.imageview);
        TextView textView = (TextView) viewInflate.findViewById(R.id.textview);
        if (i == 1) {
            if (this.mBadgeView == null) {
                this.mBadgeView = new QBadgeView(this);
            }
            this.mBadgeView.bindTarget(imageView);
            if (MMKVUtils.getNewEventNumInstant().getBoolean(Constants.TAG_BADGE, false)) {
                this.mBadgeView.setBadgeNumber(-1);
            } else {
                this.mBadgeView.setBadgeNumber(0);
            }
        }
        if (i == 0) {
            imageView.setImageResource(this.mImageViewArray[i]);
            textView.setText(this.mTextviewArray[i]);
            textView.setTextColor(Color.parseColor("#2CCAB1"));
        } else {
            imageView.setImageResource(this.mImageViewArray[i]);
            textView.setText(this.mTextviewArray[i]);
            textView.setTextColor(Color.parseColor("#999999"));
        }
        return viewInflate;
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4) {
            if (this.drawerLayout.isDrawerOpen(this.navigationView)) {
                this.drawerLayout.closeDrawer(this.navigationView);
                return false;
            }
            if (dispatchFragmentBackEvent()) {
                return false;
            }
            if (System.currentTimeMillis() - this.mExitTime > 2000) {
                Toast.makeText(this, getString(R.string.press_again_to_exit), 0).show();
                this.mExitTime = System.currentTimeMillis();
                return true;
            }
            finish();
            return true;
        }
        return super.onKeyDown(i, keyEvent);
    }

    private boolean dispatchFragmentBackEvent() {
        List<Fragment> fragments = getSupportFragmentManager().getFragments();
        if (fragments != null && fragments.size() > 0) {
            for (int i = 0; i < fragments.size(); i++) {
                Fragment fragment = fragments.get(i);
                AppLog.log("fragment = " + fragment);
                if (fragment instanceof ExploreFragment) {
                    AppLog.log("isAdded = " + fragment.isAdded() + ", isMenuVisible = " + fragment.isMenuVisible() + ", isHidden" + fragment.isHidden() + ", isVisible = " + fragment.isVisible());
                    if (fragment.isAdded() && fragment.isMenuVisible()) {
                        return ((ExploreFragment) fragment).onBackPressed();
                    }
                }
            }
        }
        return false;
    }

    class HomeHandler extends Handler {
        WeakReference<Activity> mActivityReference;

        HomeHandler(Activity activity) {
            this.mActivityReference = new WeakReference<>(activity);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            Activity activity = this.mActivityReference.get();
            if (activity == null || message.what != 301) {
                return;
            }
            try {
                Glide.with(activity).load(Uri.fromFile(new File(HomeTabHostActivity.this.filePath))).into(HomeTabHostActivity.this.avatarIcon);
            } catch (Exception e) {
                AppLog.log(e.toString());
            }
        }
    }

    public void setUserInfo() {
        final UserInfo userInfo = DBUtils.getInstance().getUserInfo();
        if (userInfo != null && !TextUtils.isEmpty(userInfo.getUserId())) {
            FirebaseCrashlytics.getInstance().setUserId(userInfo.getUserId());
        }
        runOnUiThread(new Runnable() { // from class: com.xm.adorcam.activity.home.HomeTabHostActivity.3
            @Override // java.lang.Runnable
            public void run() {
                if (userInfo.getUserId() != null) {
                    HomeTabHostActivity.this.emailTv.setText(userInfo.getUserId());
                }
                if (userInfo.getUserName() != null) {
                    HomeTabHostActivity.this.niceNameTv.setText(userInfo.getUserName());
                }
            }
        });
        if (userInfo.getAvatarTime() == 0) {
            return;
        }
        this.filePath = FileUtils.getTempImagePath(getApplicationContext()) + "/" + userInfo.getAvatarTime() + ".jpg";
        if (!new File(this.filePath).exists()) {
            XMAccountController.getUserAvatarUrl(new OkHttpUtil.NetCall() { // from class: com.xm.adorcam.activity.home.HomeTabHostActivity.4
                @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
                public void failed(Call call, IOException iOException) {
                }

                @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
                public void success(Result result, Call call, String str) {
                    if (result.isResult()) {
                        AppLog.log(str);
                        try {
                            String string = new JSONObject(str).getJSONObject(Constants.JsonKey.JSON_PAYLOAD_KEY).getString("avatar_url");
                            if (string == null || !string.startsWith("http")) {
                                return;
                            }
                            XMAccountController.downUserAvatar(string, HomeTabHostActivity.this.filePath, new OkHttpUtil.NetCall() { // from class: com.xm.adorcam.activity.home.HomeTabHostActivity.4.1
                                @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
                                public void error(HttpErrorInfo httpErrorInfo) {
                                }

                                @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
                                public void failed(Call call2, IOException iOException) {
                                }

                                @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
                                public void success(Result result2, Call call2, String str2) {
                                    HomeTabHostActivity.this.handler.sendEmptyMessage(301);
                                }
                            });
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                }

                @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
                public void error(HttpErrorInfo httpErrorInfo) {
                    if (httpErrorInfo == null || httpErrorInfo.isNetworkAvailable()) {
                        return;
                    }
                    HomeTabHostActivity homeTabHostActivity = HomeTabHostActivity.this;
                    SnackBarUtils.topErrorMessage(homeTabHostActivity, homeTabHostActivity.menuTitleBar, HomeTabHostActivity.this.getString(R.string.network_loading_error_string));
                }
            });
        } else {
            AppLog.log("存在---->头像");
            this.handler.sendEmptyMessage(301);
        }
    }

    public int getCountryZipCode(String str) {
        String str2;
        try {
            for (String str3 : getResources().getStringArray(R.array.CountryCodes)) {
                String[] strArrSplit = str3.split(com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SP);
                if (strArrSplit[1].trim().equals(str.trim())) {
                    str2 = strArrSplit[0];
                    return Integer.valueOf(str2).intValue();
                }
            }
            return Integer.valueOf(str2).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return 1;
        }
        str2 = "";
    }

    private void getUserInfo() {
        if (TextUtils.isEmpty(XMAccountController.getURL())) {
            XMAccountController.getServerUrl(getCountryZipCode(Locale.getDefault().getCountry()), new OkHttpUtil.NetCall() { // from class: com.xm.adorcam.activity.home.HomeTabHostActivity.5
                @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
                public void error(HttpErrorInfo httpErrorInfo) {
                }

                @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
                public void failed(Call call, IOException iOException) {
                }

                @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
                public void success(Result result, Call call, String str) {
                    XMAccountController.getUserInfo(new OkHttpUtil.NetCall() { // from class: com.xm.adorcam.activity.home.HomeTabHostActivity.5.1
                        @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
                        public void success(Result result2, Call call2, String str2) {
                            if (result2.isResult()) {
                                DBUtils.getInstance().saveUserInfo(str2);
                                HomeTabHostActivity.this.setUserInfo();
                            }
                        }

                        @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
                        public void failed(Call call2, IOException iOException) {
                            if (NetWorkUtils.getInstance().isNetworkAvailable()) {
                                return;
                            }
                            SnackBarUtils.topErrorMessage(HomeTabHostActivity.this, HomeTabHostActivity.this.menuTitleBar, HomeTabHostActivity.this.getString(R.string.network_loading_error_string));
                        }

                        @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
                        public void error(HttpErrorInfo httpErrorInfo) {
                            if (httpErrorInfo == null || httpErrorInfo.isNetworkAvailable()) {
                                return;
                            }
                            SnackBarUtils.topErrorMessage(HomeTabHostActivity.this, HomeTabHostActivity.this.menuTitleBar, HomeTabHostActivity.this.getString(R.string.network_loading_error_string));
                        }
                    });
                }
            });
        } else {
            XMAccountController.getUserInfo(new OkHttpUtil.NetCall() { // from class: com.xm.adorcam.activity.home.HomeTabHostActivity.6
                @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
                public void error(HttpErrorInfo httpErrorInfo) {
                }

                @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
                public void failed(Call call, IOException iOException) {
                }

                @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
                public void success(Result result, Call call, String str) {
                    if (result.isResult()) {
                        DBUtils.getInstance().saveUserInfo(str);
                        HomeTabHostActivity.this.setUserInfo();
                    }
                }
            });
        }
    }
}
