package p012m;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
final class f extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f3024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Integer f3025b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f3026c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f3027d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f3028e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f3029f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final o f3030g;

    static final class b extends l.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f3031a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f3032b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Long f3033c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private byte[] f3034d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private String f3035e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Long f3036f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private o f3037g;

        b() {
        }

        @Override // m.l.a
        public l a() {
            String str = "";
            if (this.f3031a == null) {
                str = " eventTimeMs";
            }
            if (this.f3033c == null) {
                str = str + " eventUptimeMs";
            }
            if (this.f3036f == null) {
                str = str + " timezoneOffsetSeconds";
            }
            if (str.isEmpty()) {
                return new f(this.f3031a.longValue(), this.f3032b, this.f3033c.longValue(), this.f3034d, this.f3035e, this.f3036f.longValue(), this.f3037g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // m.l.a
        public l.a b(Integer num) {
            this.f3032b = num;
            return this;
        }

        @Override // m.l.a
        public l.a c(long j2) {
            this.f3031a = Long.valueOf(j2);
            return this;
        }

        @Override // m.l.a
        public l.a d(long j2) {
            this.f3033c = Long.valueOf(j2);
            return this;
        }

        @Override // m.l.a
        public l.a e(o oVar) {
            this.f3037g = oVar;
            return this;
        }

        @Override // m.l.a
        l.a f(byte[] bArr) {
            this.f3034d = bArr;
            return this;
        }

        @Override // m.l.a
        l.a g(String str) {
            this.f3035e = str;
            return this;
        }

        @Override // m.l.a
        public l.a h(long j2) {
            this.f3036f = Long.valueOf(j2);
            return this;
        }
    }

    @Override // p012m.l
    public Integer b() {
        return this.f3025b;
    }

    @Override // p012m.l
    public long c() {
        return this.f3024a;
    }

    @Override // p012m.l
    public long d() {
        return this.f3026c;
    }

    @Override // p012m.l
    public o e() {
        return this.f3030g;
    }

    public boolean equals(Object obj) {
        Integer num;
        String str;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        if (this.f3024a == lVar.c() && ((num = this.f3025b) != null ? num.equals(lVar.b()) : lVar.b() == null) && this.f3026c == lVar.d()) {
            if (Arrays.equals(this.f3027d, lVar instanceof f ? ((f) lVar).f3027d : lVar.f()) && ((str = this.f3028e) != null ? str.equals(lVar.g()) : lVar.g() == null) && this.f3029f == lVar.h()) {
                o oVar = this.f3030g;
                if (oVar == null) {
                    if (lVar.e() == null) {
                        return true;
                    }
                } else if (oVar.equals(lVar.e())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p012m.l
    public byte[] f() {
        return this.f3027d;
    }

    @Override // p012m.l
    public String g() {
        return this.f3028e;
    }

    @Override // p012m.l
    public long h() {
        return this.f3029f;
    }

    public int hashCode() {
        long j2 = this.f3024a;
        int i2 = (((int) (j2 ^ (j2 >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.f3025b;
        int iHashCode = num == null ? 0 : num.hashCode();
        long j3 = this.f3026c;
        int iHashCode2 = (((((i2 ^ iHashCode) * 1000003) ^ ((int) (j3 ^ (j3 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.f3027d)) * 1000003;
        String str = this.f3028e;
        int iHashCode3 = str == null ? 0 : str.hashCode();
        long j4 = this.f3029f;
        int i3 = (((iHashCode2 ^ iHashCode3) * 1000003) ^ ((int) ((j4 >>> 32) ^ j4))) * 1000003;
        o oVar = this.f3030g;
        return i3 ^ (oVar != null ? oVar.hashCode() : 0);
    }

    public String toString() {
        return "LogEvent{eventTimeMs=" + this.f3024a + ", eventCode=" + this.f3025b + ", eventUptimeMs=" + this.f3026c + ", sourceExtension=" + Arrays.toString(this.f3027d) + ", sourceExtensionJsonProto3=" + this.f3028e + ", timezoneOffsetSeconds=" + this.f3029f + ", networkConnectionInfo=" + this.f3030g + "}";
    }

    private f(long j2, Integer num, long j3, byte[] bArr, String str, long j4, o oVar) {
        this.f3024a = j2;
        this.f3025b = num;
        this.f3026c = j3;
        this.f3027d = bArr;
        this.f3028e = str;
        this.f3029f = j4;
        this.f3030g = oVar;
    }
}
