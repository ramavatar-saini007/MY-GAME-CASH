package M;

import K.k;
import android.app.AppOpsManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Binder;
import android.os.Process;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final Context f403a;

    public d(Context context) {
        this.f403a = context;
    }

    public int a(String str) {
        return this.f403a.checkCallingOrSelfPermission(str);
    }

    public int b(String str, String str2) {
        return this.f403a.getPackageManager().checkPermission(str, str2);
    }

    public ApplicationInfo c(String str, int i2) {
        return this.f403a.getPackageManager().getApplicationInfo(str, i2);
    }

    public CharSequence d(String str) {
        return this.f403a.getPackageManager().getApplicationLabel(this.f403a.getPackageManager().getApplicationInfo(str, 0));
    }

    public PackageInfo e(String str, int i2) {
        return this.f403a.getPackageManager().getPackageInfo(str, i2);
    }

    public boolean f() {
        String nameForUid;
        if (Binder.getCallingUid() == Process.myUid()) {
            return b.a(this.f403a);
        }
        if (!k.h() || (nameForUid = this.f403a.getPackageManager().getNameForUid(Binder.getCallingUid())) == null) {
            return false;
        }
        return this.f403a.getPackageManager().isInstantApp(nameForUid);
    }

    public final boolean g(int i2, String str) {
        if (k.d()) {
            try {
                AppOpsManager appOpsManager = (AppOpsManager) this.f403a.getSystemService("appops");
                if (appOpsManager == null) {
                    throw new NullPointerException("context.getSystemService(Context.APP_OPS_SERVICE) is null");
                }
                appOpsManager.checkPackage(i2, str);
                return true;
            } catch (SecurityException unused) {
                return false;
            }
        }
        String[] packagesForUid = this.f403a.getPackageManager().getPackagesForUid(i2);
        if (str != null && packagesForUid != null) {
            for (String str2 : packagesForUid) {
                if (str.equals(str2)) {
                    return true;
                }
            }
        }
        return false;
    }
}
