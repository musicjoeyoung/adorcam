package com.xm.adorcam.adapter;

import android.content.Context;
import android.media.MediaPlayer;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.VideoView;
import androidx.viewpager.widget.PagerAdapter;
import com.bumptech.glide.Glide;
import com.wang.avi.AVLoadingIndicatorView;
import com.xm.adorcam.R;
import com.xm.adorcam.activity.view.MyVideoView;
import com.xm.adorcam.entity.DeviceInfo;
import com.xm.adorcam.entity.ItemEventInfo;
import com.xm.adorcam.entity.bus.EventBusInfo;
import com.xm.adorcam.entity.bus.SignalResult;
import com.xm.adorcam.utils.AppLog;
import com.xm.adorcam.utils.DBUtils;
import com.xm.adorcam.utils.DateUtlis;
import com.xm.adorcam.utils.FileUtils;
import com.xm.adorcam.utils.ThreadPoolUtils;
import com.xm.adorcam.utils.UiUtils;
import com.xm.adorcam.utils.cache.GlideUrlUtils;
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers;
import io.reactivex.rxjava3.core.Observable;
import io.reactivex.rxjava3.disposables.Disposable;
import io.reactivex.rxjava3.functions.Consumer;
import io.reactivex.rxjava3.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class PlayViewAdapter extends PagerAdapter implements View.OnClickListener {
    private static final String LOADING = "Loading...";
    public static final int LOADING_DEFAULT_VALUE = 0;
    private static final int VIDEO_PAUSE = 2;
    private static final int VIDEO_PLAYING = 1;
    private static final int VIDEO_STOP = 0;
    private boolean isEnable;
    private boolean isOnStop;
    private boolean isSeekBarScroll;
    private ImageButton lanBackIB;
    List<ItemEventInfo> list;
    private ImageView mBigPlayIv;
    private int mChildCount;
    private Context mContext;
    private int mCurrentPlayState;
    private Disposable mDisposable;
    private TextView mFileNameTv;
    private TextView mFileTimeTv;
    private ImageView mLanPlayIv;
    private SeekBar mLanProSeeBar;
    private LinearLayout mLanSeekBarLL;
    private TextView mLanTimeEndTv;
    private TextView mLanTimeStartTv;
    private OnPagerItemClickListener mListener;
    private AVLoadingIndicatorView mLoadingGifView;
    private LinearLayout mLoadingLl;
    private TextView mLoadingTv;
    private ImageView mPlayIv;
    private int mPosition;
    private SeekBar mProSeekBar;
    private LinearLayout mScapeIv;
    private LinearLayout mSeeBarLL;
    private int mStartTime;
    private ImageView mStaticIv;
    private TextView mTimeEndTv;
    private LinearLayout mTimeProLl;
    private TextView mTimeStartTv;
    private MyVideoView mVideoView;
    private RelativeLayout videoViewRL;

    public interface OnPagerItemClickListener {
        void pagerItemClick(View view);

        void pagerItemClick(View view, ItemEventInfo itemEventInfo);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getItemPosition(Object obj) {
        return -2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(View view, Object obj) {
        return view == obj;
    }

    public PlayViewAdapter(List<ItemEventInfo> list) {
        ArrayList arrayList = new ArrayList();
        this.list = arrayList;
        this.mChildCount = 0;
        this.mCurrentPlayState = 0;
        this.isOnStop = false;
        this.isEnable = true;
        arrayList.clear();
        this.list.addAll(list);
    }

    public void initView(View view, int i) {
        this.mCurrentPlayState = 0;
        this.mDisposable = null;
        ItemEventInfo itemEventInfo = this.list.get(i);
        this.mPosition = i;
        this.mVideoView = (MyVideoView) view.findViewById(R.id.video_view);
        this.videoViewRL = (RelativeLayout) view.findViewById(R.id.video_view_rl);
        ImageButton imageButton = (ImageButton) view.findViewById(R.id.live_view_image_land_back);
        this.lanBackIB = imageButton;
        imageButton.setOnClickListener(new View.OnClickListener() { // from class: com.xm.adorcam.adapter.PlayViewAdapter.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (PlayViewAdapter.this.mListener != null) {
                    PlayViewAdapter.this.mListener.pagerItemClick(view2);
                }
            }
        });
        setVideoViewListener(this.mVideoView);
        this.mTimeEndTv = (TextView) view.findViewById(R.id.play_history_item_total_time);
        this.mLanTimeEndTv = (TextView) view.findViewById(R.id.lan_play_history_item_total_time);
        this.mFileNameTv = (TextView) view.findViewById(R.id.play_history_item_name);
        this.mFileTimeTv = (TextView) view.findViewById(R.id.play_history_item_time);
        this.mTimeStartTv = (TextView) view.findViewById(R.id.play_history_item_current_time);
        this.mLanTimeStartTv = (TextView) view.findViewById(R.id.lan_play_history_item_current_time);
        this.mTimeProLl = (LinearLayout) view.findViewById(R.id.play_history_item_ll);
        this.mPlayIv = (ImageView) view.findViewById(R.id.play_history_item_play);
        this.mLanPlayIv = (ImageView) view.findViewById(R.id.lan_play_history_item_play);
        this.mPlayIv.setImageResource(R.drawable.play_history_play_icon);
        this.mLanPlayIv.setImageResource(R.drawable.play_history_play_icon);
        this.mStaticIv = (ImageView) view.findViewById(R.id.play_history_view_images);
        this.mProSeekBar = (SeekBar) view.findViewById(R.id.play_history_item_seek);
        this.mLanProSeeBar = (SeekBar) view.findViewById(R.id.lan_play_history_item_seek);
        this.mLoadingLl = (LinearLayout) view.findViewById(R.id.play_history_item_connect_ll);
        this.mLanSeekBarLL = (LinearLayout) view.findViewById(R.id.lan_seek_bar_ll);
        this.mSeeBarLL = (LinearLayout) view.findViewById(R.id.seek_bar_ll);
        this.mLoadingTv = (TextView) view.findViewById(R.id.play_history_item_cache_pro);
        this.mLoadingGifView = (AVLoadingIndicatorView) view.findViewById(R.id.loading_gif_view);
        this.mBigPlayIv = (ImageView) view.findViewById(R.id.play_history_item_re_play);
        this.mScapeIv = (LinearLayout) view.findViewById(R.id.play_history_item_scape);
        this.mFileNameTv.setText(DBUtils.getInstance().getDeviceInfo(itemEventInfo.getCameraSn()).getName());
        if (itemEventInfo.getFileName() == null || itemEventInfo.getFileName().isEmpty()) {
            setViewVisible(false);
        } else {
            setViewVisible(true);
            this.mTimeStartTv.setText("00:00");
            this.mLanTimeStartTv.setText("00:00");
            this.mTimeEndTv.setText("00:00");
            this.mLanTimeEndTv.setText("00:00");
        }
        DeviceInfo deviceInfo = DBUtils.getInstance().getDeviceInfo(itemEventInfo.getCameraSn());
        if (deviceInfo != null) {
            if (deviceInfo.getTimeFormat() == 1) {
                this.mFileTimeTv.setText(DateUtlis.formatTimeString(itemEventInfo.getStartTime(), DateUtlis.FORMAT_12_HOUR));
            } else {
                this.mFileTimeTv.setText(DateUtlis.formatTimeString(itemEventInfo.getStartTime(), DateUtlis.FORMAT_24_HOUR));
            }
        }
        this.mProSeekBar.setProgress(0);
        this.mLanProSeeBar.setProgress(0);
        this.mPlayIv.setOnClickListener(this);
        this.mLanPlayIv.setOnClickListener(this);
        this.mBigPlayIv.setOnClickListener(this);
        this.mProSeekBar.setOnTouchListener(new View.OnTouchListener() { // from class: com.xm.adorcam.adapter.PlayViewAdapter.2
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                return PlayViewAdapter.this.isSeekBarScroll;
            }
        });
        this.mLanProSeeBar.setOnTouchListener(new View.OnTouchListener() { // from class: com.xm.adorcam.adapter.PlayViewAdapter.3
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                return PlayViewAdapter.this.isSeekBarScroll;
            }
        });
        this.mProSeekBar.setOnSeekBarChangeListener(new OnSeekBarChangeListeners());
        this.mLanProSeeBar.setOnSeekBarChangeListener(new OnSeekBarChangeListeners());
        this.mScapeIv.setOnClickListener(new View.OnClickListener() { // from class: com.xm.adorcam.adapter.PlayViewAdapter.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (PlayViewAdapter.this.mListener != null) {
                    PlayViewAdapter.this.mListener.pagerItemClick(view2);
                }
            }
        });
    }

    private void setDisplayView(boolean z) {
        this.mVideoView.setVisibility(z ? 0 : 8);
        this.mStaticIv.setVisibility(z ? 8 : 0);
    }

    public void refreshDataList(List<ItemEventInfo> list) {
        this.list.clear();
        this.list.addAll(list);
        notifyDataSetChanged();
    }

    private void setVideoViewListener(VideoView videoView) {
        videoView.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.xm.adorcam.adapter.PlayViewAdapter.5
            @Override // android.media.MediaPlayer.OnPreparedListener
            public void onPrepared(MediaPlayer mediaPlayer) {
                long duration = mediaPlayer.getDuration();
                AppLog.log("" + mediaPlayer.getDuration());
                PlayViewAdapter.this.mTimeEndTv.setText(PlayViewAdapter.this.convertSecToTimeString(duration));
                PlayViewAdapter.this.mLanTimeEndTv.setText(PlayViewAdapter.this.convertSecToTimeString(duration));
                PlayViewAdapter.this.mProSeekBar.setMax(mediaPlayer.getDuration());
                PlayViewAdapter.this.mLanProSeeBar.setMax(mediaPlayer.getDuration());
                PlayViewAdapter.this.setViewItemsEnable(true);
            }
        });
        videoView.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.xm.adorcam.adapter.PlayViewAdapter.6
            @Override // android.media.MediaPlayer.OnCompletionListener
            public void onCompletion(MediaPlayer mediaPlayer) {
                PlayViewAdapter.this.mCurrentPlayState = 2;
                PlayViewAdapter.this.closeDisposable(false);
            }
        });
        videoView.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.xm.adorcam.adapter.PlayViewAdapter.7
            @Override // android.media.MediaPlayer.OnErrorListener
            public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
                PlayViewAdapter.this.onVideoStop();
                return true;
            }
        });
    }

    public int getPosition() {
        return this.mPosition;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        List<ItemEventInfo> list = this.list;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public Object instantiateItem(ViewGroup viewGroup, int i) {
        this.mPosition = i;
        View viewInflate = View.inflate(viewGroup.getContext(), R.layout.adapter_play_history_item, null);
        viewInflate.setTag(Integer.valueOf(i));
        ItemEventInfo itemEventInfo = this.list.get(i);
        this.mContext = viewGroup.getContext();
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.play_history_view_images);
        imageView.setVisibility(0);
        if (itemEventInfo.getThumbUrl() != null) {
            Glide.with(this.mContext).load((Object) new GlideUrlUtils(itemEventInfo.getThumbUrl())).error(R.drawable.device_home_thump).into(imageView);
        }
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.play_history_item_ll);
        ImageView imageView2 = (ImageView) viewInflate.findViewById(R.id.play_history_item_play);
        ((TextView) viewInflate.findViewById(R.id.play_history_item_name)).setText(DBUtils.getInstance().getDeviceInfo(itemEventInfo.getCameraSn()).getName());
        if (itemEventInfo.getFileName() == null || itemEventInfo.getFileName().isEmpty()) {
            linearLayout.setVisibility(8);
            imageView2.setVisibility(8);
        } else {
            linearLayout.setVisibility(0);
            imageView2.setVisibility(0);
        }
        viewGroup.addView(viewInflate);
        return viewInflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void controlProgress() {
        Disposable disposable = this.mDisposable;
        if (disposable != null && !disposable.isDisposed()) {
            this.mDisposable.dispose();
            this.mDisposable = null;
        }
        this.mDisposable = Observable.interval(0L, 40L, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.newThread()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer<Long>() { // from class: com.xm.adorcam.adapter.PlayViewAdapter.8
            @Override // io.reactivex.rxjava3.functions.Consumer
            public void accept(Long l) throws Exception {
                if (PlayViewAdapter.this.mVideoView.getCurrentPosition() < PlayViewAdapter.this.mProSeekBar.getMax()) {
                    PlayViewAdapter playViewAdapter = PlayViewAdapter.this;
                    playViewAdapter.mStartTime = playViewAdapter.mVideoView.getCurrentPosition();
                    PlayViewAdapter.this.mProSeekBar.setProgress(PlayViewAdapter.this.mStartTime);
                    PlayViewAdapter.this.mLanProSeeBar.setProgress(PlayViewAdapter.this.mStartTime);
                    TextView textView = PlayViewAdapter.this.mTimeStartTv;
                    PlayViewAdapter playViewAdapter2 = PlayViewAdapter.this;
                    textView.setText(playViewAdapter2.convertSecToTimeString(playViewAdapter2.mStartTime));
                    TextView textView2 = PlayViewAdapter.this.mLanTimeStartTv;
                    PlayViewAdapter playViewAdapter3 = PlayViewAdapter.this;
                    textView2.setText(playViewAdapter3.convertSecToTimeString(playViewAdapter3.mStartTime));
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String convertSecToTimeString(long j) {
        long j2 = j / 1000;
        return String.format("%02d:%02d", Long.valueOf((j2 / 60) % 60), Long.valueOf(j2 % 60));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void closeDisposable(boolean z) {
        Disposable disposable = this.mDisposable;
        if (disposable != null && !disposable.isDisposed()) {
            this.mDisposable.dispose();
            this.mDisposable = null;
        }
        if (z) {
            this.mPlayIv.setImageResource(R.drawable.play_history_suspend_icon);
            this.mLanPlayIv.setImageResource(R.drawable.play_history_suspend_icon);
            this.mBigPlayIv.setVisibility(8);
        } else {
            this.mPlayIv.setImageResource(R.drawable.play_history_play_icon);
            this.mLanPlayIv.setImageResource(R.drawable.play_history_play_icon);
            this.mBigPlayIv.setVisibility(0);
        }
    }

    private void setViewVisible(boolean z) {
        if (z) {
            this.mTimeProLl.setVisibility(0);
            this.mTimeEndTv.setVisibility(0);
            this.mLanTimeEndTv.setVisibility(0);
            this.mTimeStartTv.setVisibility(0);
            this.mLanTimeStartTv.setVisibility(0);
            this.mPlayIv.setVisibility(0);
            this.mLanPlayIv.setVisibility(0);
            this.mBigPlayIv.setVisibility(0);
            this.mProSeekBar.setVisibility(0);
            this.mLanProSeeBar.setVisibility(0);
            return;
        }
        this.mTimeProLl.setVisibility(8);
        this.mTimeEndTv.setVisibility(8);
        this.mLanTimeEndTv.setVisibility(8);
        this.mTimeStartTv.setVisibility(8);
        this.mLanTimeStartTv.setVisibility(8);
        this.mPlayIv.setVisibility(8);
        this.mLanPlayIv.setVisibility(8);
        this.mBigPlayIv.setVisibility(8);
        this.mProSeekBar.setVisibility(8);
        this.mLanProSeeBar.setVisibility(8);
    }

    public void setLoadingViewVisible(boolean z, int i) {
        if (z) {
            this.mBigPlayIv.setVisibility(8);
        }
        if (i == 0) {
            this.mLoadingTv.setText(LOADING);
        } else {
            this.mLoadingTv.setText(LOADING + i + "%");
        }
        this.mLoadingLl.setVisibility(z ? 0 : 8);
    }

    public void setOnPagerItemClickListener(OnPagerItemClickListener onPagerItemClickListener) {
        this.mListener = onPagerItemClickListener;
    }

    public void onVideoPlay(String str) {
        AppLog.log("onVideoPlay path = " + str);
        if (TextUtils.isEmpty(str) || this.mVideoView == null) {
            return;
        }
        setDisplayView(true);
        this.mVideoView.setVideoPath(str);
        onVideoStart();
    }

    private void onVideoStart() {
        AppLog.log("onVideoStart");
        if (this.mVideoView != null) {
            this.mCurrentPlayState = 1;
            controlProgress();
            this.mPlayIv.setImageResource(R.drawable.play_history_suspend_icon);
            this.mLanPlayIv.setImageResource(R.drawable.play_history_suspend_icon);
            this.mBigPlayIv.setVisibility(8);
            this.mVideoView.start();
        }
    }

    public void onVideoPause(boolean z) {
        if (!z || this.mVideoView == null || this.mCurrentPlayState == 2) {
            return;
        }
        onVideoPause();
    }

    private void onVideoPause() {
        AppLog.log("onVideoPause");
        if (this.mVideoView != null) {
            this.mCurrentPlayState = 2;
            closeDisposable(true);
            this.mPlayIv.setImageResource(R.drawable.play_history_play_icon);
            this.mLanPlayIv.setImageResource(R.drawable.play_history_play_icon);
            this.mBigPlayIv.setVisibility(0);
            this.mVideoView.pause();
        }
    }

    public void onVideoStop() {
        AppLog.log("onVideoStop");
        if (this.mVideoView != null) {
            this.mCurrentPlayState = 0;
            setDisplayView(false);
            closeDisposable(false);
            this.mProSeekBar.setProgress(0);
            this.mLanProSeeBar.setProgress(0);
            this.mTimeStartTv.setText("00:00");
            this.mLanTimeStartTv.setText("00:00");
            ThreadPoolUtils.execute(new Runnable() { // from class: com.xm.adorcam.adapter.PlayViewAdapter.9
                @Override // java.lang.Runnable
                public void run() {
                    PlayViewAdapter.this.mVideoView.stopPlayback();
                    PlayViewAdapter.this.mVideoView.suspend();
                }
            });
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ItemEventInfo itemEventInfo = this.list.get(getPosition());
        File cacheDirectory = FileUtils.getCacheDirectory(this.mContext, FileUtils.DIR_VIDEO, itemEventInfo.getEventId() + ".mp4");
        switch (view.getId()) {
            case R.id.play_history_item_play /* 2131297344 */:
                AppLog.log("onClick play_history_item_play = " + this.mCurrentPlayState);
                int i = this.mCurrentPlayState;
                if (i == 1) {
                    onVideoPause();
                    break;
                } else if (i == 2) {
                    onVideoStart();
                    break;
                } else {
                    List<ItemEventInfo> list = this.list;
                    if (list != null && list.size() != 0) {
                        if (cacheDirectory.exists()) {
                            onVideoPlay(cacheDirectory.getPath());
                        } else {
                            OnPagerItemClickListener onPagerItemClickListener = this.mListener;
                            if (onPagerItemClickListener != null) {
                                onPagerItemClickListener.pagerItemClick(view);
                            }
                        }
                        break;
                    }
                }
                break;
            case R.id.play_history_item_re_play /* 2131297345 */:
                AppLog.log("onClick play_history_item_re_play = " + this.mCurrentPlayState);
                if (this.mCurrentPlayState == 2) {
                    onVideoStart();
                } else if (cacheDirectory.exists()) {
                    onVideoPlay(cacheDirectory.getPath());
                } else {
                    OnPagerItemClickListener onPagerItemClickListener2 = this.mListener;
                    if (onPagerItemClickListener2 != null) {
                        onPagerItemClickListener2.pagerItemClick(view);
                    }
                }
                break;
        }
    }

    public void setViewItemsEnable(boolean z) {
        AppLog.log("isEnable = " + z);
        this.isEnable = z;
        this.mPlayIv.setEnabled(z);
        this.mLanPlayIv.setEnabled(z);
        this.mBigPlayIv.setEnabled(z);
        this.isSeekBarScroll = !z;
        this.mScapeIv.setEnabled(z);
    }

    public void resetPlayState() {
        if (this.mLoadingLl.getVisibility() == 0) {
            setLoadingViewVisible(false, 0);
        }
        if (this.mVideoView == null || this.mCurrentPlayState == 0) {
            return;
        }
        AppLog.log("resetPlayState");
        onVideoStop();
    }

    public void onStart() {
        if (!this.isOnStop || this.isEnable) {
            return;
        }
        setViewItemsEnable(true);
    }

    public void onStop() {
        this.isOnStop = true;
        resetPlayState();
    }

    private class OnSeekBarChangeListeners implements SeekBar.OnSeekBarChangeListener {
        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        private OnSeekBarChangeListeners() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            if (z) {
                PlayViewAdapter.this.closeDisposable(true);
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            if (PlayViewAdapter.this.mVideoView != null) {
                if (PlayViewAdapter.this.mDisposable == null) {
                    PlayViewAdapter.this.controlProgress();
                }
                ItemEventInfo itemEventInfo = PlayViewAdapter.this.list.get(PlayViewAdapter.this.getPosition());
                File cacheDirectory = FileUtils.getCacheDirectory(PlayViewAdapter.this.mContext, FileUtils.DIR_VIDEO, itemEventInfo.getEventId() + ".mp4");
                if (!PlayViewAdapter.this.mVideoView.isPlaying()) {
                    PlayViewAdapter.this.onVideoPlay(cacheDirectory.getPath());
                }
                PlayViewAdapter.this.mVideoView.seekTo(seekBar.getProgress());
            }
        }
    }

    private void playInit(int i) {
        EventBusInfo eventBusInfo = new EventBusInfo();
        SignalResult signalResult = new SignalResult();
        signalResult.setCmd(i);
        eventBusInfo.setSignal(true);
        eventBusInfo.setBody(signalResult);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        viewGroup.removeView((View) obj);
    }

    public void initSensorPortrait(DisplayMetrics displayMetrics, int i) {
        this.mFileNameTv.setVisibility(0);
        int i2 = displayMetrics.widthPixels;
        int i3 = displayMetrics.heightPixels;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.mStaticIv.getLayoutParams();
        layoutParams.width = i2;
        layoutParams.height = UiUtils.dp2px(this.mContext, 220.0f);
        this.mStaticIv.setLayoutParams(layoutParams);
        this.mStaticIv.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.mVideoView.setLayoutParams(layoutParams);
        this.videoViewRL.setLayoutParams(layoutParams);
        this.mLanSeekBarLL.setVisibility(8);
        this.mSeeBarLL.setVisibility(0);
        this.lanBackIB.setVisibility(8);
    }

    public void initSensorLandscape(DisplayMetrics displayMetrics, int i) {
        this.mFileNameTv.setVisibility(8);
        int i2 = displayMetrics.widthPixels;
        int i3 = displayMetrics.heightPixels + i;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.mStaticIv.getLayoutParams();
        layoutParams.width = (i3 * 1920) / 1080;
        layoutParams.height = i3;
        this.mStaticIv.setLayoutParams(layoutParams);
        this.mStaticIv.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.mVideoView.setLayoutParams(layoutParams);
        this.videoViewRL.setLayoutParams(layoutParams);
        this.mLanSeekBarLL.setVisibility(0);
        this.mSeeBarLL.setVisibility(8);
        this.lanBackIB.setVisibility(0);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void notifyDataSetChanged() {
        this.mChildCount = getCount();
        super.notifyDataSetChanged();
    }
}
