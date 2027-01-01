package com.google.android.gms.measurement.internal;

import G.AbstractC0066n;
import W.C0079b;
import W.EnumC0078a;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.internal.measurement.C0124d2;
import com.google.android.gms.internal.measurement.C0132e2;
import com.google.android.gms.internal.measurement.g6;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
final class X1 implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ C0387v f1971a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f1972b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ BinderC0296c2 f1973c;

    X1(BinderC0296c2 binderC0296c2, C0387v c0387v, String str) {
        this.f1973c = binderC0296c2;
        this.f1971a = c0387v;
        this.f1972b = str;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        g4 g4Var;
        String str;
        r rVarC;
        long j2;
        String str2;
        byte[] bArr;
        b4 b4Var;
        this.f1973c.f2069a.b();
        O2 o2D0 = this.f1973c.f2069a.d0();
        C0387v c0387v = this.f1971a;
        String str3 = this.f1972b;
        o2D0.h();
        K1.t();
        AbstractC0066n.i(c0387v);
        AbstractC0066n.e(str3);
        if (!o2D0.f2093a.z().B(str3, V0.f1879U)) {
            o2D0.f2093a.f().q().b("Generating ScionPayload disabled. packageName", str3);
            return new byte[0];
        }
        if (!"_iap".equals(c0387v.f2458i) && !"_iapx".equals(c0387v.f2458i)) {
            o2D0.f2093a.f().q().c("Generating a payload for this event is not available. package_name, event_name", str3, c0387v.f2458i);
            return null;
        }
        com.google.android.gms.internal.measurement.S1 s1D = com.google.android.gms.internal.measurement.T1.D();
        o2D0.f1818b.W().e0();
        try {
            C0351n2 c0351n2R = o2D0.f1818b.W().R(str3);
            if (c0351n2R == null) {
                o2D0.f2093a.f().q().b("Log and bundle not available. package_name", str3);
                bArr = new byte[0];
                b4Var = o2D0.f1818b;
            } else {
                if (c0351n2R.J()) {
                    com.google.android.gms.internal.measurement.U1 u1O1 = com.google.android.gms.internal.measurement.V1.O1();
                    u1O1.V(1);
                    u1O1.Q("android");
                    if (!TextUtils.isEmpty(c0351n2R.d0())) {
                        u1O1.u(c0351n2R.d0());
                    }
                    if (!TextUtils.isEmpty(c0351n2R.f0())) {
                        u1O1.w((String) AbstractC0066n.i(c0351n2R.f0()));
                    }
                    if (!TextUtils.isEmpty(c0351n2R.g0())) {
                        u1O1.x((String) AbstractC0066n.i(c0351n2R.g0()));
                    }
                    if (c0351n2R.L() != -2147483648L) {
                        u1O1.y((int) c0351n2R.L());
                    }
                    u1O1.M(c0351n2R.W());
                    u1O1.G(c0351n2R.U());
                    String strI0 = c0351n2R.i0();
                    String strB0 = c0351n2R.b0();
                    if (!TextUtils.isEmpty(strI0)) {
                        u1O1.L(strI0);
                    } else if (!TextUtils.isEmpty(strB0)) {
                        u1O1.t(strB0);
                    }
                    C0079b c0079bV = o2D0.f1818b.V(str3);
                    u1O1.D(c0351n2R.T());
                    if (o2D0.f2093a.o() && o2D0.f2093a.z().C(u1O1.h0()) && c0079bV.i(EnumC0078a.AD_STORAGE) && !TextUtils.isEmpty(null)) {
                        u1O1.F(null);
                    }
                    u1O1.C(c0079bV.h());
                    if (c0079bV.i(EnumC0078a.AD_STORAGE) && c0351n2R.I()) {
                        Pair pairN = o2D0.f1818b.e0().n(c0351n2R.d0(), c0079bV);
                        if (c0351n2R.I() && !TextUtils.isEmpty((CharSequence) pairN.first)) {
                            try {
                                u1O1.W(O2.b((String) pairN.first, Long.toString(c0387v.f2461l)));
                                Object obj = pairN.second;
                                if (obj != null) {
                                    u1O1.O(((Boolean) obj).booleanValue());
                                }
                            } catch (SecurityException e2) {
                                o2D0.f2093a.f().q().b("Resettable device id encryption failed", e2.getMessage());
                                bArr = new byte[0];
                                b4Var = o2D0.f1818b;
                            }
                        }
                    }
                    o2D0.f2093a.A().k();
                    u1O1.E(Build.MODEL);
                    o2D0.f2093a.A().k();
                    u1O1.P(Build.VERSION.RELEASE);
                    u1O1.b0((int) o2D0.f2093a.A().p());
                    u1O1.f0(o2D0.f2093a.A().q());
                    try {
                        if (c0079bV.i(EnumC0078a.ANALYTICS_STORAGE) && c0351n2R.e0() != null) {
                            u1O1.v(O2.b((String) AbstractC0066n.i(c0351n2R.e0()), Long.toString(c0387v.f2461l)));
                        }
                        if (!TextUtils.isEmpty(c0351n2R.h0())) {
                            u1O1.K((String) AbstractC0066n.i(c0351n2R.h0()));
                        }
                        String strD0 = c0351n2R.d0();
                        List listC0 = o2D0.f1818b.W().c0(strD0);
                        Iterator it = listC0.iterator();
                        do {
                            if (!it.hasNext()) {
                                g4Var = null;
                                break;
                            }
                            g4Var = (g4) it.next();
                        } while (!"_lte".equals(g4Var.f2136c));
                        if (g4Var == null || g4Var.f2138e == null) {
                            g4 g4Var2 = new g4(strD0, "auto", "_lte", o2D0.f2093a.a().a(), 0L);
                            listC0.add(g4Var2);
                            o2D0.f1818b.W().x(g4Var2);
                        }
                        d4 d4VarG0 = o2D0.f1818b.g0();
                        d4VarG0.f2093a.f().v().a("Checking account type status for ad personalization signals");
                        if (d4VarG0.f2093a.A().s()) {
                            String strD1 = c0351n2R.d0();
                            AbstractC0066n.i(strD1);
                            if (c0351n2R.I() && d4VarG0.f1818b.a0().B(strD1)) {
                                d4VarG0.f2093a.f().q().a("Turning off ad personalization due to account type");
                                Iterator it2 = listC0.iterator();
                                while (it2.hasNext()) {
                                    if ("_npa".equals(((g4) it2.next()).f2136c)) {
                                        it2.remove();
                                        break;
                                    }
                                }
                                listC0.add(new g4(strD1, "auto", "_npa", d4VarG0.f2093a.a().a(), 1L));
                            }
                        }
                        C0132e2[] c0132e2Arr = new C0132e2[listC0.size()];
                        for (int i2 = 0; i2 < listC0.size(); i2++) {
                            C0124d2 c0124d2G = C0132e2.G();
                            c0124d2G.w(((g4) listC0.get(i2)).f2136c);
                            c0124d2G.x(((g4) listC0.get(i2)).f2137d);
                            o2D0.f1818b.g0().K(c0124d2G, ((g4) listC0.get(i2)).f2138e);
                            c0132e2Arr[i2] = (C0132e2) c0124d2G.m();
                        }
                        u1O1.u0(Arrays.asList(c0132e2Arr));
                        C0320h1 c0320h1B = C0320h1.b(c0387v);
                        o2D0.f2093a.N().z(c0320h1B.f2146d, o2D0.f1818b.W().Q(str3));
                        o2D0.f2093a.N().A(c0320h1B, o2D0.f2093a.z().n(str3));
                        Bundle bundle = c0320h1B.f2146d;
                        bundle.putLong("_c", 1L);
                        o2D0.f2093a.f().q().a("Marking in-app purchase as real-time");
                        bundle.putLong("_r", 1L);
                        bundle.putString("_o", c0387v.f2460k);
                        if (o2D0.f2093a.N().T(u1O1.h0())) {
                            o2D0.f2093a.N().C(bundle, "_dbg", 1L);
                            o2D0.f2093a.N().C(bundle, "_r", 1L);
                        }
                        r rVarV = o2D0.f1818b.W().V(str3, c0387v.f2458i);
                        if (rVarV == null) {
                            str = null;
                            rVarC = new r(str3, c0387v.f2458i, 0L, 0L, 0L, c0387v.f2461l, 0L, null, null, null, null);
                            j2 = 0;
                        } else {
                            str = null;
                            long j3 = rVarV.f2374f;
                            rVarC = rVarV.c(c0387v.f2461l);
                            j2 = j3;
                        }
                        o2D0.f1818b.W().q(rVarC);
                        C0363q c0363q = new C0363q(o2D0.f2093a, c0387v.f2460k, str3, c0387v.f2458i, c0387v.f2461l, j2, bundle);
                        com.google.android.gms.internal.measurement.J1 j1H = com.google.android.gms.internal.measurement.K1.H();
                        j1H.D(c0363q.f2352d);
                        j1H.z(c0363q.f2350b);
                        j1H.C(c0363q.f2353e);
                        C0372s c0372s = new C0372s(c0363q.f2354f);
                        while (c0372s.hasNext()) {
                            String next = c0372s.next();
                            com.google.android.gms.internal.measurement.N1 n1H = com.google.android.gms.internal.measurement.O1.H();
                            n1H.A(next);
                            Object objL = c0363q.f2354f.l(next);
                            if (objL != null) {
                                o2D0.f1818b.g0().J(n1H, objL);
                                j1H.v(n1H);
                            }
                        }
                        u1O1.v0(j1H);
                        com.google.android.gms.internal.measurement.W1 w1D = com.google.android.gms.internal.measurement.Y1.D();
                        com.google.android.gms.internal.measurement.L1 l1D = com.google.android.gms.internal.measurement.M1.D();
                        l1D.r(rVarC.f2371c);
                        l1D.s(c0387v.f2458i);
                        w1D.r(l1D);
                        u1O1.S(w1D);
                        u1O1.q0(o2D0.f1818b.T().m(c0351n2R.d0(), Collections.emptyList(), u1O1.l0(), Long.valueOf(j1H.t()), Long.valueOf(j1H.t())));
                        if (j1H.H()) {
                            u1O1.a0(j1H.t());
                            u1O1.H(j1H.t());
                        }
                        long jX = c0351n2R.X();
                        if (jX != 0) {
                            u1O1.T(jX);
                        }
                        long jZ = c0351n2R.Z();
                        if (jZ != 0) {
                            u1O1.U(jZ);
                        } else if (jX != 0) {
                            u1O1.U(jX);
                        }
                        String strB = c0351n2R.b();
                        g6.c();
                        if (o2D0.f2093a.z().B(str, V0.f1912n0)) {
                            str2 = str3;
                            if (o2D0.f2093a.z().B(str2, V0.f1916p0) && strB != null) {
                                u1O1.Z(strB);
                            }
                        } else {
                            str2 = str3;
                        }
                        c0351n2R.e();
                        u1O1.z((int) c0351n2R.Y());
                        o2D0.f2093a.z().q();
                        u1O1.d0(74029L);
                        u1O1.c0(o2D0.f2093a.a().a());
                        u1O1.Y(true);
                        if (o2D0.f2093a.z().B(str, V0.f1924t0)) {
                            o2D0.f1818b.h(u1O1.h0(), u1O1);
                        }
                        s1D.r(u1O1);
                        c0351n2R.C(u1O1.o0());
                        c0351n2R.z(u1O1.n0());
                        o2D0.f1818b.W().p(c0351n2R);
                        o2D0.f1818b.W().o();
                        o2D0.f1818b.W().f0();
                        try {
                            return o2D0.f1818b.g0().O(((com.google.android.gms.internal.measurement.T1) s1D.m()).j());
                        } catch (IOException e3) {
                            o2D0.f2093a.f().r().c("Data loss. Failed to bundle and serialize. appId", C0315g1.z(str2), e3);
                            return str;
                        }
                    } catch (SecurityException e4) {
                        o2D0.f2093a.f().q().b("app instance id encryption failed", e4.getMessage());
                        byte[] bArr2 = new byte[0];
                        o2D0.f1818b.W().f0();
                        return bArr2;
                    }
                }
                o2D0.f2093a.f().q().b("Log and bundle disabled. package_name", str3);
                bArr = new byte[0];
                b4Var = o2D0.f1818b;
            }
            b4Var.W().f0();
            return bArr;
        } catch (Throwable th) {
            o2D0.f1818b.W().f0();
            throw th;
        }
    }
}
