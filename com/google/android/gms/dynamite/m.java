package com.google.android.gms.dynamite;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class m extends S.a implements IInterface {
    m(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoader");
    }

    public final int L(N.a aVar, String str, boolean z2) {
        Parcel parcelE = e();
        S.c.e(parcelE, aVar);
        parcelE.writeString(str);
        S.c.c(parcelE, z2);
        Parcel parcelA = a(3, parcelE);
        int i2 = parcelA.readInt();
        parcelA.recycle();
        return i2;
    }

    public final int M(N.a aVar, String str, boolean z2) {
        Parcel parcelE = e();
        S.c.e(parcelE, aVar);
        parcelE.writeString(str);
        S.c.c(parcelE, z2);
        Parcel parcelA = a(5, parcelE);
        int i2 = parcelA.readInt();
        parcelA.recycle();
        return i2;
    }

    public final N.a N(N.a aVar, String str, int i2) {
        Parcel parcelE = e();
        S.c.e(parcelE, aVar);
        parcelE.writeString(str);
        parcelE.writeInt(i2);
        Parcel parcelA = a(2, parcelE);
        N.a aVarE = N.a.AbstractBinderC0003a.e(parcelA.readStrongBinder());
        parcelA.recycle();
        return aVarE;
    }

    public final N.a O(N.a aVar, String str, int i2, N.a aVar2) {
        Parcel parcelE = e();
        S.c.e(parcelE, aVar);
        parcelE.writeString(str);
        parcelE.writeInt(i2);
        S.c.e(parcelE, aVar2);
        Parcel parcelA = a(8, parcelE);
        N.a aVarE = N.a.AbstractBinderC0003a.e(parcelA.readStrongBinder());
        parcelA.recycle();
        return aVarE;
    }

    public final N.a P(N.a aVar, String str, int i2) {
        Parcel parcelE = e();
        S.c.e(parcelE, aVar);
        parcelE.writeString(str);
        parcelE.writeInt(i2);
        Parcel parcelA = a(4, parcelE);
        N.a aVarE = N.a.AbstractBinderC0003a.e(parcelA.readStrongBinder());
        parcelA.recycle();
        return aVarE;
    }

    public final N.a Q(N.a aVar, String str, boolean z2, long j2) {
        Parcel parcelE = e();
        S.c.e(parcelE, aVar);
        parcelE.writeString(str);
        S.c.c(parcelE, z2);
        parcelE.writeLong(j2);
        Parcel parcelA = a(7, parcelE);
        N.a aVarE = N.a.AbstractBinderC0003a.e(parcelA.readStrongBinder());
        parcelA.recycle();
        return aVarE;
    }

    public final int f() {
        Parcel parcelA = a(6, e());
        int i2 = parcelA.readInt();
        parcelA.recycle();
        return i2;
    }
}
