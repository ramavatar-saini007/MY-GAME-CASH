package com.google.firebase.installations;

/* JADX INFO: loaded from: classes.dex */
final class a extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f2527b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f2528c;

    static final class b extends g.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f2529a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Long f2530b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Long f2531c;

        b() {
        }

        @Override // com.google.firebase.installations.g.a
        public g a() {
            String str = "";
            if (this.f2529a == null) {
                str = " token";
            }
            if (this.f2530b == null) {
                str = str + " tokenExpirationTimestamp";
            }
            if (this.f2531c == null) {
                str = str + " tokenCreationTimestamp";
            }
            if (str.isEmpty()) {
                return new a(this.f2529a, this.f2530b.longValue(), this.f2531c.longValue());
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.firebase.installations.g.a
        public g.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null token");
            }
            this.f2529a = str;
            return this;
        }

        @Override // com.google.firebase.installations.g.a
        public g.a c(long j2) {
            this.f2531c = Long.valueOf(j2);
            return this;
        }

        @Override // com.google.firebase.installations.g.a
        public g.a d(long j2) {
            this.f2530b = Long.valueOf(j2);
            return this;
        }
    }

    @Override // com.google.firebase.installations.g
    public String b() {
        return this.f2526a;
    }

    @Override // com.google.firebase.installations.g
    public long c() {
        return this.f2528c;
    }

    @Override // com.google.firebase.installations.g
    public long d() {
        return this.f2527b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f2526a.equals(gVar.b()) && this.f2527b == gVar.d() && this.f2528c == gVar.c();
    }

    public int hashCode() {
        int iHashCode = (this.f2526a.hashCode() ^ 1000003) * 1000003;
        long j2 = this.f2527b;
        long j3 = this.f2528c;
        return ((iHashCode ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ ((int) (j3 ^ (j3 >>> 32)));
    }

    public String toString() {
        return "InstallationTokenResult{token=" + this.f2526a + ", tokenExpirationTimestamp=" + this.f2527b + ", tokenCreationTimestamp=" + this.f2528c + "}";
    }

    private a(String str, long j2, long j3) {
        this.f2526a = str;
        this.f2527b = j2;
        this.f2528c = j3;
    }
}
