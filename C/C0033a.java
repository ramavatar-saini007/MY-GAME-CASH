package C;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: C.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0033a extends H.a {
    public static final Parcelable.Creator<C0033a> CREATOR = new C0036d();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    Intent f26i;

    public C0033a(Intent intent) {
        this.f26i = intent;
    }

    public Intent d() {
        return this.f26i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        int iA = H.c.a(parcel);
        H.c.m(parcel, 1, this.f26i, i2, false);
        H.c.b(parcel, iA);
    }
}
