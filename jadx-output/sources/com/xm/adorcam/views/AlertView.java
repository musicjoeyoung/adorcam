package com.xm.adorcam.views;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.xm.adorcam.adapter.AlertViewAdapter;
import com.xm.adorcam.listener.OnDismissListener;
import com.xm.adorcam.listener.OnItemClickListener;
import com.xm.adorcam.utils.AlertAnimateUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class AlertView {
    public static final String CANCEL = "cancel";
    public static final int CANCELPOSITION = -1;
    public static final String DESTRUCTIVE = "destructive";
    public static final int HORIZONTAL_BUTTONS_MAXCOUNT = 2;
    public static final String MSG = "msg";
    public static final String OTHERS = "others";
    public static final String TITLE = "title";
    private String cancel;
    private ViewGroup contentContainer;
    private Context context;
    private ViewGroup decorView;
    private Animation inAnim;
    private boolean isDismissing;
    private ViewGroup loAlertHeader;
    private List<String> mDestructive;
    private List<String> mOthers;
    private String msg;
    private OnDismissListener onDismissListener;
    private OnItemClickListener onItemClickListener;
    private Animation outAnim;
    private ViewGroup rootView;
    private Style style;
    private String title;
    private final FrameLayout.LayoutParams params = new FrameLayout.LayoutParams(-1, -2, 80);
    private ArrayList<String> mDatas = new ArrayList<>();
    private int gravity = 17;
    private final View.OnTouchListener onCancelableTouchListener = new View.OnTouchListener() { // from class: com.xm.adorcam.views.AlertView.3
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() != 0) {
                return false;
            }
            AlertView.this.dismiss();
            return false;
        }
    };

    public enum Style {
        ActionSheet,
        Alert
    }

    protected void initEvents() {
    }

    public AlertView(String str, String str2, String str3, String[] strArr, String[] strArr2, Context context, Style style, OnItemClickListener onItemClickListener) {
        this.style = Style.Alert;
        this.context = context;
        if (style != null) {
            this.style = style;
        }
        this.onItemClickListener = onItemClickListener;
        initData(str, str2, str3, strArr, strArr2);
        initViews();
        init();
        initEvents();
    }

    protected void initData(String str, String str2, String str3, String[] strArr, String[] strArr2) {
        this.title = str;
        this.msg = str2;
        if (strArr != null) {
            List<String> listAsList = Arrays.asList(strArr);
            this.mDestructive = listAsList;
            this.mDatas.addAll(listAsList);
        }
        if (strArr2 != null) {
            List<String> listAsList2 = Arrays.asList(strArr2);
            this.mOthers = listAsList2;
            this.mDatas.addAll(listAsList2);
        }
        if (str3 != null) {
            this.cancel = str3;
            if (this.style != Style.Alert || this.mDatas.size() >= 2) {
                return;
            }
            this.mDatas.add(0, str3);
        }
    }

    protected void initViews() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.context);
        ViewGroup viewGroup = (ViewGroup) ((Activity) this.context).getWindow().getDecorView().findViewById(R.id.content);
        this.decorView = viewGroup;
        ViewGroup viewGroup2 = (ViewGroup) layoutInflaterFrom.inflate(com.xm.adorcam.R.layout.layout_alertview, viewGroup, false);
        this.rootView = viewGroup2;
        viewGroup2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        this.contentContainer = (ViewGroup) this.rootView.findViewById(com.xm.adorcam.R.id.content_container);
        if (AnonymousClass4.$SwitchMap$com$xm$adorcam$views$AlertView$Style[this.style.ordinal()] != 1) {
            return;
        }
        this.params.gravity = 80;
        int dimensionPixelSize = this.context.getResources().getDimensionPixelSize(com.xm.adorcam.R.dimen.dp_10);
        this.params.setMargins(dimensionPixelSize, 0, dimensionPixelSize, dimensionPixelSize);
        this.contentContainer.setLayoutParams(this.params);
        this.gravity = 80;
        initActionSheetViews(layoutInflaterFrom);
    }

    /* JADX INFO: renamed from: com.xm.adorcam.views.AlertView$4, reason: invalid class name */
    static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] $SwitchMap$com$xm$adorcam$views$AlertView$Style;

        static {
            int[] iArr = new int[Style.values().length];
            $SwitchMap$com$xm$adorcam$views$AlertView$Style = iArr;
            try {
                iArr[Style.ActionSheet.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    protected void initActionSheetViews(LayoutInflater layoutInflater) {
        initHeaderView((ViewGroup) layoutInflater.inflate(com.xm.adorcam.R.layout.layout_alertview_actionsheet, this.contentContainer));
        initListView();
        TextView textView = (TextView) this.contentContainer.findViewById(com.xm.adorcam.R.id.tvAlertCancel);
        if (this.cancel != null) {
            textView.setVisibility(0);
            textView.setText(this.cancel);
        }
        textView.setOnClickListener(new OnTextClickListener(-1));
    }

    protected void initListView() {
        ListView listView = (ListView) this.contentContainer.findViewById(com.xm.adorcam.R.id.alertButtonListView);
        listView.setAdapter((ListAdapter) new AlertViewAdapter(this.mDatas, this.mDestructive));
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.xm.adorcam.views.AlertView.1
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                if (AlertView.this.onItemClickListener != null) {
                    AlertView.this.onItemClickListener.onItemClick(AlertView.this, i);
                }
                AlertView.this.dismiss();
            }
        });
    }

    protected void initHeaderView(ViewGroup viewGroup) {
        this.loAlertHeader = (ViewGroup) viewGroup.findViewById(com.xm.adorcam.R.id.loAlertHeader);
        TextView textView = (TextView) viewGroup.findViewById(com.xm.adorcam.R.id.tvAlertTitle);
        TextView textView2 = (TextView) viewGroup.findViewById(com.xm.adorcam.R.id.tvAlertMsg);
        String str = this.title;
        if (str != null) {
            textView.setText(str);
        } else {
            textView.setVisibility(8);
        }
        String str2 = this.msg;
        if (str2 != null) {
            textView2.setText(str2);
        } else {
            textView2.setVisibility(8);
        }
    }

    protected void init() {
        this.inAnim = getInAnimation();
        this.outAnim = getOutAnimation();
    }

    public AlertView addExtView(View view) {
        this.loAlertHeader.addView(view);
        return this;
    }

    private void onAttached(View view) {
        this.decorView.addView(view);
        this.contentContainer.startAnimation(this.inAnim);
    }

    public void show() {
        if (isShowing()) {
            return;
        }
        onAttached(this.rootView);
    }

    public boolean isShowing() {
        return this.decorView.findViewById(com.xm.adorcam.R.id.outmost_container) != null;
    }

    public void dismiss() {
        if (this.isDismissing) {
            return;
        }
        this.outAnim.setAnimationListener(new Animation.AnimationListener() { // from class: com.xm.adorcam.views.AlertView.2
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                AlertView.this.decorView.post(new Runnable() { // from class: com.xm.adorcam.views.AlertView.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AlertView.this.decorView.removeView(AlertView.this.rootView);
                        AlertView.this.isDismissing = false;
                        if (AlertView.this.onDismissListener != null) {
                            AlertView.this.onDismissListener.onDismiss(AlertView.this);
                        }
                    }
                });
            }
        });
        this.contentContainer.startAnimation(this.outAnim);
        this.isDismissing = true;
    }

    public Animation getInAnimation() {
        return AnimationUtils.loadAnimation(this.context, AlertAnimateUtil.getAnimationResource(this.gravity, true));
    }

    public Animation getOutAnimation() {
        return AnimationUtils.loadAnimation(this.context, AlertAnimateUtil.getAnimationResource(this.gravity, false));
    }

    public AlertView setOnDismissListener(OnDismissListener onDismissListener) {
        this.onDismissListener = onDismissListener;
        return this;
    }

    class OnTextClickListener implements View.OnClickListener {
        private int position;

        public OnTextClickListener(int i) {
            this.position = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (AlertView.this.onItemClickListener != null) {
                AlertView.this.onItemClickListener.onItemClick(AlertView.this, this.position);
            }
            AlertView.this.dismiss();
        }
    }

    public void setMarginBottom(int i) {
        int dimensionPixelSize = this.context.getResources().getDimensionPixelSize(com.xm.adorcam.R.dimen.dp_40);
        this.params.setMargins(dimensionPixelSize, 0, dimensionPixelSize, i);
        this.contentContainer.setLayoutParams(this.params);
    }

    public AlertView setCancelable(boolean z) {
        View viewFindViewById = this.rootView.findViewById(com.xm.adorcam.R.id.outmost_container);
        if (z) {
            viewFindViewById.setOnTouchListener(this.onCancelableTouchListener);
        } else {
            viewFindViewById.setOnTouchListener(null);
        }
        return this;
    }
}
