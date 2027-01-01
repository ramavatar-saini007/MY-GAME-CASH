package s0;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import k0.c;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f3862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SharedPreferences f3863b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f3864c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f3865d;

    public a(Context context, String str, c cVar) {
        Context contextA = a(context);
        this.f3862a = contextA;
        this.f3863b = contextA.getSharedPreferences("com.google.firebase.common.prefs:" + str, 0);
        this.f3864c = cVar;
        this.f3865d = c();
    }

    private static Context a(Context context) {
        return Build.VERSION.SDK_INT < 24 ? context : p003d.c.b(context);
    }

    private boolean c() {
        return this.f3863b.contains("firebase_data_collection_default_enabled") ? this.f3863b.getBoolean("firebase_data_collection_default_enabled", true) : d();
    }

    private boolean d() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            PackageManager packageManager = this.f3862a.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(this.f3862a.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_data_collection_default_enabled")) {
                return true;
            }
            return applicationInfo.metaData.getBoolean("firebase_data_collection_default_enabled");
        } catch (PackageManager.NameNotFoundException unused) {
            return true;
        }
    }

    public synchronized boolean b() {
        return this.f3865d;
    }
}
