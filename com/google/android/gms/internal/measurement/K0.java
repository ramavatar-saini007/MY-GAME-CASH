package com.google.android.gms.internal.measurement;

import G.AbstractC0066n;

/* JADX INFO: loaded from: classes.dex */
final class K0 extends L0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ String f1023m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final /* synthetic */ String f1024n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final /* synthetic */ Object f1025o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final /* synthetic */ boolean f1026p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ V0 f1027q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    K0(V0 v1, String str, String str2, Object obj, boolean z2) {
        super(v1, true);
        this.f1027q = v1;
        this.f1023m = str;
        this.f1024n = str2;
        this.f1025o = obj;
        this.f1026p = z2;
    }

    @Override // com.google.android.gms.internal.measurement.L0
    final void a() {
        ((InterfaceC0159i0) AbstractC0066n.i(this.f1027q.f1250i)).setUserProperty(this.f1023m, this.f1024n, N.b.L(this.f1025o), this.f1026p, this.f1034i);
    }
}
