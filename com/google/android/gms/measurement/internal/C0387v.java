package com.google.android.gms.measurement.internal;

import G.AbstractC0066n;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0387v extends H.a {
    public static final Parcelable.Creator<C0387v> CREATOR = new C0392w();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f2458i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C0377t f2459j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final String f2460k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f2461l;

    C0387v(C0387v c0387v, long j2) {
        AbstractC0066n.i(c0387v);
        this.f2458i = c0387v.f2458i;
        this.f2459j = c0387v.f2459j;
        this.f2460k = c0387v.f2460k;
        this.f2461l = j2;
    }

    public final String toString() {
        return "origin=" + this.f2460k + ",name=" + this.f2458i + ",params=" + String.valueOf(this.f2459j);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        C0392w.a(this, parcel, i2);
    }

    public C0387v(String str, C0377t c0377t, String str2, long j2) {
        this.f2458i = str;
        this.f2459j = c0377t;
        this.f2460k = str2;
        this.f2461l = j2;
    }
}
