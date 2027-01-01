package p013n;

/* JADX INFO: loaded from: classes.dex */
public final class a implements h0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h0.a f3116a = new a();

    /* JADX INFO: renamed from: n.a$a, reason: collision with other inner class name */
    private static final class C0015a implements g0.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final C0015a f3117a = new C0015a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final g0.c f3118b = g0.c.a("window").b(j0.a.b().c(1).a()).a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final g0.c f3119c = g0.c.a("logSourceMetrics").b(j0.a.b().c(2).a()).a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final g0.c f3120d = g0.c.a("globalMetrics").b(j0.a.b().c(3).a()).a();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final g0.c f3121e = g0.c.a("appNamespace").b(j0.a.b().c(4).a()).a();

        private C0015a() {
        }

        @Override // g0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(p016q.a aVar, g0.e eVar) {
            eVar.e(f3118b, aVar.d());
            eVar.e(f3119c, aVar.c());
            eVar.e(f3120d, aVar.b());
            eVar.e(f3121e, aVar.a());
        }
    }

    private static final class b implements g0.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final b f3122a = new b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final g0.c f3123b = g0.c.a("storageMetrics").b(j0.a.b().c(1).a()).a();

        private b() {
        }

        @Override // g0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(p016q.b bVar, g0.e eVar) {
            eVar.e(f3123b, bVar.a());
        }
    }

    private static final class c implements g0.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final c f3124a = new c();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final g0.c f3125b = g0.c.a("eventsDroppedCount").b(j0.a.b().c(1).a()).a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final g0.c f3126c = g0.c.a("reason").b(j0.a.b().c(3).a()).a();

        private c() {
        }

        @Override // g0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(p016q.c cVar, g0.e eVar) {
            eVar.d(f3125b, cVar.a());
            eVar.e(f3126c, cVar.b());
        }
    }

    private static final class d implements g0.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final d f3127a = new d();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final g0.c f3128b = g0.c.a("logSource").b(j0.a.b().c(1).a()).a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final g0.c f3129c = g0.c.a("logEventDropped").b(j0.a.b().c(2).a()).a();

        private d() {
        }

        @Override // g0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(p016q.d dVar, g0.e eVar) {
            eVar.e(f3128b, dVar.b());
            eVar.e(f3129c, dVar.a());
        }
    }

    private static final class e implements g0.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final e f3130a = new e();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final g0.c f3131b = g0.c.d("clientMetrics");

        private e() {
        }

        @Override // g0.d
        public /* bridge */ /* synthetic */ void a(Object obj, Object obj2) {
            p013n.b.a(obj);
            b(null, (g0.e) obj2);
        }

        public void b(m mVar, g0.e eVar) {
            throw null;
        }
    }

    private static final class f implements g0.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final f f3132a = new f();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final g0.c f3133b = g0.c.a("currentCacheSizeBytes").b(j0.a.b().c(1).a()).a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final g0.c f3134c = g0.c.a("maxCacheSizeBytes").b(j0.a.b().c(2).a()).a();

        private f() {
        }

        @Override // g0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(p016q.e eVar, g0.e eVar2) {
            eVar2.d(f3133b, eVar.a());
            eVar2.d(f3134c, eVar.b());
        }
    }

    private static final class g implements g0.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final g f3135a = new g();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final g0.c f3136b = g0.c.a("startMs").b(j0.a.b().c(1).a()).a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final g0.c f3137c = g0.c.a("endMs").b(j0.a.b().c(2).a()).a();

        private g() {
        }

        @Override // g0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(p016q.f fVar, g0.e eVar) {
            eVar.d(f3136b, fVar.b());
            eVar.d(f3137c, fVar.a());
        }
    }

    private a() {
    }

    @Override // h0.a
    public void a(h0.b bVar) {
        bVar.a(m.class, e.f3130a);
        bVar.a(p016q.a.class, C0015a.f3117a);
        bVar.a(p016q.f.class, g.f3135a);
        bVar.a(p016q.d.class, d.f3127a);
        bVar.a(p016q.c.class, c.f3124a);
        bVar.a(p016q.b.class, b.f3122a);
        bVar.a(p016q.e.class, f.f3132a);
    }
}
