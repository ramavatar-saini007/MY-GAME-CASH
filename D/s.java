package D;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class s implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iU = H.b.u(parcel);
        String strD = null;
        int iP = 0;
        long jQ = -1;
        while (parcel.dataPosition() < iU) {
            int iN = H.b.n(parcel);
            int i2 = H.b.i(iN);
            if (i2 == 1) {
                strD = H.b.d(parcel, iN);
            } else if (i2 == 2) {
                iP = H.b.p(parcel, iN);
            } else if (i2 != 3) {
                H.b.t(parcel, iN);
            } else {
                jQ = H.b.q(parcel, iN);
            }
        }
        H.b.h(parcel, iU);
        return new C0040d(strD, iP, jQ);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new C0040d[i2];
    }
}
