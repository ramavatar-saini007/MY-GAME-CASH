package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.u2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0385u2 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ AtomicReference f2447i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ String f2448j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ String f2449k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final /* synthetic */ J2 f2450l;

    RunnableC0385u2(J2 j2, AtomicReference atomicReference, String str, String str2, String str3) {
        this.f2450l = j2;
        this.f2447i = atomicReference;
        this.f2448j = str2;
        this.f2449k = str3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f2450l.f2093a.L().U(this.f2447i, null, this.f2448j, this.f2449k);
    }
}
