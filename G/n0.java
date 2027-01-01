package G;

import android.accounts.Account;
import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: loaded from: classes.dex */
public final class n0 extends S.a implements InterfaceC0061i {
    n0(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.common.internal.IAccountAccessor");
    }

    @Override // G.InterfaceC0061i
    public final Account b() {
        Parcel parcelA = a(2, e());
        Account account = (Account) S.c.a(parcelA, Account.CREATOR);
        parcelA.recycle();
        return account;
    }
}
