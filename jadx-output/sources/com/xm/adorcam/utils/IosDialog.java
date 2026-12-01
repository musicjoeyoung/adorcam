package com.xm.adorcam.utils;

import android.content.DialogInterface;
import android.graphics.Color;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.mylhyl.circledialog.CircleDialog;
import com.mylhyl.circledialog.callback.ConfigButton;
import com.mylhyl.circledialog.callback.ConfigText;
import com.mylhyl.circledialog.callback.ConfigTitle;
import com.mylhyl.circledialog.params.ButtonParams;
import com.mylhyl.circledialog.params.TextParams;
import com.mylhyl.circledialog.params.TitleParams;
import com.xm.adorcam.R;
import com.xm.adorcam.common.DialogClickType;
import com.xm.adorcam.utils.cache.MMKVUtils;

/* JADX INFO: loaded from: classes2.dex */
public class IosDialog {
    public static String COLOR_BLACK = "#000000";
    public static String POSITIVE_COLOR = "#2CCAB1";
    private static float WIDTH = 0.75f;
    private static CircleDialog.Builder builder = null;
    private static boolean isShow = false;

    public interface DialogClickListener {
        void listener(DialogClickType dialogClickType);
    }

    public static void defaultPositive(String str, String str2, FragmentManager fragmentManager) {
        CircleDialog.Builder positive = new CircleDialog.Builder().setWidth(WIDTH).setText(str).configText(getConfigText()).configPositive(getConfigButton()).setCancelable(false).setCanceledOnTouchOutside(false).setPositive(str2, null);
        builder = positive;
        positive.show(fragmentManager);
    }

