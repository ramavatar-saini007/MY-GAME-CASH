package M;

import K.k;
import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Boolean f402b;

    public static synchronized boolean a(Context context) {
        Boolean bool;
        Context applicationContext = context.getApplicationContext();
        Context context2 = f401a;
        if (context2 != null && (bool = f402b) != null && context2 == applicationContext) {
            return bool.booleanValue();
        }
        f402b = null;
        if (k.h()) {
            f402b = Boolean.valueOf(applicationContext.getPackageManager().isInstantApp());
        } else {
            try {
                context.getClassLoader().loadClass("com.google.android.instantapps.supervisor.InstantAppsRuntime");
                f402b = Boolean.TRUE;
            } catch (ClassNotFoundException unused) {
                f402b = Boolean.FALSE;
            }
        }
        f401a = applicationContext;
        return f402b.booleanValue();
    }
}
