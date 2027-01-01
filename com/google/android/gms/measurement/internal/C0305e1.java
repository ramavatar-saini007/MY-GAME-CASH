package com.google.android.gms.measurement.internal;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.e1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0305e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f2097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f2098b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f2099c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ C0315g1 f2100d;

    C0305e1(C0315g1 c0315g1, int i2, boolean z2, boolean z3) {
        this.f2100d = c0315g1;
        this.f2097a = i2;
        this.f2098b = z2;
        this.f2099c = z3;
    }

    public final void a(String str) {
        this.f2100d.F(this.f2097a, this.f2098b, this.f2099c, str, null, null, null);
    }

    public final void b(String str, Object obj) {
        this.f2100d.F(this.f2097a, this.f2098b, this.f2099c, str, obj, null, null);
    }

    public final void c(String str, Object obj, Object obj2) {
        this.f2100d.F(this.f2097a, this.f2098b, this.f2099c, str, obj, obj2, null);
    }

    public final void d(String str, Object obj, Object obj2, Object obj3) {
        this.f2100d.F(this.f2097a, this.f2098b, this.f2099c, str, obj, obj2, obj3);
    }
}
