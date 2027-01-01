package com.google.android.gms.measurement.internal;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.v2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0390v2 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ AtomicReference f2465i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ J2 f2466j;

    RunnableC0390v2(J2 j2, AtomicReference atomicReference) {
        this.f2466j = j2;
        this.f2465i = atomicReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f2465i) {
            try {
                try {
                    this.f2465i.set(Boolean.valueOf(this.f2466j.f2093a.z().B(this.f2466j.f2093a.B().s(), V0.f1870L)));
                    this.f2465i.notify();
                } catch (Throwable th) {
                    this.f2465i.notify();
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
