package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.InterfaceC0180l0;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.j3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0332j3 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ InterfaceC0180l0 f2183i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ C0387v f2184j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ String f2185k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final /* synthetic */ AppMeasurementDynamiteService f2186l;

    RunnableC0332j3(AppMeasurementDynamiteService appMeasurementDynamiteService, InterfaceC0180l0 interfaceC0180l0, C0387v c0387v, String str) {
        this.f2186l = appMeasurementDynamiteService;
        this.f2183i = interfaceC0180l0;
        this.f2184j = c0387v;
        this.f2185k = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f2186l.f1594a.L().p(this.f2183i, this.f2184j, this.f2185k);
    }
}
