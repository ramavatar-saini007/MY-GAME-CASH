package G;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: renamed from: G.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0073v implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iU = H.b.u(parcel);
        int iP = 0;
        ArrayList arrayListG = null;
        while (parcel.dataPosition() < iU) {
            int iN = H.b.n(parcel);
            int i2 = H.b.i(iN);
            if (i2 == 1) {
                iP = H.b.p(parcel, iN);
            } else if (i2 != 2) {
                H.b.t(parcel, iN);
            } else {
                arrayListG = H.b.g(parcel, iN, C0064l.CREATOR);
            }
        }
        H.b.h(parcel, iU);
        return new r(iP, arrayListG);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new r[i2];
    }
}
