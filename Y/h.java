package Y;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class h extends H.a {
    public static final Parcelable.Creator<h> CREATOR = new i();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List f478i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f479j;

    public h(List list, String str) {
        this.f478i = list;
        this.f479j = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iA = H.c.a(parcel);
        H.c.o(parcel, 1, this.f478i, false);
        H.c.n(parcel, 2, this.f479j, false);
        H.c.b(parcel, iA);
    }
}
