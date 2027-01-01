package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
final class B2 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ AtomicReference f1601i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ J2 f1602j;

    B2(J2 j2, AtomicReference atomicReference) {
        this.f1602j = j2;
        this.f1601i = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f1601i) {
            try {
                try {
                    this.f1601i.set(Integer.valueOf(this.f1602j.f2093a.z().o(this.f1602j.f2093a.B().s(), V0.f1873O)));
                    this.f1601i.notify();
                } catch (Throwable th) {
                    this.f1601i.notify();
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
