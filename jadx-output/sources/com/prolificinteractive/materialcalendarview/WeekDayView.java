package com.prolificinteractive.materialcalendarview;

import android.content.Context;
import androidx.appcompat.widget.AppCompatTextView;
import com.prolificinteractive.materialcalendarview.format.WeekDayFormatter;
import org.threeten.bp.DayOfWeek;

/* JADX INFO: loaded from: classes3.dex */
class WeekDayView extends AppCompatTextView {
    private DayOfWeek dayOfWeek;
    private WeekDayFormatter formatter;

    public WeekDayView(Context context, DayOfWeek dayOfWeek) {
        super(context);
        this.formatter = WeekDayFormatter.DEFAULT;
        setGravity(17);
        setTextAlignment(4);
        setDayOfWeek(dayOfWeek);
    }

    public void setWeekDayFormatter(WeekDayFormatter weekDayFormatter) {
        if (weekDayFormatter == null) {
            weekDayFormatter = WeekDayFormatter.DEFAULT;
        }
        this.formatter = weekDayFormatter;
        setDayOfWeek(this.dayOfWeek);
    }

    public void setDayOfWeek(DayOfWeek dayOfWeek) {
        this.dayOfWeek = dayOfWeek;
        setText(this.formatter.format(dayOfWeek));
    }
}
