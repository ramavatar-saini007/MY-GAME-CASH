package p013n;

import java.util.concurrent.Executor;
import p015p.b;
import p015p.d;

/* JADX INFO: loaded from: classes.dex */
public final class l implements b {

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final l f3182a = new l();
    }

    public static l a() {
        return a.f3182a;
    }

    public static Executor b() {
        return (Executor) d.c(k.a(), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // y0.a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Executor get() {
        return b();
    }
}
