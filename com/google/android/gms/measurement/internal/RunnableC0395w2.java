package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.w2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0395w2 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ AtomicReference f2474i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ String f2475j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ String f2476k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final /* synthetic */ boolean f2477l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ J2 f2478m;

    RunnableC0395w2(J2 j2, AtomicReference atomicReference, String str, String str2, String str3, boolean z2) {
        this.f2478m = j2;
        this.f2474i = atomicReference;
        this.f2475j = str2;
        this.f2476k = str3;
        this.f2477l = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f2478m.f2093a.L().W(this.f2474i, null, this.f2475j, this.f2476k, this.f2477l);
    }
}
