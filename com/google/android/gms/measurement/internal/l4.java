package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.InterfaceC0180l0;

/* JADX INFO: loaded from: classes.dex */
final class l4 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ InterfaceC0180l0 f2226i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ AppMeasurementDynamiteService f2227j;

    l4(AppMeasurementDynamiteService appMeasurementDynamiteService, InterfaceC0180l0 interfaceC0180l0) {
        this.f2227j = appMeasurementDynamiteService;
        this.f2226i = interfaceC0180l0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f2227j.f1594a.N().D(this.f2226i, this.f2227j.f1594a.n());
    }
}
