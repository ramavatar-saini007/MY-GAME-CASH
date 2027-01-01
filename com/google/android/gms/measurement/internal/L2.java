package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.InterfaceC0180l0;

/* JADX INFO: loaded from: classes.dex */
final class L2 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ InterfaceC0180l0 f1763i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ AppMeasurementDynamiteService f1764j;

    L2(AppMeasurementDynamiteService appMeasurementDynamiteService, InterfaceC0180l0 interfaceC0180l0) {
        this.f1764j = appMeasurementDynamiteService;
        this.f1763i = interfaceC0180l0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f1764j.f1594a.L().R(this.f1763i);
    }
}
