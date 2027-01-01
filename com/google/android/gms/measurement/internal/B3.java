package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class B3 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ b4 f1603i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ Runnable f1604j;

    B3(C3 c3, b4 b4Var, Runnable runnable) {
        this.f1603i = b4Var;
        this.f1604j = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f1603i.b();
        this.f1603i.l0(this.f1604j);
        this.f1603i.C();
    }
}