    public static void wifiSignalLowShow(String str, String str2, FragmentManager fragmentManager) {
        if (isShow) {
            return;
        }
        isShow = true;
        CircleDialog.Builder onDismissListener = new CircleDialog.Builder().setWidth(WIDTH).setText(str).configText(getConfigText()).configPositive(getConfigButton()).setCancelable(false).setCanceledOnTouchOutside(false).setPositive(str2, new View.OnClickListener() { // from class: com.xm.adorcam.utils.IosDialog.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MMKVUtils.getWifiSingleLowFirstShowTime().putLong("start_time_key", System.currentTimeMillis());
                IosDialog.isShow = false;
            }
        }).setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.xm.adorcam.utils.IosDialog.1
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                MMKVUtils.getWifiSingleLowFirstShowTime().putLong("start_time_key", System.currentTimeMillis());
                IosDialog.isShow = false;
            }
        });
        builder = onDismissListener;
        onDismissListener.show(fragmentManager);
    }

    public static ConfigButton getConfigButton() {
        return new ConfigButton() { // from class: com.xm.adorcam.utils.IosDialog.3
            @Override // com.mylhyl.circledialog.callback.ConfigButton
            public void onConfig(ButtonParams buttonParams) {
                buttonParams.textColor = Color.parseColor(IosDialog.POSITIVE_COLOR);
            }
        };
    }

    public static ConfigText getConfigText() {
        return new ConfigText() { // from class: com.xm.adorcam.utils.IosDialog.4
            @Override // com.mylhyl.circledialog.callback.ConfigText
            public void onConfig(TextParams textParams) {
                textParams.textColor = Color.parseColor(IosDialog.COLOR_BLACK);
                textParams.padding = new int[]{20, 25, 20, 25};
            }
        };
    }

    public static void defaultPositive(String str, AppCompatActivity appCompatActivity, final DialogClickListener dialogClickListener) {
        CircleDialog.Builder positive = new CircleDialog.Builder().setWidth(WIDTH).setText(str).setCancelable(false).setCanceledOnTouchOutside(false).configText(getConfigText()).configPositive(getConfigButton()).setPositive(appCompatActivity.getString(R.string.dialog_ok), new View.OnClickListener() { // from class: com.xm.adorcam.utils.IosDialog.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DialogClickListener dialogClickListener2 = dialogClickListener;
                if (dialogClickListener2 != null) {
                    dialogClickListener2.listener(DialogClickType.CLICK_TYPE_OK);
                }
            }
        });
        builder = positive;
        positive.show(appCompatActivity.getSupportFragmentManager());
    }

    public static void defaultPositive(String str, FragmentActivity fragmentActivity, final DialogClickListener dialogClickListener) {
        CircleDialog.Builder positive = new CircleDialog.Builder().setWidth(WIDTH).setText(str).setCancelable(false).setCanceledOnTouchOutside(false).configText(getConfigText()).configPositive(getConfigButton()).setPositive(fragmentActivity.getString(R.string.dialog_ok), new View.OnClickListener() { // from class: com.xm.adorcam.utils.IosDialog.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DialogClickListener dialogClickListener2 = dialogClickListener;
                if (dialogClickListener2 != null) {
                    dialogClickListener2.listener(DialogClickType.CLICK_TYPE_OK);
                }
            }
        });
        builder = positive;
        positive.show(fragmentActivity.getSupportFragmentManager());
    }

    public static CircleDialog.Builder getDefaultDialog() {
        CircleDialog.Builder canceledOnTouchOutside = new CircleDialog.Builder().setWidth(WIDTH).setCancelable(false).setCanceledOnTouchOutside(false);
        builder = canceledOnTouchOutside;
        return canceledOnTouchOutside;
    }

    public static void defaultPositive(int i, final AppCompatActivity appCompatActivity) {
        builder = new CircleDialog.Builder().setWidth(WIDTH).setText(ResultCode.getCodeMessage(i)).configText(getConfigText()).configPositive(getConfigButton()).setCancelable(false).setCanceledOnTouchOutside(false).setPositive(appCompatActivity.getString(R.string.dialog_confirm), null);
        if (appCompatActivity != null) {
            appCompatActivity.runOnUiThread(new Runnable() { // from class: com.xm.adorcam.utils.IosDialog.7
                @Override // java.lang.Runnable
                public void run() {
                    IosDialog.builder.show(appCompatActivity.getSupportFragmentManager());
                }
            });
        }
    }

    public static void defaultPositive(int i, final FragmentActivity fragmentActivity) {
        builder = new CircleDialog.Builder().setWidth(WIDTH).setText(ResultCode.getCodeMessage(i)).configText(getConfigText()).configPositive(getConfigButton()).setCancelable(false).setCanceledOnTouchOutside(false).setPositive(fragmentActivity.getString(R.string.dialog_confirm), null);
        if (fragmentActivity != null) {
            fragmentActivity.runOnUiThread(new Runnable() { // from class: com.xm.adorcam.utils.IosDialog.8
                @Override // java.lang.Runnable
                public void run() {
                    IosDialog.builder.show(fragmentActivity.getSupportFragmentManager());
                }
            });
        }
    }

    public static CircleDialog.Builder defaultPositive() {
        return new CircleDialog.Builder().setWidth(WIDTH).configText(getConfigText()).configPositive(getConfigButton()).setCancelable(false).setCanceledOnTouchOutside(false);
    }

    public static void defaultPositive(int i, AppCompatActivity appCompatActivity, final DialogClickListener dialogClickListener) {
        CircleDialog.Builder positive = new CircleDialog.Builder().setWidth(WIDTH).setText(ResultCode.getCodeMessage(i)).configText(getConfigText()).configPositive(getConfigButton()).setPositive(appCompatActivity.getString(R.string.dialog_ok), new View.OnClickListener() { // from class: com.xm.adorcam.utils.IosDialog.9
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                dialogClickListener.listener(DialogClickType.CLICK_TYPE_OK);
            }
        });
        builder = positive;
        positive.show(appCompatActivity.getSupportFragmentManager());
    }

    public static void defaultTitleAndPositive(String str, AppCompatActivity appCompatActivity) {
        CircleDialog.Builder positive = new CircleDialog.Builder().setTitle("标题").setWidth(WIDTH).setText(str).configPositive(new ConfigButton() { // from class: com.xm.adorcam.utils.IosDialog.10
            @Override // com.mylhyl.circledialog.callback.ConfigButton
            public void onConfig(ButtonParams buttonParams) {
                buttonParams.textColor = Color.parseColor(IosDialog.POSITIVE_COLOR);
            }
        }).setPositive(appCompatActivity.getString(R.string.dialog_confirm), new View.OnClickListener() { // from class: com.xm.adorcam.utils.IosDialog.11
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
            }
        });
        builder = positive;
        positive.show(appCompatActivity.getSupportFragmentManager());
    }

    public static CircleDialog.Builder showNegativeAndPositive(String str, String str2, String str3, View.OnClickListener onClickListener, View.OnClickListener onClickListener2) {
        CircleDialog.Builder positive = new CircleDialog.Builder().setWidth(0.75f).setText(str).setTextColor(Color.parseColor("#000000")).setCancelable(false).setCanceledOnTouchOutside(false).configText(new ConfigText() { // from class: com.xm.adorcam.utils.IosDialog.12
            @Override // com.mylhyl.circledialog.callback.ConfigText
            public void onConfig(TextParams textParams) {
                textParams.padding = new int[]{20, 20, 20, 20};
                textParams.textSize = 17;
            }
        }).setPositive(str2, onClickListener);
        builder = positive;
        if (str3 != null) {
            positive.setNegative(str3, onClickListener2);
        }
        return builder;
    }

    public static CircleDialog.Builder showTitleAndMessage(String str, String str2) {
        return new CircleDialog.Builder().setWidth(0.75f).setTitle(str).setTextColor(Color.parseColor("#000000")).configTitle(new ConfigTitle() { // from class: com.xm.adorcam.utils.IosDialog.14
            @Override // com.mylhyl.circledialog.callback.ConfigTitle
            public void onConfig(TitleParams titleParams) {
                titleParams.styleText = 1;
                titleParams.textSize = 17;
            }
        }).setText(str2).setCancelable(false).setCanceledOnTouchOutside(false).setTextColor(Color.parseColor("#000000")).configText(new ConfigText() { // from class: com.xm.adorcam.utils.IosDialog.13
            @Override // com.mylhyl.circledialog.callback.ConfigText
            public void onConfig(TextParams textParams) {
                textParams.padding = new int[]{20, 10, 20, 15};
                textParams.textSize = 14;
            }
        });
    }

    public static CircleDialog.Builder showTitleAndMessageConfig(String str, String str2) {
        return new CircleDialog.Builder().setWidth(0.75f).setMaxHeight(0.85f).setTitle(str).setTextColor(Color.parseColor("#000000")).configTitle(new ConfigTitle() { // from class: com.xm.adorcam.utils.IosDialog.16
            @Override // com.mylhyl.circledialog.callback.ConfigTitle
            public void onConfig(TitleParams titleParams) {
                titleParams.styleText = 1;
                titleParams.textSize = 17;
            }
        }).setText(str2).setCancelable(false).setCanceledOnTouchOutside(false).setTextColor(Color.parseColor("#000000")).configText(new ConfigText() { // from class: com.xm.adorcam.utils.IosDialog.15
            @Override // com.mylhyl.circledialog.callback.ConfigText
            public void onConfig(TextParams textParams) {
                textParams.padding = new int[]{20, 10, 20, 15};
                textParams.textSize = 14;
                textParams.gravity = 17;
            }
        });
    }
}
