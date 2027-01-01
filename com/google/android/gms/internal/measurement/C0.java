package com.google.android.gms.internal.measurement;

import G.AbstractC0066n;

/* JADX INFO: loaded from: classes.dex */
final class C0 extends L0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ BinderC0130e0 f923m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final /* synthetic */ V0 f924n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C0(V0 v1, BinderC0130e0 binderC0130e0) {
        super(v1, true);
        this.f924n = v1;
        this.f923m = binderC0130e0;
    }

    @Override // com.google.android.gms.internal.measurement.L0
    final void a() {
        ((InterfaceC0159i0) AbstractC0066n.i(this.f924n.f1250i)).generateEventId(this.f923m);
    }

    @Override // com.google.android.gms.internal.measurement.L0
    protected final void b() {
        this.f923m.p(null);
    }
}
