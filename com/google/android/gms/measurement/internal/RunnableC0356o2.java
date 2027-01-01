package com.google.android.gms.measurement.internal;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.o2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0356o2 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ long f2293i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ J2 f2294j;

    RunnableC0356o2(J2 j2, long j3) {
        this.f2294j = j2;
        this.f2293i = j3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f2294j.f2093a.F().f2424k.b(this.f2293i);
        this.f2294j.f2093a.f().q().b("Session timeout duration set", Long.valueOf(this.f2293i));
    }
}
