package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class E3 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ long f1639i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ M3 f1640j;

    E3(M3 m3, long j2) {
        this.f1640j = m3;
        this.f1639i = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        M3.q(this.f1640j, this.f1639i);
    }
}
