package com.xm.adorcam.activity.home;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.GridView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.bigkoo.pickerview.builder.OptionsPickerBuilder;
import com.bigkoo.pickerview.listener.OnOptionsSelectChangeListener;
import com.bigkoo.pickerview.listener.OnOptionsSelectListener;
import com.bigkoo.pickerview.view.OptionsPickerView;
import com.codingending.popuplayout.PopupLayout;
import com.mylhyl.circledialog.CircleDialog;
import com.prolificinteractive.materialcalendarview.CalendarDay;
import com.prolificinteractive.materialcalendarview.CalendarMode;
import com.prolificinteractive.materialcalendarview.MaterialCalendarView;
import com.prolificinteractive.materialcalendarview.OnDateSelectedListener;
import com.prolificinteractive.materialcalendarview.OnMonthChangedListener;
import com.wuhenzhizao.titlebar.widget.CommonTitleBar;
import com.xm.adorcam.R;
import com.xm.adorcam.activity.view.play.VideoPlayActivity;
import com.xm.adorcam.adapter.EventDecorator;
import com.xm.adorcam.adapter.EventGridAdapter;
import com.xm.adorcam.adapter.EventListAdapter;
import com.xm.adorcam.common.Constants;
import com.xm.adorcam.entity.CustomNetCall;
import com.xm.adorcam.entity.DeviceInfo;
import com.xm.adorcam.entity.EventDevice;
import com.xm.adorcam.entity.HttpErrorInfo;
import com.xm.adorcam.entity.ItemEventInfo;
import com.xm.adorcam.entity.Result;
import com.xm.adorcam.entity.bus.ABusBase;
import com.xm.adorcam.listener.EndlessRecyclerOnScrollListener;
import com.xm.adorcam.utils.AppLog;
import com.xm.adorcam.utils.DBUtils;
import com.xm.adorcam.utils.DateUtlis;
import com.xm.adorcam.utils.IosDialog;
import com.xm.adorcam.utils.NetWorkUtils;
import com.xm.adorcam.utils.OkHttpUtil;
import com.xm.adorcam.utils.PayloadUtils;
import com.xm.adorcam.utils.SnackBarUtils;
import com.xm.adorcam.utils.ThreadPoolUtils;
import com.xm.adorcam.utils.XMAccountController;
import com.xm.adorcam.utils.cache.MMKVUtils;
import com.xm.adorcam.views.InterceptLayout;
import com.xm.adorcam.views.LoadingDialog;
import com.yanzhenjie.recyclerview.OnItemMenuClickListener;
import com.yanzhenjie.recyclerview.SwipeMenu;
import com.yanzhenjie.recyclerview.SwipeMenuBridge;
import com.yanzhenjie.recyclerview.SwipeMenuCreator;
import com.yanzhenjie.recyclerview.SwipeMenuItem;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;
import okhttp3.Call;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONArray;
import org.json.JSONException;
import org.threeten.bp.DayOfWeek;
import org.threeten.bp.LocalDate;

