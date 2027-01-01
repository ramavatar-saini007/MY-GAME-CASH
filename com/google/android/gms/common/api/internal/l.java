package com.google.android.gms.common.api.internal;

import D.C0038b;
import D.C0040d;
import G.AbstractC0065m;
import G.AbstractC0066n;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class l implements E.e.a, E.e.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final E.a.f f841b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final F.b f842c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e f843d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f846g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final F.v f847h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f848i;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ b f852m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Queue f840a = new LinkedList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set f844e = new HashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f845f = new HashMap();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List f849j = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private C0038b f850k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f851l = 0;

    public l(b bVar, E.d dVar) {
        this.f852m = bVar;
        E.a.f fVarG = dVar.g(bVar.f819p.getLooper(), this);
        this.f841b = fVarG;
        this.f842c = dVar.d();
        this.f843d = new e();
        this.f846g = dVar.f();
        if (fVarG.l()) {
            this.f847h = dVar.h(bVar.f810g, bVar.f819p);
        } else {
            this.f847h = null;
        }
    }

    static /* bridge */ /* synthetic */ void A(l lVar, m mVar) {
        if (lVar.f849j.contains(mVar) && !lVar.f848i) {
            if (lVar.f841b.c()) {
                lVar.i();
            } else {
                lVar.D();
            }
        }
    }

    static /* bridge */ /* synthetic */ void B(l lVar, m mVar) {
        C0040d[] c0040dArrG;
        if (lVar.f849j.remove(mVar)) {
            lVar.f852m.f819p.removeMessages(15, mVar);
            lVar.f852m.f819p.removeMessages(16, mVar);
            C0040d c0040d = mVar.f854b;
            ArrayList arrayList = new ArrayList(lVar.f840a.size());
            for (w wVar : lVar.f840a) {
                if ((wVar instanceof F.q) && (c0040dArrG = ((F.q) wVar).g(lVar)) != null && K.b.c(c0040dArrG, c0040d)) {
                    arrayList.add(wVar);
                }
            }
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                w wVar2 = (w) arrayList.get(i2);
                lVar.f840a.remove(wVar2);
                wVar2.b(new E.g(c0040d));
            }
        }
    }

    private final C0040d c(C0040d[] c0040dArr) {
        if (c0040dArr != null && c0040dArr.length != 0) {
            C0040d[] c0040dArrB = this.f841b.b();
            if (c0040dArrB == null) {
                c0040dArrB = new C0040d[0];
            }
            p000a.a aVar = new p000a.a(c0040dArrB.length);
            for (C0040d c0040d : c0040dArrB) {
                aVar.put(c0040d.d(), Long.valueOf(c0040d.g()));
            }
            for (C0040d c0040d2 : c0040dArr) {
                Long l2 = (Long) aVar.get(c0040d2.d());
                if (l2 == null || l2.longValue() < c0040d2.g()) {
                    return c0040d2;
                }
            }
        }
        return null;
    }

    private final void d(C0038b c0038b) {
        Iterator it = this.f844e.iterator();
        if (!it.hasNext()) {
            this.f844e.clear();
            return;
        }
        p013n.b.a(it.next());
        if (AbstractC0065m.a(c0038b, C0038b.f109m)) {
            this.f841b.d();
        }
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g(Status status) {
        AbstractC0066n.c(this.f852m.f819p);
        h(status, null, false);
    }

    private final void h(Status status, Exception exc, boolean z2) {
        AbstractC0066n.c(this.f852m.f819p);
        if ((status == null) == (exc == null)) {
            throw new IllegalArgumentException("Status XOR exception should be null");
        }
        Iterator it = this.f840a.iterator();
        while (it.hasNext()) {
            w wVar = (w) it.next();
            if (!z2 || wVar.f878a == 2) {
                if (status != null) {
                    wVar.a(status);
                } else {
                    wVar.b(exc);
                }
                it.remove();
            }
        }
    }

    private final void i() {
        ArrayList arrayList = new ArrayList(this.f840a);
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            w wVar = (w) arrayList.get(i2);
            if (!this.f841b.c()) {
                return;
            }
            if (o(wVar)) {
                this.f840a.remove(wVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j() {
        C();
        d(C0038b.f109m);
        n();
        Iterator it = this.f845f.values().iterator();
        if (it.hasNext()) {
            p013n.b.a(it.next());
            throw null;
        }
        i();
        l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k(int i2) {
        C();
        this.f848i = true;
        this.f843d.c(i2, this.f841b.e());
        b bVar = this.f852m;
        bVar.f819p.sendMessageDelayed(Message.obtain(bVar.f819p, 9, this.f842c), this.f852m.f804a);
        b bVar2 = this.f852m;
        bVar2.f819p.sendMessageDelayed(Message.obtain(bVar2.f819p, 11, this.f842c), this.f852m.f805b);
        this.f852m.f812i.c();
        Iterator it = this.f845f.values().iterator();
        if (it.hasNext()) {
            p013n.b.a(it.next());
            throw null;
        }
    }

    private final void l() {
        this.f852m.f819p.removeMessages(12, this.f842c);
        b bVar = this.f852m;
        bVar.f819p.sendMessageDelayed(bVar.f819p.obtainMessage(12, this.f842c), this.f852m.f806c);
    }

    private final void m(w wVar) {
        wVar.d(this.f843d, L());
        try {
            wVar.c(this);
        } catch (DeadObjectException unused) {
            a(1);
            this.f841b.k("DeadObjectException thrown while running ApiCallRunner.");
        }
    }

    private final void n() {
        if (this.f848i) {
            this.f852m.f819p.removeMessages(11, this.f842c);
            this.f852m.f819p.removeMessages(9, this.f842c);
            this.f848i = false;
        }
    }

    private final boolean o(w wVar) {
        if (!(wVar instanceof F.q)) {
            m(wVar);
            return true;
        }
        F.q qVar = (F.q) wVar;
        C0040d c0040dC = c(qVar.g(this));
        if (c0040dC == null) {
            m(wVar);
            return true;
        }
        Log.w("GoogleApiManager", this.f841b.getClass().getName() + " could not execute call because it requires feature (" + c0040dC.d() + ", " + c0040dC.g() + ").");
        if (!this.f852m.f820q || !qVar.f(this)) {
            qVar.b(new E.g(c0040dC));
            return true;
        }
        m mVar = new m(this.f842c, c0040dC, null);
        int iIndexOf = this.f849j.indexOf(mVar);
        if (iIndexOf >= 0) {
            m mVar2 = (m) this.f849j.get(iIndexOf);
            this.f852m.f819p.removeMessages(15, mVar2);
            b bVar = this.f852m;
            bVar.f819p.sendMessageDelayed(Message.obtain(bVar.f819p, 15, mVar2), this.f852m.f804a);
            return false;
        }
        this.f849j.add(mVar);
        b bVar2 = this.f852m;
        bVar2.f819p.sendMessageDelayed(Message.obtain(bVar2.f819p, 15, mVar), this.f852m.f804a);
        b bVar3 = this.f852m;
        bVar3.f819p.sendMessageDelayed(Message.obtain(bVar3.f819p, 16, mVar), this.f852m.f805b);
        C0038b c0038b = new C0038b(2, null);
        if (p(c0038b)) {
            return false;
        }
        this.f852m.g(c0038b, this.f846g);
        return false;
    }

    private final boolean p(C0038b c0038b) {
        synchronized (b.f802t) {
            try {
                b bVar = this.f852m;
                if (bVar.f816m == null || !bVar.f817n.contains(this.f842c)) {
                    return false;
                }
                this.f852m.f816m.s(c0038b, this.f846g);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final boolean q(boolean z2) {
        AbstractC0066n.c(this.f852m.f819p);
        if (!this.f841b.c() || this.f845f.size() != 0) {
            return false;
        }
        if (!this.f843d.e()) {
            this.f841b.k("Timing out service connection.");
            return true;
        }
        if (z2) {
            l();
        }
        return false;
    }

    public final void C() {
        AbstractC0066n.c(this.f852m.f819p);
        this.f850k = null;
    }

    public final void D() {
        AbstractC0066n.c(this.f852m.f819p);
        if (this.f841b.c() || this.f841b.a()) {
            return;
        }
        try {
            b bVar = this.f852m;
            int iB = bVar.f812i.b(bVar.f810g, this.f841b);
            if (iB == 0) {
                b bVar2 = this.f852m;
                E.a.f fVar = this.f841b;
                o oVar = new o(bVar2, fVar, this.f842c);
                if (fVar.l()) {
                    ((F.v) AbstractC0066n.i(this.f847h)).O(oVar);
                }
                try {
                    this.f841b.i(oVar);
                    return;
                } catch (SecurityException e2) {
                    G(new C0038b(10), e2);
                    return;
                }
            }
            C0038b c0038b = new C0038b(iB, null);
            Log.w("GoogleApiManager", "The service for " + this.f841b.getClass().getName() + " is not available: " + c0038b.toString());
            G(c0038b, null);
        } catch (IllegalStateException e3) {
            G(new C0038b(10), e3);
        }
    }

    public final void E(w wVar) {
        AbstractC0066n.c(this.f852m.f819p);
        if (this.f841b.c()) {
            if (o(wVar)) {
                l();
                return;
            } else {
                this.f840a.add(wVar);
                return;
            }
        }
        this.f840a.add(wVar);
        C0038b c0038b = this.f850k;
        if (c0038b == null || !c0038b.j()) {
            D();
        } else {
            G(this.f850k, null);
        }
    }

    final void F() {
        this.f851l++;
    }

    public final void G(C0038b c0038b, Exception exc) {
        AbstractC0066n.c(this.f852m.f819p);
        F.v vVar = this.f847h;
        if (vVar != null) {
            vVar.P();
        }
        C();
        this.f852m.f812i.c();
        d(c0038b);
        if ((this.f841b instanceof I.e) && c0038b.d() != 24) {
            this.f852m.f807d = true;
            b bVar = this.f852m;
            bVar.f819p.sendMessageDelayed(bVar.f819p.obtainMessage(19), 300000L);
        }
        if (c0038b.d() == 4) {
            g(b.f801s);
            return;
        }
        if (this.f840a.isEmpty()) {
            this.f850k = c0038b;
            return;
        }
        if (exc != null) {
            AbstractC0066n.c(this.f852m.f819p);
            h(null, exc, false);
            return;
        }
        if (!this.f852m.f820q) {
            g(b.h(this.f842c, c0038b));
            return;
        }
        h(b.h(this.f842c, c0038b), null, true);
        if (this.f840a.isEmpty() || p(c0038b) || this.f852m.g(c0038b, this.f846g)) {
            return;
        }
        if (c0038b.d() == 18) {
            this.f848i = true;
        }
        if (!this.f848i) {
            g(b.h(this.f842c, c0038b));
        } else {
            b bVar2 = this.f852m;
            bVar2.f819p.sendMessageDelayed(Message.obtain(bVar2.f819p, 9, this.f842c), this.f852m.f804a);
        }
    }

    public final void H(C0038b c0038b) {
        AbstractC0066n.c(this.f852m.f819p);
        E.a.f fVar = this.f841b;
        fVar.k("onSignInFailed for " + fVar.getClass().getName() + " with " + String.valueOf(c0038b));
        G(c0038b, null);
    }

    public final void I() {
        AbstractC0066n.c(this.f852m.f819p);
        if (this.f848i) {
            D();
        }
    }

    public final void J() {
        AbstractC0066n.c(this.f852m.f819p);
        g(b.f800r);
        this.f843d.d();
        for (F.f fVar : (F.f[]) this.f845f.keySet().toArray(new F.f[0])) {
            E(new v(null, new a0.j()));
        }
        d(new C0038b(4));
        if (this.f841b.c()) {
            this.f841b.h(new k(this));
        }
    }

    public final void K() {
        AbstractC0066n.c(this.f852m.f819p);
        if (this.f848i) {
            n();
            b bVar = this.f852m;
            g(bVar.f811h.g(bVar.f810g) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.") : new Status(22, "API failed to connect while resuming due to an unknown error."));
            this.f841b.k("Timing out connection while resuming.");
        }
    }

    public final boolean L() {
        return this.f841b.l();
    }

    @Override // F.c
    public final void a(int i2) {
        if (Looper.myLooper() == this.f852m.f819p.getLooper()) {
            k(i2);
        } else {
            this.f852m.f819p.post(new i(this, i2));
        }
    }

    public final boolean b() {
        return q(true);
    }

    @Override // F.h
    public final void e(C0038b c0038b) {
        G(c0038b, null);
    }

    @Override // F.c
    public final void f(Bundle bundle) {
        if (Looper.myLooper() == this.f852m.f819p.getLooper()) {
            j();
        } else {
            this.f852m.f819p.post(new h(this));
        }
    }

    public final int r() {
        return this.f846g;
    }

    final int s() {
        return this.f851l;
    }

    public final E.a.f u() {
        return this.f841b;
    }

    public final Map w() {
        return this.f845f;
    }
}
