package p013n;

import p011l.c;
import p011l.e;

/* JADX INFO: loaded from: classes.dex */
final class d extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f3150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f3151b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final c f3152c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e f3153d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p011l.b f3154e;

    static final class b extends o.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private p f3155a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f3156b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private c f3157c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private e f3158d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private p011l.b f3159e;

        b() {
        }

        @Override // n.o.a
        public o a() {
            String str = "";
            if (this.f3155a == null) {
                str = " transportContext";
            }
            if (this.f3156b == null) {
                str = str + " transportName";
            }
            if (this.f3157c == null) {
                str = str + " event";
            }
            if (this.f3158d == null) {
                str = str + " transformer";
            }
            if (this.f3159e == null) {
                str = str + " encoding";
            }
            if (str.isEmpty()) {
                return new d(this.f3155a, this.f3156b, this.f3157c, this.f3158d, this.f3159e);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // n.o.a
        o.a b(p011l.b bVar) {
            if (bVar == null) {
                throw new NullPointerException("Null encoding");
            }
            this.f3159e = bVar;
            return this;
        }

        @Override // n.o.a
        o.a c(c cVar) {
            if (cVar == null) {
                throw new NullPointerException("Null event");
            }
            this.f3157c = cVar;
            return this;
        }

        @Override // n.o.a
        o.a d(e eVar) {
            if (eVar == null) {
                throw new NullPointerException("Null transformer");
            }
            this.f3158d = eVar;
            return this;
        }

        @Override // n.o.a
        public o.a e(p pVar) {
            if (pVar == null) {
                throw new NullPointerException("Null transportContext");
            }
            this.f3155a = pVar;
            return this;
        }

        @Override // n.o.a
        public o.a f(String str) {
            if (str == null) {
                throw new NullPointerException("Null transportName");
            }
            this.f3156b = str;
            return this;
        }
    }

    @Override // p013n.o
    public p011l.b b() {
        return this.f3154e;
    }

    @Override // p013n.o
    c c() {
        return this.f3152c;
    }

    @Override // p013n.o
    e e() {
        return this.f3153d;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return this.f3150a.equals(oVar.f()) && this.f3151b.equals(oVar.g()) && this.f3152c.equals(oVar.c()) && this.f3153d.equals(oVar.e()) && this.f3154e.equals(oVar.b());
    }

    @Override // p013n.o
    public p f() {
        return this.f3150a;
    }

    @Override // p013n.o
    public String g() {
        return this.f3151b;
    }

    public int hashCode() {
        return ((((((((this.f3150a.hashCode() ^ 1000003) * 1000003) ^ this.f3151b.hashCode()) * 1000003) ^ this.f3152c.hashCode()) * 1000003) ^ this.f3153d.hashCode()) * 1000003) ^ this.f3154e.hashCode();
    }

    public String toString() {
        return "SendRequest{transportContext=" + this.f3150a + ", transportName=" + this.f3151b + ", event=" + this.f3152c + ", transformer=" + this.f3153d + ", encoding=" + this.f3154e + "}";
    }

    private d(p pVar, String str, c cVar, e eVar, p011l.b bVar) {
        this.f3150a = pVar;
        this.f3151b = str;
        this.f3152c = cVar;
        this.f3153d = eVar;
        this.f3154e = bVar;
    }
}
