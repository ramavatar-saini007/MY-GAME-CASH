package com.google.android.gms.internal.measurement;

import G.AbstractC0066n;
import android.app.Activity;

/* JADX INFO: loaded from: classes.dex */
final class T0 extends L0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ Activity f1229m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final /* synthetic */ U0 f1230n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    T0(U0 u1, Activity activity) {
        super(u1.f1238a, true);
        this.f1230n = u1;
        this.f1229m = activity;
    }

    @Override // com.google.android.gms.internal.measurement.L0
    final void a() {
        ((InterfaceC0159i0) AbstractC0066n.i(this.f1230n.f1238a.f1250i)).onActivityDestroyed(N.b.L(this.f1229m), this.f1035j);
    }
}
