package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.A5;
import com.google.android.gms.internal.measurement.C0115c1;
import com.google.android.gms.internal.measurement.C0132e2;
import com.google.android.gms.internal.measurement.C0167j1;

/* JADX INFO: loaded from: classes.dex */
final class v4 extends u4 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final C0167j1 f2470g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ C0288b f2471h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    v4(C0288b c0288b, String str, int i2, C0167j1 c0167j1) {
        super(str, i2);
        this.f2471h = c0288b;
        this.f2470g = c0167j1;
    }

    @Override // com.google.android.gms.measurement.internal.u4
    final int a() {
        return this.f2470g.D();
    }

    @Override // com.google.android.gms.measurement.internal.u4
    final boolean b() {
        return false;
    }

    @Override // com.google.android.gms.measurement.internal.u4
    final boolean c() {
        return true;
    }

    final boolean k(Long l2, Long l3, C0132e2 c0132e2, boolean z2) {
        A5.c();
        boolean zB = this.f2471h.f2093a.z().B(this.f2452a, V0.f1881W);
        boolean zJ = this.f2470g.J();
        boolean zK = this.f2470g.K();
        boolean zL = this.f2470g.L();
        boolean z3 = zJ || zK || zL;
        Boolean boolJ = null;
        boolJ = null;
        boolJ = null;
        boolJ = null;
        boolJ = null;
        if (z2 && !z3) {
            this.f2471h.f2093a.f().v().c("Property filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", Integer.valueOf(this.f2453b), this.f2470g.M() ? Integer.valueOf(this.f2470g.D()) : null);
            return true;
        }
        C0115c1 c0115c1E = this.f2470g.E();
        boolean zJ2 = c0115c1E.J();
        if (c0132e2.T()) {
            if (c0115c1E.L()) {
                boolJ = u4.j(u4.h(c0132e2.E(), c0115c1E.F()), zJ2);
            } else {
                this.f2471h.f2093a.f().w().b("No number filter for long property. property", this.f2471h.f2093a.D().f(c0132e2.I()));
            }
        } else if (c0132e2.S()) {
            if (c0115c1E.L()) {
                boolJ = u4.j(u4.g(c0132e2.D(), c0115c1E.F()), zJ2);
            } else {
                this.f2471h.f2093a.f().w().b("No number filter for double property. property", this.f2471h.f2093a.D().f(c0132e2.I()));
            }
        } else if (!c0132e2.V()) {
            this.f2471h.f2093a.f().w().b("User property has no value, property", this.f2471h.f2093a.D().f(c0132e2.I()));
        } else if (c0115c1E.N()) {
            boolJ = u4.j(u4.f(c0132e2.J(), c0115c1E.G(), this.f2471h.f2093a.f()), zJ2);
        } else if (!c0115c1E.L()) {
            this.f2471h.f2093a.f().w().b("No string or number filter defined. property", this.f2471h.f2093a.D().f(c0132e2.I()));
        } else if (d4.N(c0132e2.J())) {
            boolJ = u4.j(u4.i(c0132e2.J(), c0115c1E.F()), zJ2);
        } else {
            this.f2471h.f2093a.f().w().c("Invalid user property value for Numeric number filter. property, value", this.f2471h.f2093a.D().f(c0132e2.I()), c0132e2.J());
        }
        this.f2471h.f2093a.f().v().b("Property filter result", boolJ == null ? "null" : boolJ);
        if (boolJ == null) {
            return false;
        }
        this.f2454c = Boolean.TRUE;
        if (zL && !boolJ.booleanValue()) {
            return true;
        }
        if (!z2 || this.f2470g.J()) {
            this.f2455d = boolJ;
        }
        if (boolJ.booleanValue() && z3 && c0132e2.U()) {
            long jF = c0132e2.F();
            if (l2 != null) {
                jF = l2.longValue();
            }
            if (zB && this.f2470g.J() && !this.f2470g.K() && l3 != null) {
                jF = l3.longValue();
            }
            if (this.f2470g.K()) {
                this.f2457f = Long.valueOf(jF);
            } else {
                this.f2456e = Long.valueOf(jF);
            }
        }
        return true;
    }
}
