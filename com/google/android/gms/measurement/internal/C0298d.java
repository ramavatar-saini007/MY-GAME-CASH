package com.google.android.gms.measurement.internal;

import G.AbstractC0066n;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0298d extends H.a {
    public static final Parcelable.Creator<C0298d> CREATOR = new C0303e();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f2075i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f2076j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public e4 f2077k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f2078l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f2079m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f2080n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C0387v f2081o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f2082p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public C0387v f2083q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final long f2084r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final C0387v f2085s;

    C0298d(C0298d c0298d) {
        AbstractC0066n.i(c0298d);
        this.f2075i = c0298d.f2075i;
        this.f2076j = c0298d.f2076j;
        this.f2077k = c0298d.f2077k;
        this.f2078l = c0298d.f2078l;
        this.f2079m = c0298d.f2079m;
        this.f2080n = c0298d.f2080n;
        this.f2081o = c0298d.f2081o;
        this.f2082p = c0298d.f2082p;
        this.f2083q = c0298d.f2083q;
        this.f2084r = c0298d.f2084r;
        this.f2085s = c0298d.f2085s;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iA = H.c.a(parcel);
        H.c.n(parcel, 2, this.f2075i, false);
        H.c.n(parcel, 3, this.f2076j, false);
        H.c.m(parcel, 4, this.f2077k, i2, false);
        H.c.k(parcel, 5, this.f2078l);
        H.c.c(parcel, 6, this.f2079m);
        H.c.n(parcel, 7, this.f2080n, false);
        H.c.m(parcel, 8, this.f2081o, i2, false);
        H.c.k(parcel, 9, this.f2082p);
        H.c.m(parcel, 10, this.f2083q, i2, false);
        H.c.k(parcel, 11, this.f2084r);
        H.c.m(parcel, 12, this.f2085s, i2, false);
        H.c.b(parcel, iA);
    }

    C0298d(String str, String str2, e4 e4Var, long j2, boolean z2, String str3, C0387v c0387v, long j3, C0387v c0387v2, long j4, C0387v c0387v3) {
        this.f2075i = str;
        this.f2076j = str2;
        this.f2077k = e4Var;
        this.f2078l = j2;
        this.f2079m = z2;
        this.f2080n = str3;
        this.f2081o = c0387v;
        this.f2082p = j3;
        this.f2083q = c0387v2;
        this.f2084r = j4;
        this.f2085s = c0387v3;
    }
}
