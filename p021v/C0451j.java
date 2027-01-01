package p021v;

import p015p.b;
import p015p.d;

/* JADX INFO: renamed from: v.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0451j implements b {

    /* JADX INFO: renamed from: v.j$a */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final C0451j f4073a = new C0451j();
    }

    public static C0451j a() {
        return a.f4073a;
    }

    public static AbstractC0446e c() {
        return (AbstractC0446e) d.c(AbstractC0447f.d(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // y0.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AbstractC0446e get() {
        return c();
    }
}
