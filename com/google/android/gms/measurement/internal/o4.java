package com.google.android.gms.measurement.internal;

import G.AbstractC0066n;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class o4 extends H.a {
    public static final Parcelable.Creator<o4> CREATOR = new p4();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final long f2300A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final List f2301B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final String f2302C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final String f2303D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final String f2304E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final String f2305F;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f2306i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f2307j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f2308k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f2309l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final long f2310m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final long f2311n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final String f2312o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f2313p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f2314q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final long f2315r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final String f2316s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final long f2317t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final long f2318u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final int f2319v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final boolean f2320w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final boolean f2321x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final String f2322y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final Boolean f2323z;

    o4(String str, String str2, String str3, long j2, String str4, long j3, long j4, String str5, boolean z2, boolean z3, String str6, long j5, long j6, int i2, boolean z4, boolean z5, String str7, Boolean bool, long j7, List list, String str8, String str9, String str10, String str11) {
        AbstractC0066n.e(str);
        this.f2306i = str;
        this.f2307j = true != TextUtils.isEmpty(str2) ? str2 : null;
        this.f2308k = str3;
        this.f2315r = j2;
        this.f2309l = str4;
        this.f2310m = j3;
        this.f2311n = j4;
        this.f2312o = str5;
        this.f2313p = z2;
        this.f2314q = z3;
        this.f2316s = str6;
        this.f2317t = 0L;
        this.f2318u = j6;
        this.f2319v = i2;
        this.f2320w = z4;
        this.f2321x = z5;
        this.f2322y = str7;
        this.f2323z = bool;
        this.f2300A = j7;
        this.f2301B = list;
        this.f2302C = null;
        this.f2303D = str9;
        this.f2304E = str10;
        this.f2305F = str11;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iA = H.c.a(parcel);
        H.c.n(parcel, 2, this.f2306i, false);
        H.c.n(parcel, 3, this.f2307j, false);
        H.c.n(parcel, 4, this.f2308k, false);
        H.c.n(parcel, 5, this.f2309l, false);
        H.c.k(parcel, 6, this.f2310m);
        H.c.k(parcel, 7, this.f2311n);
        H.c.n(parcel, 8, this.f2312o, false);
        H.c.c(parcel, 9, this.f2313p);
        H.c.c(parcel, 10, this.f2314q);
        H.c.k(parcel, 11, this.f2315r);
        H.c.n(parcel, 12, this.f2316s, false);
        H.c.k(parcel, 13, this.f2317t);
        H.c.k(parcel, 14, this.f2318u);
        H.c.i(parcel, 15, this.f2319v);
        H.c.c(parcel, 16, this.f2320w);
        H.c.c(parcel, 18, this.f2321x);
        H.c.n(parcel, 19, this.f2322y, false);
        H.c.d(parcel, 21, this.f2323z, false);
        H.c.k(parcel, 22, this.f2300A);
        H.c.o(parcel, 23, this.f2301B, false);
        H.c.n(parcel, 24, this.f2302C, false);
        H.c.n(parcel, 25, this.f2303D, false);
        H.c.n(parcel, 26, this.f2304E, false);
        H.c.n(parcel, 27, this.f2305F, false);
        H.c.b(parcel, iA);
    }

    o4(String str, String str2, String str3, String str4, long j2, long j3, String str5, boolean z2, boolean z3, long j4, String str6, long j5, long j6, int i2, boolean z4, boolean z5, String str7, Boolean bool, long j7, List list, String str8, String str9, String str10, String str11) {
        this.f2306i = str;
        this.f2307j = str2;
        this.f2308k = str3;
        this.f2315r = j4;
        this.f2309l = str4;
        this.f2310m = j2;
        this.f2311n = j3;
        this.f2312o = str5;
        this.f2313p = z2;
        this.f2314q = z3;
        this.f2316s = str6;
        this.f2317t = j5;
        this.f2318u = j6;
        this.f2319v = i2;
        this.f2320w = z4;
        this.f2321x = z5;
        this.f2322y = str7;
        this.f2323z = bool;
        this.f2300A = j7;
        this.f2301B = list;
        this.f2302C = str8;
        this.f2303D = str9;
        this.f2304E = str10;
        this.f2305F = str11;
    }
}
