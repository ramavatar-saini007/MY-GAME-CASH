package Y;

import G.G;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class j extends H.a {
    public static final Parcelable.Creator<j> CREATOR = new k();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final int f480i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final G f481j;

    j(int i2, G g2) {
        this.f480i = i2;
        this.f481j = g2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iA = H.c.a(parcel);
        H.c.i(parcel, 1, this.f480i);
        H.c.m(parcel, 2, this.f481j, i2, false);
        H.c.b(parcel, iA);
    }
}
