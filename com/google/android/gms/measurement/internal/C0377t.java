package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0377t extends H.a implements Iterable {
    public static final Parcelable.Creator<C0377t> CREATOR = new C0382u();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Bundle f2413i;

    C0377t(Bundle bundle) {
        this.f2413i = bundle;
    }

    public final int d() {
        return this.f2413i.size();
    }

    public final Bundle h() {
        return new Bundle(this.f2413i);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C0372s(this);
    }

    final Double j(String str) {
        return Double.valueOf(this.f2413i.getDouble("value"));
    }

    final Long k(String str) {
        return Long.valueOf(this.f2413i.getLong("value"));
    }

    final Object l(String str) {
        return this.f2413i.get(str);
    }

    final String p(String str) {
        return this.f2413i.getString(str);
    }

    public final String toString() {
        return this.f2413i.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iA = H.c.a(parcel);
        H.c.e(parcel, 2, h(), false);
        H.c.b(parcel, iA);
    }
}
