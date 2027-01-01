package com.google.android.gms.common.api.internal;

import D.C0038b;
import D.C0046j;
import G.AbstractC0060h;
import G.AbstractC0070s;
import G.C0064l;
import G.C0067o;
import G.C0068p;
import G.E;
import G.InterfaceC0071t;
import a0.AbstractC0091i;
import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import org.cocos2dx.lib.Cocos2dxHelper;
import org.cocos2dx.okhttp3.internal.platform.Platform;

/* JADX INFO: loaded from: classes.dex */
public class b implements Handler.Callback {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final Status f800r = new Status(4, "Sign-out occurred while this API call was in progress.");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final Status f801s = new Status(4, "The user must be signed in to make this API call.");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final Object f802t = new Object();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static b f803u;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private G.r f808e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private InterfaceC0071t f809f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Context f810g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final C0046j f811h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final E f812i;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final Handler f819p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private volatile boolean f820q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f804a = 5000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f805b = 120000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f806c = 10000;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f807d = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final AtomicInteger f813j = new AtomicInteger(1);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final AtomicInteger f814k = new AtomicInteger(0);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Map f815l = new ConcurrentHashMap(5, 0.75f, 1);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private f f816m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Set f817n = new p000a.b();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Set f818o = new p000a.b();

    private b(Context context, Looper looper, C0046j c0046j) {
        this.f820q = true;
        this.f810g = context;
        Q.i iVar = new Q.i(looper, this);
        this.f819p = iVar;
        this.f811h = c0046j;
        this.f812i = new E(c0046j);
        if (K.h.a(context)) {
            this.f820q = false;
        }
        iVar.sendMessage(iVar.obtainMessage(6));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Status h(F.b bVar, C0038b c0038b) {
        return new Status(c0038b, "API: " + bVar.b() + " is not available on this device. Connection failed with: " + String.valueOf(c0038b));
    }

    private final l i(E.d dVar) {
        F.b bVarD = dVar.d();
        l lVar = (l) this.f815l.get(bVarD);
        if (lVar == null) {
            lVar = new l(this, dVar);
            this.f815l.put(bVarD, lVar);
        }
        if (lVar.L()) {
            this.f818o.add(bVarD);
        }
        lVar.D();
        return lVar;
    }

    private final InterfaceC0071t j() {
        if (this.f809f == null) {
            this.f809f = AbstractC0070s.a(this.f810g);
        }
        return this.f809f;
    }

    private final void k() {
        G.r rVar = this.f808e;
        if (rVar != null) {
            if (rVar.d() > 0 || f()) {
                j().a(rVar);
            }
            this.f808e = null;
        }
    }

    private final void l(a0.j jVar, int i2, E.d dVar) {
        q qVarB;
        if (i2 == 0 || (qVarB = q.b(this, i2, dVar.d())) == null) {
            return;
        }
        AbstractC0091i abstractC0091iA = jVar.a();
        final Handler handler = this.f819p;
        handler.getClass();
        abstractC0091iA.c(new Executor() { // from class: F.l
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                handler.post(runnable);
            }
        }, qVarB);
    }

    public static b x(Context context) {
        b bVar;
        synchronized (f802t) {
            try {
                if (f803u == null) {
                    f803u = new b(context.getApplicationContext(), AbstractC0060h.c().getLooper(), C0046j.n());
                }
                bVar = f803u;
            } catch (Throwable th) {
                throw th;
            }
        }
        return bVar;
    }

    public final void D(E.d dVar, int i2, c cVar, a0.j jVar, F.j jVar2) {
        l(jVar, cVar.d(), dVar);
        u uVar = new u(i2, cVar, jVar, jVar2);
        Handler handler = this.f819p;
        handler.sendMessage(handler.obtainMessage(4, new F.r(uVar, this.f814k.get(), dVar)));
    }

    final void E(C0064l c0064l, int i2, long j2, int i3) {
        Handler handler = this.f819p;
        handler.sendMessage(handler.obtainMessage(18, new r(c0064l, i2, j2, i3)));
    }

    public final void F(C0038b c0038b, int i2) {
        if (g(c0038b, i2)) {
            return;
        }
        Handler handler = this.f819p;
        handler.sendMessage(handler.obtainMessage(5, i2, 0, c0038b));
    }

    public final void a() {
        Handler handler = this.f819p;
        handler.sendMessage(handler.obtainMessage(3));
    }

    public final void b(E.d dVar) {
        Handler handler = this.f819p;
        handler.sendMessage(handler.obtainMessage(7, dVar));
    }

