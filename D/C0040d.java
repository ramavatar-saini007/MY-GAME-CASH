package D;

import G.AbstractC0065m;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: D.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0040d extends H.a {
    public static final Parcelable.Creator<C0040d> CREATOR = new s();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f117i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f118j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f119k;

    public C0040d(String str, int i2, long j2) {
        this.f117i = str;
        this.f118j = i2;
        this.f119k = j2;
    }

    public String d() {
        return this.f117i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0040d) {
            C0040d c0040d = (C0040d) obj;
            if (((d() != null && d().equals(c0040d.d())) || (d() == null && c0040d.d() == null)) && g() == c0040d.g()) {
                return true;
            }
        }
        return false;
    }

    public long g() {
        long j2 = this.f119k;
        return j2 == -1 ? this.f118j : j2;
    }

    public final int hashCode() {
        return AbstractC0065m.b(d(), Long.valueOf(g()));
    }

    public final String toString() {
        AbstractC0065m.a aVarC = AbstractC0065m.c(this);
        aVarC.a("name", d());
        aVarC.a("version", Long.valueOf(g()));
        return aVarC.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iA = H.c.a(parcel);
        H.c.n(parcel, 1, d(), false);
        H.c.i(parcel, 2, this.f118j);
        H.c.k(parcel, 3, g());
        H.c.b(parcel, iA);
    }

    public C0040d(String str, long j2) {
        this.f117i = str;
        this.f119k = j2;
        this.f118j = -1;
    }
}
