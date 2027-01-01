package Y;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class i implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iU = H.b.u(parcel);
        ArrayList arrayListE = null;
        String strD = null;
        while (parcel.dataPosition() < iU) {
            int iN = H.b.n(parcel);
            int i2 = H.b.i(iN);
            if (i2 == 1) {
                arrayListE = H.b.e(parcel, iN);
            } else if (i2 != 2) {
                H.b.t(parcel, iN);
            } else {
                strD = H.b.d(parcel, iN);
            }
        }
        H.b.h(parcel, iU);
        return new h(arrayListE, strD);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new h[i2];
    }
}
