package r0;

/* JADX INFO: loaded from: classes.dex */
public class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static b f3861a;

    private b() {
    }

    public static b b() {
        if (f3861a == null) {
            f3861a = new b();
        }
        return f3861a;
    }

    @Override // r0.a
    public long a() {
        return System.currentTimeMillis();
    }
}
