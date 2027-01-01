package com.google.android.gms.internal.measurement;

import G.AbstractC0066n;
import android.app.Activity;

/* JADX INFO: loaded from: classes.dex */
final class S0 extends L0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ Activity f1221m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final /* synthetic */ BinderC0130e0 f1222n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final /* synthetic */ U0 f1223o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    S0(U0 u1, Activity activity, BinderC0130e0 binderC0130e0) {
        super(u1.f1238a, true);
        this.f1223o = u1;
        this.f1221m = activity;
        this.f1222n = binderC0130e0;
    }

    @Override // com.google.android.gms.internal.measurement.L0
    final void a() {
        ((InterfaceC0159i0) AbstractC0066n.i(this.f1223o.f1238a.f1250i)).onActivitySaveInstanceState(N.b.L(this.f1221m), this.f1222n, this.f1035j);
    }
}
