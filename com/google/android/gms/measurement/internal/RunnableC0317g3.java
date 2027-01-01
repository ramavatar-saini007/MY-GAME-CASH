package com.google.android.gms.measurement.internal;

import android.os.RemoteException;
import com.google.android.gms.internal.measurement.InterfaceC0180l0;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.g3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0317g3 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ C0387v f2130i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ String f2131j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ InterfaceC0180l0 f2132k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final /* synthetic */ C0396w3 f2133l;

    RunnableC0317g3(C0396w3 c0396w3, C0387v c0387v, String str, InterfaceC0180l0 interfaceC0180l0) {
        this.f2133l = c0396w3;
        this.f2130i = c0387v;
        this.f2131j = str;
        this.f2132k = interfaceC0180l0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        K1 k1;
        byte[] bArrY = null;
        try {
            try {
                C0396w3 c0396w3 = this.f2133l;
                W.f fVar = c0396w3.f2480d;
                if (fVar == null) {
                    c0396w3.f2093a.f().r().a("Discarding data. Failed to send event to service to bundle");
                    k1 = this.f2133l.f2093a;
                } else {
                    bArrY = fVar.y(this.f2130i, this.f2131j);
                    this.f2133l.E();
                    k1 = this.f2133l.f2093a;
                }
            } catch (RemoteException e2) {
                this.f2133l.f2093a.f().r().b("Failed to send event to the service to bundle", e2);
                k1 = this.f2133l.f2093a;
            }
            j4 j4VarN = k1.N();
        } finally {
            this.f2133l.f2093a.N().G(this.f2132k, bArrY);
        }
    }
}
