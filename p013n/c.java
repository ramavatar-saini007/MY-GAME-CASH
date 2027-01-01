package p013n;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class c extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f3138a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Integer f3139b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i f3140c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f3141d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f3142e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Map f3143f;

    static final class b extends j.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f3144a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f3145b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private i f3146c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Long f3147d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Long f3148e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Map f3149f;

        b() {
        }

        @Override // n.j.a
        public j d() {
            String str = "";
            if (this.f3144a == null) {
                str = " transportName";
            }
            if (this.f3146c == null) {
                str = str + " encodedPayload";
            }
            if (this.f3147d == null) {
                str = str + " eventMillis";
            }
            if (this.f3148e == null) {
                str = str + " uptimeMillis";
            }
            if (this.f3149f == null) {
                str = str + " autoMetadata";
            }
            if (str.isEmpty()) {
                return new c(this.f3144a, this.f3145b, this.f3146c, this.f3147d.longValue(), this.f3148e.longValue(), this.f3149f);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // n.j.a
        protected Map e() {
            Map map = this.f3149f;
            if (map != null) {
                return map;
            }
            throw new IllegalStateException("Property \"autoMetadata\" has not been set");
        }

        @Override // n.j.a
        protected j.a f(Map map) {
            if (map == null) {
                throw new NullPointerException("Null autoMetadata");
            }
            this.f3149f = map;
            return this;
        }

        @Override // n.j.a
        public j.a g(Integer num) {
            this.f3145b = num;
            return this;
        }

        @Override // n.j.a
        public j.a h(i iVar) {
            if (iVar == null) {
                throw new NullPointerException("Null encodedPayload");
            }
            this.f3146c = iVar;
            return this;
        }

        @Override // n.j.a
        public j.a i(long j2) {
            this.f3147d = Long.valueOf(j2);
            return this;
        }

        @Override // n.j.a
        public j.a j(String str) {
            if (str == null) {
                throw new NullPointerException("Null transportName");
            }
            this.f3144a = str;
            return this;
        }

        @Override // n.j.a
        public j.a k(long j2) {
            this.f3148e = Long.valueOf(j2);
            return this;
        }
    }

    @Override // p013n.j
    protected Map c() {
        return this.f3143f;
    }

    @Override // p013n.j
    public Integer d() {
        return this.f3139b;
    }

    @Override // p013n.j
    public i e() {
        return this.f3140c;
    }

    public boolean equals(Object obj) {
        Integer num;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f3138a.equals(jVar.j()) && ((num = this.f3139b) != null ? num.equals(jVar.d()) : jVar.d() == null) && this.f3140c.equals(jVar.e()) && this.f3141d == jVar.f() && this.f3142e == jVar.k() && this.f3143f.equals(jVar.c());
    }

    @Override // p013n.j
    public long f() {
        return this.f3141d;
    }

    public int hashCode() {
        int iHashCode = (this.f3138a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.f3139b;
        int iHashCode2 = (((iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.f3140c.hashCode()) * 1000003;
        long j2 = this.f3141d;
        int i2 = (iHashCode2 ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003;
        long j3 = this.f3142e;
        return ((i2 ^ ((int) (j3 ^ (j3 >>> 32)))) * 1000003) ^ this.f3143f.hashCode();
    }

    @Override // p013n.j
    public String j() {
        return this.f3138a;
    }

    @Override // p013n.j
    public long k() {
        return this.f3142e;
    }

    public String toString() {
        return "EventInternal{transportName=" + this.f3138a + ", code=" + this.f3139b + ", encodedPayload=" + this.f3140c + ", eventMillis=" + this.f3141d + ", uptimeMillis=" + this.f3142e + ", autoMetadata=" + this.f3143f + "}";
    }

    private c(String str, Integer num, i iVar, long j2, long j3, Map map) {
        this.f3138a = str;
        this.f3139b = num;
        this.f3140c = iVar;
        this.f3141d = j2;
        this.f3142e = j3;
        this.f3143f = map;
    }
}
