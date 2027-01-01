package com.google.android.gms.measurement.internal;

import G.AbstractC0066n;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.InterfaceC0180l0;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class X2 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ String f1974i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ String f1975j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ o4 f1976k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final /* synthetic */ boolean f1977l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ InterfaceC0180l0 f1978m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final /* synthetic */ C0396w3 f1979n;

    X2(C0396w3 c0396w3, String str, String str2, o4 o4Var, boolean z2, InterfaceC0180l0 interfaceC0180l0) {
        this.f1979n = c0396w3;
        this.f1974i = str;
        this.f1975j = str2;
        this.f1976k = o4Var;
        this.f1977l = z2;
        this.f1978m = interfaceC0180l0;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        Bundle bundle;
        RemoteException e2;
        Bundle bundle2 = new Bundle();
        try {
            try {
                C0396w3 c0396w3 = this.f1979n;
                W.f fVar = c0396w3.f2480d;
                if (fVar == null) {
                    c0396w3.f2093a.f().r().c("Failed to get user properties; not connected to service", this.f1974i, this.f1975j);
                    this.f1979n.f2093a.N().F(this.f1978m, bundle2);
                    return;
                }
                AbstractC0066n.i(this.f1976k);
                List<e4> listD = fVar.D(this.f1974i, this.f1975j, this.f1977l, this.f1976k);
                bundle = new Bundle();
                if (listD != null) {
                    for (e4 e4Var : listD) {
                        String str = e4Var.f2109m;
                        if (str != null) {
                            bundle.putString(e4Var.f2106j, str);
                        } else {
                            Long l2 = e4Var.f2108l;
                            if (l2 != null) {
                                bundle.putLong(e4Var.f2106j, l2.longValue());
                            } else {
                                Double d2 = e4Var.f2111o;
                                if (d2 != null) {
                                    bundle.putDouble(e4Var.f2106j, d2.doubleValue());
                                }
                            }
                        }
                    }
                }
                try {
                    this.f1979n.E();
                    this.f1979n.f2093a.N().F(this.f1978m, bundle);
                } catch (RemoteException e3) {
                    e2 = e3;
                    this.f1979n.f2093a.f().r().c("Failed to get user properties; remote exception", this.f1974i, e2);
                    this.f1979n.f2093a.N().F(this.f1978m, bundle);
                }
            } catch (RemoteException e4) {
                bundle = bundle2;
                e2 = e4;
            } catch (Throwable th) {
                th = th;
                this.f1979n.f2093a.N().F(this.f1978m, bundle2);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            bundle2 = bundle;
            this.f1979n.f2093a.N().F(this.f1978m, bundle2);
            throw th;
        }
    }
}
