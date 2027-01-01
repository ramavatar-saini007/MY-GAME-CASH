package com.google.android.gms.measurement.internal;

import android.content.ComponentName;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.r3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0371r3 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ ComponentName f2388i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ ServiceConnectionC0391v3 f2389j;

    RunnableC0371r3(ServiceConnectionC0391v3 serviceConnectionC0391v3, ComponentName componentName) {
        this.f2389j = serviceConnectionC0391v3;
        this.f2388i = componentName;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0396w3.M(this.f2389j.f2469c, this.f2388i);
    }
}
