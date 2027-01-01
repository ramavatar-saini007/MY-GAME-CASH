package p013n;

import java.util.Arrays;
import p011l.d;

/* JADX INFO: loaded from: classes.dex */
final class e extends p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f3160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f3161b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f3162c;

    static final class b extends p.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f3163a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private byte[] f3164b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private d f3165c;

        b() {
        }

        @Override // n.p.a
        public p a() {
            String str = "";
            if (this.f3163a == null) {
                str = " backendName";
            }
            if (this.f3165c == null) {
                str = str + " priority";
            }
            if (str.isEmpty()) {
                return new e(this.f3163a, this.f3164b, this.f3165c);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // n.p.a
        public p.a b(String str) {
            if (str == null) {
                throw new NullPointerException("Null backendName");
            }
            this.f3163a = str;
            return this;
        }

        @Override // n.p.a
        public p.a c(byte[] bArr) {
            this.f3164b = bArr;
            return this;
        }

        @Override // n.p.a
        public p.a d(d dVar) {
            if (dVar == null) {
                throw new NullPointerException("Null priority");
            }
            this.f3165c = dVar;
            return this;
        }
    }

    @Override // p013n.p
    public String b() {
        return this.f3160a;
    }

    @Override // p013n.p
    public byte[] c() {
        return this.f3161b;
    }

    @Override // p013n.p
    public d d() {
        return this.f3162c;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        if (this.f3160a.equals(pVar.b())) {
            if (Arrays.equals(this.f3161b, pVar instanceof e ? ((e) pVar).f3161b : pVar.c()) && this.f3162c.equals(pVar.d())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.f3160a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f3161b)) * 1000003) ^ this.f3162c.hashCode();
    }

    private e(String str, byte[] bArr, d dVar) {
        this.f3160a = str;
        this.f3161b = bArr;
        this.f3162c = dVar;
    }
}
