package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
final class O1 implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f1787a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f1788b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f1789c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ BinderC0296c2 f1790d;

    O1(BinderC0296c2 binderC0296c2, String str, String str2, String str3) {
        this.f1790d = binderC0296c2;
        this.f1787a = str;
        this.f1788b = str2;
        this.f1789c = str3;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        this.f1790d.f2069a.b();
        return this.f1790d.f2069a.W().d0(this.f1787a, this.f1788b, this.f1789c);
    }
}
