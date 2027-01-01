package com.google.android.gms.internal.measurement;

import G.AbstractC0066n;
import android.app.Activity;

/* JADX INFO: loaded from: classes.dex */
final class N0 extends L0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ Activity f1052m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final /* synthetic */ U0 f1053n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    N0(U0 u1, Activity activity) {
        super(u1.f1238a, true);
        this.f1053n = u1;
        this.f1052m = activity;
    }

    @Override // com.google.android.gms.internal.measurement.L0
    final void a() {
        ((InterfaceC0159i0) AbstractC0066n.i(this.f1053n.f1238a.f1250i)).onActivityStarted(N.b.L(this.f1052m), this.f1035j);
    }
}
