package p020u;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import p013n.i;
import p013n.j;
import p013n.p;
import p014o.e;
import p014o.f;
import p014o.g;
import p014o.m;
import p016q.c;
import p021v.AbstractC0452k;
import p021v.InterfaceC0444c;
import p021v.InterfaceC0445d;
import p022w.b;
import p023x.a;

/* JADX INFO: loaded from: classes.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f3984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f3985b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final InterfaceC0445d f3986c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final x f3987d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Executor f3988e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final b f3989f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final a f3990g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final a f3991h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final InterfaceC0444c f3992i;

    public r(Context context, e eVar, InterfaceC0445d interfaceC0445d, x xVar, Executor executor, b bVar, a aVar, a aVar2, InterfaceC0444c interfaceC0444c) {
        this.f3984a = context;
        this.f3985b = eVar;
        this.f3986c = interfaceC0445d;
        this.f3987d = xVar;
        this.f3988e = executor;
        this.f3989f = bVar;
        this.f3990g = aVar;
        this.f3991h = aVar2;
        this.f3992i = interfaceC0444c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean l(p pVar) {
        return Boolean.valueOf(this.f3986c.k(pVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Iterable m(p pVar) {
        return this.f3986c.e(pVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object n(Iterable iterable, p pVar, long j2) {
        this.f3986c.i(iterable);
        this.f3986c.d(pVar, this.f3990g.a() + j2);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object o(Iterable iterable) {
        this.f3986c.b(iterable);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object p() {
        this.f3992i.g();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object q(Map map) {
        for (Map.Entry entry : map.entrySet()) {
            this.f3992i.j(((Integer) entry.getValue()).intValue(), c.b.INVALID_PAYLOD, (String) entry.getKey());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object r(p pVar, long j2) {
        this.f3986c.d(pVar, this.f3990g.a() + j2);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object s(p pVar, int i2) {
        this.f3987d.a(pVar, i2 + 1);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t(final p pVar, final int i2, Runnable runnable) {
        try {
            try {
                b bVar = this.f3989f;
                final InterfaceC0445d interfaceC0445d = this.f3986c;
                Objects.requireNonNull(interfaceC0445d);
                bVar.c(new b.a() { // from class: u.i
                    @Override // w.b.a
                    public final Object execute() {
                        return Integer.valueOf(interfaceC0445d.a());
                    }
                });
                if (k()) {
                    u(pVar, i2);
                } else {
                    this.f3989f.c(new b.a() { // from class: u.j
                        @Override // w.b.a
                        public final Object execute() {
                            return this.f3965a.s(pVar, i2);
                        }
                    });
                }
            } catch (p022w.a unused) {
                this.f3987d.a(pVar, i2 + 1);
            }
        } finally {
            runnable.run();
        }
    }

    public j j(m mVar) {
        b bVar = this.f3989f;
        final InterfaceC0444c interfaceC0444c = this.f3992i;
        Objects.requireNonNull(interfaceC0444c);
        return mVar.a(j.a().i(this.f3990g.a()).k(this.f3991h.a()).j("GDT_CLIENT_METRICS").h(new i(p011l.b.b("proto"), ((p016q.a) bVar.c(new b.a() { // from class: u.h
            @Override // w.b.a
            public final Object execute() {
                return interfaceC0444c.h();
            }
        })).f())).d());
    }

    boolean k() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f3984a.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    public g u(final p pVar, int i2) {
        g gVarB;
        m mVarA = this.f3985b.a(pVar.b());
        long jMax = 0;
        g gVarE = g.e(0L);
        while (true) {
            final long j2 = jMax;
            while (true) {
                if (!((Boolean) this.f3989f.c(new b.a() { // from class: u.k
                    @Override // w.b.a
                    public final Object execute() {
                        return this.f3968a.l(pVar);
                    }
                })).booleanValue()) {
                    this.f3989f.c(new b.a() { // from class: u.q
                        @Override // w.b.a
                        public final Object execute() {
                            return this.f3981a.r(pVar, j2);
                        }
                    });
                    return gVarE;
                }
                final Iterable iterable = (Iterable) this.f3989f.c(new b.a() { // from class: u.l
                    @Override // w.b.a
                    public final Object execute() {
                        return this.f3970a.m(pVar);
                    }
                });
                if (!iterable.iterator().hasNext()) {
                    return gVarE;
                }
                if (mVarA == null) {
                    p017r.a.b("Uploader", "Unknown backend for %s, deleting event batch for it...", pVar);
                    gVarB = g.a();
                } else {
                    ArrayList arrayList = new ArrayList();
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((AbstractC0452k) it.next()).b());
                    }
                    if (pVar.e()) {
                        arrayList.add(j(mVarA));
                    }
                    gVarB = mVarA.b(f.a().b(arrayList).c(pVar.c()).a());
                }
                gVarE = gVarB;
                if (gVarE.c() == g.a.TRANSIENT_ERROR) {
                    this.f3989f.c(new b.a() { // from class: u.m
                        @Override // w.b.a
                        public final Object execute() {
                            return this.f3972a.n(iterable, pVar, j2);
                        }
                    });
                    this.f3987d.b(pVar, i2 + 1, true);
                    return gVarE;
                }
                this.f3989f.c(new b.a() { // from class: u.n
                    @Override // w.b.a
                    public final Object execute() {
                        return this.f3976a.o(iterable);
                    }
                });
                if (gVarE.c() == g.a.OK) {
                    break;
                }
                if (gVarE.c() == g.a.INVALID_PAYLOAD) {
                    final HashMap map = new HashMap();
                    Iterator it2 = iterable.iterator();
                    while (it2.hasNext()) {
                        String strJ = ((AbstractC0452k) it2.next()).b().j();
                        if (map.containsKey(strJ)) {
                            map.put(strJ, Integer.valueOf(((Integer) map.get(strJ)).intValue() + 1));
                        } else {
                            map.put(strJ, 1);
                        }
                    }
                    this.f3989f.c(new b.a() { // from class: u.p
                        @Override // w.b.a
                        public final Object execute() {
                            return this.f3979a.q(map);
                        }
                    });
                }
            }
            jMax = Math.max(j2, gVarE.b());
            if (pVar.e()) {
                this.f3989f.c(new b.a() { // from class: u.o
                    @Override // w.b.a
                    public final Object execute() {
                        return this.f3978a.p();
                    }
                });
            }
        }
    }

    public void v(final p pVar, final int i2, final Runnable runnable) {
        this.f3988e.execute(new Runnable() { // from class: u.g
            @Override // java.lang.Runnable
            public final void run() {
                this.f3959i.t(pVar, i2, runnable);
            }
        });
    }
}
