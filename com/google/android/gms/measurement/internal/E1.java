package com.google.android.gms.measurement.internal;

import G.AbstractC0066n;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.C0119c5;
import com.google.android.gms.internal.measurement.C0134e4;
import com.google.android.gms.internal.measurement.C0138f0;
import com.google.android.gms.internal.measurement.C0168j2;
import com.google.android.gms.internal.measurement.C0182l2;
import com.google.android.gms.internal.measurement.C0229s1;
import com.google.android.gms.internal.measurement.C0236t1;
import com.google.android.gms.internal.measurement.C0250v1;
import com.google.android.gms.internal.measurement.C0257w1;
import com.google.android.gms.internal.measurement.C0277z0;
import com.google.android.gms.internal.measurement.w6;
import com.google.android.gms.internal.measurement.y6;
import com.google.android.gms.internal.measurement.z6;
import com.google.android.gms.measurement.internal.E1;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class E1 extends R3 implements InterfaceC0313g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f1621d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final Map f1622e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final Map f1623f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final Map f1624g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Map f1625h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Map f1626i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final p000a.d f1627j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final w6 f1628k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Map f1629l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Map f1630m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Map f1631n;

    E1(b4 b4Var) {
        super(b4Var);
        this.f1621d = new p000a.a();
        this.f1622e = new p000a.a();
        this.f1623f = new p000a.a();
        this.f1624g = new p000a.a();
        this.f1625h = new p000a.a();
        this.f1629l = new p000a.a();
        this.f1630m = new p000a.a();
        this.f1631n = new p000a.a();
        this.f1626i = new p000a.a();
        this.f1627j = new B1(this, 20);
        this.f1628k = new C1(this);
    }

    private final C0257w1 m(String str, byte[] bArr) {
        if (bArr == null) {
            return C0257w1.J();
        }
        try {
            C0257w1 c0257w1 = (C0257w1) ((C0250v1) d4.C(C0257w1.H(), bArr)).m();
            this.f2093a.f().v().c("Parsed config. version, gmp_app_id", c0257w1.U() ? Long.valueOf(c0257w1.F()) : null, c0257w1.T() ? c0257w1.K() : null);
            return c0257w1;
        } catch (C0134e4 e2) {
            this.f2093a.f().w().c("Unable to merge remote config. appId", C0315g1.z(str), e2);
            return C0257w1.J();
        } catch (RuntimeException e3) {
            this.f2093a.f().w().c("Unable to merge remote config. appId", C0315g1.z(str), e3);
            return C0257w1.J();
        }
    }

    private final void n(String str, C0250v1 c0250v1) {
        HashSet hashSet = new HashSet();
        p000a.a aVar = new p000a.a();
        p000a.a aVar2 = new p000a.a();
        p000a.a aVar3 = new p000a.a();
        Iterator it = c0250v1.x().iterator();
        while (it.hasNext()) {
            hashSet.add(((C0229s1) it.next()).E());
        }
        for (int i2 = 0; i2 < c0250v1.r(); i2++) {
            C0236t1 c0236t1 = (C0236t1) c0250v1.s(i2).A();
            if (c0236t1.t().isEmpty()) {
                this.f2093a.f().w().a("EventConfig contained null event name");
            } else {
                String strT = c0236t1.t();
                String strB = W.q.b(c0236t1.t());
                if (!TextUtils.isEmpty(strB)) {
                    c0236t1.s(strB);
                    c0250v1.u(i2, c0236t1);
                }
                if (c0236t1.w() && c0236t1.u()) {
                    aVar.put(strT, Boolean.TRUE);
                }
                if (c0236t1.x() && c0236t1.v()) {
                    aVar2.put(c0236t1.t(), Boolean.TRUE);
                }
                if (c0236t1.y()) {
                    if (c0236t1.r() < 2 || c0236t1.r() > 65535) {
                        this.f2093a.f().w().c("Invalid sampling rate. Event name, sample rate", c0236t1.t(), Integer.valueOf(c0236t1.r()));
                    } else {
                        aVar3.put(c0236t1.t(), Integer.valueOf(c0236t1.r()));
                    }
                }
            }
        }
        this.f1622e.put(str, hashSet);
        this.f1623f.put(str, aVar);
        this.f1624g.put(str, aVar2);
        this.f1626i.put(str, aVar3);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:37:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:40:0x012d  */
    private final void o(String str) throws Throwable {
        SQLiteException e2;
        Cursor cursorQuery;
        C0323i c0323i;
        i();
        h();
        AbstractC0066n.e(str);
        if (this.f1625h.get(str) == null) {
            C0338l c0338lW = this.f1818b.W();
            AbstractC0066n.e(str);
            c0338lW.h();
            c0338lW.i();
            Cursor cursor = null;
            try {
                cursorQuery = c0338lW.P().query("apps", new String[]{"remote_config", "config_last_modified_time", "e_tag"}, "app_id=?", new String[]{str}, null, null, null);
                try {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            byte[] blob = cursorQuery.getBlob(0);
                            String string = cursorQuery.getString(1);
                            String string2 = c0338lW.f2093a.z().B(null, V0.f1918q0) ? cursorQuery.getString(2) : null;
                            if (cursorQuery.moveToNext()) {
                                c0338lW.f2093a.f().r().b("Got multiple records for app config, expected one. appId", C0315g1.z(str));
                            }
                            if (blob != null) {
                                c0323i = new C0323i(blob, string, string2);
                                cursorQuery.close();
                            }
                            if (c0323i != null) {
                                C0250v1 c0250v1 = (C0250v1) m(str, c0323i.f2160a).A();
                                n(str, c0250v1);
                                this.f1621d.put(str, q((C0257w1) c0250v1.m()));
                                this.f1625h.put(str, (C0257w1) c0250v1.m());
                                p(str, (C0257w1) c0250v1.m());
                                this.f1629l.put(str, c0250v1.v());
                                this.f1630m.put(str, c0323i.f2161b);
                                this.f1631n.put(str, c0323i.f2162c);
                                return;
                            }
                            this.f1621d.put(str, null);
                            this.f1623f.put(str, null);
                            this.f1622e.put(str, null);
                            this.f1624g.put(str, null);
                            this.f1625h.put(str, null);
                            this.f1629l.put(str, null);
                            this.f1630m.put(str, null);
                            this.f1631n.put(str, null);
                            this.f1626i.put(str, null);
                        }
                    } catch (Throwable th) {
                        th = th;
                        cursor = cursorQuery;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                } catch (SQLiteException e3) {
                    e2 = e3;
                    c0338lW.f2093a.f().r().c("Error querying remote config. appId", C0315g1.z(str), e2);
                    if (cursorQuery != null) {
                    }
                    c0323i = null;
                    if (c0323i != null) {
                        C0250v1 c0250v2 = (C0250v1) m(str, c0323i.f2160a).A();
                        n(str, c0250v2);
                        this.f1621d.put(str, q((C0257w1) c0250v2.m()));
                        this.f1625h.put(str, (C0257w1) c0250v2.m());
                        p(str, (C0257w1) c0250v2.m());
                        this.f1629l.put(str, c0250v2.v());
                        this.f1630m.put(str, c0323i.f2161b);
                        this.f1631n.put(str, c0323i.f2162c);
                        return;
                    }
                    this.f1621d.put(str, null);
                    this.f1623f.put(str, null);
                    this.f1622e.put(str, null);
                    this.f1624g.put(str, null);
                    this.f1625h.put(str, null);
                    this.f1629l.put(str, null);
                    this.f1630m.put(str, null);
                    this.f1631n.put(str, null);
                    this.f1626i.put(str, null);
                }
            } catch (SQLiteException e4) {
                e2 = e4;
                cursorQuery = null;
            } catch (Throwable th2) {
                th = th2;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
            cursorQuery.close();
            c0323i = null;
            if (c0323i != null) {
                C0250v1 c0250v3 = (C0250v1) m(str, c0323i.f2160a).A();
                n(str, c0250v3);
                this.f1621d.put(str, q((C0257w1) c0250v3.m()));
                this.f1625h.put(str, (C0257w1) c0250v3.m());
                p(str, (C0257w1) c0250v3.m());
                this.f1629l.put(str, c0250v3.v());
                this.f1630m.put(str, c0323i.f2161b);
                this.f1631n.put(str, c0323i.f2162c);
                return;
            }
            this.f1621d.put(str, null);
            this.f1623f.put(str, null);
            this.f1622e.put(str, null);
            this.f1624g.put(str, null);
            this.f1625h.put(str, null);
            this.f1629l.put(str, null);
            this.f1630m.put(str, null);
            this.f1631n.put(str, null);
            this.f1626i.put(str, null);
        }
    }

    private final void p(final String str, C0257w1 c0257w1) {
        if (c0257w1.D() == 0) {
            this.f1627j.e(str);
            return;
        }
        this.f2093a.f().v().b("EES programs found", Integer.valueOf(c0257w1.D()));
        C0182l2 c0182l2 = (C0182l2) c0257w1.O().get(0);
        try {
            C0138f0 c0138f0 = new C0138f0();
            c0138f0.d("internal.remoteConfig", new Callable() { // from class: com.google.android.gms.measurement.internal.z1
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return new C0119c5("internal.remoteConfig", new D1(this.f2509a, str));
                }
            });
            c0138f0.d("internal.appMetadata", new Callable() { // from class: W.l
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    final E1 e1 = this.f439a;
                    final String str2 = str;
                    return new z6("internal.appMetadata", new Callable() { // from class: com.google.android.gms.measurement.internal.y1
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            E1 e2 = e1;
                            String str3 = str2;
                            C0351n2 c0351n2R = e2.f1818b.W().R(str3);
                            HashMap map = new HashMap();
                            map.put("platform", "android");
                            map.put("package_name", str3);
                            e2.f2093a.z().q();
                            map.put("gmp_version", 74029L);
                            if (c0351n2R != null) {
                                String strG0 = c0351n2R.g0();
                                if (strG0 != null) {
                                    map.put("app_version", strG0);
                                }
                                map.put("app_version_int", Long.valueOf(c0351n2R.L()));
                                map.put("dynamite_version", Long.valueOf(c0351n2R.U()));
                            }
                            return map;
                        }
                    });
                }
            });
            c0138f0.d("internal.logger", new Callable() { // from class: com.google.android.gms.measurement.internal.A1
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return new y6(this.f1587a.f1628k);
                }
            });
            c0138f0.c(c0182l2);
            this.f1627j.d(str, c0138f0);
            this.f2093a.f().v().c("EES program loaded for appId, activities", str, Integer.valueOf(c0182l2.D().D()));
            Iterator it = c0182l2.D().G().iterator();
            while (it.hasNext()) {
                this.f2093a.f().v().b("EES program activity", ((C0168j2) it.next()).E());
            }
        } catch (C0277z0 unused) {
            this.f2093a.f().r().b("Failed to load EES program. appId", str);
        }
    }

    private static final Map q(C0257w1 c0257w1) {
        p000a.a aVar = new p000a.a();
        if (c0257w1 != null) {
            for (com.google.android.gms.internal.measurement.A1 a1 : c0257w1.P()) {
                aVar.put(a1.E(), a1.F());
            }
        }
        return aVar;
    }

    static /* bridge */ /* synthetic */ C0138f0 s(E1 e1, String str) throws Throwable {
        e1.i();
        AbstractC0066n.e(str);
        if (!e1.C(str)) {
            return null;
        }
        if (!e1.f1625h.containsKey(str) || e1.f1625h.get(str) == null) {
            e1.o(str);
        } else {
            e1.p(str, (C0257w1) e1.f1625h.get(str));
        }
        return (C0138f0) e1.f1627j.h().get(str);
    }

    final void A(String str) {
        h();
        this.f1625h.remove(str);
    }

    final boolean B(String str) throws Throwable {
        h();
        C0257w1 c0257w1T = t(str);
        if (c0257w1T == null) {
            return false;
        }
        return c0257w1T.S();
    }

    public final boolean C(String str) {
        C0257w1 c0257w1;
        return (TextUtils.isEmpty(str) || (c0257w1 = (C0257w1) this.f1625h.get(str)) == null || c0257w1.D() == 0) ? false : true;
    }

    final boolean D(String str) {
        return "1".equals(b(str, "measurement.upload.blacklist_internal"));
    }

    final boolean E(String str, String str2) throws Throwable {
        Boolean bool;
        h();
        o(str);
        if ("ecommerce_purchase".equals(str2) || "purchase".equals(str2) || "refund".equals(str2)) {
            return true;
        }
        Map map = (Map) this.f1624g.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    final boolean F(String str, String str2) throws Throwable {
        Boolean bool;
        h();
        o(str);
        if (D(str) && j4.W(str2)) {
            return true;
        }
        if (G(str) && j4.X(str2)) {
            return true;
        }
        Map map = (Map) this.f1623f.get(str);
        if (map == null || (bool = (Boolean) map.get(str2)) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    final boolean G(String str) {
        return "1".equals(b(str, "measurement.upload.blacklist_public"));
    }

    protected final boolean H(String str, byte[] bArr, String str2, String str3) {
        i();
        h();
        AbstractC0066n.e(str);
        C0250v1 c0250v1 = (C0250v1) m(str, bArr).A();
        n(str, c0250v1);
        p(str, (C0257w1) c0250v1.m());
        this.f1625h.put(str, (C0257w1) c0250v1.m());
        this.f1629l.put(str, c0250v1.v());
        this.f1630m.put(str, str2);
        this.f1631n.put(str, str3);
        this.f1621d.put(str, q((C0257w1) c0250v1.m()));
        this.f1818b.W().n(str, new ArrayList(c0250v1.w()));
        try {
            c0250v1.t();
            bArr = ((C0257w1) c0250v1.m()).j();
        } catch (RuntimeException e2) {
            this.f2093a.f().w().c("Unable to serialize reduced-size config. Storing full config instead. appId", C0315g1.z(str), e2);
        }
        C0338l c0338lW = this.f1818b.W();
        AbstractC0066n.e(str);
        c0338lW.h();
        c0338lW.i();
        ContentValues contentValues = new ContentValues();
        contentValues.put("remote_config", bArr);
        contentValues.put("config_last_modified_time", str2);
        if (c0338lW.f2093a.z().B(null, V0.f1918q0)) {
            contentValues.put("e_tag", str3);
        }
        try {
            if (c0338lW.P().update("apps", contentValues, "app_id = ?", new String[]{str}) == 0) {
                c0338lW.f2093a.f().r().b("Failed to update remote config (got 0). appId", C0315g1.z(str));
            }
        } catch (SQLiteException e3) {
            c0338lW.f2093a.f().r().c("Error storing remote config. appId", C0315g1.z(str), e3);
        }
        this.f1625h.put(str, (C0257w1) c0250v1.m());
        return true;
    }

    final boolean I(String str) throws Throwable {
        h();
        o(str);
        return this.f1622e.get(str) != null && ((Set) this.f1622e.get(str)).contains("app_instance_id");
    }

    final boolean J(String str) throws Throwable {
        h();
        o(str);
        if (this.f1622e.get(str) != null) {
            return ((Set) this.f1622e.get(str)).contains("device_model") || ((Set) this.f1622e.get(str)).contains("device_info");
        }
        return false;
    }

    final boolean K(String str) throws Throwable {
        h();
        o(str);
        return this.f1622e.get(str) != null && ((Set) this.f1622e.get(str)).contains("enhanced_user_id");
    }

    final boolean L(String str) throws Throwable {
        h();
        o(str);
        return this.f1622e.get(str) != null && ((Set) this.f1622e.get(str)).contains("google_signals");
    }

    final boolean M(String str) throws Throwable {
        h();
        o(str);
        if (this.f1622e.get(str) != null) {
            return ((Set) this.f1622e.get(str)).contains("os_version") || ((Set) this.f1622e.get(str)).contains("device_info");
        }
        return false;
    }

    final boolean N(String str) throws Throwable {
        h();
        o(str);
        return this.f1622e.get(str) != null && ((Set) this.f1622e.get(str)).contains("user_id");
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC0313g
    public final String b(String str, String str2) throws Throwable {
        h();
        o(str);
        Map map = (Map) this.f1621d.get(str);
        if (map != null) {
            return (String) map.get(str2);
        }
        return null;
    }

    @Override // com.google.android.gms.measurement.internal.R3
    protected final boolean l() {
        return false;
    }

    final int r(String str, String str2) throws Throwable {
        Integer num;
        h();
        o(str);
        Map map = (Map) this.f1626i.get(str);
        if (map == null || (num = (Integer) map.get(str2)) == null) {
            return 1;
        }
        return num.intValue();
    }

    protected final C0257w1 t(String str) throws Throwable {
        i();
        h();
        AbstractC0066n.e(str);
        o(str);
        return (C0257w1) this.f1625h.get(str);
    }

    protected final String u(String str) {
        h();
        return (String) this.f1631n.get(str);
    }

    protected final String v(String str) {
        h();
        return (String) this.f1630m.get(str);
    }

    final String w(String str) throws Throwable {
        h();
        o(str);
        return (String) this.f1629l.get(str);
    }

    final Set y(String str) throws Throwable {
        h();
        o(str);
        return (Set) this.f1622e.get(str);
    }

    protected final void z(String str) {
        h();
        this.f1630m.put(str, null);
    }
}
