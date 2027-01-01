package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.z2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0410z2 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ AtomicReference f2511i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ J2 f2512j;

    RunnableC0410z2(J2 j2, AtomicReference atomicReference) {
        this.f2512j = j2;
        this.f2511i = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f2511i) {
            try {
                try {
                    this.f2511i.set(this.f2512j.f2093a.z().x(this.f2512j.f2093a.B().s(), V0.f1871M));
                    this.f2511i.notify();
                } catch (Throwable th) {
                    this.f2511i.notify();
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
