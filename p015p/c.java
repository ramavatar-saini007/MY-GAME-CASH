package p015p;

/* JADX INFO: loaded from: classes.dex */
public final class c implements b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c f3759b = new c(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f3760a;

    private c(Object obj) {
        this.f3760a = obj;
    }

    public static b a(Object obj) {
        return new c(d.c(obj, "instance cannot be null"));
    }

    @Override // y0.a
    public Object get() {
        return this.f3760a;
    }
}
