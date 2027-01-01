package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class U2 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ P2 f1853i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ long f1854j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ W2 f1855k;

    U2(W2 w2, P2 p2, long j2) {
        this.f1855k = w2;
        this.f1853i = p2;
        this.f1854j = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f1855k.p(this.f1853i, false, this.f1854j);
        W2 w2 = this.f1855k;
        w2.f1945e = null;
        w2.f2093a.L().u(null);
    }
}
