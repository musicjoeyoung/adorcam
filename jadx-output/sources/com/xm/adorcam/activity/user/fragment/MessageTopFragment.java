package com.xm.adorcam.activity.user.fragment;

import android.graphics.Color;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.xm.adorcam.R;
import com.xm.adorcam.adapter.country.AnnounceInfoAdapter;
import com.xm.adorcam.common.Constants;
import com.xm.adorcam.entity.HttpErrorInfo;
import com.xm.adorcam.entity.Result;
import com.xm.adorcam.entity.resp.AnnounceInfo;
import com.xm.adorcam.utils.AppLog;
import com.xm.adorcam.utils.OkHttpUtil;
import com.xm.adorcam.utils.ScreenUtil;
import com.xm.adorcam.utils.SnackBarUtils;
import com.xm.adorcam.utils.XMAccountController;
import com.xm.adorcam.views.AlertView;
import com.xm.adorcam.views.LoadingDialog;
import com.yanzhenjie.recyclerview.OnItemMenuClickListener;
import com.yanzhenjie.recyclerview.SwipeMenu;
import com.yanzhenjie.recyclerview.SwipeMenuBridge;
import com.yanzhenjie.recyclerview.SwipeMenuCreator;
import com.yanzhenjie.recyclerview.SwipeMenuItem;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.io.IOException;
import java.util.ArrayList;
import okhttp3.Call;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class MessageTopFragment extends Fragment {
    private View heardView;
    boolean isFirst = true;
    private SwipeRefreshLayout.OnRefreshListener mRefreshListener = new SwipeRefreshLayout.OnRefreshListener() { // from class: com.xm.adorcam.activity.user.fragment.MessageTopFragment.5
        @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
        public void onRefresh() {
            MessageTopFragment.this.getSystemMessage(System.currentTimeMillis());
        }
    };
    private LinearLayout notLayout;
    private SwipeRecyclerView recyclerView;
    private SwipeRefreshLayout refreshLayout;
    private View rootView;
    AnnounceInfoAdapter systemAdapter;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        if (this.rootView == null) {
            View viewInflate = layoutInflater.inflate(R.layout.f_tab_system_layout, viewGroup, false);
            this.rootView = viewInflate;
            initView(viewInflate);
            this.refreshLayout.setOnRefreshListener(this.mRefreshListener);
        }
        return this.rootView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.isFirst) {
            loadData();
            this.isFirst = false;
        }
    }

    public void loadData() {
        this.refreshLayout.setRefreshing(true);
        getSystemMessage(System.currentTimeMillis());
    }

    private void initView(View view) {
        this.refreshLayout = (SwipeRefreshLayout) view.findViewById(R.id.message_system_refresh_layout);
        this.recyclerView = (SwipeRecyclerView) view.findViewById(R.id.message_system_recycler_view);
        this.notLayout = (LinearLayout) view.findViewById(R.id.message_not_ll);
        this.recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 2));
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(1);
        this.recyclerView.setLayoutManager(linearLayoutManager);
        this.recyclerView.addItemDecoration(new SpacesItemDecoration(ScreenUtil.dp2px(getActivity(), 10.0f)));
        this.recyclerView.setSwipeMenuCreator(new SwipeMenuCreator() { // from class: com.xm.adorcam.activity.user.fragment.MessageTopFragment.1
            @Override // com.yanzhenjie.recyclerview.SwipeMenuCreator
            public void onCreateMenu(SwipeMenu swipeMenu, SwipeMenu swipeMenu2, int i) {
                int dimensionPixelSize = MessageTopFragment.this.getResources().getDimensionPixelSize(R.dimen.dp_110);
                SwipeMenuItem swipeMenuItem = new SwipeMenuItem(MessageTopFragment.this.getActivity());
                swipeMenuItem.setImage(R.drawable.play_history_delete_icon).setBackgroundColor(Color.parseColor("#9dFF0000")).setWidth(dimensionPixelSize).setHeight(-1);
                swipeMenu2.addMenuItem(swipeMenuItem);
            }
        });
        this.recyclerView.setOnItemMenuClickListener(new OnItemMenuClickListener() { // from class: com.xm.adorcam.activity.user.fragment.MessageTopFragment.2
            @Override // com.yanzhenjie.recyclerview.OnItemMenuClickListener
            public void onItemClick(SwipeMenuBridge swipeMenuBridge, int i) {
                int direction = swipeMenuBridge.getDirection();
                int position = swipeMenuBridge.getPosition();
                if (direction != -1 || position != 0 || MessageTopFragment.this.systemAdapter == null || MessageTopFragment.this.systemAdapter.getMessageInfo(i) == null) {
                    return;
                }
                try {
                    MessageTopFragment.this.recyclerView.smoothCloseMenu();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
        this.heardView = LayoutInflater.from(getActivity()).inflate(R.layout.f_tab_system_layout_head_view, (ViewGroup) this.recyclerView, false);
        AnnounceInfoAdapter announceInfoAdapter = new AnnounceInfoAdapter(getContext());
        this.systemAdapter = announceInfoAdapter;
        this.recyclerView.setAdapter(announceInfoAdapter);
        this.recyclerView.setSwipeItemMenuEnabled(false);
    }

    private void deleteSystemMessage(long j, int i) throws JSONException {
        LoadingDialog.showDialog(getActivity());
        AppLog.log("systemId = " + j);
        String str = XMAccountController.getURL() + "/message/system";
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(j);
        jSONObject.put(Constants.JsonKey.JSON_DELETE_ID_KEY, jSONArray);
        XMAccountController.deleteSystemMessage(str, jSONObject.toString(), new OkHttpUtil.NetCall() { // from class: com.xm.adorcam.activity.user.fragment.MessageTopFragment.3
            @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
            public void success(Result result, Call call, String str2) {
                AppLog.log(result.toString());
                if (result.isResult()) {
                    MessageTopFragment.this.getSystemMessage(System.currentTimeMillis());
                }
            }

            @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
            public void failed(Call call, IOException iOException) {
                AppLog.log(iOException.toString());
                LoadingDialog.dismissDialog();
            }

            @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
            public void error(HttpErrorInfo httpErrorInfo) {
                if (httpErrorInfo == null || httpErrorInfo.isNetworkAvailable()) {
                    return;
                }
                SnackBarUtils.topErrorMessage(MessageTopFragment.this.getActivity(), MessageTopFragment.this.rootView, MessageTopFragment.this.getString(R.string.network_loading_error_string));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getSystemMessage(long j) {
        XMAccountController.getUserAnnounceList(new OkHttpUtil.NetCall() { // from class: com.xm.adorcam.activity.user.fragment.MessageTopFragment.4
            @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
            public void success(Result result, Call call, String str) {
                if (result.isResult()) {
                    try {
                        JSONObject jSONObject = new JSONObject(str).getJSONObject(Constants.JsonKey.JSON_PAYLOAD_KEY);
                        int i = jSONObject.getInt("size");
                        final ArrayList arrayList = new ArrayList();
                        if (i > 0) {
                            JSONArray jSONArray = jSONObject.getJSONArray(Constants.Intent.INTENT_LIST_KEY);
                            for (int length = jSONArray.length() - 1; length >= 0; length--) {
                                AnnounceInfo announceInfo = new AnnounceInfo();
                                announceInfo.setAnnounce_url(jSONArray.getJSONObject(length).getString("announce_url"));
                                announceInfo.setAnnounce_type(jSONArray.getJSONObject(length).getInt("announce_type"));
                                announceInfo.setMessage(jSONArray.getJSONObject(length).getString("message"));
                                announceInfo.setTitle(jSONArray.getJSONObject(length).getString(AlertView.TITLE));
                                arrayList.add(announceInfo);
                            }
                        }
                        if (MessageTopFragment.this.getActivity() != null) {
                            MessageTopFragment.this.getActivity().runOnUiThread(new Runnable() { // from class: com.xm.adorcam.activity.user.fragment.MessageTopFragment.4.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    AppLog.log("size = " + arrayList.size());
                                    if (arrayList.size() > 0) {
                                        MessageTopFragment.this.recyclerView.removeHeaderView(MessageTopFragment.this.heardView);
                                        MessageTopFragment.this.systemAdapter.setDataList(arrayList);
                                    } else {
                                        MessageTopFragment.this.recyclerView.addHeaderView(MessageTopFragment.this.heardView);
                                    }
                                    MessageTopFragment.this.disRefresh();
                                }
                            });
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
                LoadingDialog.dismissDialog();
                AppLog.log(str);
            }

            @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
            public void failed(Call call, IOException iOException) {
                if (MessageTopFragment.this.getActivity() != null) {
                    MessageTopFragment.this.getActivity().runOnUiThread(new Runnable() { // from class: com.xm.adorcam.activity.user.fragment.MessageTopFragment.4.2
                        @Override // java.lang.Runnable
                        public void run() {
                            MessageTopFragment.this.disRefresh();
                            LoadingDialog.dismissDialog();
                        }
                    });
                }
            }

            @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
            public void error(HttpErrorInfo httpErrorInfo) {
                if (httpErrorInfo == null || httpErrorInfo.isNetworkAvailable()) {
                    return;
                }
                SnackBarUtils.topErrorMessage(MessageTopFragment.this.getActivity(), MessageTopFragment.this.refreshLayout, MessageTopFragment.this.getString(R.string.network_loading_error_string));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void disRefresh() {
        this.refreshLayout.setRefreshing(false);
        this.recyclerView.loadMoreFinish(false, true);
    }

    public class SpacesItemDecoration extends RecyclerView.ItemDecoration {
        private int space;

        public SpacesItemDecoration(int i) {
            this.space = i;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
            rect.left = this.space;
            rect.right = this.space;
            rect.bottom = this.space;
            if (recyclerView.getChildPosition(view) == 0) {
                rect.top = this.space;
            }
        }
    }
}
