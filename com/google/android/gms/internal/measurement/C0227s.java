package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0227s implements r {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f1483i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final ArrayList f1484j;

    public C0227s(String str, List list) {
        this.f1483i = str;
        ArrayList arrayList = new ArrayList();
        this.f1484j = arrayList;
        arrayList.addAll(list);
    }

    public final String a() {
        return this.f1483i;
    }

    public final ArrayList b() {
        return this.f1484j;
    }

    @Override // com.google.android.gms.internal.measurement.r
    public final r d() {
        return this;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0227s)) {
            return false;
        }
        C0227s c0227s = (C0227s) obj;
        String str = this.f1483i;
        if (str == null ? c0227s.f1483i == null : str.equals(c0227s.f1483i)) {
            return this.f1484j.equals(c0227s.f1484j);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.r
    public final Double f() {
        throw new IllegalStateException("Statement cannot be cast as Double");
    }

    @Override // com.google.android.gms.internal.measurement.r
    public final String g() {
        throw new IllegalStateException("Statement cannot be cast as String");
    }

    @Override // com.google.android.gms.internal.measurement.r
    public final Iterator h() {
        return null;
    }

    public final int hashCode() {
        String str = this.f1483i;
        return ((str != null ? str.hashCode() : 0) * 31) + this.f1484j.hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.r
    public final Boolean k() {
        throw new IllegalStateException("Statement cannot be cast as Boolean");
    }

    @Override // com.google.android.gms.internal.measurement.r
    public final r l(String str, R1 r1, List list) {
        throw new IllegalStateException("Statement is not an evaluated entity");
    }
}
