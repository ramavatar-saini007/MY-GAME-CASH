package com.google.android.gms.measurement.internal;

import G.AbstractC0066n;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.os.RemoteException;
import android.util.Pair;
import com.google.android.gms.internal.measurement.InterfaceC0180l0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.w3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0396w3 extends AbstractC0399x1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ServiceConnectionC0391v3 f2479c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private W.f f2480d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile Boolean f2481e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AbstractC0353o f2482f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final N3 f2483g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List f2484h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AbstractC0353o f2485i;

    protected C0396w3(K1 k1) {
        super(k1);
        this.f2484h = new ArrayList();
        this.f2483g = new N3(k1.a());
        this.f2479c = new ServiceConnectionC0391v3(this);
        this.f2482f = new C0312f3(this, k1);
        this.f2485i = new C0322h3(this, k1);
    }

    private final o4 C(boolean z2) {
        Pair pairA;
        this.f2093a.e();
        X0 x0B = this.f2093a.B();
        String str = null;
        if (z2) {
            C0315g1 c0315g1F = this.f2093a.f();
            if (c0315g1F.f2093a.F().f2417d != null && (pairA = c0315g1F.f2093a.F().f2417d.a()) != null && pairA != C0379t1.f2415y) {
                str = String.valueOf(pairA.second) + ":" + ((String) pairA.first);
            }
        }
        return x0B.q(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void D() {
        h();
        this.f2093a.f().v().b("Processing queued up service tasks", Integer.valueOf(this.f2484h.size()));
        Iterator it = this.f2484h.iterator();
        while (it.hasNext()) {
            try {
                ((Runnable) it.next()).run();
            } catch (RuntimeException e2) {
                this.f2093a.f().r().b("Task exception while flushing queue", e2);
            }
        }
        this.f2484h.clear();
        this.f2485i.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void E() {
        h();
        this.f2483g.b();
        AbstractC0353o abstractC0353o = this.f2482f;
        this.f2093a.z();
        abstractC0353o.d(((Long) V0.f1869K.a(null)).longValue());
    }

    private final void F(Runnable runnable) {
        h();
        if (z()) {
            runnable.run();
            return;
        }
        int size = this.f2484h.size();
        this.f2093a.z();
        if (size >= 1000) {
            this.f2093a.f().r().a("Discarding data. Max runnable queue size reached");
            return;
        }
        this.f2484h.add(runnable);
        this.f2485i.d(60000L);
        P();
    }

    private final boolean G() {
        this.f2093a.e();
        return true;
    }

    static /* bridge */ /* synthetic */ void M(C0396w3 c0396w3, ComponentName componentName) {
        c0396w3.h();
        if (c0396w3.f2480d != null) {
            c0396w3.f2480d = null;
            c0396w3.f2093a.f().v().b("Disconnected from device MeasurementService", componentName);
            c0396w3.h();
            c0396w3.P();
        }
    }

    final boolean A() {
        h();
        i();
        return !B() || this.f2093a.N().o0() >= ((Integer) V0.f1900h0.a(null)).intValue();
    }

    final boolean B() {
        h();
        i();
        if (this.f2481e == null) {
            h();
            i();
            C0379t1 c0379t1F = this.f2093a.F();
            c0379t1F.h();
            boolean z2 = false;
            Boolean boolValueOf = !c0379t1F.o().contains("use_service") ? null : Boolean.valueOf(c0379t1F.o().getBoolean("use_service", false));
            boolean z3 = true;
            if (boolValueOf == null || !boolValueOf.booleanValue()) {
                this.f2093a.e();
                if (this.f2093a.B().o() == 1) {
                    z2 = true;
                } else {
                    this.f2093a.f().v().a("Checking service availability");
                    int iP0 = this.f2093a.N().p0(12451000);
                    if (iP0 == 0) {
                        this.f2093a.f().v().a("Service available");
                    } else if (iP0 != 1) {
                        if (iP0 == 2) {
                            this.f2093a.f().q().a("Service container out of date");
                            if (this.f2093a.N().o0() >= 17443) {
                                z2 = boolValueOf == null;
                            }
                        } else if (iP0 == 3) {
                            this.f2093a.f().w().a("Service disabled");
                        } else if (iP0 == 9) {
                            this.f2093a.f().w().a("Service invalid");
                        } else if (iP0 != 18) {
                            this.f2093a.f().w().b("Unexpected service status", Integer.valueOf(iP0));
                        } else {
                            this.f2093a.f().w().a("Service updating");
                        }
                        z3 = false;
                    } else {
                        this.f2093a.f().v().a("Service missing");
                    }
                    z2 = true;
                }
                if (!z2 && this.f2093a.z().G()) {
                    this.f2093a.f().r().a("No way to upload. Consider using the full version of Analytics");
                } else if (z3) {
                    C0379t1 c0379t1F2 = this.f2093a.F();
                    c0379t1F2.h();
                    SharedPreferences.Editor editorEdit = c0379t1F2.o().edit();
                    editorEdit.putBoolean("use_service", z2);
                    editorEdit.apply();
                }
                z3 = z2;
            }
            this.f2481e = Boolean.valueOf(z3);
        }
        return this.f2481e.booleanValue();
    }

    final Boolean J() {
        return this.f2481e;
    }

    protected final void O() {
        h();
        i();
        o4 o4VarC = C(true);
        this.f2093a.C().r();
        F(new RunnableC0297c3(this, o4VarC));
    }

    final void P() {
        h();
        i();
        if (z()) {
            return;
        }
        if (B()) {
            this.f2479c.d();
            return;
        }
        if (this.f2093a.z().G()) {
            return;
        }
        this.f2093a.e();
        List<ResolveInfo> listQueryIntentServices = this.f2093a.d().getPackageManager().queryIntentServices(new Intent().setClassName(this.f2093a.d(), "com.google.android.gms.measurement.AppMeasurementService"), 65536);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
            this.f2093a.f().r().a("Unable to use remote or local measurement implementation. Please register the AppMeasurementService service in the app manifest");
            return;
        }
        Intent intent = new Intent("com.google.android.gms.measurement.START");
        Context contextD = this.f2093a.d();
        this.f2093a.e();
        intent.setComponent(new ComponentName(contextD, "com.google.android.gms.measurement.AppMeasurementService"));
        this.f2479c.c(intent);
    }

    public final void Q() {
        h();
        i();
        this.f2479c.g();
        try {
            J.b.b().c(this.f2093a.d(), this.f2479c);
        } catch (IllegalArgumentException | IllegalStateException unused) {
        }
        this.f2480d = null;
    }

    public final void R(InterfaceC0180l0 interfaceC0180l0) {
        h();
        i();
        F(new RunnableC0292b3(this, C(false), interfaceC0180l0));
    }

    public final void S(AtomicReference atomicReference) {
        h();
        i();
        F(new RunnableC0287a3(this, atomicReference, C(false)));
    }

    protected final void T(InterfaceC0180l0 interfaceC0180l0, String str, String str2) {
        h();
        i();
        F(new RunnableC0357o3(this, str, str2, C(false), interfaceC0180l0));
    }

    protected final void U(AtomicReference atomicReference, String str, String str2, String str3) {
        h();
        i();
        F(new RunnableC0352n3(this, atomicReference, null, str2, str3, C(false)));
    }

    protected final void V(InterfaceC0180l0 interfaceC0180l0, String str, String str2, boolean z2) {
        h();
        i();
        F(new X2(this, str, str2, C(false), z2, interfaceC0180l0));
    }

    protected final void W(AtomicReference atomicReference, String str, String str2, String str3, boolean z2) {
        h();
        i();
        F(new RunnableC0362p3(this, atomicReference, null, str2, str3, C(false), z2));
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC0399x1
    protected final boolean n() {
        return false;
    }

    protected final void o(C0387v c0387v, String str) {
        AbstractC0066n.i(c0387v);
        h();
        i();
        G();
        F(new RunnableC0342l3(this, true, C(true), this.f2093a.C().v(c0387v), c0387v, str));
    }

    public final void p(InterfaceC0180l0 interfaceC0180l0, C0387v c0387v, String str) {
        h();
        i();
        if (this.f2093a.N().p0(12451000) == 0) {
            F(new RunnableC0317g3(this, c0387v, str, interfaceC0180l0));
        } else {
            this.f2093a.f().w().a("Not bundling data. Service unavailable or out of date");
            this.f2093a.N().G(interfaceC0180l0, new byte[0]);
        }
    }

    protected final void q() {
        h();
        i();
        o4 o4VarC = C(false);
        G();
        this.f2093a.C().q();
        F(new Z2(this, o4VarC));
    }

    final void r(W.f fVar, H.a aVar, o4 o4Var) {
        int size;
        h();
        i();
        G();
        this.f2093a.z();
        int i2 = 0;
        int i3 = 100;
        while (i2 < 1001 && i3 == 100) {
            ArrayList arrayList = new ArrayList();
            List listP = this.f2093a.C().p(100);
            if (listP != null) {
                arrayList.addAll(listP);
                size = listP.size();
            } else {
                size = 0;
            }
            if (aVar != null && size < 100) {
                arrayList.add(aVar);
            }
            int size2 = arrayList.size();
            for (int i4 = 0; i4 < size2; i4++) {
                H.a aVar2 = (H.a) arrayList.get(i4);
                if (aVar2 instanceof C0387v) {
                    try {
                        fVar.F((C0387v) aVar2, o4Var);
                    } catch (RemoteException e2) {
                        this.f2093a.f().r().b("Failed to send event to the service", e2);
                    }
                } else if (aVar2 instanceof e4) {
                    try {
                        fVar.o((e4) aVar2, o4Var);
                    } catch (RemoteException e3) {
                        this.f2093a.f().r().b("Failed to send user property to the service", e3);
                    }
                } else if (aVar2 instanceof C0298d) {
                    try {
                        fVar.q((C0298d) aVar2, o4Var);
                    } catch (RemoteException e4) {
                        this.f2093a.f().r().b("Failed to send conditional user property to the service", e4);
                    }
                } else {
                    this.f2093a.f().r().a("Discarding data. Unrecognized parcel type.");
                }
            }
            i2++;
            i3 = size;
        }
    }

    protected final void s(C0298d c0298d) {
        AbstractC0066n.i(c0298d);
        h();
        i();
        this.f2093a.e();
        F(new RunnableC0347m3(this, true, C(true), this.f2093a.C().u(c0298d), new C0298d(c0298d), c0298d));
    }

    protected final void t(boolean z2) {
        h();
        i();
        if (z2) {
            G();
            this.f2093a.C().q();
        }
        if (A()) {
            F(new RunnableC0337k3(this, C(false)));
        }
    }

    protected final void u(P2 p2) {
        h();
        i();
        F(new RunnableC0302d3(this, p2));
    }

    public final void v(Bundle bundle) {
        h();
        i();
        F(new RunnableC0307e3(this, C(false), bundle));
    }

    protected final void w() {
        h();
        i();
        F(new RunnableC0327i3(this, C(true)));
    }

    protected final void x(W.f fVar) {
        h();
        AbstractC0066n.i(fVar);
        this.f2480d = fVar;
        E();
        D();
    }

    protected final void y(e4 e4Var) {
        h();
        i();
        G();
        F(new Y2(this, C(true), this.f2093a.C().w(e4Var), e4Var));
    }

    public final boolean z() {
        h();
        i();
        return this.f2480d != null;
    }
}
