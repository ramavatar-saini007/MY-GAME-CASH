package Y;

import D.C0038b;
import G.I;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class m implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iU = H.b.u(parcel);
        int iP = 0;
        C0038b c0038b = null;
        I i2 = null;
        while (parcel.dataPosition() < iU) {
            int iN = H.b.n(parcel);
            int i3 = H.b.i(iN);
            if (i3 == 1) {
                iP = H.b.p(parcel, iN);
            } else if (i3 == 2) {
                c0038b = (C0038b) H.b.c(parcel, iN, C0038b.CREATOR);
            } else if (i3 != 3) {
                H.b.t(parcel, iN);
            } else {
                i2 = (I) H.b.c(parcel, iN, I.CREATOR);
            }
        }
        H.b.h(parcel, iU);
        return new l(iP, c0038b, i2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new l[i2];
    }
}
