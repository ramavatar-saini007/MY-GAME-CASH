package G;

/* JADX INFO: renamed from: G.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0067o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static C0067o f349b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final C0068p f350c = new C0068p(0, false, false, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private C0068p f351a;

    private C0067o() {
    }

    public static synchronized C0067o b() {
        try {
            if (f349b == null) {
                f349b = new C0067o();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f349b;
    }

    public C0068p a() {
        return this.f351a;
    }

    public final synchronized void c(C0068p c0068p) {
        try {
            if (c0068p == null) {
                this.f351a = f350c;
                return;
            }
            C0068p c0068p2 = this.f351a;
            if (c0068p2 == null || c0068p2.k() < c0068p.k()) {
                this.f351a = c0068p;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
