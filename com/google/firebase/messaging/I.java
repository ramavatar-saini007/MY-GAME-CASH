package com.google.firebase.messaging;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.util.Log;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f2598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f2599b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f2600c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f2601d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f2602e = 0;

    I(Context context) {
        this.f2598a = context;
    }

    static String c(b0.d dVar) {
        String strD = dVar.m().d();
        if (strD != null) {
            return strD;
        }
        String strC = dVar.m().c();
        if (!strC.startsWith("1:")) {
            return strC;
        }
        String[] strArrSplit = strC.split(":");
        if (strArrSplit.length < 2) {
            return null;
        }
        String str = strArrSplit[1];
        if (str.isEmpty()) {
            return null;
        }
        return str;
    }

    private PackageInfo f(String str) {
        try {
            return this.f2598a.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException e2) {
            Log.w("FirebaseMessaging", "Failed to find package " + e2);
            return null;
        }
    }

    private synchronized void h() {
        PackageInfo packageInfoF = f(this.f2598a.getPackageName());
        if (packageInfoF != null) {
            this.f2599b = Integer.toString(packageInfoF.versionCode);
            this.f2600c = packageInfoF.versionName;
        }
    }

    synchronized String a() {
        try {
            if (this.f2599b == null) {
                h();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f2599b;
    }

    synchronized String b() {
        try {
            if (this.f2600c == null) {
                h();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f2600c;
    }

    synchronized int d() {
        PackageInfo packageInfoF;
        try {
            if (this.f2601d == 0 && (packageInfoF = f("com.google.android.gms")) != null) {
                this.f2601d = packageInfoF.versionCode;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f2601d;
    }

    synchronized int e() {
        int i2 = this.f2602e;
        if (i2 != 0) {
            return i2;
        }
        PackageManager packageManager = this.f2598a.getPackageManager();
        if (packageManager.checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
            Log.e("FirebaseMessaging", "Google Play services missing or without correct permission.");
            return 0;
        }
        if (!K.k.h()) {
            Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
            intent.setPackage("com.google.android.gms");
            List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 0);
            if (listQueryIntentServices != null && listQueryIntentServices.size() > 0) {
                this.f2602e = 1;
                return 1;
            }
        }
        Intent intent2 = new Intent("com.google.iid.TOKEN_REQUEST");
        intent2.setPackage("com.google.android.gms");
        List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent2, 0);
        if (listQueryBroadcastReceivers != null && listQueryBroadcastReceivers.size() > 0) {
            this.f2602e = 2;
            return 2;
        }
        Log.w("FirebaseMessaging", "Failed to resolve IID implementation package, falling back");
        if (K.k.h()) {
            this.f2602e = 2;
        } else {
            this.f2602e = 1;
        }
        return this.f2602e;
    }

    boolean g() {
        return e() != 0;
    }
}
