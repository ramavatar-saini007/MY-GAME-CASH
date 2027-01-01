package G;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class o0 extends S.a implements q0 {
    o0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.ICertData");
    }

    @Override // G.q0
    public final int c() {
        Parcel parcelA = a(2, e());
        int i2 = parcelA.readInt();
        parcelA.recycle();
        return i2;
    }

    @Override // G.q0
    public final N.a d() {
        Parcel parcelA = a(1, e());
        N.a aVarE = N.a.AbstractBinderC0003a.e(parcelA.readStrongBinder());
        parcelA.recycle();
        return aVarE;
    }
}
