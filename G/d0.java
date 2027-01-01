package G;

import D.C0040d;
import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import org.cocos2dx.lib.Cocos2dxHelper;
import org.cocos2dx.okhttp3.internal.platform.Platform;

/* JADX INFO: loaded from: classes.dex */
public final class d0 implements Parcelable.Creator {
    static void a(C0058f c0058f, Parcel parcel, int i2) {
        int iA = H.c.a(parcel);
        H.c.i(parcel, 1, c0058f.f295i);
        H.c.i(parcel, 2, c0058f.f296j);
        H.c.i(parcel, 3, c0058f.f297k);
        H.c.n(parcel, 4, c0058f.f298l, false);
        H.c.h(parcel, 5, c0058f.f299m, false);
        H.c.p(parcel, 6, c0058f.f300n, i2, false);
        H.c.e(parcel, 7, c0058f.f301o, false);
        H.c.m(parcel, 8, c0058f.f302p, i2, false);
        H.c.p(parcel, 10, c0058f.f303q, i2, false);
        H.c.p(parcel, 11, c0058f.f304r, i2, false);
        H.c.c(parcel, 12, c0058f.f305s);
        H.c.i(parcel, 13, c0058f.f306t);
        H.c.c(parcel, 14, c0058f.f307u);
        H.c.n(parcel, 15, c0058f.d(), false);
        H.c.b(parcel, iA);
    }

    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iU = H.b.u(parcel);
        Scope[] scopeArr = C0058f.f293w;
        Bundle bundle = new Bundle();
        C0040d[] c0040dArr = C0058f.f294x;
        C0040d[] c0040dArr2 = c0040dArr;
        String strD = null;
        IBinder iBinderO = null;
        Account account = null;
        String strD2 = null;
        int iP = 0;
        int iP2 = 0;
        int iP3 = 0;
        boolean zJ = false;
        int iP4 = 0;
        boolean zJ2 = false;
        while (parcel.dataPosition() < iU) {
            int iN = H.b.n(parcel);
            switch (H.b.i(iN)) {
                case 1:
                    iP = H.b.p(parcel, iN);
                    break;
                case Cocos2dxHelper.NETWORK_TYPE_WWAN /* 2 */:
                    iP2 = H.b.p(parcel, iN);
                    break;
                case 3:
                    iP3 = H.b.p(parcel, iN);
                    break;
                case Platform.INFO /* 4 */:
                    strD = H.b.d(parcel, iN);
                    break;
                case Platform.WARN /* 5 */:
                    iBinderO = H.b.o(parcel, iN);
                    break;
                case 6:
                    scopeArr = (Scope[]) H.b.f(parcel, iN, Scope.CREATOR);
                    break;
                case 7:
                    bundle = H.b.a(parcel, iN);
                    break;
                case 8:
                    account = (Account) H.b.c(parcel, iN, Account.CREATOR);
                    break;
                case 9:
                default:
                    H.b.t(parcel, iN);
                    break;
                case 10:
                    c0040dArr = (C0040d[]) H.b.f(parcel, iN, C0040d.CREATOR);
                    break;
                case 11:
                    c0040dArr2 = (C0040d[]) H.b.f(parcel, iN, C0040d.CREATOR);
                    break;
                case 12:
                    zJ = H.b.j(parcel, iN);
                    break;
                case 13:
                    iP4 = H.b.p(parcel, iN);
                    break;
                case 14:
                    zJ2 = H.b.j(parcel, iN);
                    break;
                case 15:
                    strD2 = H.b.d(parcel, iN);
                    break;
            }
        }
        H.b.h(parcel, iU);
        return new C0058f(iP, iP2, iP3, strD, iBinderO, scopeArr, bundle, account, c0040dArr, c0040dArr2, zJ, iP4, zJ2, strD2);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i2) {
        return new C0058f[i2];
    }
}
