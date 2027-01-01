package com.google.android.gms.measurement.internal;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.m1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0345m1 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ boolean f2229i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ C0350n1 f2230j;

    RunnableC0345m1(C0350n1 c0350n1, boolean z2) {
        this.f2230j = c0350n1;
        this.f2229i = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f2230j.f2242a.o(this.f2229i);
    }
}
