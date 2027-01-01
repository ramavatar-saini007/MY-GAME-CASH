package com.google.firebase.messaging;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.PowerManager;
import android.util.Log;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
class f0 implements Runnable {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final Object f2717n = new Object();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static Boolean f2718o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static Boolean f2719p;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Context f2720i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final I f2721j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final PowerManager.WakeLock f2722k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final e0 f2723l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final long f2724m;

    class a extends BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private f0 f2725a;

        public a(f0 f0Var) {
            this.f2725a = f0Var;
        }

        public void a() {
            if (f0.j()) {
                Log.d("FirebaseMessaging", "Connectivity change received registered");
            }
            f0.this.f2720i.registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        }

        @Override // android.content.BroadcastReceiver
        public synchronized void onReceive(Context context, Intent intent) {
            try {
                f0 f0Var = this.f2725a;
                if (f0Var == null) {
                    return;
                }
                if (f0Var.i()) {
                    if (f0.j()) {
                        Log.d("FirebaseMessaging", "Connectivity changed. Starting background sync.");
                    }
                    this.f2725a.f2723l.m(this.f2725a, 0L);
                    context.unregisterReceiver(this);
                    this.f2725a = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    f0(e0 e0Var, Context context, I i2, long j2) {
        this.f2723l = e0Var;
        this.f2720i = context;
        this.f2724m = j2;
        this.f2721j = i2;
        this.f2722k = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "wake:com.google.firebase.messaging");
    }

    private static String e(String str) {
        return "Missing Permission: " + str + ". This permission should normally be included by the manifest merger, but may needed to be manually added to your manifest";
    }

    private static boolean f(Context context) {
        boolean zBooleanValue;
        synchronized (f2717n) {
            try {
                Boolean bool = f2719p;
                Boolean boolValueOf = Boolean.valueOf(bool == null ? g(context, "android.permission.ACCESS_NETWORK_STATE", bool) : bool.booleanValue());
                f2719p = boolValueOf;
                zBooleanValue = boolValueOf.booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zBooleanValue;
    }

    private static boolean g(Context context, String str, Boolean bool) {
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean z2 = context.checkCallingOrSelfPermission(str) == 0;
        if (!z2 && Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", e(str));
        }
        return z2;
    }

    private static boolean h(Context context) {
        boolean zBooleanValue;
        synchronized (f2717n) {
            try {
                Boolean bool = f2718o;
                Boolean boolValueOf = Boolean.valueOf(bool == null ? g(context, "android.permission.WAKE_LOCK", bool) : bool.booleanValue());
                f2718o = boolValueOf;
                zBooleanValue = boolValueOf.booleanValue();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zBooleanValue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean i() {
        NetworkInfo activeNetworkInfo;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.f2720i.getSystemService("connectivity");
            activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
        } catch (Throwable th) {
            throw th;
        }
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean j() {
        return Log.isLoggable("FirebaseMessaging", 3) || (Build.VERSION.SDK_INT == 23 && Log.isLoggable("FirebaseMessaging", 3));
    }

    @Override // java.lang.Runnable
    public void run() {
        PowerManager.WakeLock wakeLock;
        if (h(this.f2720i)) {
            this.f2722k.acquire(AbstractC0416e.f2704a);
        }
        try {
            try {
                try {
                    this.f2723l.o(true);
                    if (!this.f2721j.g()) {
                        this.f2723l.o(false);
                        if (h(this.f2720i)) {
                            try {
                                this.f2722k.release();
                                return;
                            } catch (RuntimeException unused) {
                                Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
                                return;
                            }
                        }
                        return;
                    }
                    if (f(this.f2720i) && !i()) {
                        new a(this).a();
                        if (h(this.f2720i)) {
                            try {
                                this.f2722k.release();
                                return;
                            } catch (RuntimeException unused2) {
                                Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
                                return;
                            }
                        }
                        return;
                    }
                    if (this.f2723l.s()) {
                        this.f2723l.o(false);
                    } else {
                        this.f2723l.t(this.f2724m);
                    }
                    if (h(this.f2720i)) {
                        wakeLock = this.f2722k;
                        wakeLock.release();
                    }
                } catch (IOException e2) {
                    Log.e("FirebaseMessaging", "Failed to sync topics. Won't retry sync. " + e2.getMessage());
                    this.f2723l.o(false);
                    if (!h(this.f2720i)) {
                    } else {
                        wakeLock = this.f2722k;
                    }
                }
            } catch (Throwable th) {
                if (h(this.f2720i)) {
                    try {
                        this.f2722k.release();
                    } catch (RuntimeException unused3) {
                        Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
                    }
                }
                throw th;
            }
        } catch (RuntimeException unused4) {
            Log.i("FirebaseMessaging", "TopicsSyncTask's wakelock was already released due to timeout.");
        }
    }
}
