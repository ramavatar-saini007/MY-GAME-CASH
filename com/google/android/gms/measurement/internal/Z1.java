package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
final class Z1 implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f1995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ BinderC0296c2 f1996b;

    Z1(BinderC0296c2 binderC0296c2, String str) {
        this.f1996b = binderC0296c2;
        this.f1995a = str;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        this.f1996b.f2069a.b();
        return this.f1996b.f2069a.W().c0(this.f1995a);
    }
}
