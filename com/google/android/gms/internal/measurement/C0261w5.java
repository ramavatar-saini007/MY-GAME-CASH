package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.w5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0261w5 implements InterfaceC0254v5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final V2 f1544a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final V2 f1545b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final V2 f1546c;

    static {
        R2 r2A = new R2(J2.a("com.google.android.gms.measurement")).b().a();
        f1544a = r2A.f("measurement.collection.event_safelist", true);
        f1545b = r2A.f("measurement.service.store_null_safelist", true);
        f1546c = r2A.f("measurement.service.store_safelist", true);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0254v5
    public final boolean a() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0254v5
    public final boolean b() {
        return ((Boolean) f1545b.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0254v5
    public final boolean c() {
        return ((Boolean) f1546c.b()).booleanValue();
    }
}
