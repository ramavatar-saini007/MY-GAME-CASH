package com.google.android.gms.measurement.internal;

import android.app.ActivityManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.C0268x5;
import com.google.android.gms.internal.measurement.g6;

/* JADX INFO: loaded from: classes.dex */
final class L3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ M3 f1765a;

    L3(M3 m3) {
        this.f1765a = m3;
    }

    final void a() {
        this.f1765a.h();
        if (this.f1765a.f2093a.F().v(this.f1765a.f2093a.a().a())) {
            this.f1765a.f2093a.F().f2425l.a(true);
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (runningAppProcessInfo.importance == 100) {
                this.f1765a.f2093a.f().v().a("Detected application was in foreground");
                c(this.f1765a.f2093a.a().a(), false);
            }
        }
    }

    final void b(long j2, boolean z2) {
        this.f1765a.h();
        this.f1765a.s();
        if (this.f1765a.f2093a.F().v(j2)) {
            this.f1765a.f2093a.F().f2425l.a(true);
            g6.c();
            if (this.f1765a.f2093a.z().B(null, V0.f1914o0)) {
                this.f1765a.f2093a.B().v();
            }
        }
        this.f1765a.f2093a.F().f2428o.b(j2);
        if (this.f1765a.f2093a.F().f2425l.b()) {
            c(j2, z2);
        }
    }

    final void c(long j2, boolean z2) {
        this.f1765a.h();
        if (this.f1765a.f2093a.o()) {
            this.f1765a.f2093a.F().f2428o.b(j2);
            this.f1765a.f2093a.f().v().b("Session started, time", Long.valueOf(this.f1765a.f2093a.a().b()));
            long j3 = j2 / 1000;
            this.f1765a.f2093a.I().M("auto", "_sid", Long.valueOf(j3), j2);
            this.f1765a.f2093a.F().f2429p.b(j3);
            this.f1765a.f2093a.F().f2425l.a(false);
            Bundle bundle = new Bundle();
            bundle.putLong("_sid", j3);
            if (this.f1765a.f2093a.z().B(null, V0.f1888b0) && z2) {
                bundle.putLong("_aib", 1L);
            }
            this.f1765a.f2093a.I().v("auto", "_s", j2, bundle);
            C0268x5.c();
            if (this.f1765a.f2093a.z().B(null, V0.f1894e0)) {
                String strA = this.f1765a.f2093a.F().f2434u.a();
                if (TextUtils.isEmpty(strA)) {
                    return;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putString("_ffr", strA);
                this.f1765a.f2093a.I().v("auto", "_ssr", j2, bundle2);
            }
        }
    }
}
