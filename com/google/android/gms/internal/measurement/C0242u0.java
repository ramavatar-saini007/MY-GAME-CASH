package com.google.android.gms.internal.measurement;

import G.AbstractC0066n;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.u0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0242u0 extends L0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ String f1519m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final /* synthetic */ String f1520n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final /* synthetic */ BinderC0130e0 f1521o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final /* synthetic */ V0 f1522p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C0242u0(V0 v1, String str, String str2, BinderC0130e0 binderC0130e0) {
        super(v1, true);
        this.f1522p = v1;
        this.f1519m = str;
        this.f1520n = str2;
        this.f1521o = binderC0130e0;
    }

    @Override // com.google.android.gms.internal.measurement.L0
    final void a() {
        ((InterfaceC0159i0) AbstractC0066n.i(this.f1522p.f1250i)).getConditionalUserProperties(this.f1519m, this.f1520n, this.f1521o);
    }

    @Override // com.google.android.gms.internal.measurement.L0
    protected final void b() {
        this.f1521o.p(null);
    }
}
