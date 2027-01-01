package com.google.android.gms.measurement.internal;

import W.C0079b;
import W.EnumC0078a;
import android.util.Pair;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.y3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0406y3 extends R3 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f2501d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0365q1 f2502e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0365q1 f2503f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0365q1 f2504g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C0365q1 f2505h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C0365q1 f2506i;

    C0406y3(b4 b4Var) {
        super(b4Var);
        this.f2501d = new HashMap();
        C0379t1 c0379t1F = this.f2093a.F();
        c0379t1F.getClass();
        this.f2502e = new C0365q1(c0379t1F, "last_delete_stale", 0L);
        C0379t1 c0379t1F2 = this.f2093a.F();
        c0379t1F2.getClass();
        this.f2503f = new C0365q1(c0379t1F2, "backoff", 0L);
        C0379t1 c0379t1F3 = this.f2093a.F();
        c0379t1F3.getClass();
        this.f2504g = new C0365q1(c0379t1F3, "last_upload", 0L);
        C0379t1 c0379t1F4 = this.f2093a.F();
        c0379t1F4.getClass();
        this.f2505h = new C0365q1(c0379t1F4, "last_upload_attempt", 0L);
        C0379t1 c0379t1F5 = this.f2093a.F();
        c0379t1F5.getClass();
        this.f2506i = new C0365q1(c0379t1F5, "midnight_offset", 0L);
    }

    @Override // com.google.android.gms.measurement.internal.R3
    protected final boolean l() {
        return false;
    }

    final Pair m(String str) {
        C0401x3 c0401x3;
        h();
        long jB = this.f2093a.a().b();
        C0401x3 c0401x4 = (C0401x3) this.f2501d.get(str);
        if (c0401x4 != null && jB < c0401x4.f2493c) {
            return new Pair(c0401x4.f2491a, Boolean.valueOf(c0401x4.f2492b));
        }
        p025z.a.b(true);
        long jR = jB + this.f2093a.z().r(str, V0.f1889c);
        try {
            p025z.a.C0032a c0032aA = p025z.a.a(this.f2093a.d());
            if (c0032aA == null) {
                return new Pair("", Boolean.FALSE);
            }
            String strA = c0032aA.a();
            c0401x3 = strA != null ? new C0401x3(strA, c0032aA.b(), jR) : new C0401x3("", c0032aA.b(), jR);
            this.f2501d.put(str, c0401x3);
            p025z.a.b(false);
            return new Pair(c0401x3.f2491a, Boolean.valueOf(c0401x3.f2492b));
        } catch (Exception e2) {
            this.f2093a.f().q().b("Unable to get advertising id", e2);
            c0401x3 = new C0401x3("", false, jR);
        }
    }

    final Pair n(String str, C0079b c0079b) {
        return c0079b.i(EnumC0078a.AD_STORAGE) ? m(str) : new Pair("", Boolean.FALSE);
    }

    final String o(String str, boolean z2) {
        h();
        String str2 = z2 ? (String) m(str).first : "00000000-0000-0000-0000-000000000000";
        MessageDigest messageDigestT = j4.t();
        if (messageDigestT == null) {
            return null;
        }
        return String.format(Locale.US, "%032X", new BigInteger(1, messageDigestT.digest(str2.getBytes())));
    }
}
