package p021v;

import p015p.b;
import p015p.d;

/* JADX INFO: renamed from: v.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0448g implements b {

    /* JADX INFO: renamed from: v.g$a */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final C0448g f4070a = new C0448g();
    }

    public static C0448g a() {
        return a.f4070a;
    }

    public static String b() {
        return (String) d.c(AbstractC0447f.a(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // y0.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public String get() {
        return b();
    }
}
