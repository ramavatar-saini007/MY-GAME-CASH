package com.google.android.gms.measurement.internal;

import G.AbstractC0066n;

/* JADX INFO: loaded from: classes.dex */
final class F1 implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f1643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ I1 f1644b;

    public F1(I1 i1, String str) {
        this.f1644b = i1;
        AbstractC0066n.i(str);
        this.f1643a = str;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final synchronized void uncaughtException(Thread thread, Throwable th) {
        this.f1644b.f2093a.f().r().b(this.f1643a, th);
    }
}
