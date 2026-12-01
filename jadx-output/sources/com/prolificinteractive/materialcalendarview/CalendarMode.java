package com.prolificinteractive.materialcalendarview;

/* JADX INFO: loaded from: classes3.dex */
public enum CalendarMode {
    MONTHS(6),
    WEEKS(1);

    final int visibleWeeksCount;

    CalendarMode(int i) {
        this.visibleWeeksCount = i;
    }
}
