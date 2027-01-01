package D;

import android.content.Context;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class E extends H.a {
    public static final Parcelable.Creator<E> CREATOR = new F();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f88i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f89j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f90k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Context f91l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f92m;

    E(String str, boolean z2, boolean z3, IBinder iBinder, boolean z4) {
        this.f88i = str;
        this.f89j = z2;
        this.f90k = z3;
        this.f91l = (Context) N.b.f(N.a.AbstractBinderC0003a.e(iBinder));
        this.f92m = z4;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [N.a, android.os.IBinder] */
    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iA = H.c.a(parcel);
        H.c.n(parcel, 1, this.f88i, false);
        H.c.c(parcel, 2, this.f89j);
        H.c.c(parcel, 3, this.f90k);
        H.c.h(parcel, 4, N.b.L(this.f91l), false);
        H.c.c(parcel, 5, this.f92m);
        H.c.b(parcel, iA);
    }
}
