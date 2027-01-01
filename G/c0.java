package G;

import android.os.Parcel;
import android.os.Parcelable;
import org.cocos2dx.lib.Cocos2dxHelper;
import org.cocos2dx.okhttp3.internal.platform.Platform;

/* JADX INFO: loaded from: classes.dex */
public final class c0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iU = H.b.u(parcel);
        C0068p c0068p = null;
        int[] iArrB = null;
        int[] iArrB2 = null;
        boolean zJ = false;
        boolean zJ2 = false;
        int iP = 0;
        while (parcel.dataPosition() < iU) {
            int iN = H.b.n(parcel);
            switch (H.b.i(iN)) {
                case 1:
                    c0068p = (C0068p) H.b.c(parcel, iN, C0068p.CREATOR);
                    break;
                case Cocos2dxHelper.NETWORK_TYPE_WWAN /* 2 */:
                    zJ = H.b.j(parcel, iN);
                    break;
                case 3:
                    zJ2 = H.b.j(parcel, iN);
                    break;
                case Platform.INFO /* 4 */:
                    iArrB = H.b.b(parcel, iN);
                    break;
                case Platform.WARN /* 5 */:
                    iP = H.b.p(parcel, iN);
                    break;
                case 6:
                    iArrB2 = H.b.b(parcel, iN);
                    break;
                default:
                    H.b.t(parcel, iN);
                    break;
            }
        }
        H.b.h(parcel, iU);
        return new C0057e(c0068p, zJ, zJ2, iArrB, iP, iArrB2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new C0057e[i2];
    }
}
