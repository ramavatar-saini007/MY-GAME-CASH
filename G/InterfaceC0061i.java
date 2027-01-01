package G;

import android.accounts.Account;
import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: renamed from: G.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0061i extends IInterface {

    /* JADX INFO: renamed from: G.i$a */
    public static abstract class a extends S.b implements InterfaceC0061i {
        public static InterfaceC0061i e(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
            return iInterfaceQueryLocalInterface instanceof InterfaceC0061i ? (InterfaceC0061i) iInterfaceQueryLocalInterface : new n0(iBinder);
        }
    }

    Account b();
}
