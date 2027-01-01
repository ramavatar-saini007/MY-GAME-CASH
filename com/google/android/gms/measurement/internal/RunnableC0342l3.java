package com.google.android.gms.measurement.internal;

import G.AbstractC0066n;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.l3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0342l3 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ o4 f2221i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ boolean f2222j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ C0387v f2223k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final /* synthetic */ String f2224l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ C0396w3 f2225m;

    RunnableC0342l3(C0396w3 c0396w3, boolean z2, o4 o4Var, boolean z3, C0387v c0387v, String str) {
        this.f2225m = c0396w3;
        this.f2221i = o4Var;
        this.f2222j = z3;
        this.f2223k = c0387v;
        this.f2224l = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0396w3 c0396w3 = this.f2225m;
        W.f fVar = c0396w3.f2480d;
        if (fVar == null) {
            c0396w3.f2093a.f().r().a("Discarding data. Failed to send event to service");
            return;
        }
        AbstractC0066n.i(this.f2221i);
        this.f2225m.r(fVar, this.f2222j ? null : this.f2223k, this.f2221i);
        this.f2225m.E();
    }
}
