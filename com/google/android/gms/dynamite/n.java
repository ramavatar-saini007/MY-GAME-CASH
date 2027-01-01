package com.google.android.gms.dynamite;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class n extends S.a implements IInterface {
    n(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.dynamite.IDynamiteLoaderV2");
    }

    public final N.a L(N.a aVar, String str, int i2, N.a aVar2) {
        Parcel parcelE = e();
        S.c.e(parcelE, aVar);
        parcelE.writeString(str);
        parcelE.writeInt(i2);
        S.c.e(parcelE, aVar2);
        Parcel parcelA = a(3, parcelE);
        N.a aVarE = N.a.AbstractBinderC0003a.e(parcelA.readStrongBinder());
        parcelA.recycle();
        return aVarE;
    }

    public final N.a f(N.a aVar, String str, int i2, N.a aVar2) {
        Parcel parcelE = e();
        S.c.e(parcelE, aVar);
        parcelE.writeString(str);
        parcelE.writeInt(i2);
        S.c.e(parcelE, aVar2);
        Parcel parcelA = a(2, parcelE);
        N.a aVarE = N.a.AbstractBinderC0003a.e(parcelA.readStrongBinder());
        parcelA.recycle();
        return aVarE;
    }
}
