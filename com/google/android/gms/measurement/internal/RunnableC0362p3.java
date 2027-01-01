package com.google.android.gms.measurement.internal;

import G.AbstractC0066n;
import android.os.RemoteException;
import android.text.TextUtils;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.p3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0362p3 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ AtomicReference f2343i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ String f2344j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ String f2345k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final /* synthetic */ o4 f2346l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ boolean f2347m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final /* synthetic */ C0396w3 f2348n;

    RunnableC0362p3(C0396w3 c0396w3, AtomicReference atomicReference, String str, String str2, String str3, o4 o4Var, boolean z2) {
        this.f2348n = c0396w3;
        this.f2343i = atomicReference;
        this.f2344j = str2;
        this.f2345k = str3;
        this.f2346l = o4Var;
        this.f2347m = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AtomicReference atomicReference;
        synchronized (this.f2343i) {
            try {
                try {
                    C0396w3 c0396w3 = this.f2348n;
                    W.f fVar = c0396w3.f2480d;
                    if (fVar == null) {
                        c0396w3.f2093a.f().r().d("(legacy) Failed to get user properties; not connected to service", null, this.f2344j, this.f2345k);
                        this.f2343i.set(Collections.emptyList());
                        this.f2343i.notify();
                        return;
                    }
                    if (TextUtils.isEmpty(null)) {
                        AbstractC0066n.i(this.f2346l);
                        this.f2343i.set(fVar.D(this.f2344j, this.f2345k, this.f2347m, this.f2346l));
                    } else {
                        this.f2343i.set(fVar.s(null, this.f2344j, this.f2345k, this.f2347m));
                    }
                    this.f2348n.E();
                    atomicReference = this.f2343i;
                    atomicReference.notify();
                } catch (RemoteException e2) {
                    this.f2348n.f2093a.f().r().d("(legacy) Failed to get user properties; remote exception", null, this.f2344j, e2);
                    this.f2343i.set(Collections.emptyList());
                    atomicReference = this.f2343i;
                }
            } catch (Throwable th) {
                this.f2343i.notify();
                throw th;
            }
        }
    }
}
