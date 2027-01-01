package G;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: G.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0064l extends H.a {
    public static final Parcelable.Creator<C0064l> CREATOR = new F();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f332i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f333j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f334k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f335l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final long f336m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final String f337n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final String f338o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f339p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final int f340q;

    public C0064l(int i2, int i3, int i4, long j2, long j3, String str, String str2, int i5, int i6) {
        this.f332i = i2;
        this.f333j = i3;
        this.f334k = i4;
        this.f335l = j2;
        this.f336m = j3;
        this.f337n = str;
        this.f338o = str2;
        this.f339p = i5;
        this.f340q = i6;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iA = H.c.a(parcel);
        H.c.i(parcel, 1, this.f332i);
        H.c.i(parcel, 2, this.f333j);
        H.c.i(parcel, 3, this.f334k);
        H.c.k(parcel, 4, this.f335l);
        H.c.k(parcel, 5, this.f336m);
        H.c.n(parcel, 6, this.f337n, false);
        H.c.n(parcel, 7, this.f338o, false);
        H.c.i(parcel, 8, this.f339p);
        H.c.i(parcel, 9, this.f340q);
        H.c.b(parcel, iA);
    }
}
