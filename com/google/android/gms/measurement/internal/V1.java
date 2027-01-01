package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class V1 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ C0387v f1934i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ o4 f1935j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ BinderC0296c2 f1936k;

    V1(BinderC0296c2 binderC0296c2, C0387v c0387v, o4 o4Var) {
        this.f1936k = binderC0296c2;
        this.f1934i = c0387v;
        this.f1935j = o4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f1936k.M(this.f1936k.f(this.f1934i, this.f1935j), this.f1935j);
    }
}
