package com.google.firebase.messaging;

import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.app.NotificationManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: renamed from: com.google.firebase.messaging.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
class C0417f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f2714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f2715b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final J f2716c;

    public C0417f(Context context, J j2, ExecutorService executorService) {
        this.f2714a = executorService;
        this.f2715b = context;
        this.f2716c = j2;
    }

    private boolean b() {
        if (((KeyguardManager) this.f2715b.getSystemService("keyguard")).inKeyguardRestrictedInputMode()) {
            return false;
        }
        if (!K.k.f()) {
            SystemClock.sleep(10L);
        }
        int iMyPid = Process.myPid();
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) this.f2715b.getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return false;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.pid == iMyPid) {
                return runningAppProcessInfo.importance == 100;
            }
        }
        return false;
    }

    private void c(AbstractC0415d.a aVar) {
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Showing notification");
        }
        ((NotificationManager) this.f2715b.getSystemService("notification")).notify(aVar.f2697b, aVar.f2698c, aVar.f2696a.b());
    }

    private F d() {
        F fJ = F.j(this.f2716c.p("gcm.n.image"));
        if (fJ != null) {
            fJ.p(this.f2714a);
        }
        return fJ;
    }

    private void e(c.i.e eVar, F f2) {
        if (f2 == null) {
            return;
        }
        try {
            Bitmap bitmap = (Bitmap) a0.l.b(f2.n(), 5L, TimeUnit.SECONDS);
            eVar.o(bitmap);
            eVar.w(new c.i.b().h(bitmap).g(null));
        } catch (InterruptedException unused) {
            Log.w("FirebaseMessaging", "Interrupted while downloading image, showing notification without it");
            f2.close();
            Thread.currentThread().interrupt();
        } catch (ExecutionException e2) {
            Log.w("FirebaseMessaging", "Failed to download image: " + e2.getCause());
        } catch (TimeoutException unused2) {
            Log.w("FirebaseMessaging", "Failed to download image in time, showing notification without it");
            f2.close();
        }
    }

    boolean a() {
        if (this.f2716c.a("gcm.n.noui")) {
            return true;
        }
        if (b()) {
            return false;
        }
        F fD = d();
        AbstractC0415d.a aVarE = AbstractC0415d.e(this.f2715b, this.f2716c);
        e(aVarE.f2696a, fD);
        c(aVarE);
        return true;
    }
}
