package D;

import G.AbstractC0065m;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import org.cocos2dx.lib.Cocos2dxHelper;
import org.cocos2dx.okhttp3.internal.platform.Platform;

/* JADX INFO: renamed from: D.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0038b extends H.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final int f110i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f111j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final PendingIntent f112k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String f113l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final C0038b f109m = new C0038b(0);
    public static final Parcelable.Creator<C0038b> CREATOR = new r();

    C0038b(int i2, int i3, PendingIntent pendingIntent, String str) {
        this.f110i = i2;
        this.f111j = i3;
        this.f112k = pendingIntent;
        this.f113l = str;
    }

    static String l(int i2) {
        if (i2 == 99) {
            return "UNFINISHED";
        }
        if (i2 == 1500) {
            return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        switch (i2) {
            case -1:
                return "UNKNOWN";
            case Cocos2dxHelper.NETWORK_TYPE_NONE /* 0 */:
                return "SUCCESS";
            case 1:
                return "SERVICE_MISSING";
            case Cocos2dxHelper.NETWORK_TYPE_WWAN /* 2 */:
                return "SERVICE_VERSION_UPDATE_REQUIRED";
            case 3:
                return "SERVICE_DISABLED";
            case Platform.INFO /* 4 */:
                return "SIGN_IN_REQUIRED";
            case Platform.WARN /* 5 */:
                return "INVALID_ACCOUNT";
            case 6:
                return "RESOLUTION_REQUIRED";
            case 7:
                return "NETWORK_ERROR";
            case 8:
                return "INTERNAL_ERROR";
            case 9:
                return "SERVICE_INVALID";
            case 10:
                return "DEVELOPER_ERROR";
            case 11:
                return "LICENSE_CHECK_FAILED";
            default:
                switch (i2) {
                    case 13:
                        return "CANCELED";
                    case 14:
                        return "TIMEOUT";
                    case 15:
                        return "INTERRUPTED";
                    case 16:
                        return "API_UNAVAILABLE";
                    case 17:
                        return "SIGN_IN_FAILED";
                    case 18:
                        return "SERVICE_UPDATING";
                    case 19:
                        return "SERVICE_MISSING_PERMISSION";
                    case 20:
                        return "RESTRICTED_PROFILE";
                    case 21:
                        return "API_VERSION_UPDATE_REQUIRED";
                    case 22:
                        return "RESOLUTION_ACTIVITY_NOT_FOUND";
                    case 23:
                        return "API_DISABLED";
                    case 24:
                        return "API_DISABLED_FOR_CONNECTION";
                    default:
                        return "UNKNOWN_ERROR_CODE(" + i2 + ")";
                }
        }
    }

    public int d() {
        return this.f111j;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C0038b)) {
            return false;
        }
        C0038b c0038b = (C0038b) obj;
        return this.f111j == c0038b.f111j && AbstractC0065m.a(this.f112k, c0038b.f112k) && AbstractC0065m.a(this.f113l, c0038b.f113l);
    }

    public String g() {
        return this.f113l;
    }

    public PendingIntent h() {
        return this.f112k;
    }

    public int hashCode() {
        return AbstractC0065m.b(Integer.valueOf(this.f111j), this.f112k, this.f113l);
    }

    public boolean j() {
        return (this.f111j == 0 || this.f112k == null) ? false : true;
    }

    public boolean k() {
        return this.f111j == 0;
    }

    public String toString() {
        AbstractC0065m.a aVarC = AbstractC0065m.c(this);
        aVarC.a("statusCode", l(this.f111j));
        aVarC.a("resolution", this.f112k);
        aVarC.a("message", this.f113l);
        return aVarC.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        int iA = H.c.a(parcel);
        H.c.i(parcel, 1, this.f110i);
        H.c.i(parcel, 2, d());
        H.c.m(parcel, 3, h(), i2, false);
        H.c.n(parcel, 4, g(), false);
        H.c.b(parcel, iA);
    }

    public C0038b(int i2) {
        this(i2, null, null);
    }

    public C0038b(int i2, PendingIntent pendingIntent) {
        this(i2, pendingIntent, null);
    }

    public C0038b(int i2, PendingIntent pendingIntent, String str) {
        this(1, i2, pendingIntent, str);
    }
}
