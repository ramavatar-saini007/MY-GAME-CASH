package b0;

import G.AbstractC0065m;
import G.AbstractC0066n;
import K.l;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.common.api.internal.ComponentCallbacks2C0096a;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.components.ComponentDiscoveryService;
import d0.C0440d;
import d0.o;
import d0.x;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p005f.m;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Object f637k = new Object();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final Executor f638l = new ExecutorC0006d();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final Map f639m = new p000a.a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f640a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f641b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final k f642c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final o f643d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final x f646g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final n0.b f647h;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicBoolean f644e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AtomicBoolean f645f = new AtomicBoolean();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List f648i = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List f649j = new CopyOnWriteArrayList();

    public interface b {
        void a(boolean z2);
    }

    private static class c implements ComponentCallbacks2C0096a.InterfaceC0007a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static AtomicReference f650a = new AtomicReference();

        private c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void c(Context context) {
            if (K.k.a() && (context.getApplicationContext() instanceof Application)) {
                Application application = (Application) context.getApplicationContext();
                if (f650a.get() == null) {
                    c cVar = new c();
                    if (F.x.a(f650a, null, cVar)) {
                        ComponentCallbacks2C0096a.c(application);
                        ComponentCallbacks2C0096a.b().a(cVar);
                    }
                }
            }
        }

        @Override // com.google.android.gms.common.api.internal.ComponentCallbacks2C0096a.InterfaceC0007a
        public void a(boolean z2) {
            synchronized (d.f637k) {
                try {
                    for (d dVar : new ArrayList(d.f639m.values())) {
                        if (dVar.f644e.get()) {
                            dVar.x(z2);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: b0.d$d, reason: collision with other inner class name */
    private static class ExecutorC0006d implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final Handler f651a = new Handler(Looper.getMainLooper());

        private ExecutorC0006d() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            f651a.post(runnable);
        }
    }

    private static class e extends BroadcastReceiver {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static AtomicReference f652b = new AtomicReference();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f653a;

        public e(Context context) {
            this.f653a = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void b(Context context) {
            if (f652b.get() == null) {
                e eVar = new e(context);
                if (F.x.a(f652b, null, eVar)) {
                    context.registerReceiver(eVar, new IntentFilter("android.intent.action.USER_UNLOCKED"));
                }
            }
        }

        public void c() {
            this.f653a.unregisterReceiver(this);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            synchronized (d.f637k) {
                try {
                    Iterator it = d.f639m.values().iterator();
                    while (it.hasNext()) {
                        ((d) it.next()).o();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            c();
        }
    }

    protected d(final Context context, String str, k kVar) {
        this.f640a = (Context) AbstractC0066n.i(context);
        this.f641b = AbstractC0066n.e(str);
        this.f642c = (k) AbstractC0066n.i(kVar);
        w0.c.b("Firebase");
        w0.c.b("ComponentDiscovery");
        List listB = d0.g.c(context, ComponentDiscoveryService.class).b();
        w0.c.a();
        w0.c.b("Runtime");
        o oVarE = o.h(f638l).d(listB).c(new FirebaseCommonRegistrar()).b(C0440d.q(context, Context.class, new Class[0])).b(C0440d.q(this, d.class, new Class[0])).b(C0440d.q(kVar, k.class, new Class[0])).g(new w0.b()).e();
        this.f643d = oVarE;
        w0.c.a();
        this.f646g = new x(new n0.b() { // from class: b0.b
            @Override // n0.b
            public final Object get() {
                return this.f634a.u(context);
            }
        });
        this.f647h = oVarE.b(l0.g.class);
        g(new b() { // from class: b0.c
            @Override // b0.d.b
            public final void a(boolean z2) {
                this.f636a.v(z2);
            }
        });
        w0.c.a();
    }

    private void h() {
        AbstractC0066n.m(!this.f645f.get(), "FirebaseApp was deleted");
    }

    public static d k() {
        d dVar;
        synchronized (f637k) {
            try {
                dVar = (d) f639m.get("[DEFAULT]");
                if (dVar == null) {
                    throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + l.a() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
        if (!m.a(this.f640a)) {
            Log.i("FirebaseApp", "Device in Direct Boot Mode: postponing initialization of Firebase APIs for app " + l());
            e.b(this.f640a);
            return;
        }
        Log.i("FirebaseApp", "Device unlocked: initializing all Firebase APIs for app " + l());
        this.f643d.k(t());
        ((l0.g) this.f647h.get()).n();
    }

    public static d p(Context context) {
        synchronized (f637k) {
            try {
                if (f639m.containsKey("[DEFAULT]")) {
                    return k();
                }
                k kVarA = k.a(context);
                if (kVarA == null) {
                    Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                    return null;
                }
                return q(context, kVarA);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static d q(Context context, k kVar) {
        return r(context, kVar, "[DEFAULT]");
    }

    public static d r(Context context, k kVar, String str) {
        d dVar;
        c.c(context);
        String strW = w(str);
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (f637k) {
            Map map = f639m;
            AbstractC0066n.m(!map.containsKey(strW), "FirebaseApp name " + strW + " already exists!");
            AbstractC0066n.j(context, "Application context cannot be null.");
            dVar = new d(context, strW, kVar);
            map.put(strW, dVar);
        }
        dVar.o();
        return dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ s0.a u(Context context) {
        return new s0.a(context, n(), (k0.c) this.f643d.a(k0.c.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void v(boolean z2) {
        if (z2) {
            return;
        }
        ((l0.g) this.f647h.get()).n();
    }

    private static String w(String str) {
        return str.trim();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x(boolean z2) {
        Log.d("FirebaseApp", "Notifying background state change listeners.");
        Iterator it = this.f648i.iterator();
        while (it.hasNext()) {
            ((b) it.next()).a(z2);
        }
    }

    public boolean equals(Object obj) {
        if (obj instanceof d) {
            return this.f641b.equals(((d) obj).l());
        }
        return false;
    }

    public void g(b bVar) {
        h();
        if (this.f644e.get() && ComponentCallbacks2C0096a.b().d()) {
            bVar.a(true);
        }
        this.f648i.add(bVar);
    }

    public int hashCode() {
        return this.f641b.hashCode();
    }

    public Object i(Class cls) {
        h();
        return this.f643d.a(cls);
    }

    public Context j() {
        h();
        return this.f640a;
    }

    public String l() {
        h();
        return this.f641b;
    }

    public k m() {
        h();
        return this.f642c;
    }

    public String n() {
        return K.c.a(l().getBytes(Charset.defaultCharset())) + "+" + K.c.a(m().c().getBytes(Charset.defaultCharset()));
    }

    public boolean s() {
        h();
        return ((s0.a) this.f646g.get()).b();
    }

    public boolean t() {
        return "[DEFAULT]".equals(l());
    }

    public String toString() {
        return AbstractC0065m.c(this).a("name", this.f641b).a("options", this.f642c).toString();
    }
}
