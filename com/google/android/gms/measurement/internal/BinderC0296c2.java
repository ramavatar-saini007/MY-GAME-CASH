package com.google.android.gms.measurement.internal;

import D.AbstractC0050n;
import D.C0051o;
import G.AbstractC0066n;
import W.AbstractBinderC0082e;
import android.content.ContentValues;
import android.database.sqlite.SQLiteException;
import android.os.Binder;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.C0105b;
import com.google.android.gms.internal.measurement.C0138f0;
import com.google.android.gms.internal.measurement.C0277z0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.c2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC0296c2 extends AbstractBinderC0082e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b4 f2069a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Boolean f2070b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f2071c;

    public BinderC0296c2(b4 b4Var, String str) {
        AbstractC0066n.i(b4Var);
        this.f2069a = b4Var;
        this.f2071c = null;
    }

    private final void P(o4 o4Var, boolean z2) {
        AbstractC0066n.i(o4Var);
        AbstractC0066n.e(o4Var.f2306i);
        Q(o4Var.f2306i, false);
        this.f2069a.h0().L(o4Var.f2307j, o4Var.f2322y);
    }

    private final void Q(String str, boolean z2) {
        if (TextUtils.isEmpty(str)) {
            this.f2069a.f().r().a("Measurement Service called without app package");
            throw new SecurityException("Measurement Service called without app package");
        }
        if (z2) {
            try {
                if (this.f2070b == null) {
                    this.f2070b = Boolean.valueOf("com.google.android.gms".equals(this.f2071c) || K.n.a(this.f2069a.d(), Binder.getCallingUid()) || C0051o.a(this.f2069a.d()).c(Binder.getCallingUid()));
                }
                if (this.f2070b.booleanValue()) {
                    return;
                }
            } catch (SecurityException e2) {
                this.f2069a.f().r().b("Measurement Service called with invalid calling package. appId", C0315g1.z(str));
                throw e2;
            }
        }
        if (this.f2071c == null && AbstractC0050n.i(this.f2069a.d(), Binder.getCallingUid(), str)) {
            this.f2071c = str;
        }
        if (str.equals(this.f2071c)) {
        } else {
            throw new SecurityException(String.format("Unknown calling package name '%s'.", str));
        }
    }

    private final void e(C0387v c0387v, o4 o4Var) {
        this.f2069a.b();
        this.f2069a.j(c0387v, o4Var);
    }

    @Override // W.f
    public final void A(o4 o4Var) {
        AbstractC0066n.e(o4Var.f2306i);
        AbstractC0066n.i(o4Var.f2303D);
        U1 u1 = new U1(this, o4Var);
        AbstractC0066n.i(u1);
        if (this.f2069a.c().C()) {
            u1.run();
        } else {
            this.f2069a.c().A(u1);
        }
    }

    @Override // W.f
    public final List D(String str, String str2, boolean z2, o4 o4Var) {
        P(o4Var, false);
        String str3 = o4Var.f2306i;
        AbstractC0066n.i(str3);
        try {
            List<g4> list = (List) this.f2069a.c().s(new O1(this, str3, str, str2)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (g4 g4Var : list) {
                if (z2 || !j4.W(g4Var.f2136c)) {
                    arrayList.add(new e4(g4Var));
                }
            }
            return arrayList;
        } catch (InterruptedException e2) {
            e = e2;
            this.f2069a.f().r().c("Failed to query user properties. appId", C0315g1.z(o4Var.f2306i), e);
            return Collections.emptyList();
        } catch (ExecutionException e3) {
            e = e3;
            this.f2069a.f().r().c("Failed to query user properties. appId", C0315g1.z(o4Var.f2306i), e);
            return Collections.emptyList();
        }
    }

    @Override // W.f
    public final String E(o4 o4Var) {
        P(o4Var, false);
        return this.f2069a.j0(o4Var);
    }

    @Override // W.f
    public final void F(C0387v c0387v, o4 o4Var) {
        AbstractC0066n.i(c0387v);
        P(o4Var, false);
        O(new V1(this, c0387v, o4Var));
    }

    @Override // W.f
    public final void H(o4 o4Var) {
        P(o4Var, false);
        O(new RunnableC0286a2(this, o4Var));
    }

    @Override // W.f
    public final List I(String str, String str2, o4 o4Var) {
        P(o4Var, false);
        String str3 = o4Var.f2306i;
        AbstractC0066n.i(str3);
        try {
            return (List) this.f2069a.c().s(new Q1(this, str3, str, str2)).get();
        } catch (InterruptedException | ExecutionException e2) {
            this.f2069a.f().r().b("Failed to get conditional user properties", e2);
            return Collections.emptyList();
        }
    }

    @Override // W.f
    public final List K(String str, String str2, String str3) {
        Q(str, true);
        try {
            return (List) this.f2069a.c().s(new R1(this, str, str2, str3)).get();
        } catch (InterruptedException | ExecutionException e2) {
            this.f2069a.f().r().b("Failed to get conditional user properties as", e2);
            return Collections.emptyList();
        }
    }

    final void M(C0387v c0387v, o4 o4Var) {
        if (!this.f2069a.a0().C(o4Var.f2306i)) {
            e(c0387v, o4Var);
            return;
        }
        this.f2069a.f().v().b("EES config found for", o4Var.f2306i);
        E1 e1A0 = this.f2069a.a0();
        String str = o4Var.f2306i;
        C0138f0 c0138f0 = TextUtils.isEmpty(str) ? null : (C0138f0) e1A0.f1627j.c(str);
        if (c0138f0 == null) {
            this.f2069a.f().v().b("EES not loaded for", o4Var.f2306i);
            e(c0387v, o4Var);
            return;
        }
        try {
            Map mapI = this.f2069a.g0().I(c0387v.f2459j.h(), true);
            String strA = W.q.a(c0387v.f2458i);
            if (strA == null) {
                strA = c0387v.f2458i;
            }
            if (c0138f0.e(new C0105b(strA, c0387v.f2461l, mapI))) {
                if (c0138f0.g()) {
                    this.f2069a.f().v().b("EES edited event", c0387v.f2458i);
                    e(this.f2069a.g0().A(c0138f0.a().b()), o4Var);
                } else {
                    e(c0387v, o4Var);
                }
                if (c0138f0.f()) {
                    for (C0105b c0105b : c0138f0.a().c()) {
                        this.f2069a.f().v().b("EES logging created event", c0105b.d());
                        e(this.f2069a.g0().A(c0105b), o4Var);
                    }
                    return;
                }
                return;
            }
        } catch (C0277z0 unused) {
            this.f2069a.f().r().c("EES error. appId, eventName", o4Var.f2307j, c0387v.f2458i);
        }
        this.f2069a.f().v().b("EES was not applied to event", c0387v.f2458i);
        e(c0387v, o4Var);
    }

    final /* synthetic */ void N(String str, Bundle bundle) {
        C0338l c0338lW = this.f2069a.W();
        c0338lW.h();
        c0338lW.i();
        byte[] bArrJ = c0338lW.f1818b.g0().B(new C0363q(c0338lW.f2093a, "", str, "dep", 0L, 0L, bundle)).j();
        c0338lW.f2093a.f().v().c("Saving default event parameters, appId, data size", c0338lW.f2093a.D().d(str), Integer.valueOf(bArrJ.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("parameters", bArrJ);
        try {
            if (c0338lW.P().insertWithOnConflict("default_event_params", null, contentValues, 5) == -1) {
                c0338lW.f2093a.f().r().b("Failed to insert default event parameters (got -1). appId", C0315g1.z(str));
            }
        } catch (SQLiteException e2) {
            c0338lW.f2093a.f().r().c("Error storing default event parameters. appId", C0315g1.z(str), e2);
        }
    }

    final void O(Runnable runnable) {
        AbstractC0066n.i(runnable);
        if (this.f2069a.c().C()) {
            runnable.run();
        } else {
            this.f2069a.c().z(runnable);
        }
    }

    final C0387v f(C0387v c0387v, o4 o4Var) {
        C0377t c0377t;
        if ("_cmp".equals(c0387v.f2458i) && (c0377t = c0387v.f2459j) != null && c0377t.d() != 0) {
            String strP = c0387v.f2459j.p("_cis");
            if ("referrer broadcast".equals(strP) || "referrer API".equals(strP)) {
                this.f2069a.f().u().b("Event has been filtered ", c0387v.toString());
                return new C0387v("_cmpx", c0387v.f2459j, c0387v.f2460k, c0387v.f2461l);
            }
        }
        return c0387v;
    }

    @Override // W.f
    public final void h(o4 o4Var) {
        AbstractC0066n.e(o4Var.f2306i);
        Q(o4Var.f2306i, false);
        O(new S1(this, o4Var));
    }

    @Override // W.f
    public final void j(long j2, String str, String str2, String str3) {
        O(new RunnableC0291b2(this, str2, str3, str, j2));
    }

    @Override // W.f
    public final void m(C0387v c0387v, String str, String str2) {
        AbstractC0066n.i(c0387v);
        AbstractC0066n.e(str);
        Q(str, true);
        O(new W1(this, c0387v, str));
    }

    @Override // W.f
    public final void n(o4 o4Var) {
        P(o4Var, false);
        O(new T1(this, o4Var));
    }

    @Override // W.f
    public final void o(e4 e4Var, o4 o4Var) {
        AbstractC0066n.i(e4Var);
        P(o4Var, false);
        O(new Y1(this, e4Var, o4Var));
    }

    @Override // W.f
    public final void q(C0298d c0298d, o4 o4Var) {
        AbstractC0066n.i(c0298d);
        AbstractC0066n.i(c0298d.f2077k);
        P(o4Var, false);
        C0298d c0298d2 = new C0298d(c0298d);
        c0298d2.f2075i = o4Var.f2306i;
        O(new M1(this, c0298d2, o4Var));
    }

    @Override // W.f
    public final void r(final Bundle bundle, o4 o4Var) {
        P(o4Var, false);
        final String str = o4Var.f2306i;
        AbstractC0066n.i(str);
        O(new Runnable() { // from class: com.google.android.gms.measurement.internal.L1
            @Override // java.lang.Runnable
            public final void run() {
                this.f1760i.N(str, bundle);
            }
        });
    }

    @Override // W.f
    public final List s(String str, String str2, String str3, boolean z2) {
        Q(str, true);
        try {
            List<g4> list = (List) this.f2069a.c().s(new P1(this, str, str2, str3)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (g4 g4Var : list) {
                if (z2 || !j4.W(g4Var.f2136c)) {
                    arrayList.add(new e4(g4Var));
                }
            }
            return arrayList;
        } catch (InterruptedException e2) {
            e = e2;
            this.f2069a.f().r().c("Failed to get user properties as. appId", C0315g1.z(str), e);
            return Collections.emptyList();
        } catch (ExecutionException e3) {
            e = e3;
            this.f2069a.f().r().c("Failed to get user properties as. appId", C0315g1.z(str), e);
            return Collections.emptyList();
        }
    }

    @Override // W.f
    public final void u(C0298d c0298d) {
        AbstractC0066n.i(c0298d);
        AbstractC0066n.i(c0298d.f2077k);
        AbstractC0066n.e(c0298d.f2075i);
        Q(c0298d.f2075i, true);
        O(new N1(this, new C0298d(c0298d)));
    }

    @Override // W.f
    public final List x(o4 o4Var, boolean z2) {
        P(o4Var, false);
        String str = o4Var.f2306i;
        AbstractC0066n.i(str);
        try {
            List<g4> list = (List) this.f2069a.c().s(new Z1(this, str)).get();
            ArrayList arrayList = new ArrayList(list.size());
            for (g4 g4Var : list) {
                if (z2 || !j4.W(g4Var.f2136c)) {
                    arrayList.add(new e4(g4Var));
                }
            }
            return arrayList;
        } catch (InterruptedException e2) {
            e = e2;
            this.f2069a.f().r().c("Failed to get user properties. appId", C0315g1.z(o4Var.f2306i), e);
            return null;
        } catch (ExecutionException e3) {
            e = e3;
            this.f2069a.f().r().c("Failed to get user properties. appId", C0315g1.z(o4Var.f2306i), e);
            return null;
        }
    }

    @Override // W.f
    public final byte[] y(C0387v c0387v, String str) {
        AbstractC0066n.e(str);
        AbstractC0066n.i(c0387v);
        Q(str, true);
        this.f2069a.f().q().b("Log and bundle. event", this.f2069a.X().d(c0387v.f2458i));
        long jC = this.f2069a.a().c() / 1000000;
        try {
            byte[] bArr = (byte[]) this.f2069a.c().t(new X1(this, c0387v, str)).get();
            if (bArr == null) {
                this.f2069a.f().r().b("Log and bundle returned null. appId", C0315g1.z(str));
                bArr = new byte[0];
            }
            this.f2069a.f().q().d("Log and bundle processed. event, size, time_ms", this.f2069a.X().d(c0387v.f2458i), Integer.valueOf(bArr.length), Long.valueOf((this.f2069a.a().c() / 1000000) - jC));
            return bArr;
        } catch (InterruptedException e2) {
            e = e2;
            this.f2069a.f().r().d("Failed to log and bundle. appId, event, error", C0315g1.z(str), this.f2069a.X().d(c0387v.f2458i), e);
            return null;
        } catch (ExecutionException e3) {
            e = e3;
            this.f2069a.f().r().d("Failed to log and bundle. appId, event, error", C0315g1.z(str), this.f2069a.X().d(c0387v.f2458i), e);
            return null;
        }
    }
}
