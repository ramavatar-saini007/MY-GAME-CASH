package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class R1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final R1 f1201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final C0276z f1202b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Map f1203c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Map f1204d = new HashMap();

    public R1(R1 r1, C0276z c0276z) {
        this.f1201a = r1;
        this.f1202b = c0276z;
    }

    public final R1 a() {
        return new R1(this, this.f1202b);
    }

    public final r b(r rVar) {
        return this.f1202b.a(this, rVar);
    }

    public final r c(C0137f c0137f) {
        r rVarA = r.f1470a;
        Iterator itW = c0137f.w();
        while (itW.hasNext()) {
            rVarA = this.f1202b.a(this, c0137f.u(((Integer) itW.next()).intValue()));
            if (rVarA instanceof C0151h) {
                break;
            }
        }
        return rVarA;
    }

    public final r d(String str) {
        if (this.f1203c.containsKey(str)) {
            return (r) this.f1203c.get(str);
        }
        R1 r1 = this.f1201a;
        if (r1 != null) {
            return r1.d(str);
        }
        throw new IllegalArgumentException(String.format("%s is not defined", str));
    }

    public final void e(String str, r rVar) {
        if (this.f1204d.containsKey(str)) {
            return;
        }
        if (rVar == null) {
            this.f1203c.remove(str);
        } else {
            this.f1203c.put(str, rVar);
        }
    }

    public final void f(String str, r rVar) {
        e(str, rVar);
        this.f1204d.put(str, Boolean.TRUE);
    }

    public final void g(String str, r rVar) {
        R1 r1;
        if (!this.f1203c.containsKey(str) && (r1 = this.f1201a) != null && r1.h(str)) {
            this.f1201a.g(str, rVar);
        } else {
            if (this.f1204d.containsKey(str)) {
                return;
            }
            if (rVar == null) {
                this.f1203c.remove(str);
            } else {
                this.f1203c.put(str, rVar);
            }
        }
    }

    public final boolean h(String str) {
        if (this.f1203c.containsKey(str)) {
            return true;
        }
        R1 r1 = this.f1201a;
        if (r1 != null) {
            return r1.h(str);
        }
        return false;
    }
}
