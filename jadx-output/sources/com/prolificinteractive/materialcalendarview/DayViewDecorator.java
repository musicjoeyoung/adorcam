package com.prolificinteractive.materialcalendarview;

/* JADX INFO: loaded from: classes3.dex */
public interface DayViewDecorator {
    void decorate(DayViewFacade dayViewFacade);

    boolean shouldDecorate(CalendarDay calendarDay);
}
