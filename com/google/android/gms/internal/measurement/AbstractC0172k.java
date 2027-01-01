package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0172k implements r, InterfaceC0193n {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final String f1382i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected final Map f1383j = new HashMap();

    public AbstractC0172k(String str) {
        this.f1382i = str;
    }

    public abstract r a(R1 r1, List list);

    public final String b() {
        return this.f1382i;
    }

    @Override // com.google.android.gms.internal.measurement.r
    public r d() {
        return this;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractC0172k)) {
            return false;
        }
        AbstractC0172k abstractC0172k = (AbstractC0172k) obj;
        String str = this.f1382i;
        if (str != null) {
            return str.equals(abstractC0172k.f1382i);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.r
    public final Double f() {
        return Double.valueOf(Double.NaN);
    }

    @Override // com.google.android.gms.internal.measurement.r
    public final String g() {
        return this.f1382i;
    }

    @Override // com.google.android.gms.internal.measurement.r
    public final Iterator h() {
        return AbstractC0179l.b(this.f1383j);
    }

    public final int hashCode() {
        String str = this.f1382i;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0193n
    public final boolean j(String str) {
        return this.f1383j.containsKey(str);
    }

    @Override // com.google.android.gms.internal.measurement.r
    public final Boolean k() {
        return Boolean.TRUE;
    }

    @Override // com.google.android.gms.internal.measurement.r
    public final r l(String str, R1 r1, List list) {
        return "toString".equals(str) ? new C0248v(this.f1382i) : AbstractC0179l.a(this, new C0248v(str), r1, list);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0193n
    public final r p(String str) {
        return this.f1383j.containsKey(str) ? (r) this.f1383j.get(str) : r.f1470a;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0193n
    public final void r(String str, r rVar) {
        if (rVar == null) {
            this.f1383j.remove(str);
        } else {
            this.f1383j.put(str, rVar);
        }
    }
}
