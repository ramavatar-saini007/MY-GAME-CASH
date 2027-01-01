package com.google.android.gms.internal.measurement;

import G.AbstractC0066n;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.x0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0263x0 extends L0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ String f1547m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final /* synthetic */ V0 f1548n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C0263x0(V0 v1, String str) {
        super(v1, true);
        this.f1548n = v1;
        this.f1547m = str;
    }

    @Override // com.google.android.gms.internal.measurement.L0
    final void a() {
        ((InterfaceC0159i0) AbstractC0066n.i(this.f1548n.f1250i)).beginAdUnitExposure(this.f1547m, this.f1035j);
    }
}
