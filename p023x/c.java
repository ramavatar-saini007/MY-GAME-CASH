package p023x;

import p015p.b;
import p015p.d;

/* JADX INFO: loaded from: classes.dex */
public final class c implements b {

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final c f4106a = new c();
    }

    public static c a() {
        return a.f4106a;
    }

    public static p023x.a b() {
        return (p023x.a) d.c(b.a(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // y0.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public p023x.a get() {
        return b();
    }
}
