package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
final class A2 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ AtomicReference f1588i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ J2 f1589j;

    A2(J2 j2, AtomicReference atomicReference) {
        this.f1589j = j2;
        this.f1588i = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f1588i) {
            try {
                try {
                    this.f1588i.set(Long.valueOf(this.f1589j.f2093a.z().r(this.f1589j.f2093a.B().s(), V0.f1872N)));
                    this.f1588i.notify();
                } catch (Throwable th) {
                    this.f1588i.notify();
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
