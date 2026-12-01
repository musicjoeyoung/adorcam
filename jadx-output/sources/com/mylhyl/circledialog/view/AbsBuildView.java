package com.mylhyl.circledialog.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import com.mylhyl.circledialog.internal.BuildView;
import com.mylhyl.circledialog.internal.CircleListeners;
import com.mylhyl.circledialog.internal.CircleParams;
import com.mylhyl.circledialog.internal.Controller;
import com.mylhyl.circledialog.params.ButtonParams;
import com.mylhyl.circledialog.params.CloseParams;
import com.mylhyl.circledialog.params.DialogParams;
import com.mylhyl.circledialog.params.SubTitleParams;
import com.mylhyl.circledialog.params.TitleParams;
import com.mylhyl.circledialog.view.listener.ButtonView;
import com.mylhyl.circledialog.view.listener.CloseView;

/* JADX INFO: loaded from: classes3.dex */
abstract class AbsBuildView implements BuildView {
    private static final double COS_45 = Math.cos(Math.toRadians(45.0d));
    private ButtonView mButtonView;
    protected Context mContext;
    protected CircleParams mParams;
    protected ViewGroup mRoot;
    private LinearLayout mRootCardViewByLinearLayout;
    private TitleView mTitleView;

    public AbsBuildView(Context context, CircleParams circleParams) {
        this.mContext = context;
        this.mParams = circleParams;
    }

    protected final View layoutInflaterFrom(int i) {
        return LayoutInflater.from(this.mContext).inflate(i, (ViewGroup) this.mRootCardViewByLinearLayout, false);
    }

    protected final void addViewByBody(View view) {
        this.mRootCardViewByLinearLayout.addView(view);
    }

    @Override // com.mylhyl.circledialog.internal.BuildView
    public void buildRootView() {
        createLinearLayout();
        if (Controller.SDK_LOLLIPOP) {
            CardView cardViewCreateCardView = createCardView();
            cardViewCreateCardView.addView(this.mRootCardViewByLinearLayout);
            if (this.mParams.closeParams == null) {
                this.mRoot = cardViewCreateCardView;
                return;
            }
            LinearLayout linearLayout = new LinearLayout(this.mContext);
            linearLayout.setBackgroundColor(0);
            linearLayout.setOrientation(1);
            linearLayout.addView(cardViewCreateCardView);
            this.mRoot = linearLayout;
            return;
        }
        this.mRoot = this.mRootCardViewByLinearLayout;
    }

    @Override // com.mylhyl.circledialog.internal.BuildView
    public void buildTitleView() {
        if (this.mParams.titleParams != null) {
            Context context = this.mContext;
            DialogParams dialogParams = this.mParams.dialogParams;
            TitleParams titleParams = this.mParams.titleParams;
            SubTitleParams subTitleParams = this.mParams.subTitleParams;
            CircleListeners circleListeners = this.mParams.circleListeners;
            TitleView titleView = new TitleView(context, dialogParams, titleParams, subTitleParams, CircleListeners.createTitleListener);
            this.mTitleView = titleView;
            this.mRootCardViewByLinearLayout.addView(titleView);
        }
    }

    @Override // com.mylhyl.circledialog.internal.BuildView
    public ButtonView buildButton() {
        Context context = this.mContext;
        DialogParams dialogParams = this.mParams.dialogParams;
        ButtonParams buttonParams = this.mParams.negativeParams;
        ButtonParams buttonParams2 = this.mParams.positiveParams;
        ButtonParams buttonParams3 = this.mParams.neutralParams;
        CircleListeners circleListeners = this.mParams.circleListeners;
        ConfirmButton confirmButton = new ConfirmButton(context, dialogParams, buttonParams, buttonParams2, buttonParams3, CircleListeners.createButtonListener);
        this.mButtonView = confirmButton;
        if (!confirmButton.isEmpty()) {
            this.mRootCardViewByLinearLayout.addView(new DividerView(this.mContext, 0));
        }
        this.mRootCardViewByLinearLayout.addView(this.mButtonView.getView());
        return this.mButtonView;
    }

    @Override // com.mylhyl.circledialog.internal.BuildView
    public CloseView buildCloseImgView() {
        CloseParams closeParams = this.mParams.closeParams;
        CloseImgView closeImgView = new CloseImgView(this.mContext, closeParams);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        if (closeParams.closeGravity == 351 || closeParams.closeGravity == 783) {
            layoutParams.gravity = 3;
        } else if (closeParams.closeGravity == 349 || closeParams.closeGravity == 781) {
            layoutParams.gravity = 1;
        } else {
            layoutParams.gravity = 5;
        }
        closeImgView.setLayoutParams(layoutParams);
        if (closeParams.closeGravity == 351 || closeParams.closeGravity == 349 || closeParams.closeGravity == 353) {
            this.mRoot.addView(closeImgView, 0);
        } else {
            this.mRoot.addView(closeImgView);
        }
        return closeImgView;
    }

    @Override // com.mylhyl.circledialog.internal.BuildView
    public final View getRootView() {
        return this.mRoot;
    }

    @Override // com.mylhyl.circledialog.internal.BuildView
    public void refreshTitle() {
        TitleView titleView = this.mTitleView;
        if (titleView != null) {
            titleView.refreshText();
        }
    }

    @Override // com.mylhyl.circledialog.internal.BuildView
    public final void refreshButton() {
        ButtonView buttonView = this.mButtonView;
        if (buttonView != null) {
            buttonView.refreshText();
        }
    }

    protected CardView createCardView() {
        int iDp2px = Controller.dp2px(this.mContext, this.mParams.dialogParams.radius);
        CardView cardView = new CardView(this.mContext);
        cardView.setCardElevation(0.0f);
        if (Controller.SDK_LOLLIPOP) {
            cardView.setCardBackgroundColor(0);
        } else {
            cardView.setPreventCornerOverlap(false);
            cardView.setCardBackgroundColor(this.mParams.dialogParams.backgroundColor);
            cardView.setUseCompatPadding(true);
            double d = iDp2px;
            int iCeil = (int) Math.ceil(d - (COS_45 * d));
            cardView.setContentPadding(iCeil, iCeil, iCeil, iCeil);
        }
        cardView.setRadius(iDp2px);
        return cardView;
    }

    protected LinearLayout createLinearLayout() {
        LinearLayout linearLayout = new LinearLayout(this.mContext);
        linearLayout.setOrientation(1);
        this.mRootCardViewByLinearLayout = linearLayout;
        return linearLayout;
    }
}
