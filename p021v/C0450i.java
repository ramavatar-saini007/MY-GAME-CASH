package p021v;

import p015p.b;

/* JADX INFO: renamed from: v.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0450i implements b {

    /* JADX INFO: renamed from: v.i$a */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final C0450i f4072a = new C0450i();
    }

    public static C0450i a() {
        return a.f4072a;
    }

    public static int c() {
        return AbstractC0447f.c();
    }

    @Override // y0.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Integer get() {
        return Integer.valueOf(c());
    }
}
