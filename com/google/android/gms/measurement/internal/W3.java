package com.google.android.gms.measurement.internal;

import G.AbstractC0066n;
import W.C0079b;
import W.EnumC0078a;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
final class W3 implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ o4 f1953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ b4 f1954b;

    W3(b4 b4Var, o4 o4Var) {
        this.f1954b = b4Var;
        this.f1953a = o4Var;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        C0079b c0079bV = this.f1954b.V((String) AbstractC0066n.i(this.f1953a.f2306i));
        EnumC0078a enumC0078a = EnumC0078a.ANALYTICS_STORAGE;
        if (c0079bV.i(enumC0078a) && C0079b.b(this.f1953a.f2303D).i(enumC0078a)) {
            return this.f1954b.S(this.f1953a).e0();
        }
        this.f1954b.f().v().a("Analytics storage consent denied. Returning null app instance id");
        return null;
    }
}
