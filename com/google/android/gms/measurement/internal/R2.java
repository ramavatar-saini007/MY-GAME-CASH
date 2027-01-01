package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class R2 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ P2 f1824i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ P2 f1825j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ long f1826k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final /* synthetic */ boolean f1827l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ W2 f1828m;

    R2(W2 w2, P2 p2, P2 p3, long j2, boolean z2) {
        this.f1828m = w2;
        this.f1824i = p2;
        this.f1825j = p3;
        this.f1826k = j2;
        this.f1827l = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f1828m.o(this.f1824i, this.f1825j, this.f1826k, this.f1827l, null);
    }
}
