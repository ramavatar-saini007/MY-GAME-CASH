package com.google.android.gms.measurement.internal;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.u3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0386u3 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ ServiceConnectionC0391v3 f2451i;

    RunnableC0386u3(ServiceConnectionC0391v3 serviceConnectionC0391v3) {
        this.f2451i = serviceConnectionC0391v3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f2451i.f2469c.f2480d = null;
        this.f2451i.f2469c.D();
    }
}
