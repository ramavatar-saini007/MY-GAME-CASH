package com.google.android.gms.measurement.internal;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.s3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0376s3 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ W.f f2407i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ ServiceConnectionC0391v3 f2408j;

    RunnableC0376s3(ServiceConnectionC0391v3 serviceConnectionC0391v3, W.f fVar) {
        this.f2408j = serviceConnectionC0391v3;
        this.f2407i = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f2408j) {
            try {
                this.f2408j.f2467a = false;
                if (!this.f2408j.f2469c.z()) {
                    this.f2408j.f2469c.f2093a.f().q().a("Connected to remote service");
                    this.f2408j.f2469c.x(this.f2407i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
