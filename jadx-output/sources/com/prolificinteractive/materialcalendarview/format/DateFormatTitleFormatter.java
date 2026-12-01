package com.prolificinteractive.materialcalendarview.format;

import com.prolificinteractive.materialcalendarview.CalendarDay;
import org.threeten.bp.format.DateTimeFormatter;

/* JADX INFO: loaded from: classes3.dex */
public class DateFormatTitleFormatter implements TitleFormatter {
    private final DateTimeFormatter dateFormat;

    public DateFormatTitleFormatter() {
        this(DateTimeFormatter.ofPattern(TitleFormatter.DEFAULT_FORMAT));
    }

    public DateFormatTitleFormatter(DateTimeFormatter dateTimeFormatter) {
        this.dateFormat = dateTimeFormatter;
    }

    @Override // com.prolificinteractive.materialcalendarview.format.TitleFormatter
    public CharSequence format(CalendarDay calendarDay) {
        return this.dateFormat.format(calendarDay.getDate());
    }
}
