package p012m;

/* JADX INFO: loaded from: classes.dex */
final class i extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o.c f3053a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o.b f3054b;

    static final class b extends o.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private o.c f3055a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private o.b f3056b;

        b() {
        }

        @Override // m.o.a
        public o a() {
            return new i(this.f3055a, this.f3056b);
        }

        @Override // m.o.a
        public o.a b(o.b bVar) {
            this.f3056b = bVar;
            return this;
        }

        @Override // m.o.a
        public o.a c(o.c cVar) {
            this.f3055a = cVar;
            return this;
        }
    }

    @Override // p012m.o
    public o.b b() {
        return this.f3054b;
    }

    @Override // p012m.o
    public o.c c() {
        return this.f3053a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        o.c cVar = this.f3053a;
        if (cVar != null ? cVar.equals(oVar.c()) : oVar.c() == null) {
            o.b bVar = this.f3054b;
            if (bVar == null) {
                if (oVar.b() == null) {
                    return true;
                }
            } else if (bVar.equals(oVar.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        o.c cVar = this.f3053a;
        int iHashCode = ((cVar == null ? 0 : cVar.hashCode()) ^ 1000003) * 1000003;
        o.b bVar = this.f3054b;
        return iHashCode ^ (bVar != null ? bVar.hashCode() : 0);
    }

    public String toString() {
        return "NetworkConnectionInfo{networkType=" + this.f3053a + ", mobileSubtype=" + this.f3054b + "}";
    }

    private i(o.c cVar, o.b bVar) {
        this.f3053a = cVar;
        this.f3054b = bVar;
    }
}
