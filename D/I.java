package D;

import G.p0;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class I extends H.a {
    public static final Parcelable.Creator<I> CREATOR = new J();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final String f97i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final z f98j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final boolean f99k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f100l;

    I(String str, z zVar, boolean z2, boolean z3) {
        this.f97i = str;
        this.f98j = zVar;
        this.f99k = z2;
        this.f100l = z3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int iA = H.c.a(parcel);
        H.c.n(parcel, 1, this.f97i, false);
        z zVar = this.f98j;
        if (zVar == null) {
            Log.w("GoogleCertificatesQuery", "certificate binder is null");
            zVar = null;
        }
        H.c.h(parcel, 2, zVar, false);
        H.c.c(parcel, 3, this.f99k);
        H.c.c(parcel, 4, this.f100l);
        H.c.b(parcel, iA);
    }

    I(String str, IBinder iBinder, boolean z2, boolean z3) {
        this.f97i = str;
        A a2 = null;
        if (iBinder != null) {
            try {
                N.a aVarD = p0.e(iBinder).d();
                byte[] bArr = aVarD == null ? null : (byte[]) N.b.f(aVarD);
                if (bArr != null) {
                    a2 = new A(bArr);
                } else {
                    Log.e("GoogleCertificatesQuery", "Could not unwrap certificate");
                }
            } catch (RemoteException e2) {
                Log.e("GoogleCertificatesQuery", "Could not unwrap certificate", e2);
            }
        }
        this.f98j = a2;
        this.f99k = z2;
        this.f100l = z3;
    }
}
