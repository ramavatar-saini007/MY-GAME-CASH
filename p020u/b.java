package p020u;

import java.util.Map;
import p023x.a;

/* JADX INFO: loaded from: classes.dex */
final class b extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f3940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f3941b;

    b(a aVar, Map map) {
        if (aVar == null) {
            throw new NullPointerException("Null clock");
        }
        this.f3940a = aVar;
        if (map == null) {
            throw new NullPointerException("Null values");
        }
        this.f3941b = map;
    }

    @Override // p020u.f
    a e() {
        return this.f3940a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return this.f3940a.equals(fVar.e()) && this.f3941b.equals(fVar.h());
    }

    @Override // p020u.f
    Map h() {
        return this.f3941b;
    }

    public int hashCode() {
        return ((this.f3940a.hashCode() ^ 1000003) * 1000003) ^ this.f3941b.hashCode();
    }

    public String toString() {
        return "SchedulerConfig{clock=" + this.f3940a + ", values=" + this.f3941b + "}";
    }
}
