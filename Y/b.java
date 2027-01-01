package Y;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class b extends H.a {
    public static final Parcelable.Creator<b> CREATOR = new c();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final int f475i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f476j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Intent f477k;

    b(int i2, int i3, Intent intent) {
        this.f475i = i2;
        this.f476j = i3;
        this.f477k = intent;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iA = H.c.a(parcel);
        H.c.i(parcel, 1, this.f475i);
        H.c.i(parcel, 2, this.f476j);
        H.c.m(parcel, 3, this.f477k, i2, false);
        H.c.b(parcel, iA);
    }
}
