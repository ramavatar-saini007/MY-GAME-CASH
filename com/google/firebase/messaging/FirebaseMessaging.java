package com.google.firebase.messaging;

import G.AbstractC0066n;
import a0.AbstractC0091i;
import a0.InterfaceC0088f;
import a0.InterfaceC0090h;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.Keep;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class FirebaseMessaging {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final long f2576n = TimeUnit.HOURS.toSeconds(8);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static Z f2577o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    static p011l.g f2578p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    static ScheduledExecutorService f2579q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b0.d f2580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o0.e f2581b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f2582c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final D f2583d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final U f2584e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a f2585f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Executor f2586g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Executor f2587h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Executor f2588i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final AbstractC0091i f2589j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final I f2590k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f2591l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Application.ActivityLifecycleCallbacks f2592m;

    /* JADX INFO: Access modifiers changed from: private */
    class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final k0.d f2593a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f2594b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private k0.b f2595c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Boolean f2596d;

        a(k0.d dVar) {
            this.f2593a = dVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void d(k0.a aVar) {
            if (c()) {
                FirebaseMessaging.this.G();
            }
        }

        private Boolean e() {
            ApplicationInfo applicationInfo;
            Bundle bundle;
            Context contextJ = FirebaseMessaging.this.f2580a.j();
            SharedPreferences sharedPreferences = contextJ.getSharedPreferences("com.google.firebase.messaging", 0);
            if (sharedPreferences.contains("auto_init")) {
                return Boolean.valueOf(sharedPreferences.getBoolean("auto_init", false));
            }
            try {
                PackageManager packageManager = contextJ.getPackageManager();
                if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(contextJ.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_messaging_auto_init_enabled")) {
                    return null;
                }
                return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_messaging_auto_init_enabled"));
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        }

        synchronized void b() {
            try {
                if (this.f2594b) {
                    return;
                }
                Boolean boolE = e();
                this.f2596d = boolE;
                if (boolE == null) {
                    k0.b bVar = new k0.b() { // from class: com.google.firebase.messaging.A
                        @Override // k0.b
                        public final void a(k0.a aVar) {
                            this.f2563a.d(aVar);
                        }
                    };
                    this.f2595c = bVar;
                    this.f2593a.a(b0.a.class, bVar);
                }
                this.f2594b = true;
            } catch (Throwable th) {
                throw th;
            }
        }

        synchronized boolean c() {
            Boolean bool;
            try {
                b();
                bool = this.f2596d;
            } catch (Throwable th) {
                throw th;
            }
            return bool != null ? bool.booleanValue() : FirebaseMessaging.this.f2580a.s();
        }
    }

    FirebaseMessaging(b0.d dVar, m0.a aVar, n0.b bVar, n0.b bVar2, o0.e eVar, p011l.g gVar, k0.d dVar2) {
        this(dVar, aVar, bVar, bVar2, eVar, gVar, dVar2, new I(dVar.j()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void A(e0 e0Var) {
        if (u()) {
            e0Var.q();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void B() {
        O.c(this.f2582c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ AbstractC0091i C(String str, e0 e0Var) {
        return e0Var.r(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ AbstractC0091i D(String str, e0 e0Var) {
        return e0Var.u(str);
    }

    private synchronized void F() {
        if (!this.f2591l) {
            I(0L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G() {
        if (J(r())) {
            F();
        }
    }

    @Keep
    static synchronized FirebaseMessaging getInstance(b0.d dVar) {
        FirebaseMessaging firebaseMessaging;
        firebaseMessaging = (FirebaseMessaging) dVar.i(FirebaseMessaging.class);
        AbstractC0066n.j(firebaseMessaging, "Firebase Messaging component is not present");
        return firebaseMessaging;
    }

    public static synchronized FirebaseMessaging n() {
        return getInstance(b0.d.k());
    }

    private static synchronized Z o(Context context) {
        try {
            if (f2577o == null) {
                f2577o = new Z(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f2577o;
    }

    private String p() {
        return "[DEFAULT]".equals(this.f2580a.l()) ? "" : this.f2580a.n();
    }

    public static p011l.g s() {
        return f2578p;
    }

    private void t(String str) {
        if ("[DEFAULT]".equals(this.f2580a.l())) {
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                Log.d("FirebaseMessaging", "Invoking onNewToken for app: " + this.f2580a.l());
            }
            Intent intent = new Intent("com.google.firebase.messaging.NEW_TOKEN");
            intent.putExtra("token", str);
            new C0425n(this.f2582c).i(intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ AbstractC0091i w(final String str, final Z.a aVar) {
        return this.f2583d.e().o(this.f2588i, new InterfaceC0090h() { // from class: com.google.firebase.messaging.z
            @Override // a0.InterfaceC0090h
            public final AbstractC0091i a(Object obj) {
                return this.f2771a.x(str, aVar, (String) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ AbstractC0091i x(String str, Z.a aVar, String str2) {
        o(this.f2582c).f(p(), str, str2, this.f2590k.a());
        if (aVar == null || !str2.equals(aVar.f2656a)) {
            t(str2);
        }
        return a0.l.e(str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void y(a0.j jVar) {
        try {
            jVar.c(k());
        } catch (Exception e2) {
            jVar.b(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void z() {
        if (u()) {
            G();
        }
    }

    synchronized void E(boolean z2) {
        this.f2591l = z2;
    }

    public AbstractC0091i H(final String str) {
        return this.f2589j.n(new InterfaceC0090h() { // from class: com.google.firebase.messaging.r
            @Override // a0.InterfaceC0090h
            public final AbstractC0091i a(Object obj) {
                return FirebaseMessaging.C(str, (e0) obj);
            }
        });
    }

    synchronized void I(long j2) {
        l(new a0(this, Math.min(Math.max(30L, 2 * j2), f2576n)), j2);
        this.f2591l = true;
    }

    boolean J(Z.a aVar) {
        return aVar == null || aVar.b(this.f2590k.a());
    }

    public AbstractC0091i K(final String str) {
        return this.f2589j.n(new InterfaceC0090h() { // from class: com.google.firebase.messaging.x
            @Override // a0.InterfaceC0090h
            public final AbstractC0091i a(Object obj) {
                return FirebaseMessaging.D(str, (e0) obj);
            }
        });
    }

    String k() throws IOException {
        final Z.a aVarR = r();
        if (!J(aVarR)) {
            return aVarR.f2656a;
        }
        final String strC = I.c(this.f2580a);
        try {
            return (String) a0.l.a(this.f2584e.b(strC, new U.a() { // from class: com.google.firebase.messaging.y
                @Override // com.google.firebase.messaging.U.a
                public final AbstractC0091i a() {
                    return this.f2768a.w(strC, aVarR);
                }
            }));
        } catch (InterruptedException | ExecutionException e2) {
            throw new IOException(e2);
        }
    }

    void l(Runnable runnable, long j2) {
        synchronized (FirebaseMessaging.class) {
            try {
                if (f2579q == null) {
                    f2579q = new ScheduledThreadPoolExecutor(1, new L.a("TAG"));
                }
                f2579q.schedule(runnable, j2, TimeUnit.SECONDS);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    Context m() {
        return this.f2582c;
    }

    public AbstractC0091i q() {
        final a0.j jVar = new a0.j();
        this.f2586g.execute(new Runnable() { // from class: com.google.firebase.messaging.w
            @Override // java.lang.Runnable
            public final void run() {
                this.f2765i.y(jVar);
            }
        });
        return jVar.a();
    }

    Z.a r() {
        return o(this.f2582c).d(p(), I.c(this.f2580a));
    }

    public boolean u() {
        return this.f2585f.c();
    }

    boolean v() {
        return this.f2590k.g();
    }

    FirebaseMessaging(b0.d dVar, m0.a aVar, n0.b bVar, n0.b bVar2, o0.e eVar, p011l.g gVar, k0.d dVar2, I i2) {
        this(dVar, aVar, eVar, gVar, dVar2, i2, new D(dVar, i2, bVar, bVar2, eVar), AbstractC0426o.f(), AbstractC0426o.c(), AbstractC0426o.b());
    }

    FirebaseMessaging(b0.d dVar, m0.a aVar, o0.e eVar, p011l.g gVar, k0.d dVar2, I i2, D d2, Executor executor, Executor executor2, Executor executor3) {
        this.f2591l = false;
        f2578p = gVar;
        this.f2580a = dVar;
        this.f2581b = eVar;
        this.f2585f = new a(dVar2);
        Context contextJ = dVar.j();
        this.f2582c = contextJ;
        C0428q c0428q = new C0428q();
        this.f2592m = c0428q;
        this.f2590k = i2;
        this.f2587h = executor;
        this.f2583d = d2;
        this.f2584e = new U(executor);
        this.f2586g = executor2;
        this.f2588i = executor3;
        Context contextJ2 = dVar.j();
        if (contextJ2 instanceof Application) {
            ((Application) contextJ2).registerActivityLifecycleCallbacks(c0428q);
        } else {
            Log.w("FirebaseMessaging", "Context " + contextJ2 + " was not an application, can't register for lifecycle callbacks. Some notification events may be dropped as a result.");
        }
        if (aVar != null) {
            aVar.a(new m0.a.InterfaceC0014a() { // from class: com.google.firebase.messaging.s
            });
        }
        executor2.execute(new Runnable() { // from class: com.google.firebase.messaging.t
            @Override // java.lang.Runnable
            public final void run() {
                this.f2762i.z();
            }
        });
        AbstractC0091i abstractC0091iF = e0.f(this, i2, d2, contextJ, AbstractC0426o.g());
        this.f2589j = abstractC0091iF;
        abstractC0091iF.e(executor2, new InterfaceC0088f() { // from class: com.google.firebase.messaging.u
            @Override // a0.InterfaceC0088f
            public final void c(Object obj) {
                this.f2763a.A((e0) obj);
            }
        });
        executor2.execute(new Runnable() { // from class: com.google.firebase.messaging.v
            @Override // java.lang.Runnable
            public final void run() {
                this.f2764i.B();
            }
        });
    }
}
