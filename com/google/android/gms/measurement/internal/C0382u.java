package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0382u implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iU = H.b.u(parcel);
        Bundle bundleA = null;
        while (parcel.dataPosition() < iU) {
            int iN = H.b.n(parcel);
            if (H.b.i(iN) != 2) {
                H.b.t(parcel, iN);
            } else {
                bundleA = H.b.a(parcel, iN);
            }
        }
        H.b.h(parcel, iU);
        return new C0377t(bundleA);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new C0377t[i2];
    }
}
