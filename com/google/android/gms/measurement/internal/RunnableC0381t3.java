package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.t3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0381t3 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ ServiceConnectionC0391v3 f2440i;

    RunnableC0381t3(ServiceConnectionC0391v3 serviceConnectionC0391v3) {
        this.f2440i = serviceConnectionC0391v3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0396w3 c0396w3 = this.f2440i.f2469c;
        Context contextD = c0396w3.f2093a.d();
        this.f2440i.f2469c.f2093a.e();
        C0396w3.M(c0396w3, new ComponentName(contextD, "com.google.android.gms.measurement.AppMeasurementService"));
    }
}
