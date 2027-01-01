package G;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public abstract class Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Object f215a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f216b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f217c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static int f218d;

    public static int a(Context context) {
        b(context);
        return f218d;
    }

    private static void b(Context context) {
        synchronized (f215a) {
            try {
                if (f216b) {
                    return;
                }
                f216b = true;
                try {
                    Bundle bundle = M.e.a(context).c(context.getPackageName(), 128).metaData;
                    if (bundle == null) {
                        return;
                    }
                    f217c = bundle.getString("com.google.app.id");
                    f218d = bundle.getInt("com.google.android.gms.version");
                } catch (PackageManager.NameNotFoundException e2) {
                    Log.wtf("MetadataValueReader", "This should never happen.", e2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
