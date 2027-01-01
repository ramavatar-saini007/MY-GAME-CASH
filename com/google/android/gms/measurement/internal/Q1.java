package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
final class Q1 implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f1809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f1810b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f1811c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ BinderC0296c2 f1812d;

    Q1(BinderC0296c2 binderC0296c2, String str, String str2, String str3) {
        this.f1812d = binderC0296c2;
        this.f1809a = str;
        this.f1810b = str2;
        this.f1811c = str3;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        this.f1812d.f2069a.b();
        return this.f1812d.f2069a.W().a0(this.f1809a, this.f1810b, this.f1811c);
    }
}
