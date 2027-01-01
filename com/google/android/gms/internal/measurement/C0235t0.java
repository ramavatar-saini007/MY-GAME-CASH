package com.google.android.gms.internal.measurement;

import G.AbstractC0066n;
import android.os.Bundle;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0235t0 extends L0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ String f1493m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final /* synthetic */ String f1494n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final /* synthetic */ Bundle f1495o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final /* synthetic */ V0 f1496p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C0235t0(V0 v1, String str, String str2, Bundle bundle) {
        super(v1, true);
        this.f1496p = v1;
        this.f1493m = str;
        this.f1494n = str2;
        this.f1495o = bundle;
    }

    @Override // com.google.android.gms.internal.measurement.L0
    final void a() {
        ((InterfaceC0159i0) AbstractC0066n.i(this.f1496p.f1250i)).clearConditionalUserProperty(this.f1493m, this.f1494n, this.f1495o);
    }
}
