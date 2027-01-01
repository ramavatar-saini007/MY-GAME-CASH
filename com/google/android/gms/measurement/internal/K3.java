package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.google.android.gms.internal.measurement.H5;

/* JADX INFO: loaded from: classes.dex */
final class K3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected long f1754a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected long f1755b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AbstractC0353o f1756c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ M3 f1757d;

    public K3(M3 m3) {
        this.f1757d = m3;
        this.f1756c = new I3(this, m3.f2093a);
        long jB = m3.f2093a.a().b();
        this.f1754a = jB;
        this.f1755b = jB;
    }

    final void a() {
        this.f1756c.b();
        this.f1754a = 0L;
        this.f1755b = 0L;
    }

    final void b(long j2) {
        this.f1756c.b();
    }

    final void c(long j2) {
        this.f1757d.h();
        this.f1756c.b();
        this.f1754a = j2;
        this.f1755b = j2;
    }

    public final boolean d(boolean z2, boolean z3, long j2) {
        this.f1757d.h();
        this.f1757d.i();
        H5.c();
        if (!this.f1757d.f2093a.z().B(null, V0.f1896f0) || this.f1757d.f2093a.o()) {
            this.f1757d.f2093a.F().f2428o.b(this.f1757d.f2093a.a().a());
        }
        long j3 = j2 - this.f1754a;
        if (!z2 && j3 < 1000) {
            this.f1757d.f2093a.f().v().b("Screen exposed for less than 1000 ms. Event not sent. time", Long.valueOf(j3));
            return false;
        }
        if (!z3) {
            j3 = j2 - this.f1755b;
            this.f1755b = j2;
        }
        this.f1757d.f2093a.f().v().b("Recording user engagement, ms", Long.valueOf(j3));
        Bundle bundle = new Bundle();
        bundle.putLong("_et", j3);
        j4.y(this.f1757d.f2093a.K().s(!this.f1757d.f2093a.z().D()), bundle, true);
        if (!z3) {
            this.f1757d.f2093a.I().u("auto", "_e", bundle);
        }
        this.f1754a = j2;
        this.f1756c.b();
        this.f1756c.d(3600000L);
        return true;
    }
}
