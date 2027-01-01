package C;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: C.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0036d implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iU = H.b.u(parcel);
        Intent intent = null;
        while (parcel.dataPosition() < iU) {
            int iN = H.b.n(parcel);
            if (H.b.i(iN) != 1) {
                H.b.t(parcel, iN);
            } else {
                intent = (Intent) H.b.c(parcel, iN, Intent.CREATOR);
            }
        }
        H.b.h(parcel, iU);
        return new C0033a(intent);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object[] newArray(int i2) {
        return new C0033a[i2];
    }
}
