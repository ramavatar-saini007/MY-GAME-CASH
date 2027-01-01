package I;

import G.r;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class a extends Q.a implements IInterface {
    a(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.service.IClientTelemetryService");
    }

    public final void L(r rVar) {
        Parcel parcelA = a();
        Q.c.c(parcelA, rVar);
        f(1, parcelA);
    }
}
