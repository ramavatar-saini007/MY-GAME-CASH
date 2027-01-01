package com.google.android.gms.measurement.internal;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.a0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0284a0 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ long f2007i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ B0 f2008j;

    RunnableC0284a0(B0 b1, long j2) {
        this.f2008j = b1;
        this.f2007i = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f2008j.q(this.f2007i);
    }
}
