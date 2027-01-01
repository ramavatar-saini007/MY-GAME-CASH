package com.google.android.gms.measurement.internal;

import G.AbstractC0066n;
import W.C0079b;
import W.EnumC0078a;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.gms.internal.measurement.C0215q0;
import com.google.android.gms.internal.measurement.C0268x5;
import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class K1 implements InterfaceC0311f2 {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private static volatile K1 f1715H;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private volatile Boolean f1716A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    protected Boolean f1717B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    protected Boolean f1718C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private volatile boolean f1719D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private int f1720E;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    final long f1722G;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1723a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f1724b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f1725c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f1726d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f1727e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final C0293c f1728f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final C0318h f1729g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final C0379t1 f1730h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final C0315g1 f1731i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final I1 f1732j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final M3 f1733k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final j4 f1734l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final C0290b1 f1735m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final K.d f1736n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final W2 f1737o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final J2 f1738p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final B0 f1739q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final N2 f1740r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final String f1741s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private C0285a1 f1742t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private C0396w3 f1743u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private C0358p f1744v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private X0 f1745w;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Boolean f1747y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f1748z;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f1746x = false;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private final AtomicInteger f1721F = new AtomicInteger(0);

    K1(C0321h2 c0321h2) {
        Bundle bundle;
        AbstractC0066n.i(c0321h2);
        Context context = c0321h2.f2147a;
        C0293c c0293c = new C0293c(context);
        this.f1728f = c0293c;
        T0.f1835a = c0293c;
        this.f1723a = context;
        this.f1724b = c0321h2.f2148b;
        this.f1725c = c0321h2.f2149c;
        this.f1726d = c0321h2.f2150d;
        this.f1727e = c0321h2.f2154h;
        this.f1716A = c0321h2.f2151e;
        this.f1741s = c0321h2.f2156j;
        this.f1719D = true;
        C0215q0 c0215q0 = c0321h2.f2153g;
        if (c0215q0 != null && (bundle = c0215q0.f1425o) != null) {
            Object obj = bundle.get("measurementEnabled");
            if (obj instanceof Boolean) {
                this.f1717B = (Boolean) obj;
            }
            Object obj2 = c0215q0.f1425o.get("measurementDeactivated");
            if (obj2 instanceof Boolean) {
                this.f1718C = (Boolean) obj2;
            }
        }
        com.google.android.gms.internal.measurement.V2.e(context);
        K.d dVarD = K.g.d();
        this.f1736n = dVarD;
        Long l2 = c0321h2.f2155i;
        this.f1722G = l2 != null ? l2.longValue() : dVarD.a();
        this.f1729g = new C0318h(this);
        C0379t1 c0379t1 = new C0379t1(this);
        c0379t1.l();
        this.f1730h = c0379t1;
        C0315g1 c0315g1 = new C0315g1(this);
        c0315g1.l();
        this.f1731i = c0315g1;
        j4 j4Var = new j4(this);
        j4Var.l();
        this.f1734l = j4Var;
        this.f1735m = new C0290b1(new C0316g2(c0321h2, this));
        this.f1739q = new B0(this);
        W2 w2 = new W2(this);
        w2.j();
        this.f1737o = w2;
        J2 j2 = new J2(this);
        j2.j();
        this.f1738p = j2;
        M3 m3 = new M3(this);
        m3.j();
        this.f1733k = m3;
        N2 n2 = new N2(this);
        n2.l();
        this.f1740r = n2;
        I1 i1 = new I1(this);
        i1.l();
        this.f1732j = i1;
        C0215q0 c0215q1 = c0321h2.f2153g;
        boolean z2 = c0215q1 == null || c0215q1.f1420j == 0;
        if (context.getApplicationContext() instanceof Application) {
            J2 j2I = I();
            if (j2I.f2093a.f1723a.getApplicationContext() instanceof Application) {
                Application application = (Application) j2I.f2093a.f1723a.getApplicationContext();
                if (j2I.f1694c == null) {
                    j2I.f1694c = new I2(j2I, null);
                }
                if (z2) {
                    application.unregisterActivityLifecycleCallbacks(j2I.f1694c);
                    application.registerActivityLifecycleCallbacks(j2I.f1694c);
                    j2I.f2093a.f().v().a("Registered activity lifecycle callback");
                }
            }
        } else {
            f().w().a("Application context is not an Application");
        }
        i1.z(new J1(this, c0321h2));
    }

    public static K1 H(Context context, C0215q0 c0215q0, Long l2) {
        Bundle bundle;
        if (c0215q0 != null && (c0215q0.f1423m == null || c0215q0.f1424n == null)) {
            c0215q0 = new C0215q0(c0215q0.f1419i, c0215q0.f1420j, c0215q0.f1421k, c0215q0.f1422l, null, null, c0215q0.f1425o, null);
        }
        AbstractC0066n.i(context);
        AbstractC0066n.i(context.getApplicationContext());
        if (f1715H == null) {
            synchronized (K1.class) {
                try {
                    if (f1715H == null) {
                        f1715H = new K1(new C0321h2(context, c0215q0, l2));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (c0215q0 != null && (bundle = c0215q0.f1425o) != null && bundle.containsKey("dataCollectionDefaultEnabled")) {
            AbstractC0066n.i(f1715H);
            f1715H.f1716A = Boolean.valueOf(c0215q0.f1425o.getBoolean("dataCollectionDefaultEnabled"));
        }
        AbstractC0066n.i(f1715H);
        return f1715H;
    }

    static /* bridge */ /* synthetic */ void b(K1 k1, C0321h2 c0321h2) {
        k1.c().h();
        k1.f1729g.w();
        C0358p c0358p = new C0358p(k1);
        c0358p.l();
        k1.f1744v = c0358p;
        X0 x1 = new X0(k1, c0321h2.f2152f);
        x1.j();
        k1.f1745w = x1;
        C0285a1 c0285a1 = new C0285a1(k1);
        c0285a1.j();
        k1.f1742t = c0285a1;
        C0396w3 c0396w3 = new C0396w3(k1);
        c0396w3.j();
        k1.f1743u = c0396w3;
        k1.f1734l.m();
        k1.f1730h.m();
        k1.f1745w.k();
        C0305e1 c0305e1U = k1.f().u();
        k1.f1729g.q();
        c0305e1U.b("App measurement initialized, version", 74029L);
        k1.f().u().a("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
        String strS = x1.s();
        if (TextUtils.isEmpty(k1.f1724b)) {
            if (k1.N().T(strS)) {
                k1.f().u().a("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
            } else {
                k1.f().u().a("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ".concat(String.valueOf(strS)));
            }
        }
        k1.f().q().a("Debug-level message logging enabled");
        if (k1.f1720E != k1.f1721F.get()) {
            k1.f().r().c("Not all components initialized", Integer.valueOf(k1.f1720E), Integer.valueOf(k1.f1721F.get()));
        }
        k1.f1746x = true;
    }

    static final void t() {
        throw new IllegalStateException("Unexpected call on client side");
    }

    private static final void u(AbstractC0301d2 abstractC0301d2) {
        if (abstractC0301d2 == null) {
            throw new IllegalStateException("Component not created");
        }
    }

    private static final void v(AbstractC0399x1 abstractC0399x1) {
        if (abstractC0399x1 == null) {
            throw new IllegalStateException("Component not created");
        }
        if (!abstractC0399x1.m()) {
            throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(abstractC0399x1.getClass())));
        }
    }

    private static final void w(AbstractC0306e2 abstractC0306e2) {
        if (abstractC0306e2 == null) {
            throw new IllegalStateException("Component not created");
        }
        if (!abstractC0306e2.n()) {
            throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(abstractC0306e2.getClass())));
        }
    }

    public final C0358p A() {
        w(this.f1744v);
        return this.f1744v;
    }

    public final X0 B() {
        v(this.f1745w);
        return this.f1745w;
    }

    public final C0285a1 C() {
        v(this.f1742t);
        return this.f1742t;
    }

    public final C0290b1 D() {
        return this.f1735m;
    }

    public final C0315g1 E() {
        C0315g1 c0315g1 = this.f1731i;
        if (c0315g1 == null || !c0315g1.n()) {
            return null;
        }
        return c0315g1;
    }

    public final C0379t1 F() {
        u(this.f1730h);
        return this.f1730h;
    }

    final I1 G() {
        return this.f1732j;
    }

    public final J2 I() {
        v(this.f1738p);
        return this.f1738p;
    }

    public final N2 J() {
        w(this.f1740r);
        return this.f1740r;
    }

    public final W2 K() {
        v(this.f1737o);
        return this.f1737o;
    }

    public final C0396w3 L() {
        v(this.f1743u);
        return this.f1743u;
    }

    public final M3 M() {
        v(this.f1733k);
        return this.f1733k;
    }

    public final j4 N() {
        u(this.f1734l);
        return this.f1734l;
    }

    public final String O() {
        return this.f1724b;
    }

    public final String P() {
        return this.f1725c;
    }

    public final String Q() {
        return this.f1726d;
    }

    public final String R() {
        return this.f1741s;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC0311f2
    public final K.d a() {
        return this.f1736n;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC0311f2
    public final I1 c() {
        w(this.f1732j);
        return this.f1732j;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC0311f2
    public final Context d() {
        return this.f1723a;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC0311f2
    public final C0293c e() {
        return this.f1728f;
    }

    @Override // com.google.android.gms.measurement.internal.InterfaceC0311f2
    public final C0315g1 f() {
        w(this.f1731i);
        return this.f1731i;
    }

    final void g() {
        this.f1721F.incrementAndGet();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0018  */
    final /* synthetic */ void h(String str, int i2, Throwable th, byte[] bArr, Map map) {
        List<ResolveInfo> listQueryIntentActivities;
        if (i2 == 200 || i2 == 204) {
            if (th == null) {
                F().f2432s.a(true);
                if (bArr != null || bArr.length == 0) {
                    f().q().a("Deferred Deep Link response empty.");
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(new String(bArr));
                    String strOptString = jSONObject.optString("deeplink", "");
                    String strOptString2 = jSONObject.optString("gclid", "");
                    double dOptDouble = jSONObject.optDouble("timestamp", 0.0d);
                    if (TextUtils.isEmpty(strOptString)) {
                        f().q().a("Deferred Deep Link is empty.");
                        return;
                    }
                    j4 j4VarN = N();
                    K1 k1 = j4VarN.f2093a;
                    if (!TextUtils.isEmpty(strOptString) && (listQueryIntentActivities = j4VarN.f2093a.f1723a.getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse(strOptString)), 0)) != null && !listQueryIntentActivities.isEmpty()) {
                        Bundle bundle = new Bundle();
                        bundle.putString("gclid", strOptString2);
                        bundle.putString("_cis", "ddp");
                        this.f1738p.u("auto", "_cmp", bundle);
                        j4 j4VarN2 = N();
                        if (TextUtils.isEmpty(strOptString)) {
                            return;
                        }
                        try {
                            SharedPreferences.Editor editorEdit = j4VarN2.f2093a.f1723a.getSharedPreferences("google.analytics.deferred.deeplink.prefs", 0).edit();
                            editorEdit.putString("deeplink", strOptString);
                            editorEdit.putLong("timestamp", Double.doubleToRawLongBits(dOptDouble));
                            if (editorEdit.commit()) {
                                j4VarN2.f2093a.f1723a.sendBroadcast(new Intent("android.google.analytics.action.DEEPLINK_ACTION"));
                                return;
                            }
                            return;
                        } catch (RuntimeException e2) {
                            j4VarN2.f2093a.f().r().b("Failed to persist Deferred Deep Link. exception", e2);
                            return;
                        }
                    }
                    f().w().c("Deferred Deep Link validation failed. gclid, deep link", strOptString2, strOptString);
                    return;
                } catch (JSONException e3) {
                    f().r().b("Failed to parse the Deferred Deep Link response. exception", e3);
                    return;
                }
            }
        } else if (i2 == 304) {
            i2 = 304;
            if (th == null) {
                F().f2432s.a(true);
                if (bArr != null) {
                }
                f().q().a("Deferred Deep Link response empty.");
                return;
            }
        }
        f().w().c("Network Request for Deferred Deep Link failed. response, exception", Integer.valueOf(i2), th);
    }

    final void i() {
        this.f1720E++;
    }

    public final void j() {
        c().h();
        w(J());
        String strS = B().s();
        Pair pairP = F().p(strS);
        if (!this.f1729g.A() || ((Boolean) pairP.second).booleanValue() || TextUtils.isEmpty((CharSequence) pairP.first)) {
            f().q().a("ADID unavailable to retrieve Deferred Deep Link. Skipping");
            return;
        }
        N2 n2J = J();
        n2J.k();
        ConnectivityManager connectivityManager = (ConnectivityManager) n2J.f2093a.f1723a.getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = null;
        if (connectivityManager != null) {
            try {
                activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            } catch (SecurityException unused) {
            }
        }
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            f().w().a("Network is not available for Deferred Deep Link request. Skipping");
            return;
        }
        j4 j4VarN = N();
        B().f2093a.f1729g.q();
        URL urlS = j4VarN.s(74029L, strS, (String) pairP.first, (-1) + F().f2433t.a());
        if (urlS != null) {
            N2 n2J2 = J();
            W.n nVar = new W.n(this);
            n2J2.h();
            n2J2.k();
            AbstractC0066n.i(urlS);
            AbstractC0066n.i(nVar);
            n2J2.f2093a.c().y(new M2(n2J2, strS, urlS, null, null, nVar, null));
        }
    }

    final void k(boolean z2) {
        this.f1716A = Boolean.valueOf(z2);
    }

    public final void l(boolean z2) {
        c().h();
        this.f1719D = z2;
    }

    protected final void m(C0215q0 c0215q0) {
        C0079b c0079b;
        c().h();
        C0079b c0079bQ = F().q();
        C0379t1 c0379t1F = F();
        K1 k1 = c0379t1F.f2093a;
        c0379t1F.h();
        int i2 = 100;
        int i3 = c0379t1F.o().getInt("consent_source", 100);
        C0318h c0318h = this.f1729g;
        K1 k2 = c0318h.f2093a;
        Boolean boolT = c0318h.t("google_analytics_default_allow_ad_storage");
        C0318h c0318h2 = this.f1729g;
        K1 k3 = c0318h2.f2093a;
        Boolean boolT2 = c0318h2.t("google_analytics_default_allow_analytics_storage");
        if (!(boolT == null && boolT2 == null) && F().w(-10)) {
            c0079b = new C0079b(boolT, boolT2);
            i2 = -10;
        } else {
            if (!TextUtils.isEmpty(B().t()) && (i3 == 0 || i3 == 30 || i3 == 10 || i3 == 30 || i3 == 30 || i3 == 40)) {
                I().G(C0079b.f435b, -10, this.f1722G);
            } else if (TextUtils.isEmpty(B().t()) && c0215q0 != null && c0215q0.f1425o != null && F().w(30)) {
                c0079b = C0079b.a(c0215q0.f1425o);
                if (!c0079b.equals(C0079b.f435b)) {
                    i2 = 30;
                }
            }
            c0079b = null;
        }
        if (c0079b != null) {
            I().G(c0079b, i2, this.f1722G);
            c0079bQ = c0079b;
        }
        I().J(c0079bQ);
        if (F().f2418e.a() == 0) {
            f().v().b("Persisting first open", Long.valueOf(this.f1722G));
            F().f2418e.b(this.f1722G);
        }
        I().f1705n.c();
        if (r()) {
            if (!TextUtils.isEmpty(B().t()) || !TextUtils.isEmpty(B().r())) {
                j4 j4VarN = N();
                String strT = B().t();
                C0379t1 c0379t1F2 = F();
                c0379t1F2.h();
                String string = c0379t1F2.o().getString("gmp_app_id", null);
                String strR = B().r();
                C0379t1 c0379t1F3 = F();
                c0379t1F3.h();
                if (j4VarN.b0(strT, string, strR, c0379t1F3.o().getString("admob_app_id", null))) {
                    f().u().a("Rechecking which service to use due to a GMP App Id change");
                    C0379t1 c0379t1F4 = F();
                    c0379t1F4.h();
                    Boolean boolR = c0379t1F4.r();
                    SharedPreferences.Editor editorEdit = c0379t1F4.o().edit();
                    editorEdit.clear();
                    editorEdit.apply();
                    if (boolR != null) {
                        c0379t1F4.s(boolR);
                    }
                    C().q();
                    this.f1743u.Q();
                    this.f1743u.P();
                    F().f2418e.b(this.f1722G);
                    F().f2420g.b(null);
                }
                C0379t1 c0379t1F5 = F();
                String strT2 = B().t();
                c0379t1F5.h();
                SharedPreferences.Editor editorEdit2 = c0379t1F5.o().edit();
                editorEdit2.putString("gmp_app_id", strT2);
                editorEdit2.apply();
                C0379t1 c0379t1F6 = F();
                String strR2 = B().r();
                c0379t1F6.h();
                SharedPreferences.Editor editorEdit3 = c0379t1F6.o().edit();
                editorEdit3.putString("admob_app_id", strR2);
                editorEdit3.apply();
            }
            if (!F().q().i(EnumC0078a.ANALYTICS_STORAGE)) {
                F().f2420g.b(null);
            }
            I().C(F().f2420g.a());
            C0268x5.c();
            if (this.f1729g.B(null, V0.f1894e0)) {
                try {
                    N().f2093a.f1723a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                } catch (ClassNotFoundException unused) {
                    if (!TextUtils.isEmpty(F().f2434u.a())) {
                        f().w().a("Remote config removed with active feature rollouts");
                        F().f2434u.b(null);
                    }
                }
            }
            if (!TextUtils.isEmpty(B().t()) || !TextUtils.isEmpty(B().r())) {
                boolean zO = o();
                if (!F().u() && !this.f1729g.E()) {
                    F().t(!zO);
                }
                if (zO) {
                    I().f0();
                }
                M().f1776d.a();
                L().S(new AtomicReference());
                L().v(F().f2437x.a());
            }
        } else if (o()) {
            if (!N().S("android.permission.INTERNET")) {
                f().r().a("App is missing INTERNET permission");
            }
            if (!N().S("android.permission.ACCESS_NETWORK_STATE")) {
                f().r().a("App is missing ACCESS_NETWORK_STATE permission");
            }
            if (!M.e.a(this.f1723a).f() && !this.f1729g.G()) {
                if (!j4.Y(this.f1723a)) {
                    f().r().a("AppMeasurementReceiver not registered/enabled");
                }
                if (!j4.Z(this.f1723a, false)) {
                    f().r().a("AppMeasurementService not registered/enabled");
                }
            }
            f().r().a("Uploading is not possible. App measurement disabled");
        }
        F().f2427n.a(true);
    }

    public final boolean n() {
        return this.f1716A != null && this.f1716A.booleanValue();
    }

    public final boolean o() {
        return x() == 0;
    }

    public final boolean p() {
        c().h();
        return this.f1719D;
    }

    public final boolean q() {
        return TextUtils.isEmpty(this.f1724b);
    }

    protected final boolean r() {
        if (!this.f1746x) {
            throw new IllegalStateException("AppMeasurement is not initialized");
        }
        c().h();
        Boolean bool = this.f1747y;
        if (bool == null || this.f1748z == 0 || (!bool.booleanValue() && Math.abs(this.f1736n.b() - this.f1748z) > 1000)) {
            this.f1748z = this.f1736n.b();
            boolean z2 = true;
            Boolean boolValueOf = Boolean.valueOf(N().S("android.permission.INTERNET") && N().S("android.permission.ACCESS_NETWORK_STATE") && (M.e.a(this.f1723a).f() || this.f1729g.G() || (j4.Y(this.f1723a) && j4.Z(this.f1723a, false))));
            this.f1747y = boolValueOf;
            if (boolValueOf.booleanValue()) {
                if (!N().L(B().t(), B().r()) && TextUtils.isEmpty(B().r())) {
                    z2 = false;
                }
                this.f1747y = Boolean.valueOf(z2);
            }
        }
        return this.f1747y.booleanValue();
    }

    public final boolean s() {
        return this.f1727e;
    }

    public final int x() {
        c().h();
        if (this.f1729g.E()) {
            return 1;
        }
        Boolean bool = this.f1718C;
        if (bool != null && bool.booleanValue()) {
            return 2;
        }
        c().h();
        if (!this.f1719D) {
            return 8;
        }
        Boolean boolR = F().r();
        if (boolR != null) {
            return boolR.booleanValue() ? 0 : 3;
        }
        C0318h c0318h = this.f1729g;
        C0293c c0293c = c0318h.f2093a.f1728f;
        Boolean boolT = c0318h.t("firebase_analytics_collection_enabled");
        if (boolT != null) {
            return boolT.booleanValue() ? 0 : 4;
        }
        Boolean bool2 = this.f1717B;
        if (bool2 != null) {
            return bool2.booleanValue() ? 0 : 5;
        }
        return (this.f1716A == null || this.f1716A.booleanValue()) ? 0 : 7;
    }

    public final B0 y() {
        B0 b1 = this.f1739q;
        if (b1 != null) {
            return b1;
        }
        throw new IllegalStateException("Component not created");
    }

    public final C0318h z() {
        return this.f1729g;
    }
}
