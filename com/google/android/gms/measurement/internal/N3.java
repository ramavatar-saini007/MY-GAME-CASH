package com.google.android.gms.measurement.internal;

import G.AbstractC0066n;

/* JADX INFO: loaded from: classes.dex */
final class N3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final K.d f1783a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f1784b;

    public N3(K.d dVar) {
        AbstractC0066n.i(dVar);
        this.f1783a = dVar;
    }

    public final void a() {
        this.f1784b = 0L;
    }

    public final void b() {
        this.f1784b = this.f1783a.b();
    }

    public final boolean c(long j2) {
        return this.f1784b == 0 || this.f1783a.b() - this.f1784b >= 3600000;
    }
}
