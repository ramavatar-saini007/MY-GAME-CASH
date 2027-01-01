package com.google.android.gms.measurement;

import G.AbstractC0066n;
import android.os.Bundle;
import com.google.android.gms.measurement.internal.J2;
import com.google.android.gms.measurement.internal.K1;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class a extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final K1 f1582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final J2 f1583b;

    public a(K1 k1) {
        super(null);
        AbstractC0066n.i(k1);
        this.f1582a = k1;
        this.f1583b = k1.I();
    }

    @Override // W.w
    public final long b() {
        return this.f1582a.N().r0();
    }

    @Override // W.w
    public final String f() {
        return this.f1583b.V();
    }

    @Override // W.w
    public final String g() {
        return this.f1583b.W();
    }

    @Override // W.w
    public final int h(String str) {
        this.f1583b.Q(str);
        return 25;
    }

    @Override // W.w
    public final String i() {
        return this.f1583b.X();
    }

    @Override // W.w
    public final String j() {
        return this.f1583b.V();
    }

    @Override // W.w
    public final void k(String str) {
        this.f1582a.y().l(str, this.f1582a.a().b());
    }

    @Override // W.w
    public final Map l(String str, String str2, boolean z2) {
        return this.f1583b.a0(str, str2, z2);
    }

    @Override // W.w
    public final void m(String str) {
        this.f1582a.y().m(str, this.f1582a.a().b());
    }

    @Override // W.w
    public final void n(Bundle bundle) {
        this.f1583b.D(bundle);
    }

    @Override // W.w
    public final void o(String str, String str2, Bundle bundle) {
        this.f1582a.I().o(str, str2, bundle);
    }

    @Override // W.w
    public final void p(String str, String str2, Bundle bundle) {
        this.f1583b.r(str, str2, bundle);
    }

    @Override // W.w
    public final List q(String str, String str2) {
        return this.f1583b.Z(str, str2);
    }
}
