package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class Y1 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ e4 f1986i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ o4 f1987j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ BinderC0296c2 f1988k;

    Y1(BinderC0296c2 binderC0296c2, e4 e4Var, o4 o4Var) {
        this.f1988k = binderC0296c2;
        this.f1986i = e4Var;
        this.f1987j = o4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f1988k.f2069a.b();
        if (this.f1986i.d() == null) {
            this.f1988k.f2069a.u(this.f1986i, this.f1987j);
        } else {
            this.f1988k.f2069a.B(this.f1986i, this.f1987j);
        }
    }
}
