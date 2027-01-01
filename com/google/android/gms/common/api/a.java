package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iU = H.b.u(parcel);
        int iP = 0;
        String strD = null;
        while (parcel.dataPosition() < iU) {
            int iN = H.b.n(parcel);
            int i2 = H.b.i(iN);
            if (i2 == 1) {
                iP = H.b.p(parcel, iN);
            } else if (i2 != 2) {
                H.b.t(parcel, iN);
            } else {
                strD = H.b.d(parcel, iN);
            }
        }
        H.b.h(parcel, iU);
        return new Scope(iP, strD);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new Scope[i2];
    }
}
