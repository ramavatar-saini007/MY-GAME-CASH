package Y;

import android.os.Parcel;
import org.cocos2dx.okhttp3.internal.platform.Platform;

/* JADX INFO: loaded from: classes.dex */
public abstract class e extends Q.b implements f {
    public e() {
        super("com.google.android.gms.signin.internal.ISignInCallbacks");
    }

    @Override // Q.b
    protected final boolean L(int i2, Parcel parcel, Parcel parcel2, int i3) {
        switch (i2) {
            case 3:
                Q.c.b(parcel);
                break;
            case Platform.INFO /* 4 */:
                Q.c.b(parcel);
                break;
            case Platform.WARN /* 5 */:
            default:
                return false;
            case 6:
                Q.c.b(parcel);
                break;
            case 7:
                Q.c.b(parcel);
                break;
            case 8:
                l lVar = (l) Q.c.a(parcel, l.CREATOR);
                Q.c.b(parcel);
                C(lVar);
                break;
            case 9:
                Q.c.b(parcel);
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