    public final void c(f fVar) {
        synchronized (f802t) {
            try {
                if (this.f816m != fVar) {
                    this.f816m = fVar;
                    this.f817n.clear();
                }
                this.f817n.addAll(fVar.t());
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    final void d(f fVar) {
        synchronized (f802t) {
            try {
                if (this.f816m == fVar) {
                    this.f816m = null;
                    this.f817n.clear();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    final boolean f() {
        if (this.f807d) {
            return false;
        }
        C0068p c0068pA = C0067o.b().a();
        if (c0068pA != null && !c0068pA.h()) {
            return false;
        }
        int iA = this.f812i.a(this.f810g, 203400000);
        return iA == -1 || iA == 0;
    }

    final boolean g(C0038b c0038b, int i2) {
        return this.f811h.y(this.f810g, c0038b, i2);
    }

    /* JADX WARN: Code duplicated, block: B:61:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:63:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:64:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:65:0x01ff  */
    /* JADX WARN: Instruction removed from duplicated block: B:63:0x01c1, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:65:0x01ff, please report this as an issue */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i2 = message.what;
        l lVar = null;
        switch (i2) {
            case 1:
                this.f806c = true == ((Boolean) message.obj).booleanValue() ? 10000L : 300000L;
                this.f819p.removeMessages(12);
                for (F.b bVar : this.f815l.keySet()) {
                    Handler handler = this.f819p;
                    handler.sendMessageDelayed(handler.obtainMessage(12, bVar), this.f806c);
                }
                return true;
            case Cocos2dxHelper.NETWORK_TYPE_WWAN /* 2 */:
                p013n.b.a(message.obj);
                throw null;
            case 3:
                for (l lVar2 : this.f815l.values()) {
                    lVar2.C();
                    lVar2.D();
                }
                return true;
            case Platform.INFO /* 4 */:
            case 8:
            case 13:
                F.r rVar = (F.r) message.obj;
                l lVarI = (l) this.f815l.get(rVar.f177c.d());
                if (lVarI == null) {
                    lVarI = i(rVar.f177c);
                }
                if (!lVarI.L() || this.f814k.get() == rVar.f176b) {
                    lVarI.E(rVar.f175a);
                } else {
                    rVar.f175a.a(f800r);
                    lVarI.J();
                }
                return true;
            case Platform.WARN /* 5 */:
                int i3 = message.arg1;
                C0038b c0038b = (C0038b) message.obj;
                for (l lVar3 : this.f815l.values()) {
                    if (lVar3.r() == i3) {
                        lVar = lVar3;
                        if (lVar != null) {
                            Log.wtf("GoogleApiManager", "Could not find API instance " + i3 + " while trying to fail enqueued calls.", new Exception());
                        } else if (c0038b.d() == 13) {
                            lVar.g(new Status(17, "Error resolution was canceled by the user, original error message: " + this.f811h.e(c0038b.d()) + ": " + c0038b.g()));
                        } else {
                            lVar.g(h(lVar.f842c, c0038b));
                        }
                        return true;
                    }
                }
                if (lVar != null) {
                    Log.wtf("GoogleApiManager", "Could not find API instance " + i3 + " while trying to fail enqueued calls.", new Exception());
                } else if (c0038b.d() == 13) {
                    lVar.g(new Status(17, "Error resolution was canceled by the user, original error message: " + this.f811h.e(c0038b.d()) + ": " + c0038b.g()));
                } else {
                    lVar.g(h(lVar.f842c, c0038b));
                }
                return true;
            case 6:
                if (this.f810g.getApplicationContext() instanceof Application) {
                    ComponentCallbacks2C0096a.c((Application) this.f810g.getApplicationContext());
                    ComponentCallbacks2C0096a.b().a(new g(this));
                    if (!ComponentCallbacks2C0096a.b().e(true)) {
                        this.f806c = 300000L;
                    }
                }
                return true;
            case 7:
                i((E.d) message.obj);
                return true;
            case 9:
                if (this.f815l.containsKey(message.obj)) {
                    ((l) this.f815l.get(message.obj)).I();
                }
                return true;
            case 10:
                Iterator it = this.f818o.iterator();
                while (it.hasNext()) {
                    l lVar4 = (l) this.f815l.remove((F.b) it.next());
                    if (lVar4 != null) {
                        lVar4.J();
                    }
                }
                this.f818o.clear();
                return true;
            case 11:
                if (this.f815l.containsKey(message.obj)) {
                    ((l) this.f815l.get(message.obj)).K();
                }
                return true;
            case 12:
                if (this.f815l.containsKey(message.obj)) {
                    ((l) this.f815l.get(message.obj)).b();
                }
                return true;
            case 14:
                p013n.b.a(message.obj);
                throw null;
            case 15:
                m mVar = (m) message.obj;
                if (this.f815l.containsKey(mVar.f853a)) {
                    l.A((l) this.f815l.get(mVar.f853a), mVar);
                }
                return true;
            case 16:
                m mVar2 = (m) message.obj;
                if (this.f815l.containsKey(mVar2.f853a)) {
                    l.B((l) this.f815l.get(mVar2.f853a), mVar2);
                }
                return true;
            case 17:
                k();
                return true;
            case 18:
                r rVar2 = (r) message.obj;
                if (rVar2.f871c == 0) {
                    j().a(new G.r(rVar2.f870b, Arrays.asList(rVar2.f869a)));
                } else {
                    G.r rVar3 = this.f808e;
                    if (rVar3 != null) {
                        List listG = rVar3.g();
                        if (rVar3.d() != rVar2.f870b || (listG != null && listG.size() >= rVar2.f872d)) {
                            this.f819p.removeMessages(17);
                            k();
                        } else {
                            this.f808e.h(rVar2.f869a);
                        }
                    }
                    if (this.f808e == null) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(rVar2.f869a);
                        this.f808e = new G.r(rVar2.f870b, arrayList);
                        Handler handler2 = this.f819p;
                        handler2.sendMessageDelayed(handler2.obtainMessage(17), rVar2.f871c);
                    }
                }
                return true;
            case 19:
                this.f807d = false;
                return true;
            default:
                Log.w("GoogleApiManager", "Unknown message id: " + i2);
                return false;
        }
    }

    public final int m() {
        return this.f813j.getAndIncrement();
    }

    final l w(F.b bVar) {
        return (l) this.f815l.get(bVar);
    }
}