/* JADX INFO: loaded from: classes2.dex */
public class EventFragment extends Fragment {
    private EventListAdapter adapter;
    private TextView allReadTv;
    private MaterialCalendarView calendarView;
    private CalendarDay currentCalendarDay;
    private TextView deleteTV;
    DevNameAdapter devNameAdapter;
    private CommonTitleBar editRelative;
    private EventFragmentHandler eventHandler;
    EventGridAdapter gridAdapter;
    private TextView gridCameraSelect;
    private GridView gridView;
    private View headerView;
    private InterceptLayout interceptLayout;
    private boolean isPopupSubimt;
    ArrayList<ItemEventInfo> itemEventInfos;
    Call mCall;
    private View mFootView;
    private SwipeRefreshLayout mRefreshLayout;
    private PopupLayout popupLayout;
    private OptionsPickerView pvOptions;
    private SwipeRecyclerView recyclerView;
    private View rootView;
    private TextView selectDateTv;
    private TextView selectTV;
    private SwipeRecyclerView swipeRecyclerView;
    private CommonTitleBar titleBar;
    SwipeMenuCreator mSwipeMenuCreator = new SwipeMenuCreator() { // from class: com.xm.adorcam.activity.home.EventFragment.15
        @Override // com.yanzhenjie.recyclerview.SwipeMenuCreator
        public void onCreateMenu(SwipeMenu swipeMenu, SwipeMenu swipeMenu2, int i) {
            int dimensionPixelSize = EventFragment.this.getResources().getDimensionPixelSize(R.dimen.dp_70);
            SwipeMenuItem swipeMenuItem = new SwipeMenuItem(EventFragment.this.getActivity());
            swipeMenuItem.setImage(R.drawable.play_history_delete_icon).setBackgroundColor(Color.parseColor("#FF0000")).setWidth(dimensionPixelSize).setHeight(-1);
            swipeMenu2.addMenuItem(swipeMenuItem);
        }
    };
    OnItemMenuClickListener mItemMenuClickListener = new OnItemMenuClickListener() { // from class: com.xm.adorcam.activity.home.EventFragment.17
        @Override // com.yanzhenjie.recyclerview.OnItemMenuClickListener
        public void onItemClick(SwipeMenuBridge swipeMenuBridge, final int i) {
            String string;
            swipeMenuBridge.closeMenu();
            int direction = swipeMenuBridge.getDirection();
            int position = swipeMenuBridge.getPosition();
            if (direction == -1 && position == 0) {
                ItemEventInfo itemEventInfo = EventFragment.this.adapter.getEventDataList().get(i);
                if (itemEventInfo.getShareLevel() == 3) {
                    SnackBarUtils.topWarnMessage(EventFragment.this.titleBar, EventFragment.this.getString(R.string.does_not_support_settings));
                    return;
                }
                if (itemEventInfo.getFileName() == null || itemEventInfo.getFileName().isEmpty()) {
                    string = EventFragment.this.getString(R.string.dialog_event_play_delete_photo);
                } else {
                    string = EventFragment.this.getString(R.string.dialog_event_play_delete_clip);
                }
                CircleDialog.Builder builderShowNegativeAndPositive = IosDialog.showNegativeAndPositive(string, EventFragment.this.getString(R.string.dialog_confirm), EventFragment.this.getString(R.string.dialog_cancel), new View.OnClickListener() { // from class: com.xm.adorcam.activity.home.EventFragment.17.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        String strSearchDateToString = DateUtlis.searchDateToString(EventFragment.this.calendarView.getSelectedDate());
                        LoadingDialog.showDialog(EventFragment.this.getActivity());
                        AppLog.log("position delete---->" + i);
                        AppLog.log("position delete---->" + strSearchDateToString);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(Long.valueOf(EventFragment.this.adapter.getEventDataList().get(i).getEventId()));
                        EventFragment.this.adapter.getEventDataList().get(i).setDeleteState(1);
                        EventFragment.this.deleteServiceEvent(strSearchDateToString, arrayList);
                    }
                }, new View.OnClickListener() { // from class: com.xm.adorcam.activity.home.EventFragment.17.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                    }
                });
                if (EventFragment.this.getFragmentManager() != null) {
                    builderShowNegativeAndPositive.show(EventFragment.this.getFragmentManager());
                }
            }
        }
    };
    private long searchTime = 0;
    private SwipeRefreshLayout.OnRefreshListener mRefreshListener = new SwipeRefreshLayout.OnRefreshListener() { // from class: com.xm.adorcam.activity.home.EventFragment.18
        @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
        public void onRefresh() {
            AppLog.log("onRefresh");
            EventFragment.this.setEnable(false);
            EventFragment.this.refreshDevices();
            EventFragment.this.searchTime = 0L;
            EventFragment.this.adapter.cleanList();
            EventFragment eventFragment = EventFragment.this;
            eventFragment.getEventDateRecordList(eventFragment.devNameAdapter.getCameraList());
        }
    };
    boolean isSubmit = true;

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        AppLog.log("onCreateView");
        try {
            if (this.rootView == null) {
                this.rootView = layoutInflater.inflate(R.layout.f_tab_events_layout, viewGroup, false);
                this.eventHandler = new EventFragmentHandler(getActivity());
                initView(this.rootView);
                initDateSelect();
                setEnable(false);
                this.mRefreshLayout.setRefreshing(true);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return this.rootView;
    }

    private void initView(View view) {
        this.titleBar = (CommonTitleBar) view.findViewById(R.id.tab_events_title_bar);
        this.editRelative = (CommonTitleBar) view.findViewById(R.id.tab_events_title_edit);
        this.titleBar.getCenterTextView().getPaint().setFakeBoldText(true);
        this.editRelative.getCenterTextView().getPaint().setFakeBoldText(true);
        View viewInflate = View.inflate(getActivity(), R.layout.layout_tab_event_select_footer, null);
        this.gridView = (GridView) viewInflate.findViewById(R.id.tab_events_footer_grid);
        TextView textView = (TextView) viewInflate.findViewById(R.id.tab_events_footer_grid_select);
        this.gridCameraSelect = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.xm.adorcam.activity.home.EventFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                AppLog.log("全选，取消全选");
                if (EventFragment.this.gridCameraSelect.getText().toString().equals(EventFragment.this.getString(R.string.select_all))) {
                    EventFragment.this.gridCameraSelect.setText(EventFragment.this.getString(R.string.un_select_all));
                    EventFragment.this.devNameAdapter.setSelectAll();
                } else {
                    EventFragment.this.gridCameraSelect.setText(EventFragment.this.getString(R.string.select_all));
                    EventFragment.this.devNameAdapter.setUnSelectAll();
                }
            }
        });
        this.swipeRecyclerView = (SwipeRecyclerView) view.findViewById(R.id.tab_events_recycler_list);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
        linearLayoutManager.setOrientation(0);
        this.swipeRecyclerView.setLayoutManager(linearLayoutManager);
        this.gridView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.xm.adorcam.activity.home.EventFragment.2
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view2, int i, long j) {
                EventFragment.this.devNameAdapter.setSelect(i);
            }
        });
        viewInflate.findViewById(R.id.tab_events_cancel).setOnClickListener(new View.OnClickListener() { // from class: com.xm.adorcam.activity.home.EventFragment.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                EventFragment.this.isPopupSubimt = false;
                EventFragment.this.popupLayout.dismiss();
            }
        });
        viewInflate.findViewById(R.id.tab_events_confirm).setOnClickListener(new View.OnClickListener() { // from class: com.xm.adorcam.activity.home.EventFragment.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                EventFragment.this.isPopupSubimt = true;
                EventFragment.this.popupLayout.dismiss();
            }
        });
        this.popupLayout = PopupLayout.init(getActivity(), viewInflate);
        this.titleBar.setListener(new CommonTitleBar.OnTitleBarListener() { // from class: com.xm.adorcam.activity.home.EventFragment.5
            @Override // com.wuhenzhizao.titlebar.widget.CommonTitleBar.OnTitleBarListener
            public void onClicked(View view2, int i, String str) {
                if (i == 2) {
                    ((HomeTabHostActivity) EventFragment.this.getActivity()).clickMenu();
                }
            }
        });
        this.editRelative.setListener(new CommonTitleBar.OnTitleBarListener() { // from class: com.xm.adorcam.activity.home.EventFragment.6
            @Override // com.wuhenzhizao.titlebar.widget.CommonTitleBar.OnTitleBarListener
            public void onClicked(View view2, int i, String str) {
                if (i != 1) {
                    if (i == 3) {
                        if (EventFragment.this.editRelative.getRightTextView().getText().toString().equals(EventFragment.this.getString(R.string.select_all))) {
                            EventFragment.this.editRelative.getRightTextView().setText(EventFragment.this.getString(R.string.un_select_all));
                            EventFragment.this.adapter.selectAll(true);
                            return;
                        } else {
                            EventFragment.this.editRelative.getRightTextView().setText(EventFragment.this.getString(R.string.select_all));
                            EventFragment.this.adapter.selectAll(false);
                            return;
                        }
                    }
                    return;
                }
                EventFragment.this.titleBar.setVisibility(0);
                EventFragment.this.editRelative.setVisibility(8);
                HomeTabHostActivity homeTabHostActivity = (HomeTabHostActivity) EventFragment.this.getActivity();
                homeTabHostActivity.setRelativeLayoutVisibility(8);
                homeTabHostActivity.setTabHostVisibility(0);
                EventFragment.this.adapter.setEdite(false);
                EventFragment.this.recyclerView.setSwipeItemMenuEnabled(true);
                EventFragment.this.mRefreshLayout.setEnabled(true);
                if (EventFragment.this.selectTV != null) {
                    EventFragment.this.selectTV.setText(EventFragment.this.getString(R.string.chosen));
                }
            }
        });
        View rightCustomView = this.titleBar.getRightCustomView();
        rightCustomView.findViewById(R.id.tab_event_title_right_edit).setOnClickListener(new AnonymousClass7());
        rightCustomView.findViewById(R.id.tab_event_title_right_select).setOnClickListener(new View.OnClickListener() { // from class: com.xm.adorcam.activity.home.EventFragment.8
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                EventFragment.this.popupLayout.setDismissListener(new PopupLayout.DismissListener() { // from class: com.xm.adorcam.activity.home.EventFragment.8.1
                    @Override // com.codingending.popuplayout.PopupLayout.DismissListener
                    public void onDismiss() {
                        if (EventFragment.this.isPopupSubimt) {
                            EventFragment.this.setGridViewCameraName(EventFragment.this.devNameAdapter.getShowCameraName());
                            EventFragment.this.refreshDevicesList();
                        }
                    }
                });
                EventFragment.this.popupLayout.setUseRadius(true);
                EventFragment.this.popupLayout.show();
            }
        });
        this.selectDateTv = (TextView) view.findViewById(R.id.tab_events_select_date);
        this.interceptLayout = (InterceptLayout) view.findViewById(R.id.tab_events_weeks_intercept_layout);
        this.calendarView = (MaterialCalendarView) view.findViewById(R.id.tab_events_weeks_calendarView);
        this.currentCalendarDay = CalendarDay.from(LocalDate.now());
        AppLog.log("currentCalendarDay = " + this.currentCalendarDay);
        this.calendarView.setSelectedDate(this.currentCalendarDay);
        this.calendarView.setTopbarVisible(false);
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        this.selectDateTv.setText(DateUtlis.getCurrentMonth(getActivity(), calendar.get(2) + 1, calendar.get(1)));
        this.calendarView.state().edit().setShowWeekDays(false).setFirstDayOfWeek(DayOfWeek.SUNDAY).setMinimumDate(CalendarDay.from(2020, 1, 1)).setMaximumDate(CalendarDay.today()).setCalendarDisplayMode(CalendarMode.WEEKS).commit();
        this.calendarView.setTileHeightDp(30);
        this.calendarView.setOnDateChangedListener(new OnDateSelectedListener() { // from class: com.xm.adorcam.activity.home.EventFragment.9
            @Override // com.prolificinteractive.materialcalendarview.OnDateSelectedListener
            public void onDateSelected(MaterialCalendarView materialCalendarView, CalendarDay calendarDay, boolean z) {
                AppLog.log("------>onDateSelected date = " + calendarDay + ", currentCalendarDay = " + EventFragment.this.currentCalendarDay + ", selected = " + z);
                if (calendarDay.equals(EventFragment.this.currentCalendarDay)) {
                    return;
                }
                EventFragment.this.setEnable(false);
                EventFragment.this.mRefreshLayout.setRefreshing(true);
                EventFragment.this.searchTime = 0L;
                EventFragment.this.adapter.cleanList();
                EventFragment.this.currentCalendarDay = calendarDay;
                EventFragment.this.setTimeOnTextView(calendarDay);
                EventFragment.this.getEventDateRecordList(EventFragment.this.devNameAdapter.getCameraList());
            }
        });
        this.calendarView.setOnMonthChangedListener(new OnMonthChangedListener() { // from class: com.xm.adorcam.activity.home.EventFragment.10
            @Override // com.prolificinteractive.materialcalendarview.OnMonthChangedListener
            public void onMonthChanged(MaterialCalendarView materialCalendarView, CalendarDay calendarDay) {
                EventFragment.this.setTimeOnTextView(calendarDay);
            }
        });
        this.recyclerView = (SwipeRecyclerView) view.findViewById(R.id.tab_events_recycler_view);
        SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) view.findViewById(R.id.tab_events_refresh_layout);
        this.mRefreshLayout = swipeRefreshLayout;
        swipeRefreshLayout.setOnRefreshListener(this.mRefreshListener);
        this.recyclerView.addOnScrollListener(new EndlessRecyclerOnScrollListener() { // from class: com.xm.adorcam.activity.home.EventFragment.11
            @Override // com.xm.adorcam.listener.EndlessRecyclerOnScrollListener
            public void onLoadMore() {
                if (EventFragment.this.editRelative.getVisibility() == 8) {
                    AppLog.log("onLoadMore");
                    EventFragment.this.refreshFootView(true);
                    EventFragment eventFragment = EventFragment.this;
                    eventFragment.getEventDateRecordList(eventFragment.devNameAdapter.getCameraList());
                }
            }
        });
        this.recyclerView.setOnItemMenuClickListener(this.mItemMenuClickListener);
        this.recyclerView.setSwipeMenuCreator(this.mSwipeMenuCreator);
        EventListAdapter eventListAdapter = new EventListAdapter(getContext(), new EventListAdapter.EventPositionCall() { // from class: com.xm.adorcam.activity.home.EventFragment.12
            @Override // com.xm.adorcam.adapter.EventListAdapter.EventPositionCall
            public void onPosition(ItemEventInfo itemEventInfo, int i) {
                if (EventFragment.this.editRelative.getVisibility() == 0) {
                    return;
                }
                MMKVUtils.getEventKVInstant().encode(itemEventInfo.getEventId() + "", true);
                VideoPlayActivity.setEventInfoList(EventFragment.this.adapter.getEventDataList());
                Intent intent = new Intent(EventFragment.this.getActivity(), (Class<?>) VideoPlayActivity.class);
                intent.putExtra(Constants.Intent.INTENT_POSITION_KEY, i);
                intent.putExtra(Constants.Intent.INTENT_EVENT_INFO_KEY, itemEventInfo);
                EventFragment.this.startActivity(intent);
            }

            @Override // com.xm.adorcam.adapter.EventListAdapter.EventPositionCall
            public void onSelectPosition(List<ItemEventInfo> list) {
                Iterator<ItemEventInfo> it = list.iterator();
                int i = 0;
                while (it.hasNext()) {
                    if (it.next().getDeleteState() == 1) {
                        i++;
                    }
                }
                if (EventFragment.this.selectTV != null) {
                    EventFragment.this.selectTV.setText(EventFragment.this.getString(R.string.chosen) + " " + i);
                }
                AppLog.log("select---->" + i);
            }
        });
        this.adapter = eventListAdapter;
        eventListAdapter.setEventListener(new EventListAdapter.EventListener() { // from class: com.xm.adorcam.activity.home.EventFragment.13
            @Override // com.xm.adorcam.adapter.EventListAdapter.EventListener
            public void empty(boolean z) {
                AppLog.log("onEmpty--->" + z);
                if (z) {
                    if (EventFragment.this.recyclerView.getHeaderCount() > 0) {
                        EventFragment.this.recyclerView.removeHeaderView(EventFragment.this.headerView);
                    }
                    if (EventFragment.this.getActivity() != null && EventFragment.this.headerView == null) {
                        EventFragment eventFragment = EventFragment.this;
                        eventFragment.headerView = eventFragment.getLayoutInflater().inflate(R.layout.layout_header_not_event, (ViewGroup) EventFragment.this.recyclerView, false);
                    }
                    EventFragment.this.recyclerView.addHeaderView(EventFragment.this.headerView);
                    return;
                }
                if (EventFragment.this.recyclerView.getHeaderCount() > 0) {
                    EventFragment.this.recyclerView.removeHeaderView(EventFragment.this.headerView);
                }
            }
        });
        LinearLayoutManager linearLayoutManager2 = new LinearLayoutManager(getContext());
        linearLayoutManager2.setOrientation(1);
        this.selectDateTv.setOnClickListener(new View.OnClickListener() { // from class: com.xm.adorcam.activity.home.EventFragment.14
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                EventFragment.this.pvOptions.show();
            }
        });
        this.recyclerView.setLayoutManager(linearLayoutManager2);
        this.recyclerView.setHasFixedSize(true);
        this.recyclerView.setAdapter(this.adapter);
        this.mFootView = LayoutInflater.from(getContext()).inflate(R.layout.event_item_footer, (ViewGroup) this.recyclerView, false);
        refreshDevices();
        DevNameAdapter devNameAdapter = new DevNameAdapter(getActivity());
        this.devNameAdapter = devNameAdapter;
        this.gridView.setAdapter((ListAdapter) devNameAdapter);
        getEventDateRecordList(this.devNameAdapter.getCameraList());
    }

    /* JADX INFO: renamed from: com.xm.adorcam.activity.home.EventFragment$7, reason: invalid class name */
    class AnonymousClass7 implements View.OnClickListener {
        AnonymousClass7() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            EventFragment.this.editRelative.setVisibility(0);
            EventFragment.this.editRelative.getRightTextView().setText(EventFragment.this.getString(R.string.select_all));
            EventFragment.this.titleBar.setVisibility(8);
            HomeTabHostActivity homeTabHostActivity = (HomeTabHostActivity) EventFragment.this.getActivity();
            homeTabHostActivity.setRelativeLayoutVisibility(0);
            homeTabHostActivity.setTabHostVisibility(8);
            EventFragment.this.adapter.setEdite(true);
            EventFragment.this.recyclerView.setSwipeItemMenuEnabled(false);
            EventFragment.this.mRefreshLayout.setEnabled(false);
            EventFragment.this.deleteTV = homeTabHostActivity.getDeleteTv();
            EventFragment.this.selectTV = homeTabHostActivity.getSelectTv();
            EventFragment.this.deleteTV.setOnClickListener(new View.OnClickListener() { // from class: com.xm.adorcam.activity.home.EventFragment.7.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    AppLog.log("删除---->");
                    final String strSearchDateToString = DateUtlis.searchDateToString(EventFragment.this.calendarView.getSelectedDate());
                    ArrayList<ItemEventInfo> eventDataList = EventFragment.this.adapter.getEventDataList();
                    final ArrayList arrayList = new ArrayList();
                    for (ItemEventInfo itemEventInfo : eventDataList) {
                        if (itemEventInfo.getDeleteState() == 1 && itemEventInfo.getShareLevel() != 3) {
                            arrayList.add(Long.valueOf(itemEventInfo.getEventId()));
                        }
                    }
                    if (arrayList.size() > 0) {
                        IosDialog.showNegativeAndPositive(EventFragment.this.getString(R.string.dialog_event_play_delete_file), EventFragment.this.getString(R.string.dialog_confirm), EventFragment.this.getString(R.string.dialog_cancel), new View.OnClickListener() { // from class: com.xm.adorcam.activity.home.EventFragment.7.1.1
                            @Override // android.view.View.OnClickListener
                            public void onClick(View view3) {
                                LoadingDialog.showDialog(EventFragment.this.getActivity());
                                EventFragment.this.deleteServiceEvent(strSearchDateToString, arrayList);
                                if (EventFragment.this.selectTV != null) {
                                    EventFragment.this.selectTV.setText(EventFragment.this.getString(R.string.chosen));
                                }
                            }
                        }, new View.OnClickListener() { // from class: com.xm.adorcam.activity.home.EventFragment.7.1.2
                            @Override // android.view.View.OnClickListener
                            public void onClick(View view3) {
                            }
                        }).show(EventFragment.this.getFragmentManager());
                    }
                }
            });
            EventFragment.this.allReadTv = homeTabHostActivity.getAllReadTv();
            EventFragment.this.allReadTv.setOnClickListener(new View.OnClickListener() { // from class: com.xm.adorcam.activity.home.EventFragment.7.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    MMKVUtils.getNewEventNumInstant().encode(Constants.MMKV_ALL_READ, System.currentTimeMillis());
                    EventFragment.this.titleBar.setVisibility(0);
                    EventFragment.this.editRelative.setVisibility(8);
                    HomeTabHostActivity homeTabHostActivity2 = (HomeTabHostActivity) EventFragment.this.getActivity();
                    homeTabHostActivity2.setRelativeLayoutVisibility(8);
                    homeTabHostActivity2.setTabHostVisibility(0);
                    EventFragment.this.adapter.setEdite(false);
                    EventFragment.this.recyclerView.setSwipeItemMenuEnabled(true);
                    EventFragment.this.mRefreshLayout.setEnabled(true);
                    EventFragment.this.adapter.notifyDataSetChanged();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEnable(final boolean z) {
        if (getActivity() != null) {
            getActivity().runOnUiThread(new Runnable() { // from class: com.xm.adorcam.activity.home.EventFragment.16
                @Override // java.lang.Runnable
                public void run() {
                    EventFragment.this.interceptLayout.setIntercept(!z);
                    EventFragment.this.selectDateTv.setEnabled(z);
                    View rightCustomView = EventFragment.this.titleBar.getRightCustomView();
                    rightCustomView.findViewById(R.id.tab_event_title_right_select).setEnabled(z);
                    rightCustomView.findViewById(R.id.tab_event_title_right_edit).setEnabled(z);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTimeOnTextView(CalendarDay calendarDay) {
        if (calendarDay == null) {
            return;
        }
        this.selectDateTv.setText(DateUtlis.getCurrentMonth(getActivity(), calendarDay.getMonth(), calendarDay.getYear()));
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        AppLog.log("onStop");
        if (EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().unregister(this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        AppLog.log("hidden = " + z);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        AppLog.log("onDestroyView");
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        AppLog.log("onDetach");
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        AppLog.log("onDestroy");
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        AppLog.log("onResume");
        if (!EventBus.getDefault().isRegistered(this)) {
            EventBus.getDefault().register(this);
        }
        EventGridAdapter eventGridAdapter = this.gridAdapter;
        if (eventGridAdapter == null || eventGridAdapter.getEventDeviceList().size() == 0) {
            DevNameAdapter devNameAdapter = new DevNameAdapter(getActivity());
            this.devNameAdapter = devNameAdapter;
            this.gridView.setAdapter((ListAdapter) devNameAdapter);
        }
        EventListAdapter eventListAdapter = this.adapter;
        if (eventListAdapter != null) {
            eventListAdapter.notifyDataSetChanged();
        }
        if (this.calendarView == null || this.currentCalendarDay == null) {
            return;
        }
        if (!CalendarDay.today().equals(this.calendarView.getMaximumDate())) {
            this.calendarView.state().edit().setShowWeekDays(false).setFirstDayOfWeek(DayOfWeek.SUNDAY).setMinimumDate(CalendarDay.from(2020, 1, 1)).setMaximumDate(CalendarDay.today()).setCalendarDisplayMode(CalendarMode.WEEKS).commit();
        }
        this.calendarView.setSelectedDate(this.currentCalendarDay);
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public void onEventBusMsg(ABusBase aBusBase) {
        try {
            String type = aBusBase.getType();
            if (type.hashCode() == -1277860145 && type.equals("event_device_delete")) {
                deleteFiles(aBusBase.getTag().toString());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteFiles(final String str) {
        ThreadPoolUtils.execute(new Runnable() { // from class: com.xm.adorcam.activity.home.EventFragment.19
            @Override // java.lang.Runnable
            public void run() {
                if (EventFragment.this.adapter != null) {
                    ArrayList<ItemEventInfo> eventDataList = EventFragment.this.adapter.getEventDataList();
                    AppLog.log("list size ---->" + eventDataList.size());
                    try {
                        JSONArray jSONArray = new JSONArray(str);
                        if (jSONArray.length() > 0) {
                            for (int length = jSONArray.length() - 1; length >= 0; length--) {
                                long jLongValue = ((Long) jSONArray.get(length)).longValue();
                                for (int i = 0; i < eventDataList.size(); i++) {
                                    if (eventDataList.get(i).getEventId() == jLongValue) {
                                        eventDataList.remove(i);
                                        break;
                                    }
                                }
                            }
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    EventFragment.this.eventHandler.sendEmptyMessage(102);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadData() {
        setEnable(true);
        this.mRefreshLayout.setRefreshing(false);
        this.recyclerView.loadMoreFinish(false, true);
    }

    class EventFragmentHandler extends Handler {
        WeakReference<Activity> mActivityReference;

        EventFragmentHandler(Activity activity) {
            this.mActivityReference = new WeakReference<>(activity);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (this.mActivityReference.get() != null) {
                switch (message.what) {
                    case 100:
                        EventFragment.this.calendarView.addDecorator(new EventDecorator(Color.parseColor("#2CCAB1"), (HashSet) message.obj));
                        break;
                    case 101:
                        EventFragment.this.itemEventInfos = (ArrayList) message.obj;
                        EventFragment.this.refreshFootView(false);
                        EventFragment.this.adapter.setEventDataList(EventFragment.this.itemEventInfos);
                        EventFragment.this.loadData();
                        break;
                    case 102:
                        if (EventFragment.this.adapter != null) {
                            EventFragment.this.adapter.notifyDataSetChanged();
                        }
                        break;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshFootView(boolean z) {
        AppLog.log("isAddFootView = " + z);
        if (z) {
            if (this.recyclerView.getFooterCount() >= 1) {
                return;
            }
            this.recyclerView.addFooterView(this.mFootView);
        } else {
            if (this.recyclerView.getFooterCount() == 0) {
                return;
            }
            this.recyclerView.removeFooterView(this.mFootView);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshDevices() {
        List<DeviceInfo> cameraList = DBUtils.getInstance().getCameraList();
        if (cameraList == null || cameraList.size() == 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<DeviceInfo> it = cameraList.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getDeviceSn());
        }
        try {
            XMAccountController.getEventExistRecordDate(arrayList, new CustomNetCall() { // from class: com.xm.adorcam.activity.home.EventFragment.20
                @Override // com.xm.adorcam.entity.CustomNetCall, com.xm.adorcam.utils.OkHttpUtil.NetCall
                public void failed(Call call, IOException iOException) {
                }

                @Override // com.xm.adorcam.entity.CustomNetCall, com.xm.adorcam.utils.OkHttpUtil.NetCall
                public void success(Result result, Call call, String str) {
                    AppLog.log(str);
                    HashSet hashSet = new HashSet();
                    for (String str2 : PayloadUtils.getEventExistDate(str)) {
                        try {
                            if (str2.length() == 8) {
                                Calendar calendarStringToCalendar = DateUtlis.stringToCalendar(str2, DateUtlis.FORMAT_YMD);
                                hashSet.add(CalendarDay.from(calendarStringToCalendar.get(1), calendarStringToCalendar.get(2) + 1, calendarStringToCalendar.get(5)));
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    Message message = new Message();
                    message.what = 100;
                    message.obj = hashSet;
                    EventFragment.this.eventHandler.sendMessage(message);
                }

                @Override // com.xm.adorcam.entity.CustomNetCall, com.xm.adorcam.utils.OkHttpUtil.NetCall
                public void error(HttpErrorInfo httpErrorInfo) {
                    super.error(httpErrorInfo);
                }
            });
        } catch (IOException e) {
            e.printStackTrace();
            AppLog.log(e.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getEventDateRecordList(ArrayList<String> arrayList) {
        if (this.searchTime == 0) {
            this.searchTime = System.currentTimeMillis();
            if (TimeZone.getDefault().useDaylightTime()) {
                this.searchTime += (long) TimeZone.getDefault().getDSTSavings();
            }
        }
        if (this.calendarView.getSelectedDate() == null) {
            setEnable(true);
            return;
        }
        Call call = this.mCall;
        if (call != null && !call.getCanceled()) {
            try {
                this.mCall.cancel();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        this.mCall = XMAccountController.getEventCameraRecordDateList(arrayList, DateUtlis.searchDateToString(this.calendarView.getSelectedDate()), this.searchTime, new CustomNetCall() { // from class: com.xm.adorcam.activity.home.EventFragment.21
            @Override // com.xm.adorcam.entity.CustomNetCall, com.xm.adorcam.utils.OkHttpUtil.NetCall
            public void success(Result result, Call call2, String str) {
                AppLog.log(str);
                Message message = new Message();
                message.what = 101;
                ArrayList<ItemEventInfo> eventItems = PayloadUtils.getEventItems(str);
                if (result.isResult() && eventItems.size() > 0) {
                    EventFragment.this.searchTime = eventItems.get(eventItems.size() - 1).getStartTime();
                }
                if (eventItems.size() > 0) {
                    message.obj = eventItems;
                    EventFragment.this.eventHandler.sendMessage(message);
                } else if (EventFragment.this.getActivity() != null) {
                    message.obj = new ArrayList();
                    EventFragment.this.eventHandler.sendMessage(message);
                    EventFragment.this.getActivity().runOnUiThread(new Runnable() { // from class: com.xm.adorcam.activity.home.EventFragment.21.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (EventFragment.this.adapter != null) {
                                EventFragment.this.refreshFootView(false);
                            }
                        }
                    });
                }
                EventFragment.this.setEnable(true);
            }

            @Override // com.xm.adorcam.entity.CustomNetCall, com.xm.adorcam.utils.OkHttpUtil.NetCall
            public void failed(Call call2, IOException iOException) {
                if (EventFragment.this.getActivity() != null) {
                    EventFragment.this.getActivity().runOnUiThread(new Runnable() { // from class: com.xm.adorcam.activity.home.EventFragment.21.2
                        @Override // java.lang.Runnable
                        public void run() {
                            EventFragment.this.loadData();
                        }
                    });
                }
            }

            @Override // com.xm.adorcam.entity.CustomNetCall, com.xm.adorcam.utils.OkHttpUtil.NetCall
            public void error(HttpErrorInfo httpErrorInfo) {
                super.error(httpErrorInfo);
                if (EventFragment.this.getActivity() != null) {
                    EventFragment.this.getActivity().runOnUiThread(new Runnable() { // from class: com.xm.adorcam.activity.home.EventFragment.21.3
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                if (NetWorkUtils.getInstance().isNetworkAvailable()) {
                                    return;
                                }
                                SnackBarUtils.topErrorMessage(EventFragment.this.getActivity(), EventFragment.this.titleBar, EventFragment.this.getString(R.string.network_loading_error_string));
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                        }
                    });
                }
            }
        });
        AppLog.log(this.mCall.isExecuted() + "");
    }

    private void initDateSelect() {
        List<String> monthItems = DateUtlis.getMonthItems(getContext());
        CalendarDay calendarDay = CalendarDay.today();
        ArrayList arrayList = new ArrayList();
        for (int i = 1; i <= 31; i++) {
            arrayList.add(Integer.valueOf(i));
        }
        final ArrayList arrayList2 = new ArrayList();
        for (int i2 = 1970; i2 <= calendarDay.getYear(); i2++) {
            arrayList2.add(Integer.valueOf(i2));
        }
        Calendar calendar = Calendar.getInstance();
        this.pvOptions = new OptionsPickerBuilder(getActivity(), new OnOptionsSelectListener() { // from class: com.xm.adorcam.activity.home.EventFragment.23
            @Override // com.bigkoo.pickerview.listener.OnOptionsSelectListener
            public void onOptionsSelect(int i3, int i4, int i5, View view) {
                EventFragment.this.setEnable(false);
                int i6 = i3 + 1;
                int iIntValue = ((Integer) arrayList2.get(i5)).intValue();
                CalendarDay calendarDayFrom = CalendarDay.from(iIntValue, i6, i4 + 1);
                CalendarDay calendarDay2 = CalendarDay.today();
                if (calendarDayFrom.getYear() > calendarDay2.getYear() || calendarDayFrom.getMonth() > calendarDay2.getMonth() || calendarDayFrom.getDay() > calendarDay2.getDay() || calendarDayFrom.getYear() < 2020) {
                    EventFragment.this.setEnable(true);
                    return;
                }
                AppLog.log("选择日期 : " + calendarDayFrom.toString());
                EventFragment.this.selectDateTv.setText(DateUtlis.getCurrentMonth(EventFragment.this.getContext(), i6, iIntValue));
                EventFragment.this.currentCalendarDay = calendarDayFrom;
                EventFragment.this.calendarView.setSelectedDate(EventFragment.this.currentCalendarDay);
                EventFragment.this.calendarView.setCurrentDate(calendarDayFrom);
                if (EventFragment.this.isSubmit) {
                    EventFragment.this.searchTime = 0L;
                    EventFragment.this.adapter.cleanList();
                    EventFragment.this.adapter.notifyDataSetChanged();
                    EventFragment.this.mRefreshLayout.setRefreshing(true);
                    EventFragment eventFragment = EventFragment.this;
                    eventFragment.getEventDateRecordList(eventFragment.devNameAdapter.getCameraList());
                }
                EventFragment.this.isSubmit = true;
            }
        }).setOptionsSelectChangeListener(new OnOptionsSelectChangeListener() { // from class: com.xm.adorcam.activity.home.EventFragment.22
            @Override // com.bigkoo.pickerview.listener.OnOptionsSelectChangeListener
            public void onOptionsSelectChanged(int i3, int i4, int i5) {
                int i6 = i4 + 1;
                int i7 = i3 + 1;
                int iIntValue = ((Integer) arrayList2.get(i5)).intValue();
                AppLog.log("选择日期:" + iIntValue + com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SERVER + i7 + com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SERVER + i6);
                Calendar calendar2 = Calendar.getInstance();
                int i8 = (i5 == calendar2.get(1) + (-1970) && i7 == calendar2.get(2) + 1 && i6 > calendar2.get(5)) ? calendar2.get(5) - 1 : i4;
                int i9 = (iIntValue > calendar2.get(1) || iIntValue < 2020) ? calendar2.get(1) - 1970 : i5;
                int i10 = (iIntValue != calendar2.get(1) || i7 <= calendar2.get(2) + 1) ? i3 : calendar2.get(2);
                int monthLastDay = DateUtlis.getMonthLastDay(((Integer) arrayList2.get(i9)).intValue(), i10 + 1);
                if (i6 > monthLastDay) {
                    i8 = monthLastDay - 1;
                }
                if (i10 != i3 || i8 != i4 || i9 != i5) {
                    EventFragment.this.isSubmit = false;
                    EventFragment.this.pvOptions.setSelectOptions(i10, i8, i9);
                } else {
                    EventFragment.this.isSubmit = true;
                }
            }
        }).setCyclic(true, true, true).setTitleBgColor(Color.parseColor("#FFFFFF")).setSubmitText(getString(R.string.dialog_confirm)).setCancelText(getString(R.string.dialog_cancel)).setSubmitColor(Color.parseColor("#2CCAB1")).setCancelColor(Color.parseColor("#2CCAB1")).build();
        int i3 = calendar.get(5) - 1;
        int i4 = calendar.get(1) - 1970;
        this.pvOptions.setNPicker(monthItems, arrayList, arrayList2);
        this.pvOptions.setSelectOptions(calendar.get(2), i3, i4);
    }

    private class DevNameAdapter extends BaseAdapter {
        private List<EventDevice> devices = new ArrayList();
        private Context mContext;

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return null;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        public List<EventDevice> getDevices() {
            return this.devices;
        }

        public DevNameAdapter(Context context) {
            this.mContext = context.getApplicationContext();
            this.devices.clear();
            List<DeviceInfo> cameraList = DBUtils.getInstance().getCameraList();
            if (cameraList.size() > 10) {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                EventFragment.this.getActivity().getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
                int i = displayMetrics.heightPixels;
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) EventFragment.this.gridView.getLayoutParams();
                layoutParams.height = i / 2;
                EventFragment.this.gridView.setLayoutParams(layoutParams);
            }
            for (DeviceInfo deviceInfo : cameraList) {
                EventDevice eventDevice = new EventDevice();
                eventDevice.setSelect(1);
                eventDevice.setCameraSn(deviceInfo.getDeviceSn());
                eventDevice.setCameraName(deviceInfo.getName());
                this.devices.add(eventDevice);
            }
        }

        public ArrayList<String> getCameraList() {
            ArrayList<String> arrayList = new ArrayList<>();
            for (EventDevice eventDevice : this.devices) {
                if (eventDevice.getSelect() == 1) {
                    arrayList.add(eventDevice.getCameraSn());
                }
            }
            if (arrayList.size() == 0) {
                for (EventDevice eventDevice2 : this.devices) {
                    eventDevice2.setSelect(1);
                    arrayList.add(eventDevice2.getCameraSn());
                }
            }
            return arrayList;
        }

        public ArrayList<EventDevice> getShowCameraName() {
            ArrayList<EventDevice> arrayList = new ArrayList<>();
            boolean z = false;
            for (EventDevice eventDevice : this.devices) {
                if (eventDevice.getSelect() == 1) {
                    arrayList.add(eventDevice);
                } else {
                    z = true;
                }
            }
            if (z) {
                return arrayList;
            }
            return null;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.devices.size();
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            ViewHolder viewHolder;
            if (view == null) {
                view = LayoutInflater.from(this.mContext).inflate(R.layout.adapter_event_select_dev, viewGroup, false);
                viewHolder = new ViewHolder();
                viewHolder.itemText = (TextView) view.findViewById(R.id.a_event_select_dev_name);
                viewHolder.linearLayout = (LinearLayout) view.findViewById(R.id.a_event_select_dev_ll);
                view.setTag(viewHolder);
            } else {
                viewHolder = (ViewHolder) view.getTag();
            }
            EventDevice eventDevice = this.devices.get(i);
            viewHolder.itemText.setText(this.devices.get(i).getCameraName());
            if (eventDevice.getSelect() == 1) {
                viewHolder.linearLayout.setBackgroundResource(R.drawable.shape_corner_green_item);
                viewHolder.itemText.setTextColor(EventFragment.this.getResources().getColor(R.color.color_bt_text));
            } else {
                viewHolder.linearLayout.setBackgroundResource(R.drawable.shape_corner);
                viewHolder.itemText.setTextColor(EventFragment.this.getResources().getColor(R.color.colorAccent));
            }
            return view;
        }

        public void setSelect(int i) {
            EventDevice eventDevice = this.devices.get(i);
            if (eventDevice.getSelect() == 1) {
                eventDevice.setSelect(0);
            } else {
                eventDevice.setSelect(1);
            }
            notifyDataSetChanged();
        }

        public void setSelectAll() {
            List<EventDevice> list = this.devices;
            if (list != null) {
                Iterator<EventDevice> it = list.iterator();
                while (it.hasNext()) {
                    it.next().setSelect(1);
                }
            }
            notifyDataSetChanged();
        }

        public void setUnSelectAll() {
            List<EventDevice> list = this.devices;
            if (list != null) {
                Iterator<EventDevice> it = list.iterator();
                while (it.hasNext()) {
                    it.next().setSelect(0);
                }
            }
            notifyDataSetChanged();
        }

        public void setSelectStatus(int i, int i2) {
            this.devices.get(i).setSelect(i2);
            notifyDataSetChanged();
        }

        class ViewHolder {
            TextView itemText;
            LinearLayout linearLayout;

            ViewHolder() {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setGridViewCameraName(ArrayList<EventDevice> arrayList) {
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        EventGridAdapter eventGridAdapter = new EventGridAdapter(arrayList);
        this.gridAdapter = eventGridAdapter;
        this.swipeRecyclerView.setAdapter(eventGridAdapter);
        this.gridAdapter.setDeleteListener(new EventGridAdapter.DeleteListener() { // from class: com.xm.adorcam.activity.home.EventFragment.24
            @Override // com.xm.adorcam.adapter.EventGridAdapter.DeleteListener
            public void deleteEventDevice(EventDevice eventDevice) {
                AppLog.log("deleteEventDevice---->" + eventDevice.getCameraName());
                List<EventDevice> devices = EventFragment.this.devNameAdapter.getDevices();
                for (int i = 0; i < devices.size(); i++) {
                    if (devices.get(i).getCameraSn().equals(eventDevice.getCameraSn())) {
                        AppLog.log("deleteEventDevice---->" + eventDevice.getCameraSn());
                        EventFragment.this.devNameAdapter.setSelectStatus(i, 0);
                        break;
                    }
                }
                EventFragment.this.refreshDevicesList();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshDevicesList() {
        setEnable(false);
        this.mRefreshLayout.setRefreshing(true);
        refreshDevices();
        this.searchTime = 0L;
        this.adapter.cleanList();
        getEventDateRecordList(this.devNameAdapter.getCameraList());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void deleteServiceEvent(String str, List<Long> list) {
        XMAccountController.deleteEventFile(str, list, new OkHttpUtil.NetCall() { // from class: com.xm.adorcam.activity.home.EventFragment.25
            @Override // com.xm.adorcam.utils.OkHttpUtil.NetCall
            public void success(Result result, Call call, String str2) {
                LoadingDialog.dismissDialog();
                if (result.isResult()) {
                    ArrayList<ItemEventInfo> eventDataList = EventFragment.this.adapter.getEventDataList();
                    for (int size = eventDataList.size() - 1; size >= 0; size--) {
                        if (eventDataList.get(size).getDeleteState() == 1) {
                            eventDataList.remove(size);
                        }
                    }
                    if (EventFragment.this.getActivity() != null) {
                        EventFragment.this.getActivity().runOnUiThread(new Runnable() { // from class: com.xm.adorcam.activity.home.EventFragment.25.1
                            @Override // java.lang.Runnable
                            public void run() {
                                EventFragment.this.adapter.refreshRemoveData();
                            }
                        });
                    }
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
                SnackBarUtils.topErrorMessage(EventFragment.this.getActivity(), EventFragment.this.titleBar, EventFragment.this.getString(R.string.network_loading_error_string));
            }
        });
    }
}
