package com.google.android.gms.measurement.internal;

import android.os.Parcel;
import android.os.Parcelable;
import org.cocos2dx.lib.Cocos2dxHelper;
import org.cocos2dx.okhttp3.internal.platform.Platform;

/* JADX INFO: loaded from: classes.dex */
public final class f4 implements Parcelable.Creator {
    static void a(e4 e4Var, Parcel parcel, int i2) {
        int iA = H.c.a(parcel);
        H.c.i(parcel, 1, e4Var.f2105i);
        H.c.n(parcel, 2, e4Var.f2106j, false);
        H.c.k(parcel, 3, e4Var.f2107k);
        H.c.l(parcel, 4, e4Var.f2108l, false);
        H.c.g(parcel, 5, null, false);
        H.c.n(parcel, 6, e4Var.f2109m, false);
        H.c.n(parcel, 7, e4Var.f2110n, false);
        H.c.f(parcel, 8, e4Var.f2111o, false);
        H.c.b(parcel, iA);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iU = H.b.u(parcel);
        String strD = null;
        Long lR = null;
        Float fM = null;
        String strD2 = null;
        String strD3 = null;
        Double dL = null;
        long jQ = 0;
        int iP = 0;
        while (parcel.dataPosition() < iU) {
            int iN = H.b.n(parcel);
            switch (H.b.i(iN)) {
                case 1:
                    iP = H.b.p(parcel, iN);
                    break;
                case Cocos2dxHelper.NETWORK_TYPE_WWAN /* 2 */:
                    strD = H.b.d(parcel, iN);
                    break;
                case 3:
                    jQ = H.b.q(parcel, iN);
                    break;
                case Platform.INFO /* 4 */:
                    lR = H.b.r(parcel, iN);
                    break;
                case Platform.WARN /* 5 */:
                    fM = H.b.m(parcel, iN);
                    break;
                case 6:
                    strD2 = H.b.d(parcel, iN);
                    break;
                case 7:
                    strD3 = H.b.d(parcel, iN);
                    break;
                case 8:
                    dL = H.b.l(parcel, iN);
                    break;
                default:
                    H.b.t(parcel, iN);
                    break;
            }
        }
        H.b.h(parcel, iU);
        return new e4(iP, strD, jQ, lR, fM, strD2, strD3, dL);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new e4[i2];
    }
}
