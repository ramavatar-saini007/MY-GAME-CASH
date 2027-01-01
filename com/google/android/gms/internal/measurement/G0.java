package com.google.android.gms.internal.measurement;

import G.AbstractC0066n;

/* JADX INFO: loaded from: classes.dex */
final class G0 extends L0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ String f979m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final /* synthetic */ Object f980n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final /* synthetic */ V0 f981o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    G0(V0 v1, boolean z2, int i2, String str, Object obj, Object obj2, Object obj3) {
        super(v1, false);
        this.f981o = v1;
        this.f979m = str;
        this.f980n = obj;
    }

    @Override // com.google.android.gms.internal.measurement.L0
    final void a() {
        ((InterfaceC0159i0) AbstractC0066n.i(this.f981o.f1250i)).logHealthData(5, this.f979m, N.b.L(this.f980n), N.b.L(null), N.b.L(null));
    }
}
