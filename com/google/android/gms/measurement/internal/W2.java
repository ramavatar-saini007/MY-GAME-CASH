package com.google.android.gms.measurement.internal;

import G.AbstractC0066n;
import android.app.Activity;
import android.os.Bundle;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class W2 extends AbstractC0399x1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile P2 f1943c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile P2 f1944d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected P2 f1945e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f1946f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Activity f1947g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile boolean f1948h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile P2 f1949i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private P2 f1950j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f1951k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Object f1952l;

    public W2(K1 k1) {
        super(k1);
        this.f1952l = new Object();
        this.f1946f = new ConcurrentHashMap();
    }

    private final P2 F(Activity activity) {
        AbstractC0066n.i(activity);
        P2 p2 = (P2) this.f1946f.get(activity);
        if (p2 == null) {
            P2 p3 = new P2(null, t(activity.getClass(), "Activity"), this.f2093a.N().r0());
            this.f1946f.put(activity, p3);
            p2 = p3;
        }
        return this.f1949i != null ? this.f1949i : p2;
    }

    private final void G(Activity activity, P2 p2, boolean z2) {
        P2 p3;
        P2 p4 = this.f1943c == null ? this.f1944d : this.f1943c;
        if (p2.f1799b == null) {
            p3 = new P2(p2.f1798a, activity != null ? t(activity.getClass(), "Activity") : null, p2.f1800c, p2.f1802e, p2.f1803f);
        } else {
            p3 = p2;
        }
        this.f1944d = this.f1943c;
        this.f1943c = p3;
        this.f2093a.c().z(new R2(this, p3, p4, this.f2093a.a().b(), z2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o(P2 p2, P2 p3, long j2, boolean z2, Bundle bundle) {
        long j3;
        h();
        boolean z3 = false;
        boolean z4 = (p3 != null && p3.f1800c == p2.f1800c && W.y.a(p3.f1799b, p2.f1799b) && W.y.a(p3.f1798a, p2.f1798a)) ? false : true;
        if (z2 && this.f1945e != null) {
            z3 = true;
        }
        if (z4) {
            Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
            j4.y(p2, bundle2, true);
            if (p3 != null) {
                String str = p3.f1798a;
                if (str != null) {
                    bundle2.putString("_pn", str);
                }
                String str2 = p3.f1799b;
                if (str2 != null) {
                    bundle2.putString("_pc", str2);
                }
                bundle2.putLong("_pi", p3.f1800c);
            }
            if (z3) {
                K3 k3 = this.f2093a.M().f1777e;
                long j4 = j2 - k3.f1755b;
                k3.f1755b = j2;
                if (j4 > 0) {
                    this.f2093a.N().w(bundle2, j4);
                }
            }
            if (!this.f2093a.z().D()) {
                bundle2.putLong("_mst", 1L);
            }
            String str3 = true != p2.f1802e ? "auto" : "app";
            long jA = this.f2093a.a().a();
            if (p2.f1802e) {
                long j5 = p2.f1803f;
                if (j5 != 0) {
                    j3 = j5;
                }
                this.f2093a.I().v(str3, "_vs", j3, bundle2);
            }
            j3 = jA;
            this.f2093a.I().v(str3, "_vs", j3, bundle2);
        }
        if (z3) {
            p(this.f1945e, true, j2);
        }
        this.f1945e = p2;
        if (p2.f1802e) {
            this.f1950j = p2;
        }
        this.f2093a.L().u(p2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void p(P2 p2, boolean z2, long j2) {
        this.f2093a.y().n(this.f2093a.a().b());
        if (!this.f2093a.M().f1777e.d(p2 != null && p2.f1801d, z2, j2) || p2 == null) {
            return;
        }
        p2.f1801d = false;
    }

    static /* bridge */ /* synthetic */ void w(W2 w2, Bundle bundle, P2 p2, P2 p3, long j2) {
        bundle.remove("screen_name");
        bundle.remove("screen_class");
        w2.o(p2, p3, j2, true, w2.f2093a.N().v0(null, "screen_view", bundle, null, false));
    }

    public final void A(Activity activity) {
        synchronized (this.f1952l) {
            this.f1951k = false;
            this.f1948h = true;
        }
        long jB = this.f2093a.a().b();
        if (!this.f2093a.z().D()) {
            this.f1943c = null;
            this.f2093a.c().z(new T2(this, jB));
        } else {
            P2 p2F = F(activity);
            this.f1944d = this.f1943c;
            this.f1943c = null;
            this.f2093a.c().z(new U2(this, p2F, jB));
        }
    }

    public final void B(Activity activity) {
        synchronized (this.f1952l) {
            this.f1951k = true;
            if (activity != this.f1947g) {
                synchronized (this.f1952l) {
                    this.f1947g = activity;
                    this.f1948h = false;
                }
                if (this.f2093a.z().D()) {
                    this.f1949i = null;
                    this.f2093a.c().z(new V2(this));
                }
            }
        }
        if (!this.f2093a.z().D()) {
            this.f1943c = this.f1949i;
            this.f2093a.c().z(new S2(this));
        } else {
            G(activity, F(activity), false);
            B0 b0Y = this.f2093a.y();
            b0Y.f2093a.c().z(new RunnableC0284a0(b0Y, b0Y.f2093a.a().b()));
        }
    }

    public final void C(Activity activity, Bundle bundle) {
        P2 p2;
        if (!this.f2093a.z().D() || bundle == null || (p2 = (P2) this.f1946f.get(activity)) == null) {
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putLong("id", p2.f1800c);
        bundle2.putString("name", p2.f1798a);
        bundle2.putString("referrer_name", p2.f1799b);
        bundle.putBundle("com.google.app_measurement.screen_service", bundle2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0088, code lost:
    
        if (r5.length() <= 100) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00b4, code lost:
    
        if (r6.length() <= 100) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void D(android.app.Activity r4, java.lang.String r5, java.lang.String r6) {
        /*
            Method dump skipped, instruction units count: 253
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.W2.D(android.app.Activity, java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0034, code lost:
    
        if (r2 > 100) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0066, code lost:
    
        if (r4 > 100) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void E(android.os.Bundle r13, long r14) {
        /*
            Method dump skipped, instruction units count: 288
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.W2.E(android.os.Bundle, long):void");
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC0399x1
    protected final boolean n() {
        return false;
    }

    public final P2 r() {
        return this.f1943c;
    }

    public final P2 s(boolean z2) {
        i();
        h();
        if (!z2) {
            return this.f1945e;
        }
        P2 p2 = this.f1945e;
        return p2 != null ? p2 : this.f1950j;
    }

    final String t(Class cls, String str) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName == null) {
            return "Activity";
        }
        String[] strArrSplit = canonicalName.split("\\.");
        int length = strArrSplit.length;
        String str2 = length > 0 ? strArrSplit[length - 1] : "";
        int length2 = str2.length();
        this.f2093a.z();
        if (length2 <= 100) {
            return str2;
        }
        this.f2093a.z();
        return str2.substring(0, 100);
    }

    public final void y(Activity activity, Bundle bundle) {
        Bundle bundle2;
        if (!this.f2093a.z().D() || bundle == null || (bundle2 = bundle.getBundle("com.google.app_measurement.screen_service")) == null) {
            return;
        }
        this.f1946f.put(activity, new P2(bundle2.getString("name"), bundle2.getString("referrer_name"), bundle2.getLong("id")));
    }

    public final void z(Activity activity) {
        synchronized (this.f1952l) {
            try {
                if (activity == this.f1947g) {
                    this.f1947g = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.f2093a.z().D()) {
            this.f1946f.remove(activity);
        }
    }
}
