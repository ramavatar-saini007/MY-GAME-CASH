package p0;

/* JADX INFO: loaded from: classes.dex */
final class a extends d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f3761b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c.a f3762c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f3763d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f3764e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f3765f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f3766g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f3767h;

    static final class b extends d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f3768a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private c.a f3769b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f3770c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f3771d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Long f3772e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Long f3773f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f3774g;

        @Override // p0.d.a
        public d a() {
            String str = "";
            if (this.f3769b == null) {
                str = " registrationStatus";
            }
            if (this.f3772e == null) {
                str = str + " expiresInSecs";
            }
            if (this.f3773f == null) {
                str = str + " tokenCreationEpochInSecs";
            }
            if (str.isEmpty()) {
                return new a(this.f3768a, this.f3769b, this.f3770c, this.f3771d, this.f3772e.longValue(), this.f3773f.longValue(), this.f3774g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // p0.d.a
        public d.a b(String str) {
            this.f3770c = str;
            return this;
        }

        @Override // p0.d.a
        public d.a c(long j2) {
            this.f3772e = Long.valueOf(j2);
            return this;
        }

        @Override // p0.d.a
        public d.a d(String str) {
            this.f3768a = str;
            return this;
        }

        @Override // p0.d.a
        public d.a e(String str) {
            this.f3774g = str;
            return this;
        }

        @Override // p0.d.a
        public d.a f(String str) {
            this.f3771d = str;
            return this;
        }

        @Override // p0.d.a
        public d.a g(c.a aVar) {
            if (aVar == null) {
                throw new NullPointerException("Null registrationStatus");
            }
            this.f3769b = aVar;
            return this;
        }

        @Override // p0.d.a
        public d.a h(long j2) {
            this.f3773f = Long.valueOf(j2);
            return this;
        }

        b() {
        }

        private b(d dVar) {
            this.f3768a = dVar.d();
            this.f3769b = dVar.g();
            this.f3770c = dVar.b();
            this.f3771d = dVar.f();
            this.f3772e = Long.valueOf(dVar.c());
            this.f3773f = Long.valueOf(dVar.h());
            this.f3774g = dVar.e();
        }
    }

    @Override // p0.d
    public String b() {
        return this.f3763d;
    }

    @Override // p0.d
    public long c() {
        return this.f3765f;
    }

    @Override // p0.d
    public String d() {
        return this.f3761b;
    }

    @Override // p0.d
    public String e() {
        return this.f3767h;
    }

    public boolean equals(Object obj) {
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        String str3 = this.f3761b;
        if (str3 != null ? str3.equals(dVar.d()) : dVar.d() == null) {
            if (this.f3762c.equals(dVar.g()) && ((str = this.f3763d) != null ? str.equals(dVar.b()) : dVar.b() == null) && ((str2 = this.f3764e) != null ? str2.equals(dVar.f()) : dVar.f() == null) && this.f3765f == dVar.c() && this.f3766g == dVar.h()) {
                String str4 = this.f3767h;
                if (str4 == null) {
                    if (dVar.e() == null) {
                        return true;
                    }
                } else if (str4.equals(dVar.e())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p0.d
    public String f() {
        return this.f3764e;
    }

    @Override // p0.d
    public c.a g() {
        return this.f3762c;
    }

    @Override // p0.d
    public long h() {
        return this.f3766g;
    }

    public int hashCode() {
        String str = this.f3761b;
        int iHashCode = ((((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003) ^ this.f3762c.hashCode()) * 1000003;
        String str2 = this.f3763d;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f3764e;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        long j2 = this.f3765f;
        int i2 = (iHashCode3 ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003;
        long j3 = this.f3766g;
        int i3 = (i2 ^ ((int) (j3 ^ (j3 >>> 32)))) * 1000003;
        String str4 = this.f3767h;
        return i3 ^ (str4 != null ? str4.hashCode() : 0);
    }

    @Override // p0.d
    public d.a n() {
        return new b(this);
    }

    public String toString() {
        return "PersistedInstallationEntry{firebaseInstallationId=" + this.f3761b + ", registrationStatus=" + this.f3762c + ", authToken=" + this.f3763d + ", refreshToken=" + this.f3764e + ", expiresInSecs=" + this.f3765f + ", tokenCreationEpochInSecs=" + this.f3766g + ", fisError=" + this.f3767h + "}";
    }

    private a(String str, c.a aVar, String str2, String str3, long j2, long j3, String str4) {
        this.f3761b = str;
        this.f3762c = aVar;
        this.f3763d = str2;
        this.f3764e = str3;
        this.f3765f = j2;
        this.f3766g = j3;
        this.f3767h = str4;
    }
}
