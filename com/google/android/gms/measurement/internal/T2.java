package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class T2 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ long f1838i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ W2 f1839j;

    T2(W2 w2, long j2) {
        this.f1839j = w2;
        this.f1838i = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f1839j.f2093a.y().n(this.f1838i);
        this.f1839j.f1945e = null;
    }
}
