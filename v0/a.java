package v0;

/* JADX INFO: loaded from: classes.dex */
final class a extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4096a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4097b;

    a(String str, String str2) {
        if (str == null) {
            throw new NullPointerException("Null libraryName");
        }
        this.f4096a = str;
        if (str2 == null) {
            throw new NullPointerException("Null version");
        }
        this.f4097b = str2;
    }

    @Override // v0.f
    public String b() {
        return this.f4096a;
    }

    @Override // v0.f
    public String c() {
        return this.f4097b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f4096a.equals(fVar.b()) && this.f4097b.equals(fVar.c());
    }

    public int hashCode() {
        return ((this.f4096a.hashCode() ^ 1000003) * 1000003) ^ this.f4097b.hashCode();
    }

    public String toString() {
        return "LibraryVersion{libraryName=" + this.f4096a + ", version=" + this.f4097b + "}";
    }
}
