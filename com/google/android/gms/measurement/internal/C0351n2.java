package com.google.android.gms.measurement.internal;

import G.AbstractC0066n;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.n2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0351n2 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private long f2245A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private String f2246B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private boolean f2247C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private long f2248D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private long f2249E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final K1 f2250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f2251b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f2252c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f2253d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f2254e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f2255f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f2256g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f2257h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f2258i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f2259j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f2260k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f2261l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f2262m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f2263n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f2264o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f2265p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f2266q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Boolean f2267r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f2268s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private List f2269t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private String f2270u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f2271v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f2272w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f2273x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f2274y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f2275z;

    C0351n2(K1 k1, String str) {
        AbstractC0066n.i(k1);
        AbstractC0066n.e(str);
        this.f2250a = k1;
        this.f2251b = str;
        k1.c().h();
    }

    public final long A() {
        this.f2250a.c().h();
        return 0L;
    }

    public final void B(long j2) {
        AbstractC0066n.a(j2 >= 0);
        this.f2250a.c().h();
        this.f2247C |= this.f2256g != j2;
        this.f2256g = j2;
    }

    public final void C(long j2) {
        this.f2250a.c().h();
        this.f2247C |= this.f2257h != j2;
        this.f2257h = j2;
    }

    public final void D(boolean z2) {
        this.f2250a.c().h();
        this.f2247C |= this.f2264o != z2;
        this.f2264o = z2;
    }

    public final void E(Boolean bool) {
        this.f2250a.c().h();
        this.f2247C |= !W.o.a(this.f2267r, bool);
        this.f2267r = bool;
    }

    public final void F(String str) {
        this.f2250a.c().h();
        this.f2247C |= !W.o.a(this.f2254e, str);
        this.f2254e = str;
    }

    public final void G(List list) {
        this.f2250a.c().h();
        if (W.o.a(this.f2269t, list)) {
            return;
        }
        this.f2247C = true;
        this.f2269t = list != null ? new ArrayList(list) : null;
    }

    public final void H(String str) {
        this.f2250a.c().h();
        this.f2247C |= !W.o.a(this.f2270u, str);
        this.f2270u = str;
    }

    public final boolean I() {
        this.f2250a.c().h();
        return this.f2265p;
    }

    public final boolean J() {
        this.f2250a.c().h();
        return this.f2264o;
    }

    public final boolean K() {
        this.f2250a.c().h();
        return this.f2247C;
    }

    public final long L() {
        this.f2250a.c().h();
        return this.f2260k;
    }

    public final long M() {
        this.f2250a.c().h();
        return this.f2248D;
    }

    public final long N() {
        this.f2250a.c().h();
        return this.f2274y;
    }

    public final long O() {
        this.f2250a.c().h();
        return this.f2275z;
    }

    public final long P() {
        this.f2250a.c().h();
        return this.f2273x;
    }

    public final long Q() {
        this.f2250a.c().h();
        return this.f2272w;
    }

    public final long R() {
        this.f2250a.c().h();
        return this.f2245A;
    }

    public final long S() {
        this.f2250a.c().h();
        return this.f2271v;
    }

    public final long T() {
        this.f2250a.c().h();
        return this.f2263n;
    }

    public final long U() {
        this.f2250a.c().h();
        return this.f2268s;
    }

    public final long V() {
        this.f2250a.c().h();
        return this.f2249E;
    }

    public final long W() {
        this.f2250a.c().h();
        return this.f2262m;
    }

    public final long X() {
        this.f2250a.c().h();
        return this.f2258i;
    }

    public final long Y() {
        this.f2250a.c().h();
        return this.f2256g;
    }

    public final long Z() {
        this.f2250a.c().h();
        return this.f2257h;
    }

    public final String a() {
        this.f2250a.c().h();
        return this.f2254e;
    }

    public final Boolean a0() {
        this.f2250a.c().h();
        return this.f2267r;
    }

    public final String b() {
        this.f2250a.c().h();
        return this.f2270u;
    }

    public final String b0() {
        this.f2250a.c().h();
        return this.f2266q;
    }

    public final List c() {
        this.f2250a.c().h();
        return this.f2269t;
    }

    public final String c0() {
        this.f2250a.c().h();
        String str = this.f2246B;
        y(null);
        return str;
    }

    public final void d() {
        this.f2250a.c().h();
        this.f2247C = false;
    }

    public final String d0() {
        this.f2250a.c().h();
        return this.f2251b;
    }

    public final void e() {
        this.f2250a.c().h();
        long j2 = this.f2256g + 1;
        if (j2 > 2147483647L) {
            this.f2250a.f().w().b("Bundle index overflow. appId", C0315g1.z(this.f2251b));
            j2 = 0;
        }
        this.f2247C = true;
        this.f2256g = j2;
    }

    public final String e0() {
        this.f2250a.c().h();
        return this.f2252c;
    }

    public final void f(String str) {
        this.f2250a.c().h();
        if (true == TextUtils.isEmpty(str)) {
            str = null;
        }
        this.f2247C |= true ^ W.o.a(this.f2266q, str);
        this.f2266q = str;
    }

    public final String f0() {
        this.f2250a.c().h();
        return this.f2261l;
    }

    public final void g(boolean z2) {
        this.f2250a.c().h();
        this.f2247C |= this.f2265p != z2;
        this.f2265p = z2;
    }

    public final String g0() {
        this.f2250a.c().h();
        return this.f2259j;
    }

    public final void h(String str) {
        this.f2250a.c().h();
        this.f2247C |= !W.o.a(this.f2252c, str);
        this.f2252c = str;
    }

    public final String h0() {
        this.f2250a.c().h();
        return this.f2255f;
    }

    public final void i(String str) {
        this.f2250a.c().h();
        this.f2247C |= !W.o.a(this.f2261l, str);
        this.f2261l = str;
    }

    public final String i0() {
        this.f2250a.c().h();
        return this.f2253d;
    }

    public final void j(String str) {
        this.f2250a.c().h();
        this.f2247C |= !W.o.a(this.f2259j, str);
        this.f2259j = str;
    }

    public final String j0() {
        this.f2250a.c().h();
        return this.f2246B;
    }

    public final void k(long j2) {
        this.f2250a.c().h();
        this.f2247C |= this.f2260k != j2;
        this.f2260k = j2;
    }

    public final void l(long j2) {
        this.f2250a.c().h();
        this.f2247C |= this.f2248D != j2;
        this.f2248D = j2;
    }

    public final void m(long j2) {
        this.f2250a.c().h();
        this.f2247C |= this.f2274y != j2;
        this.f2274y = j2;
    }

    public final void n(long j2) {
        this.f2250a.c().h();
        this.f2247C |= this.f2275z != j2;
        this.f2275z = j2;
    }

    public final void o(long j2) {
        this.f2250a.c().h();
        this.f2247C |= this.f2273x != j2;
        this.f2273x = j2;
    }

    public final void p(long j2) {
        this.f2250a.c().h();
        this.f2247C |= this.f2272w != j2;
        this.f2272w = j2;
    }

    public final void q(long j2) {
        this.f2250a.c().h();
        this.f2247C |= this.f2245A != j2;
        this.f2245A = j2;
    }

    public final void r(long j2) {
        this.f2250a.c().h();
        this.f2247C |= this.f2271v != j2;
        this.f2271v = j2;
    }

    public final void s(long j2) {
        this.f2250a.c().h();
        this.f2247C |= this.f2263n != j2;
        this.f2263n = j2;
    }

    public final void t(long j2) {
        this.f2250a.c().h();
        this.f2247C |= this.f2268s != j2;
        this.f2268s = j2;
    }

    public final void u(long j2) {
        this.f2250a.c().h();
        this.f2247C |= this.f2249E != j2;
        this.f2249E = j2;
    }

    public final void v(String str) {
        this.f2250a.c().h();
        this.f2247C |= !W.o.a(this.f2255f, str);
        this.f2255f = str;
    }

    public final void w(String str) {
        this.f2250a.c().h();
        if (true == TextUtils.isEmpty(str)) {
            str = null;
        }
        this.f2247C |= true ^ W.o.a(this.f2253d, str);
        this.f2253d = str;
    }

    public final void x(long j2) {
        this.f2250a.c().h();
        this.f2247C |= this.f2262m != j2;
        this.f2262m = j2;
    }

    public final void y(String str) {
        this.f2250a.c().h();
        this.f2247C |= !W.o.a(this.f2246B, str);
        this.f2246B = str;
    }

    public final void z(long j2) {
        this.f2250a.c().h();
        this.f2247C |= this.f2258i != j2;
        this.f2258i = j2;
    }
}
