package com.google.android.gms.measurement.internal;

import G.AbstractC0066n;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class e4 extends H.a {
    public static final Parcelable.Creator<e4> CREATOR = new f4();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f2105i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final String f2106j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f2107k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Long f2108l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final String f2109m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final String f2110n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Double f2111o;

    e4(int i2, String str, long j2, Long l2, Float f2, String str2, String str3, Double d2) {
        this.f2105i = i2;
        this.f2106j = str;
        this.f2107k = j2;
        this.f2108l = l2;
        if (i2 == 1) {
            this.f2111o = f2 != null ? Double.valueOf(f2.doubleValue()) : null;
        } else {
            this.f2111o = d2;
        }
        this.f2109m = str2;
        this.f2110n = str3;
    }

    public final Object d() {
        Long l2 = this.f2108l;
        if (l2 != null) {
            return l2;
        }
        Double d2 = this.f2111o;
        if (d2 != null) {
            return d2;
        }
        String str = this.f2109m;
        if (str != null) {
            return str;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        f4.a(this, parcel, i2);
    }

    e4(g4 g4Var) {
        this(g4Var.f2136c, g4Var.f2137d, g4Var.f2138e, g4Var.f2135b);
    }

    e4(String str, long j2, Object obj, String str2) {
        AbstractC0066n.e(str);
        this.f2105i = 2;
        this.f2106j = str;
        this.f2107k = j2;
        this.f2110n = str2;
        if (obj == null) {
            this.f2108l = null;
            this.f2111o = null;
            this.f2109m = null;
            return;
        }
        if (obj instanceof Long) {
            this.f2108l = (Long) obj;
            this.f2111o = null;
            this.f2109m = null;
        } else if (obj instanceof String) {
            this.f2108l = null;
            this.f2111o = null;
            this.f2109m = (String) obj;
        } else {
            if (obj instanceof Double) {
                this.f2108l = null;
                this.f2111o = (Double) obj;
                this.f2109m = null;
                return;
            }
            throw new IllegalArgumentException("User attribute given of un-supported type");
        }
    }
}
