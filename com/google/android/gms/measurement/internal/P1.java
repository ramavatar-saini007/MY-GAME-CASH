package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
final class P1 implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f1794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f1795b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f1796c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ BinderC0296c2 f1797d;

    P1(BinderC0296c2 binderC0296c2, String str, String str2, String str3) {
        this.f1797d = binderC0296c2;
        this.f1794a = str;
        this.f1795b = str2;
        this.f1796c = str3;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        this.f1797d.f2069a.b();
        return this.f1797d.f2069a.W().d0(this.f1794a, this.f1795b, this.f1796c);
    }
}
