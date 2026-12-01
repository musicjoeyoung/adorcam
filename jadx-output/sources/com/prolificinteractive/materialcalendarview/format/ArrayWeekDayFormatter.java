package com.prolificinteractive.materialcalendarview.format;

import org.threeten.bp.DayOfWeek;

/* JADX INFO: loaded from: classes3.dex */
public class ArrayWeekDayFormatter implements WeekDayFormatter {
    private final CharSequence[] weekDayLabels;

    public ArrayWeekDayFormatter(CharSequence[] charSequenceArr) {
        if (charSequenceArr == null) {
            throw new IllegalArgumentException("Cannot be null");
        }
        if (charSequenceArr.length != 7) {
            throw new IllegalArgumentException("Array must contain exactly 7 elements");
        }
        this.weekDayLabels = charSequenceArr;
    }

    @Override // com.prolificinteractive.materialcalendarview.format.WeekDayFormatter
    public CharSequence format(DayOfWeek dayOfWeek) {
        return this.weekDayLabels[dayOfWeek.getValue() - 1];
    }
}
