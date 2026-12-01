package com.prolificinteractive.materialcalendarview.format;

import com.prolificinteractive.materialcalendarview.CalendarDay;

/* JADX INFO: loaded from: classes3.dex */
public interface TitleFormatter {
    public static final TitleFormatter DEFAULT = new DateFormatTitleFormatter();
    public static final String DEFAULT_FORMAT = "LLLL yyyy";

    CharSequence format(CalendarDay calendarDay);
}
