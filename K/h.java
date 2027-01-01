package K;

import D.AbstractC0050n;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Boolean f380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Boolean f381b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Boolean f382c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Boolean f383d;

    public static boolean a(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (f383d == null) {
            boolean z2 = false;
            if (k.h() && packageManager.hasSystemFeature("android.hardware.type.automotive")) {
                z2 = true;
            }
            f383d = Boolean.valueOf(z2);
        }
        return f383d.booleanValue();
    }

    public static boolean b() {
        int i2 = AbstractC0050n.f128a;
        return "user".equals(Build.TYPE);
    }

    public static boolean c(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (f380a == null) {
            boolean z2 = false;
            if (k.e() && packageManager.hasSystemFeature("android.hardware.type.watch")) {
                z2 = true;
            }
            f380a = Boolean.valueOf(z2);
        }
        return f380a.booleanValue();
    }

    public static boolean d(Context context) {
        if (c(context) && !k.g()) {
            return true;
        }
        if (e(context)) {
            return !k.h() || k.k();
        }
        return false;
    }

    public static boolean e(Context context) {
        if (f381b == null) {
            boolean z2 = false;
            if (k.f() && context.getPackageManager().hasSystemFeature("cn.google")) {
                z2 = true;
            }
            f381b = Boolean.valueOf(z2);
        }
        return f381b.booleanValue();
    }

    public static boolean f(Context context) {
        if (f382c == null) {
            boolean z2 = true;
            if (!context.getPackageManager().hasSystemFeature("android.hardware.type.iot") && !context.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) {
                z2 = false;
            }
            f382c = Boolean.valueOf(z2);
        }
        return f382c.booleanValue();
    }
}
