package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
final class C2 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ AtomicReference f1608i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ J2 f1609j;

    C2(J2 j2, AtomicReference atomicReference) {
        this.f1609j = j2;
        this.f1608i = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f1608i) {
            try {
                try {
                    this.f1608i.set(Double.valueOf(this.f1609j.f2093a.z().k(this.f1609j.f2093a.B().s(), V0.f1874P)));
                    this.f1608i.notify();
                } catch (Throwable th) {
                    this.f1608i.notify();
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
