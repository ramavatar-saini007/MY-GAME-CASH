package com.google.android.gms.measurement.internal;

import android.os.RemoteException;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.d3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0302d3 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ P2 f2094i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ C0396w3 f2095j;

    RunnableC0302d3(C0396w3 c0396w3, P2 p2) {
        this.f2095j = c0396w3;
        this.f2094i = p2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0396w3 c0396w3 = this.f2095j;
        W.f fVar = c0396w3.f2480d;
        if (fVar == null) {
            c0396w3.f2093a.f().r().a("Failed to send current screen to service");
            return;
        }
        try {
            P2 p2 = this.f2094i;
            if (p2 == null) {
                fVar.j(0L, null, null, c0396w3.f2093a.d().getPackageName());
            } else {
                fVar.j(p2.f1800c, p2.f1798a, p2.f1799b, c0396w3.f2093a.d().getPackageName());
            }
            this.f2095j.E();
        } catch (RemoteException e2) {
            this.f2095j.f2093a.f().r().b("Failed to send current screen to the service", e2);
        }
    }
}
