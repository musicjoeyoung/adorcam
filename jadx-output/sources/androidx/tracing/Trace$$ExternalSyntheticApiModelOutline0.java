package androidx.tracing;

import android.adservices.measurement.DeletionRequest;
import android.adservices.measurement.WebSourceParams;
import android.adservices.topics.GetTopicsRequest;
import android.adservices.topics.GetTopicsResponse;
import android.adservices.topics.Topic;
import android.adservices.topics.TopicsManager;
import android.net.Uri;
import android.view.DisplayCutout;
import java.time.Duration;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.OffsetDateTime;
import java.time.OffsetTime;
import java.time.Period;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.chrono.ChronoZonedDateTime;
import java.util.function.Consumer;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Trace$$ExternalSyntheticApiModelOutline0 {
    public static /* synthetic */ DeletionRequest.Builder m() {
        return new DeletionRequest.Builder();
    }

    public static /* synthetic */ WebSourceParams.Builder m(Uri uri) {
        return new WebSourceParams.Builder(uri);
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public static /* synthetic */ GetTopicsRequest.Builder m231m() {
        return new GetTopicsRequest.Builder();
    }

    public static /* bridge */ /* synthetic */ GetTopicsResponse m(Object obj) {
        return (GetTopicsResponse) obj;
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ Topic m232m(Object obj) {
        return (Topic) obj;
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ TopicsManager m233m(Object obj) {
        return (TopicsManager) obj;
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ DisplayCutout m234m(Object obj) {
        return (DisplayCutout) obj;
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ Class m235m() {
        return TopicsManager.class;
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ ChronoZonedDateTime m251m(Object obj) {
        return (ChronoZonedDateTime) obj;
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public static /* synthetic */ void m253m() {
    }

    /* JADX INFO: renamed from: m, reason: collision with other method in class */
    public static /* bridge */ /* synthetic */ boolean m256m(Object obj) {
        return obj instanceof DisplayCutout;
    }

    public static /* bridge */ /* synthetic */ Class m$1() {
        return Consumer.class;
    }

    public static /* bridge */ /* synthetic */ boolean m$1(Object obj) {
        return obj instanceof ChronoZonedDateTime;
    }

    public static /* bridge */ /* synthetic */ Class m$10() {
        return LocalDate.class;
    }

    public static /* bridge */ /* synthetic */ Class m$11() {
        return LocalDateTime.class;
    }

    public static /* bridge */ /* synthetic */ Class m$2() {
        return LocalTime.class;
    }

    public static /* bridge */ /* synthetic */ boolean m$2(Object obj) {
        return obj instanceof LocalDateTime;
    }

    public static /* bridge */ /* synthetic */ Class m$3() {
        return ZonedDateTime.class;
    }

    public static /* bridge */ /* synthetic */ Class m$4() {
        return OffsetDateTime.class;
    }

    public static /* bridge */ /* synthetic */ Class m$5() {
        return OffsetTime.class;
    }

    public static /* bridge */ /* synthetic */ Class m$6() {
        return ZoneId.class;
    }

    public static /* bridge */ /* synthetic */ Class m$7() {
        return Period.class;
    }

    public static /* bridge */ /* synthetic */ Class m$8() {
        return Duration.class;
    }

    public static /* bridge */ /* synthetic */ Class m$9() {
        return Instant.class;
    }
}
