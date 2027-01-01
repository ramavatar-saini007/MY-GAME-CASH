package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class M1 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ C0298d f1768i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ o4 f1769j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ BinderC0296c2 f1770k;

    M1(BinderC0296c2 binderC0296c2, C0298d c0298d, o4 o4Var) {
        this.f1770k = binderC0296c2;
        this.f1768i = c0298d;
        this.f1769j = o4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f1770k.f2069a.b();
        if (this.f1768i.f2077k.d() == null) {
            this.f1770k.f2069a.t(this.f1768i, this.f1769j);
        } else {
            this.f1770k.f2069a.z(this.f1768i, this.f1769j);
        }
    }
}
