package G;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: G.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0057e extends H.a {
    public static final Parcelable.Creator<C0057e> CREATOR = new c0();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final C0068p f281i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f282j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f283k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int[] f284l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f285m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final int[] f286n;

    public C0057e(C0068p c0068p, boolean z2, boolean z3, int[] iArr, int i2, int[] iArr2) {
        this.f281i = c0068p;
        this.f282j = z2;
        this.f283k = z3;
        this.f284l = iArr;
        this.f285m = i2;
        this.f286n = iArr2;
    }

    public int d() {
        return this.f285m;
    }

    public int[] g() {
        return this.f284l;
    }

    public int[] h() {
        return this.f286n;
    }

    public boolean j() {
        return this.f282j;
    }

    public boolean k() {
        return this.f283k;
    }

    public final C0068p l() {
        return this.f281i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iA = H.c.a(parcel);
        H.c.m(parcel, 1, this.f281i, i2, false);
        H.c.c(parcel, 2, j());
        H.c.c(parcel, 3, k());
        H.c.j(parcel, 4, g(), false);
        H.c.i(parcel, 5, d());
        H.c.j(parcel, 6, h(), false);
        H.c.b(parcel, iA);
    }
}
