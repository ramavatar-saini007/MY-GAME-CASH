package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class S1 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ o4 f1831i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ BinderC0296c2 f1832j;

    S1(BinderC0296c2 binderC0296c2, o4 o4Var) {
        this.f1832j = binderC0296c2;
        this.f1831i = o4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f1832j.f2069a.b();
        this.f1832j.f2069a.v(this.f1831i);
    }
}
