package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class h4 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ m4 f2158i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ AppMeasurementDynamiteService f2159j;

    h4(AppMeasurementDynamiteService appMeasurementDynamiteService, m4 m4Var) {
        this.f2159j = appMeasurementDynamiteService;
        this.f2158i = m4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f2159j.f1594a.I().H(this.f2158i);
    }
}
