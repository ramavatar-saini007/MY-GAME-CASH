package com.google.firebase.installations;

import G.AbstractC0066n;
import a0.AbstractC0091i;
import a0.j;
import a0.l;
import android.text.TextUtils;
import d0.x;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class c implements o0.e {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final Object f2534m = new Object();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final ThreadFactory f2535n = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b0.d f2536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q0.c f2537b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final p0.c f2538c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final i f2539d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final x f2540e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final o0.g f2541f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Object f2542g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ExecutorService f2543h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final ExecutorService f2544i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f2545j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Set f2546k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final List f2547l;

    class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f2548a = new AtomicInteger(1);

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, String.format("firebase-installations-executor-%d", Integer.valueOf(this.f2548a.getAndIncrement())));
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f2549a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f2550b;

        static {
            int[] iArr = new int[q0.f.b.values().length];
            f2550b = iArr;
            try {
                iArr[q0.f.b.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2550b[q0.f.b.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2550b[q0.f.b.AUTH_ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[q0.d.b.values().length];
            f2549a = iArr2;
            try {
                iArr2[q0.d.b.OK.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f2549a[q0.d.b.BAD_CONFIG.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    c(final b0.d dVar, n0.b bVar) {
        this(new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), f2535n), dVar, new q0.c(dVar.j(), bVar), new p0.c(dVar), i.c(), new x(new n0.b() { // from class: o0.b
            @Override // n0.b
            public final Object get() {
                return com.google.firebase.installations.c.z(dVar);
            }
        }), new o0.g());
    }

    private void A() {
        AbstractC0066n.f(n(), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        AbstractC0066n.f(u(), "Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        AbstractC0066n.f(m(), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
        AbstractC0066n.b(i.h(n()), "Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.");
        AbstractC0066n.b(i.g(m()), "Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.");
    }

    private String B(p0.d dVar) {
        if ((!this.f2536a.l().equals("CHIME_ANDROID_SDK") && !this.f2536a.t()) || !dVar.m()) {
            return this.f2541f.a();
        }
        String strF = p().f();
        return TextUtils.isEmpty(strF) ? this.f2541f.a() : strF;
    }

    private p0.d C(p0.d dVar) throws d {
        q0.d dVarD = this.f2537b.d(m(), dVar.d(), u(), n(), (dVar.d() == null || dVar.d().length() != 11) ? null : p().i());
        int i2 = b.f2549a[dVarD.e().ordinal()];
        if (i2 == 1) {
            return dVar.s(dVarD.c(), dVarD.d(), this.f2539d.b(), dVarD.b().c(), dVarD.b().d());
        }
        if (i2 == 2) {
            return dVar.q("BAD CONFIG");
        }
        throw new d("Firebase Installations Service is unavailable. Please try again later.", d.a.UNAVAILABLE);
    }

    private void D(Exception exc) {
        synchronized (this.f2542g) {
            try {
                Iterator it = this.f2547l.iterator();
                while (it.hasNext()) {
                    if (((h) it.next()).b(exc)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void E(p0.d dVar) {
        synchronized (this.f2542g) {
            try {
                Iterator it = this.f2547l.iterator();
                while (it.hasNext()) {
                    if (((h) it.next()).a(dVar)) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private synchronized void F(String str) {
        this.f2545j = str;
    }

    private synchronized void G(p0.d dVar, p0.d dVar2) {
        if (this.f2546k.size() != 0 && !TextUtils.equals(dVar.d(), dVar2.d())) {
            Iterator it = this.f2546k.iterator();
            if (it.hasNext()) {
                p013n.b.a(it.next());
                dVar2.d();
                throw null;
            }
        }
    }

    private AbstractC0091i g() {
        j jVar = new j();
        i(new e(this.f2539d, jVar));
        return jVar.a();
    }

    private AbstractC0091i h() {
        j jVar = new j();
        i(new f(jVar));
        return jVar.a();
    }

    private void i(h hVar) {
        synchronized (this.f2542g) {
            this.f2547l.add(hVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public void w(boolean z2) {
        p0.d dVarC;
        p0.d dVarS = s();
        try {
            if (dVarS.i() || dVarS.l()) {
                dVarC = C(dVarS);
            } else {
                if (!z2 && !this.f2539d.f(dVarS)) {
                    return;
                }
                dVarC = l(dVarS);
            }
            v(dVarC);
            G(dVarS, dVarC);
            if (dVarC.k()) {
                F(dVarC.d());
            }
            if (dVarC.i()) {
                D(new d(d.a.BAD_CONFIG));
            } else if (dVarC.j()) {
                D(new IOException("Installation ID could not be validated with the Firebase servers (maybe it was deleted). Firebase Installations will need to create a new Installation ID and auth token. Please retry your last request."));
            } else {
                E(dVarC);
            }
        } catch (d e2) {
            D(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public final void y(final boolean z2) {
        p0.d dVarT = t();
        if (z2) {
            dVarT = dVarT.p();
        }
        E(dVarT);
        this.f2544i.execute(new Runnable() { // from class: o0.c
            @Override // java.lang.Runnable
            public final void run() {
                this.f3234i.w(z2);
            }
        });
    }

    private p0.d l(p0.d dVar) throws d {
        q0.f fVarE = this.f2537b.e(m(), dVar.d(), u(), dVar.f());
        int i2 = b.f2550b[fVarE.b().ordinal()];
        if (i2 == 1) {
            return dVar.o(fVarE.c(), fVarE.d(), this.f2539d.b());
        }
        if (i2 == 2) {
            return dVar.q("BAD CONFIG");
        }
        if (i2 != 3) {
            throw new d("Firebase Installations Service is unavailable. Please try again later.", d.a.UNAVAILABLE);
        }
        F(null);
        return dVar.r();
    }

    private synchronized String o() {
        return this.f2545j;
    }

    private p0.b p() {
        return (p0.b) this.f2540e.get();
    }

    public static c q() {
        return r(b0.d.k());
    }

    public static c r(b0.d dVar) {
        AbstractC0066n.b(dVar != null, "Null is not a valid value of FirebaseApp.");
        return (c) dVar.i(o0.e.class);
    }

    private p0.d s() {
        p0.d dVarD;
        synchronized (f2534m) {
            try {
                com.google.firebase.installations.b bVarA = com.google.firebase.installations.b.a(this.f2536a.j(), "generatefid.lock");
                try {
                    dVarD = this.f2538c.d();
                    if (bVarA != null) {
                        bVarA.b();
                    }
                } catch (Throwable th) {
                    if (bVarA != null) {
                        bVarA.b();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return dVarD;
    }

    private p0.d t() {
        p0.d dVarD;
        synchronized (f2534m) {
            try {
                com.google.firebase.installations.b bVarA = com.google.firebase.installations.b.a(this.f2536a.j(), "generatefid.lock");
                try {
                    dVarD = this.f2538c.d();
                    if (dVarD.j()) {
                        dVarD = this.f2538c.b(dVarD.t(B(dVarD)));
                    }
                    if (bVarA != null) {
                        bVarA.b();
                    }
                } catch (Throwable th) {
                    if (bVarA != null) {
                        bVarA.b();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return dVarD;
    }

    private void v(p0.d dVar) {
        synchronized (f2534m) {
            try {
                com.google.firebase.installations.b bVarA = com.google.firebase.installations.b.a(this.f2536a.j(), "generatefid.lock");
                try {
                    this.f2538c.b(dVar);
                    if (bVarA != null) {
                        bVarA.b();
                    }
                } catch (Throwable th) {
                    if (bVarA != null) {
                        bVarA.b();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void x() {
        y(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ p0.b z(b0.d dVar) {
        return new p0.b(dVar);
    }

    @Override // o0.e
    public AbstractC0091i a() {
        A();
        String strO = o();
        if (strO != null) {
            return l.e(strO);
        }
        AbstractC0091i abstractC0091iH = h();
        this.f2543h.execute(new Runnable() { // from class: o0.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f3232i.x();
            }
        });
        return abstractC0091iH;
    }

    @Override // o0.e
    public AbstractC0091i b(final boolean z2) {
        A();
        AbstractC0091i abstractC0091iG = g();
        this.f2543h.execute(new Runnable() { // from class: o0.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f3236i.y(z2);
            }
        });
        return abstractC0091iG;
    }

    String m() {
        return this.f2536a.m().b();
    }

    String n() {
        return this.f2536a.m().c();
    }

    String u() {
        return this.f2536a.m().e();
    }

    c(ExecutorService executorService, b0.d dVar, q0.c cVar, p0.c cVar2, i iVar, x xVar, o0.g gVar) {
        this.f2542g = new Object();
        this.f2546k = new HashSet();
        this.f2547l = new ArrayList();
        this.f2536a = dVar;
        this.f2537b = cVar;
        this.f2538c = cVar2;
        this.f2539d = iVar;
        this.f2540e = xVar;
        this.f2541f = gVar;
        this.f2543h = executorService;
        this.f2544i = new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), f2535n);
    }
}
