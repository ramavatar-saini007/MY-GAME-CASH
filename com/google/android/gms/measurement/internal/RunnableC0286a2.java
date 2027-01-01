package com.google.android.gms.measurement.internal;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.a2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0286a2 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ o4 f2011i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ BinderC0296c2 f2012j;

    RunnableC0286a2(BinderC0296c2 binderC0296c2, o4 o4Var) {
        this.f2012j = binderC0296c2;
        this.f2011i = o4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f2012j.f2069a.b();
        this.f2012j.f2069a.q(this.f2011i);
    }
}
