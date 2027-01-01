package F;

import G.AbstractC0065m;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final E.a f166b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final E.a.d f167c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f168d;

    private b(E.a aVar, E.a.d dVar, String str) {
        this.f166b = aVar;
        this.f167c = dVar;
        this.f168d = str;
        this.f165a = AbstractC0065m.b(aVar, dVar, str);
    }

    public static b a(E.a aVar, E.a.d dVar, String str) {
        return new b(aVar, dVar, str);
    }

    public final String b() {
        return this.f166b.b();
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return AbstractC0065m.a(this.f166b, bVar.f166b) && AbstractC0065m.a(this.f167c, bVar.f167c) && AbstractC0065m.a(this.f168d, bVar.f168d);
    }

    public final int hashCode() {
        return this.f165a;
    }
}
