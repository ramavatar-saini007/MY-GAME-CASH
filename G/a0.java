package G;

import D.C0040d;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class a0 extends H.a {
    public static final Parcelable.Creator<a0> CREATOR = new b0();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    Bundle f230i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    C0040d[] f231j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    int f232k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    C0057e f233l;

    a0(Bundle bundle, C0040d[] c0040dArr, int i2, C0057e c0057e) {
        this.f230i = bundle;
        this.f231j = c0040dArr;
        this.f232k = i2;
        this.f233l = c0057e;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iA = H.c.a(parcel);
        H.c.e(parcel, 1, this.f230i, false);
        H.c.p(parcel, 2, this.f231j, i2, false);
        H.c.i(parcel, 3, this.f232k);
        H.c.m(parcel, 4, this.f233l, i2, false);
        H.c.b(parcel, iA);
    }
}
