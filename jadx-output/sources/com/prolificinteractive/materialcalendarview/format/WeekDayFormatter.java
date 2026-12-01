package com.prolificinteractive.materialcalendarview.format;

import org.threeten.bp.DayOfWeek;

/* JADX INFO: loaded from: classes3.dex */
public interface WeekDayFormatter {
    public static final WeekDayFormatter DEFAULT = new CalendarWeekDayFormatter();

    CharSequence format(DayOfWeek dayOfWeek);
}
