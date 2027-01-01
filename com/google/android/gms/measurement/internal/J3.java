package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.InterfaceC0180l0;

/* JADX INFO: loaded from: classes.dex */
final class J3 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ InterfaceC0180l0 f1708i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ String f1709j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ String f1710k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final /* synthetic */ boolean f1711l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ AppMeasurementDynamiteService f1712m;

    J3(AppMeasurementDynamiteService appMeasurementDynamiteService, InterfaceC0180l0 interfaceC0180l0, String str, String str2, boolean z2) {
        this.f1712m = appMeasurementDynamiteService;
        this.f1708i = interfaceC0180l0;
        this.f1709j = str;
        this.f1710k = str2;
        this.f1711l = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f1712m.f1594a.L().V(this.f1708i, this.f1709j, this.f1710k, this.f1711l);
    }
}
