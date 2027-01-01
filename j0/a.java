package j0;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f2895a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d.a f2896b = d.a.DEFAULT;

    /* JADX INFO: renamed from: j0.a$a, reason: collision with other inner class name */
    private static final class C0011a implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f2897a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final d.a f2898b;

        C0011a(int i2, d.a aVar) {
            this.f2897a = i2;
            this.f2898b = aVar;
        }

        @Override // java.lang.annotation.Annotation
        public Class annotationType() {
            return d.class;
        }

        @Override // java.lang.annotation.Annotation
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return this.f2897a == dVar.tag() && this.f2898b.equals(dVar.intEncoding());
        }

        @Override // java.lang.annotation.Annotation
        public int hashCode() {
            return (14552422 ^ this.f2897a) + (this.f2898b.hashCode() ^ 2041407134);
        }

        @Override // j0.d
        public d.a intEncoding() {
            return this.f2898b;
        }

        @Override // j0.d
        public int tag() {
            return this.f2897a;
        }

        @Override // java.lang.annotation.Annotation
        public String toString() {
            return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f2897a + "intEncoding=" + this.f2898b + ')';
        }
    }

    public static a b() {
        return new a();
    }

    public d a() {
        return new C0011a(this.f2895a, this.f2896b);
    }

    public a c(int i2) {
        this.f2895a = i2;
        return this;
    }
}
