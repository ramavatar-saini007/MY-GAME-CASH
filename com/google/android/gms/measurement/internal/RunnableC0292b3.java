package com.google.android.gms.measurement.internal;

import G.AbstractC0066n;
import W.EnumC0078a;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.InterfaceC0180l0;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.b3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0292b3 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ o4 f2033i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ InterfaceC0180l0 f2034j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ C0396w3 f2035k;

    RunnableC0292b3(C0396w3 c0396w3, o4 o4Var, InterfaceC0180l0 interfaceC0180l0) {
        this.f2035k = c0396w3;
        this.f2033i = o4Var;
        this.f2034j = interfaceC0180l0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        K1 k1;
        String strE = null;
        try {
            if (this.f2035k.f2093a.F().q().i(EnumC0078a.ANALYTICS_STORAGE)) {
                C0396w3 c0396w3 = this.f2035k;
                W.f fVar = c0396w3.f2480d;
                if (fVar == null) {
                    c0396w3.f2093a.f().r().a("Failed to get app instance id");
                    k1 = this.f2035k.f2093a;
                } else {
                    AbstractC0066n.i(this.f2033i);
                    strE = fVar.E(this.f2033i);
                    if (strE != null) {
                        this.f2035k.f2093a.I().C(strE);
                        this.f2035k.f2093a.F().f2420g.b(strE);
                    }
                    this.f2035k.E();
                    k1 = this.f2035k.f2093a;
                }
            } else {
                this.f2035k.f2093a.f().x().a("Analytics storage consent denied; will not get app instance id");
                this.f2035k.f2093a.I().C(null);
                this.f2035k.f2093a.F().f2420g.b(null);
                k1 = this.f2035k.f2093a;
            }
        } catch (RemoteException e2) {
            this.f2035k.f2093a.f().r().b("Failed to get app instance id", e2);
            k1 = this.f2035k.f2093a;
        } finally {
            this.f2035k.f2093a.N().J(this.f2034j, null);
        }
        j4 j4VarN = k1.N();
    }
}
