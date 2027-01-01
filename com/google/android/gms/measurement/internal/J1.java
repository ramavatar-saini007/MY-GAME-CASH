package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class J1 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ C0321h2 f1692i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ K1 f1693j;

    J1(K1 k1, C0321h2 c0321h2) {
        this.f1693j = k1;
        this.f1692i = c0321h2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        K1.b(this.f1693j, this.f1692i);
        this.f1693j.m(this.f1692i.f2153g);
    }
}
