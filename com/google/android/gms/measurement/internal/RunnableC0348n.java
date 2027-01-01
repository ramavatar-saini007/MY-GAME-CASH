package com.google.android.gms.measurement.internal;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0348n implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ InterfaceC0311f2 f2239i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ AbstractC0353o f2240j;

    RunnableC0348n(AbstractC0353o abstractC0353o, InterfaceC0311f2 interfaceC0311f2) {
        this.f2240j = abstractC0353o;
        this.f2239i = interfaceC0311f2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f2239i.e();
        if (C0293c.a()) {
            this.f2239i.c().z(this);
            return;
        }
        boolean zE = this.f2240j.e();
        this.f2240j.f2286c = 0L;
        if (zE) {
            this.f2240j.c();
        }
    }
}
