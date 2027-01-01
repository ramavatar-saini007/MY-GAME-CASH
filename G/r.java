package G;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class r extends H.a {
    public static final Parcelable.Creator<r> CREATOR = new C0073v();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f359i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private List f360j;

    public r(int i2, List list) {
        this.f359i = i2;
        this.f360j = list;
    }

    public final int d() {
        return this.f359i;
    }

    public final List g() {
        return this.f360j;
    }

    public final void h(C0064l c0064l) {
        if (this.f360j == null) {
            this.f360j = new ArrayList();
        }
        this.f360j.add(c0064l);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iA = H.c.a(parcel);
        H.c.i(parcel, 1, this.f359i);
        H.c.q(parcel, 2, this.f360j, false);
        H.c.b(parcel, iA);
    }
}
