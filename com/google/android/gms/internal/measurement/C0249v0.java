package com.google.android.gms.internal.measurement;

import G.AbstractC0066n;
import android.app.Activity;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.v0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0249v0 extends L0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ Activity f1529m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final /* synthetic */ String f1530n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final /* synthetic */ String f1531o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final /* synthetic */ V0 f1532p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C0249v0(V0 v1, Activity activity, String str, String str2) {
        super(v1, true);
        this.f1532p = v1;
        this.f1529m = activity;
        this.f1530n = str;
        this.f1531o = str2;
    }

    @Override // com.google.android.gms.internal.measurement.L0
    final void a() {
        ((InterfaceC0159i0) AbstractC0066n.i(this.f1532p.f1250i)).setCurrentScreen(N.b.L(this.f1529m), this.f1530n, this.f1531o, this.f1034i);
    }
}
