package D;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class J implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iU = H.b.u(parcel);
        String strD = null;
        IBinder iBinderO = null;
        boolean zJ = false;
        boolean zJ2 = false;
        while (parcel.dataPosition() < iU) {
            int iN = H.b.n(parcel);
            int i2 = H.b.i(iN);
            if (i2 == 1) {
                strD = H.b.d(parcel, iN);
            } else if (i2 == 2) {
                iBinderO = H.b.o(parcel, iN);
            } else if (i2 == 3) {
                zJ = H.b.j(parcel, iN);
            } else if (i2 != 4) {
                H.b.t(parcel, iN);
            } else {
                zJ2 = H.b.j(parcel, iN);
            }
        }
        H.b.h(parcel, iU);
        return new I(strD, iBinderO, zJ, zJ2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new I[i2];
    }
}
