package com.google.android.gms.measurement.internal;

import G.AbstractC0066n;
import android.os.RemoteException;

/* JADX INFO: loaded from: classes.dex */
final class Z2 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ o4 f1997i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ C0396w3 f1998j;

    Z2(C0396w3 c0396w3, o4 o4Var) {
        this.f1998j = c0396w3;
        this.f1997i = o4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0396w3 c0396w3 = this.f1998j;
        W.f fVar = c0396w3.f2480d;
        if (fVar == null) {
            c0396w3.f2093a.f().r().a("Failed to reset data on the service: not connected to service");
            return;
        }
        try {
            AbstractC0066n.i(this.f1997i);
            fVar.h(this.f1997i);
        } catch (RemoteException e2) {
            this.f1998j.f2093a.f().r().b("Failed to reset data on the service: remote exception", e2);
        }
        this.f1998j.E();
    }
}
