package D;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class G extends H.a {
    public static final Parcelable.Creator<G> CREATOR = new H();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final boolean f93i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f94j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f95k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f96l;

    G(boolean z2, String str, int i2, int i3) {
        this.f93i = z2;
        this.f94j = str;
        this.f95k = O.a(i2) - 1;
        this.f96l = t.a(i3) - 1;
    }

    public final String d() {
        return this.f94j;
    }

    public final boolean g() {
        return this.f93i;
    }

    public final int h() {
        return t.a(this.f96l);
    }

    public final int j() {
        return O.a(this.f95k);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iA = H.c.a(parcel);
        H.c.c(parcel, 1, this.f93i);
        H.c.n(parcel, 2, this.f94j, false);
        H.c.i(parcel, 3, this.f95k);
        H.c.i(parcel, 4, this.f96l);
        H.c.b(parcel, iA);
    }
}
