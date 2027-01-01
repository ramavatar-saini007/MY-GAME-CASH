package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class N1 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ C0298d f1781i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ BinderC0296c2 f1782j;

    N1(BinderC0296c2 binderC0296c2, C0298d c0298d) {
        this.f1782j = binderC0296c2;
        this.f1781i = c0298d;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f1782j.f2069a.b();
        if (this.f1781i.f2077k.d() == null) {
            this.f1782j.f2069a.s(this.f1781i);
        } else {
            this.f1782j.f2069a.y(this.f1781i);
        }
    }
}
