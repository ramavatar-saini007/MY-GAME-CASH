package p013n;

import android.content.Context;
import p014o.j;
import p014o.l;
import p015p.c;
import p015p.d;
import p019t.g;
import p019t.i;
import p020u.s;
import p020u.w;
import p021v.C0448g;
import p021v.C0449h;
import p021v.C0450i;
import p021v.C0451j;
import p021v.InterfaceC0445d;
import p021v.N;
import p021v.V;

/* JADX INFO: loaded from: classes.dex */
final class f extends v {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private y0.a f3166i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private y0.a f3167j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private y0.a f3168k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private y0.a f3169l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private y0.a f3170m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private y0.a f3171n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private y0.a f3172o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private y0.a f3173p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private y0.a f3174q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private y0.a f3175r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private y0.a f3176s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private y0.a f3177t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private y0.a f3178u;

    private static final class b implements v.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f3179a;

        private b() {
        }

        @Override // n.v.a
        public v a() {
            d.a(this.f3179a, Context.class);
            return new f(this.f3179a);
        }

        @Override // n.v.a
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public b b(Context context) {
            this.f3179a = (Context) d.b(context);
            return this;
        }
    }

    public static v.a h() {
        return new b();
    }

    private void j(Context context) {
        this.f3166i = p015p.a.a(l.a());
        p015p.b bVarA = c.a(context);
        this.f3167j = bVarA;
        j jVarA = j.a(bVarA, p023x.c.a(), p023x.d.a());
        this.f3168k = jVarA;
        this.f3169l = p015p.a.a(l.a(this.f3167j, jVarA));
        this.f3170m = V.a(this.f3167j, C0448g.a(), C0450i.a());
        this.f3171n = p015p.a.a(C0449h.a(this.f3167j));
        this.f3172o = p015p.a.a(N.a(p023x.c.a(), p023x.d.a(), C0451j.a(), this.f3170m, this.f3171n));
        g gVarB = g.b(p023x.c.a());
        this.f3173p = gVarB;
        i iVarA = i.a(this.f3167j, this.f3172o, gVarB, p023x.d.a());
        this.f3174q = iVarA;
        y0.a aVar = this.f3166i;
        y0.a aVar2 = this.f3169l;
        y0.a aVar3 = this.f3172o;
        this.f3175r = p019t.d.a(aVar, aVar2, iVarA, aVar3, aVar3);
        y0.a aVar4 = this.f3167j;
        y0.a aVar5 = this.f3169l;
        y0.a aVar6 = this.f3172o;
        this.f3176s = s.a(aVar4, aVar5, aVar6, this.f3174q, this.f3166i, aVar6, p023x.c.a(), p023x.d.a(), this.f3172o);
        y0.a aVar7 = this.f3166i;
        y0.a aVar8 = this.f3172o;
        this.f3177t = w.a(aVar7, aVar8, this.f3174q, aVar8);
        this.f3178u = p015p.a.a(w.a(p023x.c.a(), p023x.d.a(), this.f3175r, this.f3176s, this.f3177t));
    }

    @Override // p013n.v
    InterfaceC0445d c() {
        return (InterfaceC0445d) this.f3172o.get();
    }

    @Override // p013n.v
    u g() {
        return (u) this.f3178u.get();
    }

    private f(Context context) {
        j(context);
    }
}
