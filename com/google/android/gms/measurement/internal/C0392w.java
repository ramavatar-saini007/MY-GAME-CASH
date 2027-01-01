package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0392w implements Parcelable.Creator {
    static void a(C0387v c0387v, Parcel parcel, int i2) {
        int iA = H.c.a(parcel);
        H.c.n(parcel, 2, c0387v.f2458i, false);
        H.c.m(parcel, 3, c0387v.f2459j, i2, false);
        H.c.n(parcel, 4, c0387v.f2460k, false);
        H.c.k(parcel, 5, c0387v.f2461l);
        H.c.b(parcel, iA);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iU = H.b.u(parcel);
        String strD = null;
        C0377t c0377t = null;
        String strD2 = null;
        long jQ = 0;
        while (parcel.dataPosition() < iU) {
            int iN = H.b.n(parcel);
            int i2 = H.b.i(iN);
            if (i2 == 2) {
                strD = H.b.d(parcel, iN);
            } else if (i2 == 3) {
                c0377t = (C0377t) H.b.c(parcel, iN, C0377t.CREATOR);
            } else if (i2 == 4) {
                strD2 = H.b.d(parcel, iN);
            } else if (i2 != 5) {
                H.b.t(parcel, iN);
            } else {
                jQ = H.b.q(parcel, iN);
            }
        }
        H.b.h(parcel, iU);
        return new C0387v(strD, c0377t, strD2, jQ);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new C0387v[i2];
    }
}
