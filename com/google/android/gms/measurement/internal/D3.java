package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class D3 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ long f1617i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ M3 f1618j;

    D3(M3 m3, long j2) {
        this.f1618j = m3;
        this.f1617i = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        M3.r(this.f1618j, this.f1617i);
    }
}
