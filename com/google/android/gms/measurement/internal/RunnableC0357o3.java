package com.google.android.gms.measurement.internal;

import G.AbstractC0066n;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.InterfaceC0180l0;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.o3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0357o3 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ String f2295i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ String f2296j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ o4 f2297k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final /* synthetic */ InterfaceC0180l0 f2298l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ C0396w3 f2299m;

    RunnableC0357o3(C0396w3 c0396w3, String str, String str2, o4 o4Var, InterfaceC0180l0 interfaceC0180l0) {
        this.f2299m = c0396w3;
        this.f2295i = str;
        this.f2296j = str2;
        this.f2297k = o4Var;
        this.f2298l = interfaceC0180l0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        K1 k1;
        ArrayList arrayList = new ArrayList();
        try {
            try {
                C0396w3 c0396w3 = this.f2299m;
                W.f fVar = c0396w3.f2480d;
                if (fVar == null) {
                    c0396w3.f2093a.f().r().c("Failed to get conditional properties; not connected to service", this.f2295i, this.f2296j);
                    k1 = this.f2299m.f2093a;
                } else {
                    AbstractC0066n.i(this.f2297k);
                    arrayList = j4.v(fVar.I(this.f2295i, this.f2296j, this.f2297k));
                    this.f2299m.E();
                    k1 = this.f2299m.f2093a;
                }
            } catch (RemoteException e2) {
                this.f2299m.f2093a.f().r().d("Failed to get conditional properties; remote exception", this.f2295i, this.f2296j, e2);
                k1 = this.f2299m.f2093a;
            }
            j4 j4VarN = k1.N();
        } finally {
            this.f2299m.f2093a.N().E(this.f2298l, arrayList);
        }
    }
}
