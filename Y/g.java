package Y;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class g extends Q.a implements IInterface {
    g(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.signin.internal.ISignInService");
    }

    public final void L(j jVar, f fVar) {
        Parcel parcelA = a();
        Q.c.c(parcelA, jVar);
        Q.c.d(parcelA, fVar);
        e(12, parcelA);
    }
}
