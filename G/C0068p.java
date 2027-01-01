package G;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: G.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0068p extends H.a {
    public static final Parcelable.Creator<C0068p> CREATOR = new T();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f352i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final boolean f353j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f354k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f355l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f356m;

    public C0068p(int i2, boolean z2, boolean z3, int i3, int i4) {
        this.f352i = i2;
        this.f353j = z2;
        this.f354k = z3;
        this.f355l = i3;
        this.f356m = i4;
    }

    public int d() {
        return this.f355l;
    }

    public int g() {
        return this.f356m;
    }

    public boolean h() {
        return this.f353j;
    }

    public boolean j() {
        return this.f354k;
    }

    public int k() {
        return this.f352i;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iA = H.c.a(parcel);
        H.c.i(parcel, 1, k());
        H.c.c(parcel, 2, h());
        H.c.c(parcel, 3, j());
        H.c.i(parcel, 4, d());
        H.c.i(parcel, 5, g());
        H.c.b(parcel, iA);
    }
}
