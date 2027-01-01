package com.google.android.gms.internal.measurement;

import G.AbstractC0066n;
import android.os.Bundle;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.s0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0228s0 extends L0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ Bundle f1485m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final /* synthetic */ V0 f1486n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C0228s0(V0 v1, Bundle bundle) {
        super(v1, true);
        this.f1486n = v1;
        this.f1485m = bundle;
    }

    @Override // com.google.android.gms.internal.measurement.L0
    final void a() {
        ((InterfaceC0159i0) AbstractC0066n.i(this.f1486n.f1250i)).setConditionalUserProperty(this.f1485m, this.f1034i);
    }
}
