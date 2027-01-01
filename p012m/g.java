package p012m;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class g extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f3038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f3039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final k f3040c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f3041d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f3042e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List f3043f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final p f3044g;

    static final class b extends m.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f3045a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Long f3046b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private k f3047c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Integer f3048d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f3049e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private List f3050f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private p f3051g;

        b() {
        }

        @Override // m.m.a
        public m a() {
            String str = "";
            if (this.f3045a == null) {
                str = " requestTimeMs";
            }
            if (this.f3046b == null) {
                str = str + " requestUptimeMs";
            }
            if (str.isEmpty()) {
                return new g(this.f3045a.longValue(), this.f3046b.longValue(), this.f3047c, this.f3048d, this.f3049e, this.f3050f, this.f3051g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // m.m.a
        public m.a b(k kVar) {
            this.f3047c = kVar;
            return this;
        }

        @Override // m.m.a
        public m.a c(List list) {
            this.f3050f = list;
            return this;
        }

        @Override // m.m.a
        m.a d(Integer num) {
            this.f3048d = num;
            return this;
        }

        @Override // m.m.a
        m.a e(String str) {
            this.f3049e = str;
            return this;
        }

        @Override // m.m.a
        public m.a f(p pVar) {
            this.f3051g = pVar;
            return this;
        }

        @Override // m.m.a
        public m.a g(long j2) {
            this.f3045a = Long.valueOf(j2);
            return this;
        }

        @Override // m.m.a
        public m.a h(long j2) {
            this.f3046b = Long.valueOf(j2);
            return this;
        }
    }

    @Override // p012m.m
    public k b() {
        return this.f3040c;
    }

    @Override // p012m.m
    public List c() {
        return this.f3043f;
    }

    @Override // p012m.m
    public Integer d() {
        return this.f3041d;
    }

    @Override // p012m.m
    public String e() {
        return this.f3042e;
    }

    public boolean equals(Object obj) {
        k kVar;
        Integer num;
        String str;
        List list;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        if (this.f3038a == mVar.g() && this.f3039b == mVar.h() && ((kVar = this.f3040c) != null ? kVar.equals(mVar.b()) : mVar.b() == null) && ((num = this.f3041d) != null ? num.equals(mVar.d()) : mVar.d() == null) && ((str = this.f3042e) != null ? str.equals(mVar.e()) : mVar.e() == null) && ((list = this.f3043f) != null ? list.equals(mVar.c()) : mVar.c() == null)) {
            p pVar = this.f3044g;
            if (pVar == null) {
                if (mVar.f() == null) {
                    return true;
                }
            } else if (pVar.equals(mVar.f())) {
                return true;
            }
        }
        return false;
    }

    @Override // p012m.m
    public p f() {
        return this.f3044g;
    }

    @Override // p012m.m
    public long g() {
        return this.f3038a;
    }

    @Override // p012m.m
    public long h() {
        return this.f3039b;
    }

    public int hashCode() {
        long j2 = this.f3038a;
        long j3 = this.f3039b;
        int i2 = (((((int) (j2 ^ (j2 >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j3 >>> 32) ^ j3))) * 1000003;
        k kVar = this.f3040c;
        int iHashCode = (i2 ^ (kVar == null ? 0 : kVar.hashCode())) * 1000003;
        Integer num = this.f3041d;
        int iHashCode2 = (iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003;
        String str = this.f3042e;
        int iHashCode3 = (iHashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        List list = this.f3043f;
        int iHashCode4 = (iHashCode3 ^ (list == null ? 0 : list.hashCode())) * 1000003;
        p pVar = this.f3044g;
        return iHashCode4 ^ (pVar != null ? pVar.hashCode() : 0);
    }

    public String toString() {
        return "LogRequest{requestTimeMs=" + this.f3038a + ", requestUptimeMs=" + this.f3039b + ", clientInfo=" + this.f3040c + ", logSource=" + this.f3041d + ", logSourceName=" + this.f3042e + ", logEvents=" + this.f3043f + ", qosTier=" + this.f3044g + "}";
    }

    private g(long j2, long j3, k kVar, Integer num, String str, List list, p pVar) {
        this.f3038a = j2;
        this.f3039b = j3;
        this.f3040c = kVar;
        this.f3041d = num;
        this.f3042e = str;
        this.f3043f = list;
        this.f3044g = pVar;
    }
}
