package p016q;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final e f3818c = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f3819a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f3820b;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f3821a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f3822b = 0;

        a() {
        }

        public e a() {
            return new e(this.f3821a, this.f3822b);
        }

        public a b(long j2) {
            this.f3821a = j2;
            return this;
        }

        public a c(long j2) {
            this.f3822b = j2;
            return this;
        }
    }

    e(long j2, long j3) {
        this.f3819a = j2;
        this.f3820b = j3;
    }

    public static a c() {
        return new a();
    }

    public long a() {
        return this.f3819a;
    }

    public long b() {
        return this.f3820b;
    }
}
