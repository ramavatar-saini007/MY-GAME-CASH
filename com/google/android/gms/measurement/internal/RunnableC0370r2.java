package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.r2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0370r2 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ long f2386i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ J2 f2387j;

    RunnableC0370r2(J2 j2, long j3) {
        this.f2387j = j2;
        this.f2386i = j3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f2387j.z(this.f2386i, true);
        this.f2387j.f2093a.L().S(new AtomicReference());
    }
}
