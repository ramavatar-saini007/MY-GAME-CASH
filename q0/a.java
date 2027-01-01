package q0;

/* JADX INFO: loaded from: classes.dex */
final class a extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f3828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f3829b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f3830c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f f3831d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d.b f3832e;

    static final class b extends d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f3833a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f3834b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f3835c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private f f3836d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private d.b f3837e;

        b() {
        }

        @Override // q0.d.a
        public d a() {
            return new a(this.f3833a, this.f3834b, this.f3835c, this.f3836d, this.f3837e);
        }

        @Override // q0.d.a
        public d.a b(f fVar) {
            this.f3836d = fVar;
            return this;
        }

        @Override // q0.d.a
        public d.a c(String str) {
            this.f3834b = str;
            return this;
        }

        @Override // q0.d.a
        public d.a d(String str) {
            this.f3835c = str;
            return this;
        }

        @Override // q0.d.a
        public d.a e(d.b bVar) {
            this.f3837e = bVar;
            return this;
        }

        @Override // q0.d.a
        public d.a f(String str) {
            this.f3833a = str;
            return this;
        }
    }

    @Override // q0.d
    public f b() {
        return this.f3831d;
    }

    @Override // q0.d
    public String c() {
        return this.f3829b;
    }

    @Override // q0.d
    public String d() {
        return this.f3830c;
    }

    @Override // q0.d
    public d.b e() {
        return this.f3832e;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        String str = this.f3828a;
        if (str != null ? str.equals(dVar.f()) : dVar.f() == null) {
            String str2 = this.f3829b;
            if (str2 != null ? str2.equals(dVar.c()) : dVar.c() == null) {
                String str3 = this.f3830c;
                if (str3 != null ? str3.equals(dVar.d()) : dVar.d() == null) {
                    f fVar = this.f3831d;
                    if (fVar != null ? fVar.equals(dVar.b()) : dVar.b() == null) {
                        d.b bVar = this.f3832e;
                        if (bVar == null) {
                            if (dVar.e() == null) {
                                return true;
                            }
                        } else if (bVar.equals(dVar.e())) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // q0.d
    public String f() {
        return this.f3828a;
    }

    public int hashCode() {
        String str = this.f3828a;
        int iHashCode = ((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003;
        String str2 = this.f3829b;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f3830c;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        f fVar = this.f3831d;
        int iHashCode4 = (iHashCode3 ^ (fVar == null ? 0 : fVar.hashCode())) * 1000003;
        d.b bVar = this.f3832e;
        return iHashCode4 ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "InstallationResponse{uri=" + this.f3828a + ", fid=" + this.f3829b + ", refreshToken=" + this.f3830c + ", authToken=" + this.f3831d + ", responseCode=" + this.f3832e + "}";
    }

    private a(String str, String str2, String str3, f fVar, d.b bVar) {
        this.f3828a = str;
        this.f3829b = str2;
        this.f3830c = str3;
        this.f3831d = fVar;
        this.f3832e = bVar;
    }
}
