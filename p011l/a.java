package p011l;

/* JADX INFO: loaded from: classes.dex */
final class a extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Integer f2930a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f2931b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f2932c;

    a(Integer num, Object obj, d dVar) {
        this.f2930a = num;
        if (obj == null) {
            throw new NullPointerException("Null payload");
        }
        this.f2931b = obj;
        if (dVar == null) {
            throw new NullPointerException("Null priority");
        }
        this.f2932c = dVar;
    }

    @Override // p011l.c
    public Integer a() {
        return this.f2930a;
    }

    @Override // p011l.c
    public Object b() {
        return this.f2931b;
    }

    @Override // p011l.c
    public d c() {
        return this.f2932c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        Integer num = this.f2930a;
        if (num != null ? num.equals(cVar.a()) : cVar.a() == null) {
            if (this.f2931b.equals(cVar.b()) && this.f2932c.equals(cVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.f2930a;
        return (((((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003) ^ this.f2931b.hashCode()) * 1000003) ^ this.f2932c.hashCode();
    }

    public String toString() {
        return "Event{code=" + this.f2930a + ", payload=" + this.f2931b + ", priority=" + this.f2932c + "}";
    }
}
