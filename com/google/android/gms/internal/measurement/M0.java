package com.google.android.gms.internal.measurement;

import G.AbstractC0066n;
import android.app.Activity;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
final class M0 extends L0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ Bundle f1039m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final /* synthetic */ Activity f1040n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final /* synthetic */ U0 f1041o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    M0(U0 u1, Bundle bundle, Activity activity) {
        super(u1.f1238a, true);
        this.f1041o = u1;
        this.f1039m = bundle;
        this.f1040n = activity;
    }

    @Override // com.google.android.gms.internal.measurement.L0
    final void a() {
        Bundle bundle;
        if (this.f1039m != null) {
            bundle = new Bundle();
            if (this.f1039m.containsKey("com.google.app_measurement.screen_service")) {
                Object obj = this.f1039m.get("com.google.app_measurement.screen_service");
                if (obj instanceof Bundle) {
                    bundle.putBundle("com.google.app_measurement.screen_service", (Bundle) obj);
                }
            }
        } else {
            bundle = null;
        }
        ((InterfaceC0159i0) AbstractC0066n.i(this.f1041o.f1238a.f1250i)).onActivityCreated(N.b.L(this.f1040n), bundle, this.f1035j);
    }
}
