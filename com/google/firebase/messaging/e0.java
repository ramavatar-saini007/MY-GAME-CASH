package com.google.firebase.messaging;

import a0.AbstractC0091i;
import android.content.Context;
import android.os.Build;
import android.util.Log;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
class e0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final long f2705i = TimeUnit.HOURS.toSeconds(8);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f2706a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final I f2707b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final D f2708c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final FirebaseMessaging f2709d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ScheduledExecutorService f2711f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final c0 f2713h;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map f2710e = new p000a.a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f2712g = false;

    private e0(FirebaseMessaging firebaseMessaging, I i2, c0 c0Var, D d2, Context context, ScheduledExecutorService scheduledExecutorService) {
        this.f2709d = firebaseMessaging;
        this.f2707b = i2;
        this.f2713h = c0Var;
        this.f2708c = d2;
        this.f2706a = context;
        this.f2711f = scheduledExecutorService;
    }

    private void b(b0 b0Var, a0.j jVar) {
        ArrayDeque arrayDeque;
        synchronized (this.f2710e) {
            try {
                String strE = b0Var.e();
                if (this.f2710e.containsKey(strE)) {
                    arrayDeque = (ArrayDeque) this.f2710e.get(strE);
                } else {
                    ArrayDeque arrayDeque2 = new ArrayDeque();
                    this.f2710e.put(strE, arrayDeque2);
                    arrayDeque = arrayDeque2;
                }
                arrayDeque.add(jVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void c(AbstractC0091i abstractC0091i) throws IOException {
        try {
            a0.l.b(abstractC0091i, 30L, TimeUnit.SECONDS);
        } catch (InterruptedException e2) {
            e = e2;
            throw new IOException("SERVICE_NOT_AVAILABLE", e);
        } catch (ExecutionException e3) {
            Throwable cause = e3.getCause();
            if (cause instanceof IOException) {
                throw ((IOException) cause);
            }
            if (!(cause instanceof RuntimeException)) {
                throw new IOException(e3);
            }
            throw ((RuntimeException) cause);
        } catch (TimeoutException e4) {
            e = e4;
            throw new IOException("SERVICE_NOT_AVAILABLE", e);
        }
    }

    private void d(String str) throws IOException {
        c(this.f2708c.k(this.f2709d.k(), str));
    }

    private void e(String str) throws IOException {
        c(this.f2708c.l(this.f2709d.k(), str));
    }

    static AbstractC0091i f(final FirebaseMessaging firebaseMessaging, final I i2, final D d2, final Context context, final ScheduledExecutorService scheduledExecutorService) {
        return a0.l.c(scheduledExecutorService, new Callable() { // from class: com.google.firebase.messaging.d0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return e0.j(context, scheduledExecutorService, firebaseMessaging, i2, d2);
            }
        });
    }

    static boolean h() {
        return Log.isLoggable("FirebaseMessaging", 3) || (Build.VERSION.SDK_INT == 23 && Log.isLoggable("FirebaseMessaging", 3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ e0 j(Context context, ScheduledExecutorService scheduledExecutorService, FirebaseMessaging firebaseMessaging, I i2, D d2) {
        return new e0(firebaseMessaging, i2, c0.b(context, scheduledExecutorService), d2, context, scheduledExecutorService);
    }

    private void k(b0 b0Var) {
        synchronized (this.f2710e) {
            try {
                String strE = b0Var.e();
                if (this.f2710e.containsKey(strE)) {
                    ArrayDeque arrayDeque = (ArrayDeque) this.f2710e.get(strE);
                    a0.j jVar = (a0.j) arrayDeque.poll();
                    if (jVar != null) {
                        jVar.c(null);
                    }
                    if (arrayDeque.isEmpty()) {
                        this.f2710e.remove(strE);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void p() {
        if (i()) {
            return;
        }
        t(0L);
    }

    boolean g() {
        return this.f2713h.c() != null;
    }

    synchronized boolean i() {
        return this.f2712g;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002c  */
    boolean l(b0 b0Var) throws IOException {
        byte b2;
        try {
            String strB = b0Var.b();
            int iHashCode = strB.hashCode();
            if (iHashCode != 83) {
                if (iHashCode == 85 && strB.equals("U")) {
                    b2 = 1;
                } else {
                    b2 = -1;
                }
            } else if (strB.equals("S")) {
                b2 = 0;
            } else {
                b2 = -1;
            }
            if (b2 == 0) {
                d(b0Var.c());
                if (h()) {
                    Log.d("FirebaseMessaging", "Subscribe to topic: " + b0Var.c() + " succeeded.");
                }
            } else if (b2 == 1) {
                e(b0Var.c());
                if (h()) {
                    Log.d("FirebaseMessaging", "Unsubscribe from topic: " + b0Var.c() + " succeeded.");
                }
            } else if (h()) {
                Log.d("FirebaseMessaging", "Unknown topic operation" + b0Var + ".");
            }
            return true;
        } catch (IOException e2) {
            if (!"SERVICE_NOT_AVAILABLE".equals(e2.getMessage()) && !"INTERNAL_SERVER_ERROR".equals(e2.getMessage())) {
                if (e2.getMessage() != null) {
                    throw e2;
                }
                Log.e("FirebaseMessaging", "Topic operation failed without exception message. Will retry Topic operation.");
                return false;
            }
            Log.e("FirebaseMessaging", "Topic operation failed: " + e2.getMessage() + ". Will retry Topic operation.");
            return false;
        }
    }

    void m(Runnable runnable, long j2) {
        this.f2711f.schedule(runnable, j2, TimeUnit.SECONDS);
    }

    AbstractC0091i n(b0 b0Var) {
        this.f2713h.a(b0Var);
        a0.j jVar = new a0.j();
        b(b0Var, jVar);
        return jVar.a();
    }

    synchronized void o(boolean z2) {
        this.f2712g = z2;
    }

    void q() {
        if (g()) {
            p();
        }
    }

    AbstractC0091i r(String str) {
        AbstractC0091i abstractC0091iN = n(b0.f(str));
        q();
        return abstractC0091iN;
    }

    boolean s() {
        while (true) {
            synchronized (this) {
                try {
                    b0 b0VarC = this.f2713h.c();
                    if (b0VarC == null) {
                        if (h()) {
                            Log.d("FirebaseMessaging", "topic sync succeeded");
                        }
                        return true;
                    }
                    if (!l(b0VarC)) {
                        return false;
                    }
                    this.f2713h.e(b0VarC);
                    k(b0VarC);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    void t(long j2) {
        m(new f0(this, this.f2706a, this.f2707b, Math.min(Math.max(30L, 2 * j2), f2705i)), j2);
        o(true);
    }

    AbstractC0091i u(String str) {
        AbstractC0091i abstractC0091iN = n(b0.g(str));
        q();
        return abstractC0091iN;
    }
}
