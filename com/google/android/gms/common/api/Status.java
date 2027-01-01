package com.google.android.gms.common.api;

import D.C0038b;
import E.c;
import G.AbstractC0065m;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;

/* JADX INFO: loaded from: classes.dex */
public final class Status extends H.a implements ReflectedParcelable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final int f785i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f786j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final String f787k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final PendingIntent f788l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final C0038b f789m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Status f777n = new Status(-1);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final Status f778o = new Status(0);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final Status f779p = new Status(14);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final Status f780q = new Status(8);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Status f781r = new Status(15);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final Status f782s = new Status(16);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final Status f784u = new Status(17);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final Status f783t = new Status(18);
    public static final Parcelable.Creator<Status> CREATOR = new b();

    Status(int i2, int i3, String str, PendingIntent pendingIntent, C0038b c0038b) {
        this.f785i = i2;
        this.f786j = i3;
        this.f787k = str;
        this.f788l = pendingIntent;
        this.f789m = c0038b;
    }

    public C0038b d() {
        return this.f789m;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.f785i == status.f785i && this.f786j == status.f786j && AbstractC0065m.a(this.f787k, status.f787k) && AbstractC0065m.a(this.f788l, status.f788l) && AbstractC0065m.a(this.f789m, status.f789m);
    }

    public int g() {
        return this.f786j;
    }

    public String h() {
        return this.f787k;
    }

    public int hashCode() {
        return AbstractC0065m.b(Integer.valueOf(this.f785i), Integer.valueOf(this.f786j), this.f787k, this.f788l, this.f789m);
    }

    public boolean j() {
        return this.f788l != null;
    }

    public final String k() {
        String str = this.f787k;
        return str != null ? str : c.a(this.f786j);
    }

    public String toString() {
        AbstractC0065m.a aVarC = AbstractC0065m.c(this);
        aVarC.a("statusCode", k());
        aVarC.a("resolution", this.f788l);
        return aVarC.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        int iA = H.c.a(parcel);
        H.c.i(parcel, 1, g());
        H.c.n(parcel, 2, h(), false);
        H.c.m(parcel, 3, this.f788l, i2, false);
        H.c.m(parcel, 4, d(), i2, false);
        H.c.i(parcel, 1000, this.f785i);
        H.c.b(parcel, iA);
    }

    public Status(int i2) {
        this(i2, (String) null);
    }

    public Status(int i2, String str) {
        this(1, i2, str, null, null);
    }

    public Status(C0038b c0038b, String str) {
        this(c0038b, str, 17);
    }

    public Status(C0038b c0038b, String str, int i2) {
        this(1, i2, str, c0038b.h(), c0038b);
    }
}
