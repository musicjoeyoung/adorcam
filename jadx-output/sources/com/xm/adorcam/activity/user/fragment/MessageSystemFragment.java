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
import com.xm.adorcam.adapter.SystemAdapter;
import com.xm.adorcam.common.Constants;
import com.xm.adorcam.entity.HttpErrorInfo;
import com.xm.adorcam.entity.Result;
import com.xm.adorcam.entity.resp.MessageInfo;
import com.xm.adorcam.utils.AppLog;
import com.xm.adorcam.utils.OkHttpUtil;
import com.xm.adorcam.utils.ScreenUtil;
import com.xm.adorcam.utils.SnackBarUtils;
import com.xm.adorcam.utils.XMAccountController;
import com.xm.adorcam.views.LoadingDialog;
import com.yanzhenjie.recyclerview.OnItemMenuClickListener;
import com.yanzhenjie.recyclerview.SwipeMenu;
import com.yanzhenjie.recyclerview.SwipeMenuBridge;
import com.yanzhenjie.recyclerview.SwipeMenuCreator;
import com.yanzhenjie.recyclerview.SwipeMenuItem;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import okhttp3.Call;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class MessageSystemFragment extends Fragment {
    private View heardView;
    private LinearLayout notLayout;
    private SwipeRecyclerView recyclerView;
    private SwipeRefreshLayout refreshLayout;
    private View rootView;
    SystemAdapter systemAdapter;
    List<MessageInfo> messageInfos = new ArrayList();
    private SwipeRefreshLayout.OnRefreshListener mRefreshListener = new SwipeRefreshLayout.OnRefreshListener() { // from class: com.xm.adorcam.activity.user.fragment.MessageSystemFragment.5
        @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
        public void onRefresh() {
            MessageSystemFragment.this.getSystemMessage(System.currentTimeMillis());
        }
    };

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
        this.recyclerView.setSwipeMenuCreator(new SwipeMenuCreator() { // from class: com.xm.adorcam.activity.user.fragment.MessageSystemFragment.1
            @Override // com.yanzhenjie.recyclerview.SwipeMenuCreator
            public void onCreateMenu(SwipeMenu swipeMenu, SwipeMenu swipeMenu2, int i) {
                int dimensionPixelSize = MessageSystemFragment.this.getResources().getDimensionPixelSize(R.dimen.dp_110);
                SwipeMenuItem swipeMenuItem = new SwipeMenuItem(MessageSystemFragment.this.getActivity());
                swipeMenuItem.setImage(R.drawable.play_history_delete_icon).setBackgroundColor(Color.parseColor("#9dFF0000")).setWidth(dimensionPixelSize).setHeight(-1);
                swipeMenu2.addMenuItem(swipeMenuItem);
            }
        });
        this.recyclerView.setOnItemMenuClickListener(new OnItemMenuClickListener() { // from class: com.xm.adorcam.activity.user.fragment.MessageSystemFragment.2
            @Override // com.yanzhenjie.recyclerview.OnItemMenuClickListener
            public void onItemClick(SwipeMenuBridge swipeMenuBridge, int i) {
                MessageInfo messageInfo;
                int direction = swipeMenuBridge.getDirection();
                int position = swipeMenuBridge.getPosition();
                if (direction != -1 || position != 0 || MessageSystemFragment.this.systemAdapter == null || (messageInfo = MessageSystemFragment.this.systemAdapter.getMessageInfo(i)) == null) {
                    return;
                }
                try {
                    MessageSystemFragment.this.deleteSystemMessage(messageInfo, i);
                    MessageSystemFragment.this.recyclerView.smoothCloseMenu();
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        });
        this.heardView = LayoutInflater.from(getActivity()).inflate(R.layout.f_tab_system_layout_head_view, (ViewGroup) this.recyclerView, false);
        SystemAdapter systemAdapter = new SystemAdapter(getContext());
        this.systemAdapter = systemAdapter;
        this.recyclerView.setAdapter(systemAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void deleteSystemMessage(MessageInfo messageInfo, int i) throws JSONException {
        LoadingDialog.showDialog(getActivity());
        AppLog.log("systemId = " + messageInfo.getSystemId());
        String str = XMAccountController.getURL() + "/message/system";
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(messageInfo.getSystemId());
        jSONObject.put(Constants.JsonKey.JSON_DELETE_ID_KEY, jSONArray);
        XMAccountController.deleteSystemMessage(str, jSONObject.toString(), new AnonymousClass3(messageInfo));
    }

    /* JADX INFO: renamed from: com.xm.adorcam.activity.user.fragment.MessageSystemFragment$3, reason: invalid class name */
    class AnonymousClass3 implements OkHttpUtil.NetCall {
        final /* synthetic */ MessageInfo val$systemId;

        AnonymousClass3(MessageInfo messageInfo) {
            this.val$systemId = messageInfo;
        }

        @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
        public void success(Result result, Call call, String str) {
            AppLog.log(result.toString());
            if (result.isResult()) {
                MessageSystemFragment.this.messageInfos.remove(this.val$systemId);
                MessageSystemFragment.this.getActivity().runOnUiThread(new Runnable() { // from class: com.xm.adorcam.activity.user.fragment.MessageSystemFragment$3$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m1822x6c1eed9a();
                    }
                });
            }
            LoadingDialog.dismissDialog();
        }

        /* JADX INFO: renamed from: lambda$success$0$com-xm-adorcam-activity-user-fragment-MessageSystemFragment$3, reason: not valid java name */
        /* synthetic */ void m1822x6c1eed9a() {
            MessageSystemFragment.this.systemAdapter.notifyDataSetChanged();
            if (MessageSystemFragment.this.messageInfos.isEmpty()) {
                MessageSystemFragment.this.recyclerView.addHeaderView(MessageSystemFragment.this.heardView);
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
            SnackBarUtils.topErrorMessage(MessageSystemFragment.this.getActivity(), MessageSystemFragment.this.rootView, MessageSystemFragment.this.getString(R.string.network_loading_error_string));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getSystemMessage(long j) {
        this.messageInfos.clear();
        XMAccountController.getSystemMessage(j, 100, new OkHttpUtil.NetCall() { // from class: com.xm.adorcam.activity.user.fragment.MessageSystemFragment.4
            @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
            public void success(Result result, Call call, String str) {
                if (result.isResult()) {
                    try {
                        JSONObject jSONObject = new JSONObject(str).getJSONObject(Constants.JsonKey.JSON_PAYLOAD_KEY);
                        if (jSONObject.getInt("size") > 0) {
                            JSONArray jSONArray = jSONObject.getJSONArray(Constants.Intent.INTENT_LIST_KEY);
                            for (int length = jSONArray.length() - 1; length >= 0; length--) {
                                MessageInfo messageInfo = new MessageInfo();
                                messageInfo.setStatus(jSONArray.getJSONObject(length).getInt("status"));
                                messageInfo.setSystemId(jSONArray.getJSONObject(length).getLong("system_id"));
                                messageInfo.setName(jSONArray.getJSONObject(length).getString("name"));
                                messageInfo.setTime(jSONArray.getJSONObject(length).getLong("time"));
                                MessageSystemFragment.this.messageInfos.add(messageInfo);
                            }
                        }
                        if (MessageSystemFragment.this.getActivity() != null) {
                            MessageSystemFragment.this.getActivity().runOnUiThread(new Runnable() { // from class: com.xm.adorcam.activity.user.fragment.MessageSystemFragment.4.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    AppLog.log("size = " + MessageSystemFragment.this.messageInfos.size());
                                    if (MessageSystemFragment.this.messageInfos.size() > 0) {
                                        MessageSystemFragment.this.recyclerView.removeHeaderView(MessageSystemFragment.this.heardView);
                                        MessageSystemFragment.this.systemAdapter.setDataList(MessageSystemFragment.this.messageInfos);
                                    } else {
                                        MessageSystemFragment.this.recyclerView.addHeaderView(MessageSystemFragment.this.heardView);
                                    }
                                    MessageSystemFragment.this.disRefresh();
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
                if (MessageSystemFragment.this.getActivity() != null) {
                    MessageSystemFragment.this.getActivity().runOnUiThread(new Runnable() { // from class: com.xm.adorcam.activity.user.fragment.MessageSystemFragment.4.2
                        @Override // java.lang.Runnable
                        public void run() {
                            MessageSystemFragment.this.disRefresh();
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
                SnackBarUtils.topErrorMessage(MessageSystemFragment.this.getActivity(), MessageSystemFragment.this.refreshLayout, MessageSystemFragment.this.getString(R.string.network_loading_error_string));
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
