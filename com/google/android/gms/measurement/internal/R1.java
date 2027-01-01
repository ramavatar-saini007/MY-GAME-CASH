package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
final class R1 implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f1820a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f1821b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f1822c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ BinderC0296c2 f1823d;

    R1(BinderC0296c2 binderC0296c2, String str, String str2, String str3) {
        this.f1823d = binderC0296c2;
        this.f1820a = str;
        this.f1821b = str2;
        this.f1822c = str3;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        this.f1823d.f2069a.b();
        return this.f1823d.f2069a.W().a0(this.f1820a, this.f1821b, this.f1822c);
    }
}
