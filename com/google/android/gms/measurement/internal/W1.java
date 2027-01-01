package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class W1 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ C0387v f1940i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ String f1941j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ BinderC0296c2 f1942k;

    W1(BinderC0296c2 binderC0296c2, C0387v c0387v, String str) {
        this.f1942k = binderC0296c2;
        this.f1940i = c0387v;
        this.f1941j = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f1942k.f2069a.b();
        this.f1942k.f2069a.k(this.f1940i, this.f1941j);
    }
}
