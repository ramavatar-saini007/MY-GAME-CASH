package p014o;

/* JADX INFO: loaded from: classes.dex */
final class b extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g.a f3208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f3209b;

    b(g.a aVar, long j2) {
        if (aVar == null) {
            throw new NullPointerException("Null status");
        }
        this.f3208a = aVar;
        this.f3209b = j2;
    }

    @Override // p014o.g
    public long b() {
        return this.f3209b;
    }

    @Override // p014o.g
    public g.a c() {
        return this.f3208a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f3208a.equals(gVar.c()) && this.f3209b == gVar.b();
    }

    public int hashCode() {
        int iHashCode = (this.f3208a.hashCode() ^ 1000003) * 1000003;
        long j2 = this.f3209b;
        return iHashCode ^ ((int) (j2 ^ (j2 >>> 32)));
    }

    public String toString() {
        return "BackendResponse{status=" + this.f3208a + ", nextRequestWaitMillis=" + this.f3209b + "}";
    }
}
