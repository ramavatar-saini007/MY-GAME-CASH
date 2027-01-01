package G;

import D.C0038b;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class I extends H.a {
    public static final Parcelable.Creator<I> CREATOR = new J();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final int f206i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final IBinder f207j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final C0038b f208k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f209l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f210m;

    I(int i2, IBinder iBinder, C0038b c0038b, boolean z2, boolean z3) {
        this.f206i = i2;
        this.f207j = iBinder;
        this.f208k = c0038b;
        this.f209l = z2;
        this.f210m = z3;
    }

    public final C0038b d() {
        return this.f208k;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof I)) {
            return false;
        }
        I i2 = (I) obj;
        return this.f208k.equals(i2.f208k) && AbstractC0065m.a(g(), i2.g());
    }

    public final InterfaceC0061i g() {
        IBinder iBinder = this.f207j;
        if (iBinder == null) {
            return null;
        }
        return InterfaceC0061i.a.e(iBinder);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iA = H.c.a(parcel);
        H.c.i(parcel, 1, this.f206i);
        H.c.h(parcel, 2, this.f207j, false);
        H.c.m(parcel, 3, this.f208k, i2, false);
        H.c.c(parcel, 4, this.f209l);
        H.c.c(parcel, 5, this.f210m);
        H.c.b(parcel, iA);
    }
}
