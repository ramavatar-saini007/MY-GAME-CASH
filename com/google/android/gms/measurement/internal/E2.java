package com.google.android.gms.measurement.internal;

import W.C0079b;
import com.google.android.gms.internal.measurement.g6;

/* JADX INFO: loaded from: classes.dex */
final class E2 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ C0079b f1632i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ long f1633j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ int f1634k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final /* synthetic */ long f1635l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ boolean f1636m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final /* synthetic */ C0079b f1637n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final /* synthetic */ J2 f1638o;

    E2(J2 j2, C0079b c0079b, long j3, int i2, long j4, boolean z2, C0079b c0079b2) {
        this.f1638o = j2;
        this.f1632i = c0079b;
        this.f1633j = j3;
        this.f1634k = i2;
        this.f1635l = j4;
        this.f1636m = z2;
        this.f1637n = c0079b2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f1638o.J(this.f1632i);
        this.f1638o.z(this.f1633j, false);
        J2.c0(this.f1638o, this.f1632i, this.f1634k, this.f1635l, true, this.f1636m);
        g6.c();
        if (this.f1638o.f2093a.z().B(null, V0.f1914o0)) {
            J2.b0(this.f1638o, this.f1632i, this.f1637n);
        }
    }
}
