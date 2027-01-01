package G;

import D.C0038b;
import D.C0040d;
import D.C0047k;
import android.accounts.Account;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.api.Scope;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: G.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0055c {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f236A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private volatile a0 f237B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    protected AtomicInteger f238C;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f240b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f241c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f242d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f243e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile String f244f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    m0 f245g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Context f246h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Looper f247i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final AbstractC0060h f248j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final C0047k f249k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final Handler f250l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Object f251m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Object f252n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private InterfaceC0063k f253o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected InterfaceC0002c f254p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private IInterface f255q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final ArrayList f256r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private X f257s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f258t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final a f259u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final b f260v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final int f261w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final String f262x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private volatile String f263y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private C0038b f264z;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private static final C0040d[] f235E = new C0040d[0];

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final String[] f234D = {"service_esmobile", "service_googleme"};

    /* JADX INFO: renamed from: G.c$a */
    public interface a {
        void a(int i2);

        void f(Bundle bundle);
    }

    /* JADX INFO: renamed from: G.c$b */
    public interface b {
        void e(C0038b c0038b);
    }

    /* JADX INFO: renamed from: G.c$c, reason: collision with other inner class name */
    public interface InterfaceC0002c {
        void b(C0038b c0038b);
    }

    /* JADX INFO: renamed from: G.c$d */
    protected class d implements InterfaceC0002c {
        public d() {
        }

        @Override // G.AbstractC0055c.InterfaceC0002c
        public final void b(C0038b c0038b) {
            if (c0038b.k()) {
                AbstractC0055c abstractC0055c = AbstractC0055c.this;
                abstractC0055c.o(null, abstractC0055c.C());
            } else if (AbstractC0055c.this.f260v != null) {
                AbstractC0055c.this.f260v.e(c0038b);
            }
        }
    }

    /* JADX INFO: renamed from: G.c$e */
    public interface e {
        void a();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    protected AbstractC0055c(Context context, Looper looper, int i2, a aVar, b bVar, String str) {
        AbstractC0060h abstractC0060hB = AbstractC0060h.b(context);
        C0047k c0047kF = C0047k.f();
        AbstractC0066n.i(aVar);
        AbstractC0066n.i(bVar);
        this(context, looper, abstractC0060hB, c0047kF, i2, aVar, bVar, str);
    }

    static /* bridge */ /* synthetic */ void c0(AbstractC0055c abstractC0055c, a0 a0Var) {
        abstractC0055c.f237B = a0Var;
        if (abstractC0055c.S()) {
            C0057e c0057e = a0Var.f233l;
            C0067o.b().c(c0057e == null ? null : c0057e.l());
        }
    }

    static /* bridge */ /* synthetic */ void d0(AbstractC0055c abstractC0055c, int i2) {
        int i3;
        int i4;
        synchronized (abstractC0055c.f251m) {
            i3 = abstractC0055c.f258t;
        }
        if (i3 == 3) {
            abstractC0055c.f236A = true;
            i4 = 5;
        } else {
            i4 = 4;
        }
        Handler handler = abstractC0055c.f250l;
        handler.sendMessage(handler.obtainMessage(i4, abstractC0055c.f238C.get(), 16));
    }

    static /* bridge */ /* synthetic */ boolean g0(AbstractC0055c abstractC0055c, int i2, int i3, IInterface iInterface) {
        synchronized (abstractC0055c.f251m) {
            try {
                if (abstractC0055c.f258t != i2) {
                    return false;
                }
                abstractC0055c.i0(i3, iInterface);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    static /* bridge */ /* synthetic */ boolean h0(AbstractC0055c abstractC0055c) {
        if (abstractC0055c.f236A || TextUtils.isEmpty(abstractC0055c.E()) || TextUtils.isEmpty(abstractC0055c.B())) {
            return false;
        }
        try {
            Class.forName(abstractC0055c.E());
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void i0(int i2, IInterface iInterface) {
        m0 m0Var;
        AbstractC0066n.a((i2 == 4) == (iInterface != null));
        synchronized (this.f251m) {
            try {
                this.f258t = i2;
                this.f255q = iInterface;
                if (i2 == 1) {
                    X x2 = this.f257s;
                    if (x2 != null) {
                        AbstractC0060h abstractC0060h = this.f248j;
                        String strC = this.f245g.c();
                        AbstractC0066n.i(strC);
                        abstractC0060h.e(strC, this.f245g.b(), this.f245g.a(), x2, X(), this.f245g.d());
                        this.f257s = null;
                    }
                } else if (i2 == 2 || i2 == 3) {
                    X x3 = this.f257s;
                    if (x3 != null && (m0Var = this.f245g) != null) {
                        Log.e("GmsClient", "Calling connect() while still connected, missing disconnect() for " + m0Var.c() + " on " + m0Var.b());
                        AbstractC0060h abstractC0060h2 = this.f248j;
                        String strC2 = this.f245g.c();
                        AbstractC0066n.i(strC2);
                        abstractC0060h2.e(strC2, this.f245g.b(), this.f245g.a(), x3, X(), this.f245g.d());
                        this.f238C.incrementAndGet();
                    }
                    X x4 = new X(this, this.f238C.get());
                    this.f257s = x4;
                    m0 m0Var2 = (this.f258t != 3 || B() == null) ? new m0(G(), F(), false, AbstractC0060h.a(), I()) : new m0(y().getPackageName(), B(), true, AbstractC0060h.a(), false);
                    this.f245g = m0Var2;
                    if (m0Var2.d() && p() < 17895000) {
                        throw new IllegalStateException("Internal Error, the minimum apk version of this BaseGmsClient is too low to support dynamic lookup. Start service action: ".concat(String.valueOf(this.f245g.c())));
                    }
                    AbstractC0060h abstractC0060h3 = this.f248j;
                    String strC3 = this.f245g.c();
                    AbstractC0066n.i(strC3);
                    if (!abstractC0060h3.f(new e0(strC3, this.f245g.b(), this.f245g.a(), this.f245g.d()), x4, X(), w())) {
                        Log.w("GmsClient", "unable to connect to service: " + this.f245g.c() + " on " + this.f245g.b());
                        e0(16, null, this.f238C.get());
                    }
                } else if (i2 == 4) {
                    AbstractC0066n.i(iInterface);
                    K(iInterface);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected Bundle A() {
        return new Bundle();
    }

    protected String B() {
        return null;
    }

    protected Set C() {
        return Collections.emptySet();
    }

    public final IInterface D() {
        IInterface iInterface;
        synchronized (this.f251m) {
            try {
                if (this.f258t == 5) {
                    throw new DeadObjectException();
                }
                r();
                iInterface = this.f255q;
                AbstractC0066n.j(iInterface, "Client is connected but service is null");
            } catch (Throwable th) {
                throw th;
            }
        }
        return iInterface;
    }

    protected abstract String E();

    protected abstract String F();

    protected String G() {
        return "com.google.android.gms";
    }

    public C0057e H() {
        a0 a0Var = this.f237B;
        if (a0Var == null) {
            return null;
        }
        return a0Var.f233l;
    }

    protected boolean I() {
        return p() >= 211700000;
    }

    public boolean J() {
        return this.f237B != null;
    }

    protected void K(IInterface iInterface) {
        this.f241c = System.currentTimeMillis();
    }

    protected void L(C0038b c0038b) {
        this.f242d = c0038b.d();
        this.f243e = System.currentTimeMillis();
    }

    protected void M(int i2) {
        this.f239a = i2;
        this.f240b = System.currentTimeMillis();
    }

    protected void N(int i2, IBinder iBinder, Bundle bundle, int i3) {
        Handler handler = this.f250l;
        handler.sendMessage(handler.obtainMessage(1, i3, -1, new Y(this, i2, iBinder, bundle)));
    }

    public boolean O() {
        return false;
    }

    public void P(String str) {
        this.f263y = str;
    }

    public void Q(int i2) {
        Handler handler = this.f250l;
        handler.sendMessage(handler.obtainMessage(6, this.f238C.get(), i2));
    }

    protected void R(InterfaceC0002c interfaceC0002c, int i2, PendingIntent pendingIntent) {
        AbstractC0066n.j(interfaceC0002c, "Connection progress callbacks cannot be null.");
        this.f254p = interfaceC0002c;
        Handler handler = this.f250l;
        handler.sendMessage(handler.obtainMessage(3, this.f238C.get(), i2, pendingIntent));
    }

    public boolean S() {
        return false;
    }

    protected final String X() {
        String str = this.f262x;
        return str == null ? this.f246h.getClass().getName() : str;
    }

    public boolean a() {
        boolean z2;
        synchronized (this.f251m) {
            int i2 = this.f258t;
            z2 = true;
            if (i2 != 2 && i2 != 3) {
                z2 = false;
            }
        }
        return z2;
    }

    public final C0040d[] b() {
        a0 a0Var = this.f237B;
        if (a0Var == null) {
            return null;
        }
        return a0Var.f231j;
    }

    public boolean c() {
        boolean z2;
        synchronized (this.f251m) {
            z2 = this.f258t == 4;
        }
        return z2;
    }

    public String d() {
        m0 m0Var;
        if (!c() || (m0Var = this.f245g) == null) {
            throw new RuntimeException("Failed to connect when checking package");
        }
        return m0Var.b();
    }

    public String e() {
        return this.f244f;
    }

    protected final void e0(int i2, Bundle bundle, int i3) {
        Handler handler = this.f250l;
        handler.sendMessage(handler.obtainMessage(7, i3, -1, new Z(this, i2, null)));
    }

    public void h(e eVar) {
        eVar.a();
    }

    public void i(InterfaceC0002c interfaceC0002c) {
        AbstractC0066n.j(interfaceC0002c, "Connection progress callbacks cannot be null.");
        this.f254p = interfaceC0002c;
        i0(2, null);
    }

    public void j() {
        this.f238C.incrementAndGet();
        synchronized (this.f256r) {
            try {
                int size = this.f256r.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((V) this.f256r.get(i2)).d();
                }
                this.f256r.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.f252n) {
            this.f253o = null;
        }
        i0(1, null);
    }

    public void k(String str) {
        this.f244f = str;
        j();
    }

    public boolean l() {
        return false;
    }

    public boolean n() {
        return true;
    }

    public void o(InterfaceC0061i interfaceC0061i, Set set) {
        Bundle bundleA = A();
        int i2 = this.f261w;
        String str = this.f263y;
        int i3 = C0047k.f124a;
        Scope[] scopeArr = C0058f.f293w;
        Bundle bundle = new Bundle();
        C0040d[] c0040dArr = C0058f.f294x;
        C0058f c0058f = new C0058f(6, i2, i3, null, null, scopeArr, bundle, null, c0040dArr, c0040dArr, true, 0, false, str);
        c0058f.f298l = this.f246h.getPackageName();
        c0058f.f301o = bundleA;
        if (set != null) {
            c0058f.f300n = (Scope[]) set.toArray(new Scope[0]);
        }
        if (l()) {
            Account accountU = u();
            if (accountU == null) {
                accountU = new Account("<<default account>>", "com.google");
            }
            c0058f.f302p = accountU;
            if (interfaceC0061i != null) {
                c0058f.f299m = interfaceC0061i.asBinder();
            }
        } else if (O()) {
            c0058f.f302p = u();
        }
        c0058f.f303q = f235E;
        c0058f.f304r = v();
        if (S()) {
            c0058f.f307u = true;
        }
        try {
            synchronized (this.f252n) {
                try {
                    InterfaceC0063k interfaceC0063k = this.f253o;
                    if (interfaceC0063k != null) {
                        interfaceC0063k.z(new W(this, this.f238C.get()), c0058f);
                    } else {
                        Log.w("GmsClient", "mServiceBroker is null, client disconnected");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (DeadObjectException e2) {
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e2);
            Q(3);
        } catch (RemoteException e3) {
            e = e3;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            N(8, null, null, this.f238C.get());
        } catch (SecurityException e4) {
            throw e4;
        } catch (RuntimeException e5) {
            e = e5;
            Log.w("GmsClient", "IGmsServiceBroker.getService failed", e);
            N(8, null, null, this.f238C.get());
        }
    }

    public abstract int p();

    public void q() {
        int iH = this.f249k.h(this.f246h, p());
        if (iH == 0) {
            i(new d());
        } else {
            i0(1, null);
            R(new d(), iH, null);
        }
    }

    protected final void r() {
        if (!c()) {
            throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
        }
    }

    protected abstract IInterface s(IBinder iBinder);

    protected boolean t() {
        return false;
    }

    public Account u() {
        return null;
    }

    public C0040d[] v() {
        return f235E;
    }

    protected Executor w() {
        return null;
    }

    public Bundle x() {
        return null;
    }

    public final Context y() {
        return this.f246h;
    }

    public int z() {
        return this.f261w;
    }

    protected AbstractC0055c(Context context, Looper looper, AbstractC0060h abstractC0060h, C0047k c0047k, int i2, a aVar, b bVar, String str) {
        this.f244f = null;
        this.f251m = new Object();
        this.f252n = new Object();
        this.f256r = new ArrayList();
        this.f258t = 1;
        this.f264z = null;
        this.f236A = false;
        this.f237B = null;
        this.f238C = new AtomicInteger(0);
        AbstractC0066n.j(context, "Context must not be null");
        this.f246h = context;
        AbstractC0066n.j(looper, "Looper must not be null");
        this.f247i = looper;
        AbstractC0066n.j(abstractC0060h, "Supervisor must not be null");
        this.f248j = abstractC0060h;
        AbstractC0066n.j(c0047k, "API availability must not be null");
        this.f249k = c0047k;
        this.f250l = new U(this, looper);
        this.f261w = i2;
        this.f259u = aVar;
        this.f260v = bVar;
        this.f262x = str;
    }
}
