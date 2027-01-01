package com.google.android.gms.measurement.internal;

import G.AbstractC0066n;
import android.os.RemoteException;
import android.text.TextUtils;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.n3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0352n3 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ AtomicReference f2276i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ String f2277j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ String f2278k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final /* synthetic */ o4 f2279l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ C0396w3 f2280m;

    RunnableC0352n3(C0396w3 c0396w3, AtomicReference atomicReference, String str, String str2, String str3, o4 o4Var) {
        this.f2280m = c0396w3;
        this.f2276i = atomicReference;
        this.f2277j = str2;
        this.f2278k = str3;
        this.f2279l = o4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        synchronized (this.f2276i) {
            try {
                try {
                    C0396w3 c0396w3 = this.f2280m;
                    W.f fVar = c0396w3.f2480d;
                    if (fVar == null) {
                        c0396w3.f2093a.f().r().d("(legacy) Failed to get conditional properties; not connected to service", null, this.f2277j, this.f2278k);
                        this.f2276i.set(Collections.emptyList());
                        this.f2276i.notify();
                        return;
                    }
                    if (TextUtils.isEmpty(null)) {
                        AbstractC0066n.i(this.f2279l);
                        this.f2276i.set(fVar.I(this.f2277j, this.f2278k, this.f2279l));
                    } else {
                        this.f2276i.set(fVar.K(null, this.f2277j, this.f2278k));
                    }
                    this.f2280m.E();
                    atomicReference = this.f2276i;
                    atomicReference.notify();
                } catch (RemoteException e2) {
                    this.f2280m.f2093a.f().r().d("(legacy) Failed to get conditional properties; remote exception", null, this.f2277j, e2);
                    this.f2276i.set(Collections.emptyList());
                    atomicReference = this.f2276i;
                }
            } catch (Throwable th) {
                this.f2276i.notify();
                throw th;
            }
        }
    }
}
