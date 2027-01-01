package p015p;

/* JADX INFO: loaded from: classes.dex */
public final class a implements y0.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f3756c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile y0.a f3757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Object f3758b = f3756c;

    private a(y0.a aVar) {
        this.f3757a = aVar;
    }

    public static y0.a a(y0.a aVar) {
        d.b(aVar);
        return aVar instanceof a ? aVar : new a(aVar);
    }

    public static Object b(Object obj, Object obj2) {
        if (obj == f3756c || obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    @Override // y0.a
    public Object get() {
        Object obj = this.f3758b;
        Object obj2 = f3756c;
        if (obj == obj2) {
            synchronized (this) {
                try {
                    obj = this.f3758b;
                    if (obj == obj2) {
                        obj = this.f3757a.get();
                        this.f3758b = b(this.f3758b, obj);
                        this.f3757a = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return obj;
    }
}
