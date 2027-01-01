package C;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.util.Log;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f71a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f72b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f73c = 0;

    public x(Context context) {
        this.f71a = context;
    }

    public final synchronized int a() {
        PackageInfo packageInfoE;
        if (this.f72b == 0) {
            try {
                packageInfoE = M.e.a(this.f71a).e("com.google.android.gms", 0);
            } catch (PackageManager.NameNotFoundException e2) {
                String strValueOf = String.valueOf(e2);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 23);
                sb.append("Failed to find package ");
                sb.append(strValueOf);
                Log.w("Metadata", sb.toString());
                packageInfoE = null;
            }
            if (packageInfoE != null) {
                this.f72b = packageInfoE.versionCode;
            }
        }
        return this.f72b;
    }

    public final synchronized int b() {
        int i2 = this.f73c;
        if (i2 != 0) {
            return i2;
        }
        PackageManager packageManager = this.f71a.getPackageManager();
        if (M.e.a(this.f71a).b("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
            Log.e("Metadata", "Google Play services missing or without correct permission.");
            return 0;
        }
        int i3 = 1;
        if (!K.k.h()) {
            Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
            intent.setPackage("com.google.android.gms");
            List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 0);
            if (listQueryIntentServices != null && listQueryIntentServices.size() > 0) {
                this.f73c = 1;
                return 1;
            }
        }
        Intent intent2 = new Intent("com.google.iid.TOKEN_REQUEST");
        intent2.setPackage("com.google.android.gms");
        List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent2, 0);
        if (listQueryBroadcastReceivers != null && listQueryBroadcastReceivers.size() > 0) {
            this.f73c = 2;
            return 2;
        }
        Log.w("Metadata", "Failed to resolve IID implementation package, falling back");
        if (K.k.h()) {
            this.f73c = 2;
            i3 = 2;
        } else {
            this.f73c = 1;
        }
        return i3;
    }
}
