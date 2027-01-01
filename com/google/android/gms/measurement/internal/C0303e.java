package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import org.cocos2dx.lib.Cocos2dxHelper;
import org.cocos2dx.okhttp3.internal.platform.Platform;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0303e implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iU = H.b.u(parcel);
        String strD = null;
        String strD2 = null;
        e4 e4Var = null;
        String strD3 = null;
        C0387v c0387v = null;
        C0387v c0387v2 = null;
        C0387v c0387v3 = null;
        long jQ = 0;
        long jQ2 = 0;
        long jQ3 = 0;
        boolean zJ = false;
        while (parcel.dataPosition() < iU) {
            int iN = H.b.n(parcel);
            switch (H.b.i(iN)) {
                case Cocos2dxHelper.NETWORK_TYPE_WWAN /* 2 */:
                    strD = H.b.d(parcel, iN);
                    break;
                case 3:
                    strD2 = H.b.d(parcel, iN);
                    break;
                case Platform.INFO /* 4 */:
                    e4Var = (e4) H.b.c(parcel, iN, e4.CREATOR);
                    break;
                case Platform.WARN /* 5 */:
                    jQ = H.b.q(parcel, iN);
                    break;
                case 6:
                    zJ = H.b.j(parcel, iN);
                    break;
                case 7:
                    strD3 = H.b.d(parcel, iN);
                    break;
                case 8:
                    c0387v = (C0387v) H.b.c(parcel, iN, C0387v.CREATOR);
                    break;
                case 9:
                    jQ2 = H.b.q(parcel, iN);
                    break;
                case 10:
                    c0387v2 = (C0387v) H.b.c(parcel, iN, C0387v.CREATOR);
                    break;
                case 11:
                    jQ3 = H.b.q(parcel, iN);
                    break;
                case 12:
                    c0387v3 = (C0387v) H.b.c(parcel, iN, C0387v.CREATOR);
                    break;
                default:
                    H.b.t(parcel, iN);
                    break;
            }
        }
        H.b.h(parcel, iU);
        return new C0298d(strD, strD2, e4Var, jQ, zJ, strD3, c0387v, jQ2, c0387v2, jQ3, c0387v3);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new C0298d[i2];
    }
}
