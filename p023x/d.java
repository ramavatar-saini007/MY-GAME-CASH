package p023x;

import p015p.b;

/* JADX INFO: loaded from: classes.dex */
public final class d implements b {

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final d f4107a = new d();
    }

    public static d a() {
        return a.f4107a;
    }

    public static p023x.a c() {
        return (p023x.a) p015p.d.c(b.b(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // y0.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public p023x.a get() {
        return c();
    }
}
