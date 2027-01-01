package com.google.android.gms.internal.measurement;

import G.AbstractC0066n;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
final class J0 extends L0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ Long f1006m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final /* synthetic */ String f1007n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final /* synthetic */ String f1008o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final /* synthetic */ Bundle f1009p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ boolean f1010q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final /* synthetic */ boolean f1011r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    final /* synthetic */ V0 f1012s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    J0(V0 v1, Long l2, String str, String str2, Bundle bundle, boolean z2, boolean z3) {
        super(v1, true);
        this.f1012s = v1;
        this.f1006m = l2;
        this.f1007n = str;
        this.f1008o = str2;
        this.f1009p = bundle;
        this.f1010q = z2;
        this.f1011r = z3;
    }

    @Override // com.google.android.gms.internal.measurement.L0
    final void a() {
        Long l2 = this.f1006m;
        ((InterfaceC0159i0) AbstractC0066n.i(this.f1012s.f1250i)).logEvent(this.f1007n, this.f1008o, this.f1009p, this.f1010q, this.f1011r, l2 == null ? this.f1034i : l2.longValue());
    }
}
