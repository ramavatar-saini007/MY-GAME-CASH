package com.google.firebase.messaging;

import a0.AbstractC0091i;
import a0.InterfaceC0086d;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
abstract class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final long f2730a = TimeUnit.MINUTES.toMillis(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f2731b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Z.a f2732c;

    private static void b(Context context) {
        if (f2732c == null) {
            Z.a aVar = new Z.a(context, 1, "wake:com.google.firebase.iid.WakeLockHolder");
            f2732c = aVar;
            aVar.d(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void c(Intent intent) {
        synchronized (f2731b) {
            try {
                if (f2732c != null && d(intent)) {
                    g(intent, false);
                    f2732c.c();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static boolean d(Intent intent) {
        return intent.getBooleanExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", false);
    }

    static void f(Context context, m0 m0Var, final Intent intent) {
        synchronized (f2731b) {
            try {
                b(context);
                boolean zD = d(intent);
                g(intent, true);
                if (!zD) {
                    f2732c.a(f2730a);
                }
                m0Var.c(intent).b(new InterfaceC0086d() { // from class: com.google.firebase.messaging.g0
                    @Override // a0.InterfaceC0086d
                    public final void a(AbstractC0091i abstractC0091i) {
                        h0.c(intent);
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void g(Intent intent, boolean z2) {
        intent.putExtra("com.google.firebase.iid.WakeLockHolder.wakefulintent", z2);
    }

    static ComponentName h(Context context, Intent intent) {
        synchronized (f2731b) {
            try {
                b(context);
                boolean zD = d(intent);
                g(intent, true);
                ComponentName componentNameStartService = context.startService(intent);
                if (componentNameStartService == null) {
                    return null;
                }
                if (!zD) {
                    f2732c.a(f2730a);
                }
                return componentNameStartService;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
