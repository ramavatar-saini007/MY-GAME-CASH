package l0;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class a extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2938a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f2939b;

    a(String str, List list) {
        if (str == null) {
            throw new NullPointerException("Null userAgent");
        }
        this.f2938a = str;
        if (list == null) {
            throw new NullPointerException("Null usedDates");
        }
        this.f2939b = list;
    }

    @Override // l0.s
    public List b() {
        return this.f2939b;
    }

    @Override // l0.s
    public String c() {
        return this.f2938a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.f2938a.equals(sVar.c()) && this.f2939b.equals(sVar.b());
    }

    public int hashCode() {
        return ((this.f2938a.hashCode() ^ 1000003) * 1000003) ^ this.f2939b.hashCode();
    }

    public String toString() {
        return "HeartBeatResult{userAgent=" + this.f2938a + ", usedDates=" + this.f2939b + "}";
    }
}
