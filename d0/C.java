package d0;

/* JADX INFO: loaded from: classes.dex */
class C implements n0.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final n0.a f2777c = new n0.a() { // from class: d0.A
        @Override // n0.a
        public final void a(n0.b bVar) {
            C.d(bVar);
        }
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final n0.b f2778d = new n0.b() { // from class: d0.B
        @Override // n0.b
        public final Object get() {
            return C.e();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private n0.a f2779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile n0.b f2780b;

    private C(n0.a aVar, n0.b bVar) {
        this.f2779a = aVar;
        this.f2780b = bVar;
    }

    static C c() {
        return new C(f2777c, f2778d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object e() {
        return null;
    }

    void f(n0.b bVar) {
        n0.a aVar;
        if (this.f2780b != f2778d) {
            throw new IllegalStateException("provide() can be called only once.");
        }
        synchronized (this) {
            aVar = this.f2779a;
            this.f2779a = null;
            this.f2780b = bVar;
        }
        aVar.a(bVar);
    }

    @Override // n0.b
    public Object get() {
        return this.f2780b.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d(n0.b bVar) {
    }
}
