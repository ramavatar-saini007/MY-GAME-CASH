package d0;

/* JADX INFO: loaded from: classes.dex */
public class x implements n0.b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f2843c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile Object f2844a = f2843c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile n0.b f2845b;

    public x(n0.b bVar) {
        this.f2845b = bVar;
    }

    @Override // n0.b
    public Object get() {
        Object obj = this.f2844a;
        Object obj2 = f2843c;
        if (obj == obj2) {
            synchronized (this) {
                try {
                    obj = this.f2844a;
                    if (obj == obj2) {
                        obj = this.f2845b.get();
                        this.f2844a = obj;
                        this.f2845b = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return obj;
    }
}
