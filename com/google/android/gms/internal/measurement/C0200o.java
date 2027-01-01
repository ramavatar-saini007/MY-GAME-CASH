package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0200o implements r, InterfaceC0193n {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final Map f1400i = new HashMap();

    public final List a() {
        return new ArrayList(this.f1400i.keySet());
    }

    @Override // com.google.android.gms.internal.measurement.r
    public final r d() {
        C0200o c0200o = new C0200o();
        for (Map.Entry entry : this.f1400i.entrySet()) {
            if (entry.getValue() instanceof InterfaceC0193n) {
                c0200o.f1400i.put((String) entry.getKey(), (r) entry.getValue());
            } else {
                c0200o.f1400i.put((String) entry.getKey(), ((r) entry.getValue()).d());
            }
        }
        return c0200o;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0200o) {
            return this.f1400i.equals(((C0200o) obj).f1400i);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.r
    public final Double f() {
        return Double.valueOf(Double.NaN);
    }

    @Override // com.google.android.gms.internal.measurement.r
    public final String g() {
        return "[object Object]";
    }

    @Override // com.google.android.gms.internal.measurement.r
    public final Iterator h() {
        return AbstractC0179l.b(this.f1400i);
    }

    public final int hashCode() {
        return this.f1400i.hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0193n
    public final boolean j(String str) {
        return this.f1400i.containsKey(str);
    }

    @Override // com.google.android.gms.internal.measurement.r
    public final Boolean k() {
        return Boolean.TRUE;
    }

    @Override // com.google.android.gms.internal.measurement.r
    public r l(String str, R1 r1, List list) {
        return "toString".equals(str) ? new C0248v(toString()) : AbstractC0179l.a(this, new C0248v(str), r1, list);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0193n
    public final r p(String str) {
        return this.f1400i.containsKey(str) ? (r) this.f1400i.get(str) : r.f1470a;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0193n
    public final void r(String str, r rVar) {
        if (rVar == null) {
            this.f1400i.remove(str);
        } else {
            this.f1400i.put(str, rVar);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{");
        if (!this.f1400i.isEmpty()) {
            for (String str : this.f1400i.keySet()) {
                sb.append(String.format("%s: %s,", str, this.f1400i.get(str)));
            }
            sb.deleteCharAt(sb.lastIndexOf(","));
        }
        sb.append("}");
        return sb.toString();
    }
}
