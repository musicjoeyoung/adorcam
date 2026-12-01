package com.mylhyl.circledialog.view;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import com.mylhyl.circledialog.internal.BackgroundHelper;
import com.mylhyl.circledialog.internal.CircleParams;
import com.mylhyl.circledialog.internal.Controller;
import com.mylhyl.circledialog.params.DialogParams;
import com.mylhyl.circledialog.params.PopupParams;
import com.mylhyl.circledialog.res.drawable.TriangleDrawable;
import com.mylhyl.circledialog.view.listener.ButtonView;
import com.mylhyl.circledialog.view.listener.CloseView;
import com.mylhyl.circledialog.view.listener.ItemsView;
import java.util.LinkedList;
import java.util.Queue;

/* JADX INFO: loaded from: classes3.dex */
public final class BuildViewPopupImpl extends AbsBuildView {
    private static final int GRAVITY_BOTTOM_CENTER = 81;
    private static final int GRAVITY_LEFT_BOTTOM = 83;
    private static final int GRAVITY_LEFT_CENTER = 19;
    private static final int GRAVITY_LEFT_TOP = 51;
    private static final int GRAVITY_RIGHT_BOTTOM = 85;
    private static final int GRAVITY_RIGHT_CENTER = 21;
    private static final int GRAVITY_RIGHT_TOP = 53;
    private static final int GRAVITY_TOP_CENTER = 49;
    private static final float TRIANGLE_WEIGHT = 0.1f;
    private Controller.OnDialogInternalListener mDialogInternalListener;
    private ItemsView mItemsView;
    private Queue<Integer> mRemoveOnLayoutChangeListenerStrategy;
    private int[] mScreenSize;
    private int mStatusBarHeight;
    private int mTriangleDirection;
    private int mTriangleGravity;
    private LinearLayout mTriangleLinearLayout;
    private View mTriangleView;

    @Override // com.mylhyl.circledialog.view.AbsBuildView, com.mylhyl.circledialog.internal.BuildView
    public /* bridge */ /* synthetic */ ButtonView buildButton() {
        return super.buildButton();
    }

    @Override // com.mylhyl.circledialog.view.AbsBuildView, com.mylhyl.circledialog.internal.BuildView
    public /* bridge */ /* synthetic */ CloseView buildCloseImgView() {
        return super.buildCloseImgView();
    }

    @Override // com.mylhyl.circledialog.view.AbsBuildView, com.mylhyl.circledialog.internal.BuildView
    public /* bridge */ /* synthetic */ void buildRootView() {
        super.buildRootView();
    }

    @Override // com.mylhyl.circledialog.view.AbsBuildView, com.mylhyl.circledialog.internal.BuildView
    public /* bridge */ /* synthetic */ void buildTitleView() {
        super.buildTitleView();
    }

    @Override // com.mylhyl.circledialog.view.AbsBuildView, com.mylhyl.circledialog.internal.BuildView
    public /* bridge */ /* synthetic */ void refreshTitle() {
        super.refreshTitle();
    }

