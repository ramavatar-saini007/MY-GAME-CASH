package p016q;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final f f3823c = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f3824a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f3825b;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f3826a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f3827b = 0;

        a() {
        }

        public f a() {
            return new f(this.f3826a, this.f3827b);
        }

        public a b(long j2) {
            this.f3827b = j2;
            return this;
        }

        public a c(long j2) {
            this.f3826a = j2;
            return this;
        }
    }

    f(long j2, long j3) {
        this.f3824a = j2;
        this.f3825b = j3;
    }

    public static a c() {
        return new a();
    }

    public long a() {
        return this.f3825b;
    }

    public long b() {
        return this.f3824a;
    }
}
