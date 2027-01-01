package com.google.android.gms.measurement.internal;

import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.internal.measurement.HandlerC0122d0;

/* JADX INFO: loaded from: classes.dex */
public final class M3 extends AbstractC0399x1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Handler f1775c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final L3 f1776d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected final K3 f1777e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected final H3 f1778f;

    M3(K1 k1) {
        super(k1);
        this.f1776d = new L3(this);
        this.f1777e = new K3(this);
        this.f1778f = new H3(this);
    }

    static /* bridge */ /* synthetic */ void q(M3 m3, long j2) {
        m3.h();
        m3.s();
        m3.f2093a.f().v().b("Activity paused, time", Long.valueOf(j2));
        m3.f1778f.a(j2);
        if (m3.f2093a.z().D()) {
            m3.f1777e.b(j2);
        }
    }

    static /* bridge */ /* synthetic */ void r(M3 m3, long j2) {
        m3.h();
        m3.s();
        m3.f2093a.f().v().b("Activity resumed, time", Long.valueOf(j2));
        if (m3.f2093a.z().D() || m3.f2093a.F().f2431r.b()) {
            m3.f1777e.c(j2);
        }
        m3.f1778f.b();
        L3 l3 = m3.f1776d;
        l3.f1765a.h();
        if (l3.f1765a.f2093a.o()) {
            l3.b(l3.f1765a.f2093a.a().a(), false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void s() {
        h();
        if (this.f1775c == null) {
            this.f1775c = new HandlerC0122d0(Looper.getMainLooper());
        }
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC0399x1
    protected final boolean n() {
        return false;
    }
}
