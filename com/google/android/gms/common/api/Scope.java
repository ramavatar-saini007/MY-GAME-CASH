package com.google.android.gms.common.api;

import G.AbstractC0066n;
import H.c;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;

/* JADX INFO: loaded from: classes.dex */
public final class Scope extends H.a implements ReflectedParcelable {
    public static final Parcelable.Creator<Scope> CREATOR = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final int f775i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f776j;

    Scope(int i2, String str) {
        AbstractC0066n.f(str, "scopeUri must not be null or empty");
        this.f775i = i2;
        this.f776j = str;
    }

    public String d() {
        return this.f776j;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Scope) {
            return this.f776j.equals(((Scope) obj).f776j);
        }
        return false;
    }

    public int hashCode() {
        return this.f776j.hashCode();
    }

    public String toString() {
        return this.f776j;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        int iA = c.a(parcel);
        c.i(parcel, 1, this.f775i);
        c.n(parcel, 2, d(), false);
        c.b(parcel, iA);
    }

    public Scope(String str) {
        this(1, str);
    }
}
