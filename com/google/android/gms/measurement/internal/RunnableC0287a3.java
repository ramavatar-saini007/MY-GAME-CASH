package com.google.android.gms.measurement.internal;

import G.AbstractC0066n;
import W.EnumC0078a;
import android.os.RemoteException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.a3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0287a3 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ AtomicReference f2013i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ o4 f2014j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ C0396w3 f2015k;

    RunnableC0287a3(C0396w3 c0396w3, AtomicReference atomicReference, o4 o4Var) {
        this.f2015k = c0396w3;
        this.f2013i = atomicReference;
        this.f2014j = o4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        synchronized (this.f2013i) {
            try {
                try {
                    if (!this.f2015k.f2093a.F().q().i(EnumC0078a.ANALYTICS_STORAGE)) {
                        this.f2015k.f2093a.f().x().a("Analytics storage consent denied; will not get app instance id");
                        this.f2015k.f2093a.I().C(null);
                        this.f2015k.f2093a.F().f2420g.b(null);
                        this.f2013i.set(null);
                        this.f2013i.notify();
                        return;
                    }
                    C0396w3 c0396w3 = this.f2015k;
                    W.f fVar = c0396w3.f2480d;
                    if (fVar == null) {
                        c0396w3.f2093a.f().r().a("Failed to get app instance id");
                        this.f2013i.notify();
                        return;
                    }
                    AbstractC0066n.i(this.f2014j);
                    this.f2013i.set(fVar.E(this.f2014j));
                    String str = (String) this.f2013i.get();
                    if (str != null) {
                        this.f2015k.f2093a.I().C(str);
                        this.f2015k.f2093a.F().f2420g.b(str);
                    }
                    this.f2015k.E();
                    atomicReference = this.f2013i;
                    atomicReference.notify();
                } catch (RemoteException e2) {
                    this.f2015k.f2093a.f().r().b("Failed to get app instance id", e2);
                    atomicReference = this.f2013i;
                }
            } catch (Throwable th) {
                this.f2013i.notify();
                throw th;
            }
        }
    }
}
