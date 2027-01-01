package G;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class N extends S.a implements P {
    N(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.IGoogleCertificatesApi");
    }

    @Override // G.P
    public final D.G G(D.E e2) {
        Parcel parcelE = e();
        S.c.d(parcelE, e2);
        Parcel parcelA = a(8, parcelE);
        D.G g2 = (D.G) S.c.a(parcelA, D.G.CREATOR);
        parcelA.recycle();
        return g2;
    }

    @Override // G.P
    public final boolean g() {
        Parcel parcelA = a(7, e());
        boolean zF = S.c.f(parcelA);
        parcelA.recycle();
        return zF;
    }

    @Override // G.P
    public final D.G t(D.E e2) {
        Parcel parcelE = e();
        S.c.d(parcelE, e2);
        Parcel parcelA = a(6, parcelE);
        D.G g2 = (D.G) S.c.a(parcelA, D.G.CREATOR);
        parcelA.recycle();
        return g2;
    }

    @Override // G.P
    public final boolean w(D.I i2, N.a aVar) {
        Parcel parcelE = e();
        S.c.d(parcelE, i2);
        S.c.e(parcelE, aVar);
        Parcel parcelA = a(5, parcelE);
        boolean zF = S.c.f(parcelA);
        parcelA.recycle();
        return zF;
    }
}
