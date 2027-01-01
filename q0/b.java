package q0;

/* JADX INFO: loaded from: classes.dex */
final class b extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f3838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f3839b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f.b f3840c;

    /* JADX INFO: renamed from: q0.b$b, reason: collision with other inner class name */
    static final class C0028b extends f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f3841a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Long f3842b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private f.b f3843c;

        C0028b() {
        }

        @Override // q0.f.a
        public f a() {
            String str = "";
            if (this.f3842b == null) {
                str = " tokenExpirationTimestamp";
            }
            if (str.isEmpty()) {
                return new b(this.f3841a, this.f3842b.longValue(), this.f3843c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // q0.f.a
        public f.a b(f.b bVar) {
            this.f3843c = bVar;
            return this;
        }

        @Override // q0.f.a
        public f.a c(String str) {
            this.f3841a = str;
            return this;
        }

        @Override // q0.f.a
        public f.a d(long j2) {
            this.f3842b = Long.valueOf(j2);
            return this;
        }
    }

    @Override // q0.f
    public f.b b() {
        return this.f3840c;
    }

    @Override // q0.f
    public String c() {
        return this.f3838a;
    }

    @Override // q0.f
    public long d() {
        return this.f3839b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        String str = this.f3838a;
        if (str != null ? str.equals(fVar.c()) : fVar.c() == null) {
            if (this.f3839b == fVar.d()) {
                f.b bVar = this.f3840c;
                if (bVar == null) {
                    if (fVar.b() == null) {
                        return true;
                    }
                } else if (bVar.equals(fVar.b())) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f3838a;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j2 = this.f3839b;
        int i2 = (((iHashCode ^ 1000003) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003;
        f.b bVar = this.f3840c;
        return i2 ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "TokenResult{token=" + this.f3838a + ", tokenExpirationTimestamp=" + this.f3839b + ", responseCode=" + this.f3840c + "}";
    }

    private b(String str, long j2, f.b bVar) {
        this.f3838a = str;
        this.f3839b = j2;
        this.f3840c = bVar;
    }
}
