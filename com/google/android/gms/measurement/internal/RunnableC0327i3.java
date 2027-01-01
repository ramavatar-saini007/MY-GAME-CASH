package com.google.android.gms.measurement.internal;

import G.AbstractC0066n;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.i3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0327i3 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ o4 f2167i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ C0396w3 f2168j;

    RunnableC0327i3(C0396w3 c0396w3, o4 o4Var) {
        this.f2168j = c0396w3;
        this.f2167i = o4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0396w3 c0396w3 = this.f2168j;
        W.f fVar = c0396w3.f2480d;
        if (fVar == null) {
            c0396w3.f2093a.f().r().a("Failed to send measurementEnabled to service");
            return;
        }
        try {
            AbstractC0066n.i(this.f2167i);
            fVar.n(this.f2167i);
            this.f2168j.E();
        } catch (RemoteException e2) {
            this.f2168j.f2093a.f().r().b("Failed to send measurementEnabled to the service", e2);
        }
    }
}
