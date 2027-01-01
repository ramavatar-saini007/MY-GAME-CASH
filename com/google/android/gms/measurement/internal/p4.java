package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import org.cocos2dx.lib.Cocos2dxHelper;
import org.cocos2dx.okhttp3.internal.platform.Platform;

/* JADX INFO: loaded from: classes.dex */
public final class p4 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iU = H.b.u(parcel);
        String strD = "";
        String strD2 = strD;
        String strD3 = null;
        String strD4 = null;
        String strD5 = null;
        String strD6 = null;
        String strD7 = null;
        String strD8 = null;
        String strD9 = null;
        Boolean boolK = null;
        ArrayList arrayListE = null;
        String strD10 = null;
        String strD11 = null;
        long jQ = 0;
        long jQ2 = 0;
        long jQ3 = 0;
        long jQ4 = 0;
        long jQ5 = 0;
        long jQ6 = -2147483648L;
        boolean zJ = true;
        boolean zJ2 = false;
        int iP = 0;
        boolean zJ3 = true;
        boolean zJ4 = false;
        while (parcel.dataPosition() < iU) {
            int iN = H.b.n(parcel);
            switch (H.b.i(iN)) {
                case Cocos2dxHelper.NETWORK_TYPE_WWAN /* 2 */:
                    strD3 = H.b.d(parcel, iN);
                    break;
                case 3:
                    strD4 = H.b.d(parcel, iN);
                    break;
                case Platform.INFO /* 4 */:
                    strD5 = H.b.d(parcel, iN);
                    break;
                case Platform.WARN /* 5 */:
                    strD6 = H.b.d(parcel, iN);
                    break;
                case 6:
                    jQ = H.b.q(parcel, iN);
                    break;
                case 7:
                    jQ2 = H.b.q(parcel, iN);
                    break;
                case 8:
                    strD7 = H.b.d(parcel, iN);
                    break;
                case 9:
                    zJ = H.b.j(parcel, iN);
                    break;
                case 10:
                    zJ2 = H.b.j(parcel, iN);
                    break;
                case 11:
                    jQ6 = H.b.q(parcel, iN);
                    break;
                case 12:
                    strD8 = H.b.d(parcel, iN);
                    break;
                case 13:
                    jQ3 = H.b.q(parcel, iN);
                    break;
                case 14:
                    jQ4 = H.b.q(parcel, iN);
                    break;
                case 15:
                    iP = H.b.p(parcel, iN);
                    break;
                case 16:
                    zJ3 = H.b.j(parcel, iN);
                    break;
                case 17:
                case 20:
                default:
                    H.b.t(parcel, iN);
                    break;
                case 18:
                    zJ4 = H.b.j(parcel, iN);
                    break;
                case 19:
                    strD9 = H.b.d(parcel, iN);
                    break;
                case 21:
                    boolK = H.b.k(parcel, iN);
                    break;
                case 22:
                    jQ5 = H.b.q(parcel, iN);
                    break;
                case 23:
                    arrayListE = H.b.e(parcel, iN);
                    break;
                case 24:
                    strD10 = H.b.d(parcel, iN);
                    break;
                case 25:
                    strD = H.b.d(parcel, iN);
                    break;
                case 26:
                    strD2 = H.b.d(parcel, iN);
                    break;
                case 27:
                    strD11 = H.b.d(parcel, iN);
                    break;
            }
        }
        H.b.h(parcel, iU);
        return new o4(strD3, strD4, strD5, strD6, jQ, jQ2, strD7, zJ, zJ2, jQ6, strD8, jQ3, jQ4, iP, zJ3, zJ4, strD9, boolK, jQ5, arrayListE, strD10, strD, strD2, strD11);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new o4[i2];
    }
}
