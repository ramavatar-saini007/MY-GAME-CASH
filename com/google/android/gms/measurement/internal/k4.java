package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.InterfaceC0180l0;

/* JADX INFO: loaded from: classes.dex */
final class k4 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ InterfaceC0180l0 f2205i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ String f2206j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ String f2207k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final /* synthetic */ AppMeasurementDynamiteService f2208l;

    k4(AppMeasurementDynamiteService appMeasurementDynamiteService, InterfaceC0180l0 interfaceC0180l0, String str, String str2) {
        this.f2208l = appMeasurementDynamiteService;
        this.f2205i = interfaceC0180l0;
        this.f2206j = str;
        this.f2207k = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f2208l.f1594a.L().T(this.f2205i, this.f2206j, this.f2207k);
    }
}
