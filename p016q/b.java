package p016q;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final b f3796b = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f3797a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private e f3798a = null;

        a() {
        }

        public b a() {
            return new b(this.f3798a);
        }

        public a b(e eVar) {
            this.f3798a = eVar;
            return this;
        }
    }

    b(e eVar) {
        this.f3797a = eVar;
    }

    public static a b() {
        return new a();
    }

    public e a() {
        return this.f3797a;
    }
}
