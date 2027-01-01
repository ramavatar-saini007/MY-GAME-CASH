package com.google.android.gms.measurement.internal;

import G.AbstractC0066n;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.c3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0297c3 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ o4 f2072i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ C0396w3 f2073j;

    RunnableC0297c3(C0396w3 c0396w3, o4 o4Var) {
        this.f2073j = c0396w3;
        this.f2072i = o4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0396w3 c0396w3 = this.f2073j;
        W.f fVar = c0396w3.f2480d;
        if (fVar == null) {
            c0396w3.f2093a.f().r().a("Discarding data. Failed to send app launch");
            return;
        }
        try {
            AbstractC0066n.i(this.f2072i);
            fVar.H(this.f2072i);
            this.f2073j.f2093a.C().t();
            this.f2073j.r(fVar, null, this.f2072i);
            this.f2073j.E();
        } catch (RemoteException e2) {
            this.f2073j.f2093a.f().r().b("Failed to send app launch to the service", e2);
        }
    }
}
