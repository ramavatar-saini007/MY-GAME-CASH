package com.google.android.gms.internal.measurement;

import G.AbstractC0066n;

/* JADX INFO: loaded from: classes.dex */
final class D0 extends L0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ BinderC0130e0 f946m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final /* synthetic */ V0 f947n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    D0(V0 v1, BinderC0130e0 binderC0130e0) {
        super(v1, true);
        this.f947n = v1;
        this.f946m = binderC0130e0;
    }

    @Override // com.google.android.gms.internal.measurement.L0
    final void a() {
        ((InterfaceC0159i0) AbstractC0066n.i(this.f947n.f1250i)).getCurrentScreenName(this.f946m);
    }

    @Override // com.google.android.gms.internal.measurement.L0
    protected final void b() {
        this.f946m.p(null);
    }
}