    public BuildViewPopupImpl(Context context, Controller.OnDialogInternalListener onDialogInternalListener, CircleParams circleParams, int[] iArr, int i) {
        super(context, circleParams);
        this.mRemoveOnLayoutChangeListenerStrategy = new LinkedList();
        this.mDialogInternalListener = onDialogInternalListener;
        this.mScreenSize = iArr;
        this.mStatusBarHeight = i;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0122 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:54:0x0124  */
    /* JADX WARN: Code duplicated, block: B:57:0x012d  */
    /* JADX WARN: Code duplicated, block: B:59:0x013f  */
    /* JADX WARN: Code duplicated, block: B:63:0x014f  */
    /* JADX WARN: Code duplicated, block: B:66:0x016b  */
    /* JADX WARN: Code duplicated, block: B:67:0x016e  */
    /* JADX WARN: Code duplicated, block: B:71:0x01a0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:76:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:78:0x01b8  */
    @Override // com.mylhyl.circledialog.internal.BuildView
    public void buildBodyView() {
        int height;
        int i;
        int height2;
        int height3;
        LinearLayout linearLayoutCreateLinearLayout;
        int i2;
        CardView cardViewCreateCardView;
        int i3;
        int i4;
        int i5;
        final DialogParams dialogParams = this.mParams.dialogParams;
        if (dialogParams.width != 1.0f) {
            dialogParams.width = -2.0f;
        }
        final PopupParams popupParams = this.mParams.popupParams;
        switch (popupParams.triangleGravity) {
            case 119:
                this.mTriangleDirection = 3;
                this.mTriangleGravity = 16;
                dialogParams.gravity = 19;
                break;
            case 151:
                this.mTriangleDirection = 3;
                this.mTriangleGravity = 48;
                dialogParams.gravity = 51;
                break;
            case 183:
                this.mTriangleDirection = 3;
                this.mTriangleGravity = 80;
                dialogParams.gravity = 83;
                break;
            case 349:
                this.mTriangleDirection = 48;
                this.mTriangleGravity = 1;
                dialogParams.gravity = 49;
                break;
            case 351:
                this.mTriangleDirection = 48;
                this.mTriangleGravity = 3;
                dialogParams.gravity = 51;
                break;
            case 353:
                this.mTriangleDirection = 48;
                this.mTriangleGravity = 5;
                dialogParams.gravity = 53;
                break;
            case PopupParams.TRIANGLE_RIGHT_CENTER /* 521 */:
                this.mTriangleDirection = 5;
                this.mTriangleGravity = 16;
                dialogParams.gravity = 21;
                break;
            case PopupParams.TRIANGLE_RIGHT_TOP /* 553 */:
                this.mTriangleDirection = 5;
                this.mTriangleGravity = 48;
                dialogParams.gravity = 53;
                break;
            case PopupParams.TRIANGLE_RIGHT_BOTTOM /* 585 */:
                this.mTriangleDirection = 5;
                this.mTriangleGravity = 80;
                dialogParams.gravity = 85;
                break;
            case 781:
                this.mTriangleDirection = 80;
                this.mTriangleGravity = 1;
                dialogParams.gravity = 81;
                break;
            case 783:
                this.mTriangleDirection = 80;
                this.mTriangleGravity = 3;
                dialogParams.gravity = 83;
                break;
            case 785:
                this.mTriangleDirection = 80;
                this.mTriangleGravity = 5;
                dialogParams.gravity = 85;
                break;
        }
        View view = popupParams.anchorView;
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int[] iArr2 = this.mScreenSize;
        int i6 = iArr2[0];
        int i7 = iArr2[1];
        int i8 = this.mTriangleDirection;
        int width = (i8 == 48 || i8 == 80) ? view.getWidth() / 2 : view.getWidth();
        int i9 = this.mTriangleGravity;
        if (i9 == 3) {
            width += iArr[0];
        } else if (i9 == 5) {
            width = (i6 - iArr[0]) - width;
        } else if (i9 == 1) {
            width += ((i6 / 2) - iArr[0]) * (-1);
        }
        dialogParams.xOff = width;
        int i10 = this.mTriangleGravity;
        if (i10 == 48) {
            i = iArr[1] - this.mStatusBarHeight;
            height2 = view.getHeight() / 2;
        } else {
            if (i10 == 80) {
                i7 -= iArr[1];
                height = view.getHeight() / 2;
            } else {
                if (i10 == 16) {
                    height3 = (view.getHeight() / 2) + ((((i7 / 2) - iArr[1]) * (-1)) - (this.mStatusBarHeight / 2));
                } else if (this.mTriangleDirection == 48 && (i10 == 3 || i10 == 5 || i10 == 1)) {
                    i = iArr[1] - this.mStatusBarHeight;
                    height2 = view.getHeight();
                } else {
                    height = iArr[1];
                }
                dialogParams.yOff = height3;
                linearLayoutCreateLinearLayout = createLinearLayout();
                linearLayoutCreateLinearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                i2 = this.mTriangleDirection;
                if (i2 != 3 || i2 == 5) {
                    linearLayoutCreateLinearLayout.setOrientation(0);
                }
                this.mRoot = linearLayoutCreateLinearLayout;
                if (popupParams.triangleShow) {
                    LinearLayout linearLayout = new LinearLayout(this.mContext);
                    this.mTriangleLinearLayout = linearLayout;
                    linearLayout.setGravity(this.mTriangleGravity);
                    i4 = this.mTriangleDirection;
                    if (i4 != 48 || i4 == 80) {
                        this.mTriangleLinearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                    } else {
                        this.mTriangleLinearLayout.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
                    }
                    View view2 = new View(this.mContext);
                    this.mTriangleView = view2;
                    this.mTriangleLinearLayout.addView(view2);
                    if (popupParams.backgroundColor != 0) {
                        i5 = popupParams.backgroundColor;
                    } else {
                        i5 = dialogParams.backgroundColor;
                    }
                    BackgroundHelper.INSTANCE.handleBackground(this.mTriangleView, new TriangleDrawable(this.mTriangleDirection, i5));
                }
                cardViewCreateCardView = createCardView();
                cardViewCreateCardView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2, 1.0f));
                BodyRecyclerView bodyRecyclerView = new BodyRecyclerView(this.mContext, popupParams, dialogParams);
                this.mItemsView = bodyRecyclerView;
                cardViewCreateCardView.addView(bodyRecyclerView.getView());
                i3 = this.mTriangleDirection;
                if (i3 != 3 || i3 == 48) {
                    if (popupParams.triangleShow) {
                        this.mRoot.addView(this.mTriangleLinearLayout);
                    }
                    this.mRoot.addView(cardViewCreateCardView);
                } else {
                    this.mRoot.addView(cardViewCreateCardView);
                    if (popupParams.triangleShow) {
                        this.mRoot.addView(this.mTriangleLinearLayout);
                    }
                }
                this.mRoot.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.mylhyl.circledialog.view.BuildViewPopupImpl.1
                    @Override // android.view.View.OnLayoutChangeListener
                    public void onLayoutChange(View view3, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
                        float f = dialogParams.width;
                        if (f == -2.0f || f != -1.0f) {
                            dialogParams.width = BuildViewPopupImpl.this.mRoot.getWidth();
                        }
                        BuildViewPopupImpl.this.handleAtLocation(dialogParams, popupParams, i14, i18, this);
                    }
                });
            }
            height3 = i7 - height;
            dialogParams.yOff = height3;
            linearLayoutCreateLinearLayout = createLinearLayout();
            linearLayoutCreateLinearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            i2 = this.mTriangleDirection;
            if (i2 != 3) {
                linearLayoutCreateLinearLayout.setOrientation(0);
            } else {
                linearLayoutCreateLinearLayout.setOrientation(0);
            }
            this.mRoot = linearLayoutCreateLinearLayout;
            if (popupParams.triangleShow) {
                LinearLayout linearLayout2 = new LinearLayout(this.mContext);
                this.mTriangleLinearLayout = linearLayout2;
                linearLayout2.setGravity(this.mTriangleGravity);
                i4 = this.mTriangleDirection;
                if (i4 != 48) {
                    this.mTriangleLinearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                } else {
                    this.mTriangleLinearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                }
                View view3 = new View(this.mContext);
                this.mTriangleView = view3;
                this.mTriangleLinearLayout.addView(view3);
                if (popupParams.backgroundColor != 0) {
                    i5 = popupParams.backgroundColor;
                } else {
                    i5 = dialogParams.backgroundColor;
                }
                BackgroundHelper.INSTANCE.handleBackground(this.mTriangleView, new TriangleDrawable(this.mTriangleDirection, i5));
            }
            cardViewCreateCardView = createCardView();
            cardViewCreateCardView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2, 1.0f));
            BodyRecyclerView bodyRecyclerView2 = new BodyRecyclerView(this.mContext, popupParams, dialogParams);
            this.mItemsView = bodyRecyclerView2;
            cardViewCreateCardView.addView(bodyRecyclerView2.getView());
            i3 = this.mTriangleDirection;
            if (i3 != 3) {
                if (popupParams.triangleShow) {
                    this.mRoot.addView(this.mTriangleLinearLayout);
                }
                this.mRoot.addView(cardViewCreateCardView);
            } else {
                if (popupParams.triangleShow) {
                    this.mRoot.addView(this.mTriangleLinearLayout);
                }
                this.mRoot.addView(cardViewCreateCardView);
            }
            this.mRoot.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.mylhyl.circledialog.view.BuildViewPopupImpl.1
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view4, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
                    float f = dialogParams.width;
                    if (f == -2.0f || f != -1.0f) {
                        dialogParams.width = BuildViewPopupImpl.this.mRoot.getWidth();
                    }
                    BuildViewPopupImpl.this.handleAtLocation(dialogParams, popupParams, i14, i18, this);
                }
            });
        }
        height3 = i + height2;
        dialogParams.yOff = height3;
        linearLayoutCreateLinearLayout = createLinearLayout();
        linearLayoutCreateLinearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        i2 = this.mTriangleDirection;
        if (i2 != 3) {
            linearLayoutCreateLinearLayout.setOrientation(0);
        } else {
            linearLayoutCreateLinearLayout.setOrientation(0);
        }
        this.mRoot = linearLayoutCreateLinearLayout;
        if (popupParams.triangleShow) {
            LinearLayout linearLayout3 = new LinearLayout(this.mContext);
            this.mTriangleLinearLayout = linearLayout3;
            linearLayout3.setGravity(this.mTriangleGravity);
            i4 = this.mTriangleDirection;
            if (i4 != 48) {
                this.mTriangleLinearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            } else {
                this.mTriangleLinearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            }
            View view4 = new View(this.mContext);
            this.mTriangleView = view4;
            this.mTriangleLinearLayout.addView(view4);
            if (popupParams.backgroundColor != 0) {
                i5 = popupParams.backgroundColor;
            } else {
                i5 = dialogParams.backgroundColor;
            }
            BackgroundHelper.INSTANCE.handleBackground(this.mTriangleView, new TriangleDrawable(this.mTriangleDirection, i5));
        }
        cardViewCreateCardView = createCardView();
        cardViewCreateCardView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2, 1.0f));
        BodyRecyclerView bodyRecyclerView3 = new BodyRecyclerView(this.mContext, popupParams, dialogParams);
        this.mItemsView = bodyRecyclerView3;
        cardViewCreateCardView.addView(bodyRecyclerView3.getView());
        i3 = this.mTriangleDirection;
        if (i3 != 3) {
            if (popupParams.triangleShow) {
                this.mRoot.addView(this.mTriangleLinearLayout);
            }
            this.mRoot.addView(cardViewCreateCardView);
        } else {
            if (popupParams.triangleShow) {
                this.mRoot.addView(this.mTriangleLinearLayout);
            }
            this.mRoot.addView(cardViewCreateCardView);
        }
        this.mRoot.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.mylhyl.circledialog.view.BuildViewPopupImpl.1
            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view5, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
                float f = dialogParams.width;
                if (f == -2.0f || f != -1.0f) {
                    dialogParams.width = BuildViewPopupImpl.this.mRoot.getWidth();
                }
                BuildViewPopupImpl.this.handleAtLocation(dialogParams, popupParams, i14, i18, this);
            }
        });
    }

    @Override // com.mylhyl.circledialog.internal.BuildView
    public ItemsView getBodyView() {
        return this.mItemsView;
    }

    @Override // com.mylhyl.circledialog.internal.BuildView
    public void refreshContent() {
        ItemsView itemsView = this.mItemsView;
        if (itemsView != null) {
            itemsView.refreshItems();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleAtLocation(DialogParams dialogParams, PopupParams popupParams, int i, int i2, View.OnLayoutChangeListener onLayoutChangeListener) {
        View view;
        if (popupParams.triangleShow && this.mTriangleLinearLayout != null && (view = this.mTriangleView) != null) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
            if (popupParams.triangleSize == null) {
                int i3 = (int) (dialogParams.width * 0.1f);
                layoutParams.width = i3;
                layoutParams.height = i3;
            } else {
                int[] iArr = popupParams.triangleSize;
                layoutParams.width = Controller.dp2px(this.mContext, iArr[0]);
                layoutParams.height = Controller.dp2px(this.mContext, iArr[1]);
            }
            if (i != 0 && i2 != 0 && i == i2) {
                popupParams.triangleOffSet = layoutParams.width;
                int i4 = this.mTriangleGravity;
                if (i4 == 3) {
                    layoutParams.leftMargin = popupParams.triangleOffSet;
                } else if (i4 == 48) {
                    layoutParams.topMargin = popupParams.triangleOffSet;
                } else if (i4 == 5) {
                    layoutParams.rightMargin = popupParams.triangleOffSet;
                } else if (i4 == 80) {
                    layoutParams.bottomMargin = popupParams.triangleOffSet;
                }
                this.mRemoveOnLayoutChangeListenerStrategy.add(Integer.valueOf(i2));
                if (this.mRemoveOnLayoutChangeListenerStrategy.size() == 3) {
                    int iIntValue = this.mRemoveOnLayoutChangeListenerStrategy.poll().intValue();
                    while (true) {
                        if (!this.mRemoveOnLayoutChangeListenerStrategy.isEmpty()) {
                            Integer numPoll = this.mRemoveOnLayoutChangeListenerStrategy.poll();
                            if (numPoll != null && iIntValue != numPoll.intValue()) {
                                break;
                            }
                        } else {
                            this.mRoot.removeOnLayoutChangeListener(onLayoutChangeListener);
                            break;
                        }
                    }
                }
                resizeDialogSize(dialogParams, popupParams.anchorView, this.mTriangleDirection, this.mTriangleGravity, popupParams.triangleOffSet, layoutParams.width);
            }
            this.mTriangleView.setLayoutParams(layoutParams);
            return;
        }
        this.mRoot.removeOnLayoutChangeListener(onLayoutChangeListener);
        resizeDialogSize(this.mParams.dialogParams, popupParams.anchorView, this.mTriangleDirection, this.mTriangleGravity, popupParams.triangleOffSet, 0);
    }

    private void resizeDialogSize(DialogParams dialogParams, View view, int i, int i2, int i3, int i4) {
        int height;
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int[] iArr2 = this.mScreenSize;
        int i5 = iArr2[0];
        int i6 = iArr2[1];
        this.mRoot.getHeight();
        int i7 = iArr[1];
        int width = (i == 48 || i == 80) ? view.getWidth() / 2 : view.getWidth();
        if (i2 == 3) {
            width += (iArr[0] - (i4 / 2)) - i3;
        } else if (i2 == 5) {
            width = (((i5 - iArr[0]) - width) - (i4 / 2)) - i3;
        } else if (i2 == 1) {
            width += ((i5 / 2) - iArr[0]) * (-1);
        }
        dialogParams.xOff = width;
        if (i2 == 48) {
            height = (((iArr[1] - this.mStatusBarHeight) + (view.getHeight() / 2)) - (i4 / 2)) - i3;
        } else if (i2 == 80) {
            height = (((i6 - iArr[1]) - (view.getHeight() / 2)) - (i4 / 2)) - i3;
        } else if (i2 == 16) {
            height = (view.getHeight() / 2) + ((((i6 / 2) - iArr[1]) * (-1)) - (this.mStatusBarHeight / 2));
        } else if (i == 48 && (i2 == 3 || i2 == 5 || i2 == 1)) {
            height = (iArr[1] - this.mStatusBarHeight) + view.getHeight();
        } else {
            height = i6 - iArr[1];
        }
        dialogParams.yOff = height;
        Controller.OnDialogInternalListener onDialogInternalListener = this.mDialogInternalListener;
        if (onDialogInternalListener != null) {
            onDialogInternalListener.dialogAtLocation(dialogParams.xOff, dialogParams.yOff);
        }
    }
}
