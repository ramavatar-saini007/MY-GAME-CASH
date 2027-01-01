package com.google.android.gms.measurement.internal;

import G.AbstractC0066n;
import android.os.Bundle;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.e3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0307e3 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ o4 f2102i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ Bundle f2103j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ C0396w3 f2104k;

    RunnableC0307e3(C0396w3 c0396w3, o4 o4Var, Bundle bundle) {
        this.f2104k = c0396w3;
        this.f2102i = o4Var;
        this.f2103j = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0396w3 c0396w3 = this.f2104k;
        W.f fVar = c0396w3.f2480d;
        if (fVar == null) {
            c0396w3.f2093a.f().r().a("Failed to send default event parameters to service");
            return;
        }
        try {
            AbstractC0066n.i(this.f2102i);
            fVar.r(this.f2103j, this.f2102i);
        } catch (RemoteException e2) {
            this.f2104k.f2093a.f().r().b("Failed to send default event parameters to service", e2);
        }
    }
}
