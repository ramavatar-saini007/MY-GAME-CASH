package com.google.android.gms.internal.measurement;

import G.AbstractC0066n;

/* JADX INFO: loaded from: classes.dex */
final class I0 extends L0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ String f996m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final /* synthetic */ BinderC0130e0 f997n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final /* synthetic */ V0 f998o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    I0(V0 v1, String str, BinderC0130e0 binderC0130e0) {
        super(v1, true);
        this.f998o = v1;
        this.f996m = str;
        this.f997n = binderC0130e0;
    }

    @Override // com.google.android.gms.internal.measurement.L0
    final void a() {
        ((InterfaceC0159i0) AbstractC0066n.i(this.f998o.f1250i)).getMaxUserProperties(this.f996m, this.f997n);
    }

    @Override // com.google.android.gms.internal.measurement.L0
    protected final void b() {
        this.f997n.p(null);
    }
}
