package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
final class G3 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final long f1660i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final long f1661j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ H3 f1662k;

    G3(H3 h3, long j2, long j3) {
        this.f1662k = h3;
        this.f1660i = j2;
        this.f1661j = j3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f1662k.f1675b.f2093a.c().z(new Runnable() { // from class: com.google.android.gms.measurement.internal.F3
            @Override // java.lang.Runnable
            public final void run() {
                G3 g3 = this.f1651i;
                H3 h3 = g3.f1662k;
                long j2 = g3.f1660i;
                long j3 = g3.f1661j;
                h3.f1675b.h();
                h3.f1675b.f2093a.f().q().a("Application going to the background");
                h3.f1675b.f2093a.F().f2431r.a(true);
                Bundle bundle = new Bundle();
                if (!h3.f1675b.f2093a.z().D()) {
                    h3.f1675b.f1777e.b(j3);
                    h3.f1675b.f1777e.d(false, false, j3);
                }
                h3.f1675b.f2093a.I().v("auto", "_ab", j2, bundle);
            }
        });
    }
}
