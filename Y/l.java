package Y;

import D.C0038b;
import G.I;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class l extends H.a {
    public static final Parcelable.Creator<l> CREATOR = new m();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final int f482i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final C0038b f483j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final I f484k;

    l(int i2, C0038b c0038b, I i3) {
        this.f482i = i2;
        this.f483j = c0038b;
        this.f484k = i3;
    }

    public final C0038b d() {
        return this.f483j;
    }

    public final I g() {
        return this.f484k;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iA = H.c.a(parcel);
        H.c.i(parcel, 1, this.f482i);
        H.c.m(parcel, 2, this.f483j, i2, false);
        H.c.m(parcel, 3, this.f484k, i2, false);
        H.c.b(parcel, iA);
    }
}
