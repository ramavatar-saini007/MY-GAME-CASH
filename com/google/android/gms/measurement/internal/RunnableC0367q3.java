package com.google.android.gms.measurement.internal;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.q3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0367q3 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ W.f f2366i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ ServiceConnectionC0391v3 f2367j;

    RunnableC0367q3(ServiceConnectionC0391v3 serviceConnectionC0391v3, W.f fVar) {
        this.f2367j = serviceConnectionC0391v3;
        this.f2366i = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f2367j) {
            try {
                this.f2367j.f2467a = false;
                if (!this.f2367j.f2469c.z()) {
                    this.f2367j.f2469c.f2093a.f().v().a("Connected to service");
                    this.f2367j.f2469c.x(this.f2366i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
