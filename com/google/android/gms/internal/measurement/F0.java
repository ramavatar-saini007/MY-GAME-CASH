package com.google.android.gms.internal.measurement;

import G.AbstractC0066n;

/* JADX INFO: loaded from: classes.dex */
final class F0 extends L0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ String f967m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final /* synthetic */ String f968n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final /* synthetic */ boolean f969o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final /* synthetic */ BinderC0130e0 f970p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ V0 f971q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    F0(V0 v1, String str, String str2, boolean z2, BinderC0130e0 binderC0130e0) {
        super(v1, true);
        this.f971q = v1;
        this.f967m = str;
        this.f968n = str2;
        this.f969o = z2;
        this.f970p = binderC0130e0;
    }

    @Override // com.google.android.gms.internal.measurement.L0
    final void a() {
        ((InterfaceC0159i0) AbstractC0066n.i(this.f971q.f1250i)).getUserProperties(this.f967m, this.f968n, this.f969o, this.f970p);
    }

    @Override // com.google.android.gms.internal.measurement.L0
    protected final void b() {
        this.f970p.p(null);
    }
}
