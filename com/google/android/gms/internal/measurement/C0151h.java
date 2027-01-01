package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0151h implements r {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final r f1368i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f1369j;

    public C0151h(String str) {
        this.f1368i = r.f1470a;
        this.f1369j = str;
    }

    public final r a() {
        return this.f1368i;
    }

    public final String b() {
        return this.f1369j;
    }

    @Override // com.google.android.gms.internal.measurement.r
    public final r d() {
        return new C0151h(this.f1369j, this.f1368i.d());
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0151h)) {
            return false;
        }
        C0151h c0151h = (C0151h) obj;
        return this.f1369j.equals(c0151h.f1369j) && this.f1368i.equals(c0151h.f1368i);
    }

    @Override // com.google.android.gms.internal.measurement.r
    public final Double f() {
        throw new IllegalStateException("Control is not a double");
    }

    @Override // com.google.android.gms.internal.measurement.r
    public final String g() {
        throw new IllegalStateException("Control is not a String");
    }

    @Override // com.google.android.gms.internal.measurement.r
    public final Iterator h() {
        return null;
    }

    public final int hashCode() {
        return (this.f1369j.hashCode() * 31) + this.f1368i.hashCode();
    }

    @Override // com.google.android.gms.internal.measurement.r
    public final Boolean k() {
        throw new IllegalStateException("Control is not a boolean");
    }

    @Override // com.google.android.gms.internal.measurement.r
    public final r l(String str, R1 r1, List list) {
        throw new IllegalStateException("Control does not have functions");
    }

    public C0151h(String str, r rVar) {
        this.f1368i = rVar;
        this.f1369j = str;
    }
}
