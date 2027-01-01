package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.InterfaceC0194n0;

/* JADX INFO: loaded from: classes.dex */
final class n4 implements W.u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0194n0 f2281a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ AppMeasurementDynamiteService f2282b;

    n4(AppMeasurementDynamiteService appMeasurementDynamiteService, InterfaceC0194n0 interfaceC0194n0) {
        this.f2282b = appMeasurementDynamiteService;
        this.f2281a = interfaceC0194n0;
    }

    @Override // W.u
    public final void a(String str, String str2, Bundle bundle, long j2) {
        try {
            this.f2281a.k(str, str2, bundle, j2);
        } catch (RemoteException e2) {
            K1 k1 = this.f2282b.f1594a;
            if (k1 != null) {
                k1.f().w().b("Event listener threw exception", e2);
            }
        }
    }
}
