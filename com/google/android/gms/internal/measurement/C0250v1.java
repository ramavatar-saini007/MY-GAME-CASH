package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.v1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0250v1 extends T3 implements A4 {
    /* synthetic */ C0250v1(AbstractC0209p1 abstractC0209p1) {
        super(C0257w1.zza);
    }

    public final int r() {
        return ((C0257w1) this.f1232j).E();
    }

    public final C0243u1 s(int i2) {
        return ((C0257w1) this.f1232j).G(i2);
    }

    public final C0250v1 t() {
        o();
        ((C0257w1) this.f1232j).zzj = V3.p();
        return this;
    }

    public final C0250v1 u(int i2, C0236t1 c0236t1) {
        o();
        C0257w1.Q((C0257w1) this.f1232j, i2, (C0243u1) c0236t1.m());
        return this;
    }

    public final String v() {
        return ((C0257w1) this.f1232j).L();
    }

    public final List w() {
        return Collections.unmodifiableList(((C0257w1) this.f1232j).M());
    }

    public final List x() {
        return Collections.unmodifiableList(((C0257w1) this.f1232j).N());
    }
}
