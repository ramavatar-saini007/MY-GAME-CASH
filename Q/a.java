package Q;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements IInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final IBinder f413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f414b;

    protected a(IBinder iBinder, String str) {
        this.f413a = iBinder;
        this.f414b = str;
    }

    protected final Parcel a() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f414b);
        return parcelObtain;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f413a;
    }

    protected final void e(int i2, Parcel parcel) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            this.f413a.transact(i2, parcel, parcelObtain, 0);
            parcelObtain.readException();
        } finally {
            parcel.recycle();
            parcelObtain.recycle();
        }
    }

    protected final void f(int i2, Parcel parcel) {
        try {
            this.f413a.transact(1, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }
}
