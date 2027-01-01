package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
public final class i6 implements h6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final V2 f1372a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final V2 f1373b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final V2 f1374c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final V2 f1375d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final V2 f1376e;

    static {
        R2 r2A = new R2(J2.a("com.google.android.gms.measurement")).b().a();
        f1372a = r2A.f("measurement.collection.enable_session_stitching_token.client.dev", true);
        f1373b = r2A.f("measurement.session_stitching_token_enabled", false);
        f1374c = r2A.f("measurement.collection.enable_session_stitching_token.service", false);
        f1375d = r2A.f("measurement.collection.enable_session_stitching_token.service_new", true);
        f1376e = r2A.d("measurement.id.collection.enable_session_stitching_token.client.dev", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.h6
    public final boolean a() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.h6
    public final boolean b() {
        return ((Boolean) f1372a.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.h6
    public final boolean c() {
        return ((Boolean) f1373b.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.h6
    public final boolean d() {
        return ((Boolean) f1374c.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.h6
    public final boolean e() {
        return ((Boolean) f1375d.b()).booleanValue();
    }
}
