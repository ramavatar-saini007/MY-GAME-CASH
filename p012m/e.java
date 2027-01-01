package p012m;

/* JADX INFO: loaded from: classes.dex */
final class e extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final k.b f3020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p012m.a f3021b;

    static final class b extends k.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private k.b f3022a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private p012m.a f3023b;

        b() {
        }

        @Override // m.k.a
        public k a() {
            return new e(this.f3022a, this.f3023b);
        }

        @Override // m.k.a
        public k.a b(p012m.a aVar) {
            this.f3023b = aVar;
            return this;
        }

        @Override // m.k.a
        public k.a c(k.b bVar) {
            this.f3022a = bVar;
            return this;
        }
    }

    @Override // p012m.k
    public p012m.a b() {
        return this.f3021b;
    }

    @Override // p012m.k
    public k.b c() {
        return this.f3020a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        k.b bVar = this.f3020a;
        if (bVar != null ? bVar.equals(kVar.c()) : kVar.c() == null) {
            p012m.a aVar = this.f3021b;
            if (aVar == null) {
                if (kVar.b() == null) {
                    return true;
                }
            } else if (aVar.equals(kVar.b())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        k.b bVar = this.f3020a;
        int iHashCode = ((bVar == null ? 0 : bVar.hashCode()) ^ 1000003) * 1000003;
        p012m.a aVar = this.f3021b;
        return iHashCode ^ (aVar != null ? aVar.hashCode() : 0);
    }

    public String toString() {
        return "ClientInfo{clientType=" + this.f3020a + ", androidClientInfo=" + this.f3021b + "}";
    }

    private e(k.b bVar, p012m.a aVar) {
        this.f3020a = bVar;
        this.f3021b = aVar;
    }
}
