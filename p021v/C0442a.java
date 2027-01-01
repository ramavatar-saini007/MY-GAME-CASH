package p021v;

/* JADX INFO: renamed from: v.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0442a extends AbstractC0446e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f4056b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f4057c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f4058d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f4059e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f4060f;

    /* JADX INFO: renamed from: v.a$b */
    static final class b extends AbstractC0446e.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f4061a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f4062b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f4063c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Long f4064d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Integer f4065e;

        b() {
        }

        @Override // p021v.AbstractC0446e.a
        AbstractC0446e a() {
            String str = "";
            if (this.f4061a == null) {
                str = " maxStorageSizeInBytes";
            }
            if (this.f4062b == null) {
                str = str + " loadBatchSize";
            }
            if (this.f4063c == null) {
                str = str + " criticalSectionEnterTimeoutMs";
            }
            if (this.f4064d == null) {
                str = str + " eventCleanUpAge";
            }
            if (this.f4065e == null) {
                str = str + " maxBlobByteSizePerRow";
            }
            if (str.isEmpty()) {
                return new C0442a(this.f4061a.longValue(), this.f4062b.intValue(), this.f4063c.intValue(), this.f4064d.longValue(), this.f4065e.intValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // p021v.AbstractC0446e.a
        AbstractC0446e.a b(int i2) {
            this.f4063c = Integer.valueOf(i2);
            return this;
        }

        @Override // p021v.AbstractC0446e.a
        AbstractC0446e.a c(long j2) {
            this.f4064d = Long.valueOf(j2);
            return this;
        }

        @Override // p021v.AbstractC0446e.a
        AbstractC0446e.a d(int i2) {
            this.f4062b = Integer.valueOf(i2);
            return this;
        }

        @Override // p021v.AbstractC0446e.a
        AbstractC0446e.a e(int i2) {
            this.f4065e = Integer.valueOf(i2);
            return this;
        }

        @Override // p021v.AbstractC0446e.a
        AbstractC0446e.a f(long j2) {
            this.f4061a = Long.valueOf(j2);
            return this;
        }
    }

    @Override // p021v.AbstractC0446e
    int b() {
        return this.f4058d;
    }

    @Override // p021v.AbstractC0446e
    long c() {
        return this.f4059e;
    }

    @Override // p021v.AbstractC0446e
    int d() {
        return this.f4057c;
    }

    @Override // p021v.AbstractC0446e
    int e() {
        return this.f4060f;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC0446e)) {
            return false;
        }
        AbstractC0446e abstractC0446e = (AbstractC0446e) obj;
        return this.f4056b == abstractC0446e.f() && this.f4057c == abstractC0446e.d() && this.f4058d == abstractC0446e.b() && this.f4059e == abstractC0446e.c() && this.f4060f == abstractC0446e.e();
    }

    @Override // p021v.AbstractC0446e
    long f() {
        return this.f4056b;
    }

    public int hashCode() {
        long j2 = this.f4056b;
        int i2 = (((((((int) (j2 ^ (j2 >>> 32))) ^ 1000003) * 1000003) ^ this.f4057c) * 1000003) ^ this.f4058d) * 1000003;
        long j3 = this.f4059e;
        return this.f4060f ^ ((i2 ^ ((int) ((j3 >>> 32) ^ j3))) * 1000003);
    }

    public String toString() {
        return "EventStoreConfig{maxStorageSizeInBytes=" + this.f4056b + ", loadBatchSize=" + this.f4057c + ", criticalSectionEnterTimeoutMs=" + this.f4058d + ", eventCleanUpAge=" + this.f4059e + ", maxBlobByteSizePerRow=" + this.f4060f + "}";
    }

    private C0442a(long j2, int i2, int i3, long j3, int i4) {
        this.f4056b = j2;
        this.f4057c = i2;
        this.f4058d = i3;
        this.f4059e = j3;
        this.f4060f = i4;
    }
}
