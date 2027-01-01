package p020u;

import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
final class c extends f.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f3942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f3943b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f3944c;

    static final class b extends f.b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f3945a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Long f3946b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Set f3947c;

        b() {
        }

        @Override // u.f.b.a
        public f.b a() {
            String str = "";
            if (this.f3945a == null) {
                str = " delta";
            }
            if (this.f3946b == null) {
                str = str + " maxAllowedDelay";
            }
            if (this.f3947c == null) {
                str = str + " flags";
            }
            if (str.isEmpty()) {
                return new c(this.f3945a.longValue(), this.f3946b.longValue(), this.f3947c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // u.f.b.a
        public f.b.a b(long j2) {
            this.f3945a = Long.valueOf(j2);
            return this;
        }

        @Override // u.f.b.a
        public f.b.a c(Set set) {
            if (set == null) {
                throw new NullPointerException("Null flags");
            }
            this.f3947c = set;
            return this;
        }

        @Override // u.f.b.a
        public f.b.a d(long j2) {
            this.f3946b = Long.valueOf(j2);
            return this;
        }
    }

    @Override // u.f.b
    long b() {
        return this.f3942a;
    }

    @Override // u.f.b
    Set c() {
        return this.f3944c;
    }

    @Override // u.f.b
    long d() {
        return this.f3943b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f.b)) {
            return false;
        }
        f.b bVar = (f.b) obj;
        return this.f3942a == bVar.b() && this.f3943b == bVar.d() && this.f3944c.equals(bVar.c());
    }

    public int hashCode() {
        long j2 = this.f3942a;
        int i2 = (((int) (j2 ^ (j2 >>> 32))) ^ 1000003) * 1000003;
        long j3 = this.f3943b;
        return this.f3944c.hashCode() ^ ((i2 ^ ((int) ((j3 >>> 32) ^ j3))) * 1000003);
    }

    public String toString() {
        return "ConfigValue{delta=" + this.f3942a + ", maxAllowedDelay=" + this.f3943b + ", flags=" + this.f3944c + "}";
    }

    private c(long j2, long j3, Set set) {
        this.f3942a = j2;
        this.f3943b = j3;
        this.f3944c = set;
    }
}
