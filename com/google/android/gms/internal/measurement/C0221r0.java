package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import org.cocos2dx.lib.Cocos2dxHelper;
import org.cocos2dx.okhttp3.internal.platform.Platform;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.r0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0221r0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iU = H.b.u(parcel);
        long jQ = 0;
        long jQ2 = 0;
        String strD = null;
        String strD2 = null;
        String strD3 = null;
        Bundle bundleA = null;
        String strD4 = null;
        boolean zJ = false;
        while (parcel.dataPosition() < iU) {
            int iN = H.b.n(parcel);
            switch (H.b.i(iN)) {
                case 1:
                    jQ = H.b.q(parcel, iN);
                    break;
                case Cocos2dxHelper.NETWORK_TYPE_WWAN /* 2 */:
                    jQ2 = H.b.q(parcel, iN);
                    break;
                case 3:
                    zJ = H.b.j(parcel, iN);
                    break;
                case Platform.INFO /* 4 */:
                    strD = H.b.d(parcel, iN);
                    break;
                case Platform.WARN /* 5 */:
                    strD2 = H.b.d(parcel, iN);
                    break;
                case 6:
                    strD3 = H.b.d(parcel, iN);
                    break;
                case 7:
                    bundleA = H.b.a(parcel, iN);
                    break;
                case 8:
                    strD4 = H.b.d(parcel, iN);
                    break;
                default:
                    H.b.t(parcel, iN);
                    break;
            }
        }
        H.b.h(parcel, iU);
        return new C0215q0(jQ, jQ2, zJ, strD, strD2, strD3, bundleA, strD4);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new C0215q0[i2];
    }
}
