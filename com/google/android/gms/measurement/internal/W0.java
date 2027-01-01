package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class W0 extends com.google.android.gms.internal.measurement.P implements W.f {
    W0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.internal.IMeasurementService");
    }

    @Override // W.f
    public final void A(o4 o4Var) {
        Parcel parcelA = a();
        com.google.android.gms.internal.measurement.S.e(parcelA, o4Var);
        f(20, parcelA);
    }

    @Override // W.f
    public final List D(String str, String str2, boolean z2, o4 o4Var) {
        Parcel parcelA = a();
        parcelA.writeString(str);
        parcelA.writeString(str2);
        com.google.android.gms.internal.measurement.S.d(parcelA, z2);
        com.google.android.gms.internal.measurement.S.e(parcelA, o4Var);
        Parcel parcelE = e(14, parcelA);
        ArrayList arrayListCreateTypedArrayList = parcelE.createTypedArrayList(e4.CREATOR);
        parcelE.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // W.f
    public final String E(o4 o4Var) {
        Parcel parcelA = a();
        com.google.android.gms.internal.measurement.S.e(parcelA, o4Var);
        Parcel parcelE = e(11, parcelA);
        String string = parcelE.readString();
        parcelE.recycle();
        return string;
    }

    @Override // W.f
    public final void F(C0387v c0387v, o4 o4Var) {
        Parcel parcelA = a();
        com.google.android.gms.internal.measurement.S.e(parcelA, c0387v);
        com.google.android.gms.internal.measurement.S.e(parcelA, o4Var);
        f(1, parcelA);
    }

    @Override // W.f
    public final void H(o4 o4Var) {
        Parcel parcelA = a();
        com.google.android.gms.internal.measurement.S.e(parcelA, o4Var);
        f(4, parcelA);
    }

    @Override // W.f
    public final List I(String str, String str2, o4 o4Var) {
        Parcel parcelA = a();
        parcelA.writeString(str);
        parcelA.writeString(str2);
        com.google.android.gms.internal.measurement.S.e(parcelA, o4Var);
        Parcel parcelE = e(16, parcelA);
        ArrayList arrayListCreateTypedArrayList = parcelE.createTypedArrayList(C0298d.CREATOR);
        parcelE.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // W.f
    public final List K(String str, String str2, String str3) {
        Parcel parcelA = a();
        parcelA.writeString(null);
        parcelA.writeString(str2);
        parcelA.writeString(str3);
        Parcel parcelE = e(17, parcelA);
        ArrayList arrayListCreateTypedArrayList = parcelE.createTypedArrayList(C0298d.CREATOR);
        parcelE.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // W.f
    public final void h(o4 o4Var) {
        Parcel parcelA = a();
        com.google.android.gms.internal.measurement.S.e(parcelA, o4Var);
        f(18, parcelA);
    }

    @Override // W.f
    public final void j(long j2, String str, String str2, String str3) {
        Parcel parcelA = a();
        parcelA.writeLong(j2);
        parcelA.writeString(str);
        parcelA.writeString(str2);
        parcelA.writeString(str3);
        f(10, parcelA);
    }

    @Override // W.f
    public final void n(o4 o4Var) {
        Parcel parcelA = a();
        com.google.android.gms.internal.measurement.S.e(parcelA, o4Var);
        f(6, parcelA);
    }

    @Override // W.f
    public final void o(e4 e4Var, o4 o4Var) {
        Parcel parcelA = a();
        com.google.android.gms.internal.measurement.S.e(parcelA, e4Var);
        com.google.android.gms.internal.measurement.S.e(parcelA, o4Var);
        f(2, parcelA);
    }

    @Override // W.f
    public final void q(C0298d c0298d, o4 o4Var) {
        Parcel parcelA = a();
        com.google.android.gms.internal.measurement.S.e(parcelA, c0298d);
        com.google.android.gms.internal.measurement.S.e(parcelA, o4Var);
        f(12, parcelA);
    }

    @Override // W.f
    public final void r(Bundle bundle, o4 o4Var) {
        Parcel parcelA = a();
        com.google.android.gms.internal.measurement.S.e(parcelA, bundle);
        com.google.android.gms.internal.measurement.S.e(parcelA, o4Var);
        f(19, parcelA);
    }

    @Override // W.f
    public final List s(String str, String str2, String str3, boolean z2) {
        Parcel parcelA = a();
        parcelA.writeString(null);
        parcelA.writeString(str2);
        parcelA.writeString(str3);
        com.google.android.gms.internal.measurement.S.d(parcelA, z2);
        Parcel parcelE = e(15, parcelA);
        ArrayList arrayListCreateTypedArrayList = parcelE.createTypedArrayList(e4.CREATOR);
        parcelE.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // W.f
    public final byte[] y(C0387v c0387v, String str) {
        Parcel parcelA = a();
        com.google.android.gms.internal.measurement.S.e(parcelA, c0387v);
        parcelA.writeString(str);
        Parcel parcelE = e(9, parcelA);
        byte[] bArrCreateByteArray = parcelE.createByteArray();
        parcelE.recycle();
        return bArrCreateByteArray;
    }
}
