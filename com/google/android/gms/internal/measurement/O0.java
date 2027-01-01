package com.google.android.gms.internal.measurement;

import G.AbstractC0066n;
import android.app.Activity;

/* JADX INFO: loaded from: classes.dex */
final class O0 extends L0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ Activity f1128m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final /* synthetic */ U0 f1129n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    O0(U0 u1, Activity activity) {
        super(u1.f1238a, true);
        this.f1129n = u1;
        this.f1128m = activity;
    }

    @Override // com.google.android.gms.internal.measurement.L0
    final void a() {
        ((InterfaceC0159i0) AbstractC0066n.i(this.f1129n.f1238a.f1250i)).onActivityResumed(N.b.L(this.f1128m), this.f1035j);
    }
}
