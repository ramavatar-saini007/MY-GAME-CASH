package p019t;

import p015p.b;
import p015p.d;
import p020u.f;
import y0.a;

/* JADX INFO: loaded from: classes.dex */
public final class g implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f3884a;

    public g(a aVar) {
        this.f3884a = aVar;
    }

    public static f a(p023x.a aVar) {
        return (f) d.c(f.a(aVar), "Cannot return null from a non-@Nullable @Provides method");
    }

    public static g b(a aVar) {
        return new g(aVar);
    }

    @Override // y0.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public f get() {
        return a((p023x.a) this.f3884a.get());
    }
}
