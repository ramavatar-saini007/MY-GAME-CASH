package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
public final class D5 implements C5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final V2 f957a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final V2 f958b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final V2 f959c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final V2 f960d;

    static {
        R2 r2A = new R2(J2.a("com.google.android.gms.measurement")).a();
        f957a = r2A.f("measurement.service.audience.fix_skip_audience_with_failed_filters", true);
        f958b = r2A.f("measurement.audience.refresh_event_count_filters_timestamp", false);
        f959c = r2A.f("measurement.audience.use_bundle_end_timestamp_for_non_sequence_property_filters", false);
        f960d = r2A.f("measurement.audience.use_bundle_timestamp_for_event_count_filters", false);
    }

    @Override // com.google.android.gms.internal.measurement.C5
    public final boolean a() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.C5
    public final boolean b() {
        return ((Boolean) f958b.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.C5
    public final boolean c() {
        return ((Boolean) f959c.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.C5
    public final boolean d() {
        return ((Boolean) f960d.b()).booleanValue();
    }
}
