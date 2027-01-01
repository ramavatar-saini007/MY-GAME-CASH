package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
final class Q2 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ Bundle f1813i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ P2 f1814j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ P2 f1815k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final /* synthetic */ long f1816l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ W2 f1817m;

    Q2(W2 w2, Bundle bundle, P2 p2, P2 p3, long j2) {
        this.f1817m = w2;
        this.f1813i = bundle;
        this.f1814j = p2;
        this.f1815k = p3;
        this.f1816l = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        W2.w(this.f1817m, this.f1813i, this.f1814j, this.f1815k, this.f1816l);
    }
}
