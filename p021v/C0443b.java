package p021v;

import p013n.j;
import p013n.p;

/* JADX INFO: renamed from: v.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0443b extends AbstractC0452k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f4066a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p f4067b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final j f4068c;

    C0443b(long j2, p pVar, j jVar) {
        this.f4066a = j2;
        if (pVar == null) {
            throw new NullPointerException("Null transportContext");
        }
        this.f4067b = pVar;
        if (jVar == null) {
            throw new NullPointerException("Null event");
        }
        this.f4068c = jVar;
    }

    @Override // p021v.AbstractC0452k
    public j b() {
        return this.f4068c;
    }

    @Override // p021v.AbstractC0452k
    public long c() {
        return this.f4066a;
    }

    @Override // p021v.AbstractC0452k
    public p d() {
        return this.f4067b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC0452k)) {
            return false;
        }
        AbstractC0452k abstractC0452k = (AbstractC0452k) obj;
        return this.f4066a == abstractC0452k.c() && this.f4067b.equals(abstractC0452k.d()) && this.f4068c.equals(abstractC0452k.b());
    }

    public int hashCode() {
        long j2 = this.f4066a;
        return this.f4068c.hashCode() ^ ((((((int) (j2 ^ (j2 >>> 32))) ^ 1000003) * 1000003) ^ this.f4067b.hashCode()) * 1000003);
    }

    public String toString() {
        return "PersistedEvent{id=" + this.f4066a + ", transportContext=" + this.f4067b + ", event=" + this.f4068c + "}";
    }
}
