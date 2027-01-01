package p014o;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
final class a extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Iterable f3204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f3205b;

    static final class b extends f.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Iterable f3206a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private byte[] f3207b;

        b() {
        }

        @Override // o.f.a
        public f a() {
            String str = "";
            if (this.f3206a == null) {
                str = " events";
            }
            if (str.isEmpty()) {
                return new a(this.f3206a, this.f3207b);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // o.f.a
        public f.a b(Iterable iterable) {
            if (iterable == null) {
                throw new NullPointerException("Null events");
            }
            this.f3206a = iterable;
            return this;
        }

        @Override // o.f.a
        public f.a c(byte[] bArr) {
            this.f3207b = bArr;
            return this;
        }
    }

    @Override // p014o.f
    public Iterable b() {
        return this.f3204a;
    }

    @Override // p014o.f
    public byte[] c() {
        return this.f3205b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (this.f3204a.equals(fVar.b())) {
            if (Arrays.equals(this.f3205b, fVar instanceof a ? ((a) fVar).f3205b : fVar.c())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f3204a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f3205b);
    }

    public String toString() {
        return "BackendRequest{events=" + this.f3204a + ", extras=" + Arrays.toString(this.f3205b) + "}";
    }

    private a(Iterable iterable, byte[] bArr) {
        this.f3204a = iterable;
        this.f3205b = bArr;
    }
}
