package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.os.Build;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public abstract class I2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static volatile AbstractC0101a3 f999a = AbstractC0101a3.c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f1000b = new Object();

    public static boolean a(Context context, Uri uri) {
        String authority = uri.getAuthority();
        boolean z2 = false;
        if (!"com.google.android.gms.phenotype".equals(authority)) {
            Log.e("PhenotypeClientHelper", String.valueOf(authority).concat(" is an unsupported authority. Only com.google.android.gms.phenotype authority is supported."));
            return false;
        }
        if (f999a.b()) {
            return ((Boolean) f999a.a()).booleanValue();
        }
        synchronized (f1000b) {
            try {
                if (f999a.b()) {
                    return ((Boolean) f999a.a()).booleanValue();
                }
                try {
                    if (!"com.google.android.gms".equals(context.getPackageName())) {
                        ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.phenotype", Build.VERSION.SDK_INT < 29 ? 0 : 268435456);
                        if (providerInfoResolveContentProvider != null && "com.google.android.gms".equals(providerInfoResolveContentProvider.packageName)) {
                        }
                        f999a = AbstractC0101a3.d(Boolean.valueOf(z2));
                        return ((Boolean) f999a.a()).booleanValue();
                    }
                    if ((context.getPackageManager().getApplicationInfo("com.google.android.gms", 0).flags & 129) != 0) {
                        z2 = true;
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                }
                f999a = AbstractC0101a3.d(Boolean.valueOf(z2));
                return ((Boolean) f999a.a()).booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
