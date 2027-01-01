package D;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class H implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iU = H.b.u(parcel);
        boolean zJ = false;
        String strD = null;
        int iP = 0;
        int iP2 = 0;
        while (parcel.dataPosition() < iU) {
            int iN = H.b.n(parcel);
            int i2 = H.b.i(iN);
            if (i2 == 1) {
                zJ = H.b.j(parcel, iN);
            } else if (i2 == 2) {
                strD = H.b.d(parcel, iN);
            } else if (i2 == 3) {
                iP = H.b.p(parcel, iN);
            } else if (i2 != 4) {
                H.b.t(parcel, iN);
            } else {
                iP2 = H.b.p(parcel, iN);
            }
        }
        H.b.h(parcel, iU);
        return new G(zJ, strD, iP, iP2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new G[i2];
    }
}
