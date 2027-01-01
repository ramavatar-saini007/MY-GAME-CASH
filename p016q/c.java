package p016q;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c f3799c = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f3800a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f3801b;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f3802a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private b f3803b = b.REASON_UNKNOWN;

        a() {
        }

        public c a() {
            return new c(this.f3802a, this.f3803b);
        }

        public a b(long j2) {
            this.f3802a = j2;
            return this;
        }

        public a c(b bVar) {
            this.f3803b = bVar;
            return this;
        }
    }

    public enum b implements j0.c {
        REASON_UNKNOWN(0),
        MESSAGE_TOO_OLD(1),
        CACHE_FULL(2),
        PAYLOAD_TOO_BIG(3),
        MAX_RETRIES_REACHED(4),
        INVALID_PAYLOD(5),
        SERVER_ERROR(6);


        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final int f3812i;

        b(int i2) {
            this.f3812i = i2;
        }

        @Override // j0.c
        public int a() {
            return this.f3812i;
        }
    }

    c(long j2, b bVar) {
        this.f3800a = j2;
        this.f3801b = bVar;
    }

    public static a c() {
        return new a();
    }

    public long a() {
        return this.f3800a;
    }

    public b b() {
        return this.f3801b;
    }
}
