package com.google.firebase.messaging;

/* JADX INFO: renamed from: com.google.firebase.messaging.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0412a implements h0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h0.a f2659a = new C0412a();

    /* JADX INFO: renamed from: com.google.firebase.messaging.a$a, reason: collision with other inner class name */
    private static final class C0010a implements g0.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final C0010a f2660a = new C0010a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final g0.c f2661b = g0.c.a("projectNumber").b(j0.a.b().c(1).a()).a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final g0.c f2662c = g0.c.a("messageId").b(j0.a.b().c(2).a()).a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final g0.c f2663d = g0.c.a("instanceId").b(j0.a.b().c(3).a()).a();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final g0.c f2664e = g0.c.a("messageType").b(j0.a.b().c(4).a()).a();

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final g0.c f2665f = g0.c.a("sdkPlatform").b(j0.a.b().c(5).a()).a();

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final g0.c f2666g = g0.c.a("packageName").b(j0.a.b().c(6).a()).a();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final g0.c f2667h = g0.c.a("collapseKey").b(j0.a.b().c(7).a()).a();

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private static final g0.c f2668i = g0.c.a("priority").b(j0.a.b().c(8).a()).a();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final g0.c f2669j = g0.c.a("ttl").b(j0.a.b().c(9).a()).a();

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private static final g0.c f2670k = g0.c.a("topic").b(j0.a.b().c(10).a()).a();

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final g0.c f2671l = g0.c.a("bulkId").b(j0.a.b().c(11).a()).a();

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private static final g0.c f2672m = g0.c.a("event").b(j0.a.b().c(12).a()).a();

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private static final g0.c f2673n = g0.c.a("analyticsLabel").b(j0.a.b().c(13).a()).a();

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final g0.c f2674o = g0.c.a("campaignId").b(j0.a.b().c(14).a()).a();

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static final g0.c f2675p = g0.c.a("composerLabel").b(j0.a.b().c(15).a()).a();

        private C0010a() {
        }

        @Override // g0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(t0.a aVar, g0.e eVar) {
            eVar.d(f2661b, aVar.l());
            eVar.e(f2662c, aVar.h());
            eVar.e(f2663d, aVar.g());
            eVar.e(f2664e, aVar.i());
            eVar.e(f2665f, aVar.m());
            eVar.e(f2666g, aVar.j());
            eVar.e(f2667h, aVar.d());
            eVar.b(f2668i, aVar.k());
            eVar.b(f2669j, aVar.o());
            eVar.e(f2670k, aVar.n());
            eVar.d(f2671l, aVar.b());
            eVar.e(f2672m, aVar.f());
            eVar.e(f2673n, aVar.a());
            eVar.d(f2674o, aVar.c());
            eVar.e(f2675p, aVar.e());
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.messaging.a$b */
    private static final class b implements g0.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final b f2676a = new b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final g0.c f2677b = g0.c.a("messagingClientEvent").b(j0.a.b().c(1).a()).a();

        private b() {
        }

        @Override // g0.d
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(t0.b bVar, g0.e eVar) {
            eVar.e(f2677b, bVar.a());
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.messaging.a$c */
    private static final class c implements g0.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final c f2678a = new c();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final g0.c f2679b = g0.c.d("messagingClientEventExtension");

        private c() {
        }

        @Override // g0.d
        public /* bridge */ /* synthetic */ void a(Object obj, Object obj2) {
            p013n.b.a(obj);
            b(null, (g0.e) obj2);
        }

        public void b(K k2, g0.e eVar) {
            throw null;
        }
    }

    private C0412a() {
    }

    @Override // h0.a
    public void a(h0.b bVar) {
        bVar.a(K.class, c.f2678a);
        bVar.a(t0.b.class, b.f2676a);
        bVar.a(t0.a.class, C0010a.f2660a);
    }
}
