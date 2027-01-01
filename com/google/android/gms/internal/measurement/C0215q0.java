package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.q0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0215q0 extends H.a {
    public static final Parcelable.Creator<C0215q0> CREATOR = new C0221r0();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f1419i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f1420j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f1421k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final String f1422l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f1423m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f1424n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Bundle f1425o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final String f1426p;

    public C0215q0(long j2, long j3, boolean z2, String str, String str2, String str3, Bundle bundle, String str4) {
        this.f1419i = j2;
        this.f1420j = j3;
        this.f1421k = z2;
        this.f1422l = str;
        this.f1423m = str2;
        this.f1424n = str3;
        this.f1425o = bundle;
        this.f1426p = str4;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iA = H.c.a(parcel);
        H.c.k(parcel, 1, this.f1419i);
        H.c.k(parcel, 2, this.f1420j);
        H.c.c(parcel, 3, this.f1421k);
        H.c.n(parcel, 4, this.f1422l, false);
        H.c.n(parcel, 5, this.f1423m, false);
        H.c.n(parcel, 6, this.f1424n, false);
        H.c.e(parcel, 7, this.f1425o, false);
        H.c.n(parcel, 8, this.f1426p, false);
        H.c.b(parcel, iA);
    }
}
