package P;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class d extends a implements f {
    d(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
    }

    @Override // P.f
    public final boolean B(boolean z2) {
        Parcel parcelA = a();
        c.a(parcelA, true);
        Parcel parcelE = e(2, parcelA);
        boolean zB = c.b(parcelE);
        parcelE.recycle();
        return zB;
    }

    @Override // P.f
    public final String c() {
        Parcel parcelE = e(1, a());
        String string = parcelE.readString();
        parcelE.recycle();
        return string;
    }
}
