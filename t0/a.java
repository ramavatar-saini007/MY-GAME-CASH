package t0;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final a f3889p = new C0029a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f3890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f3891b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f3892c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f3893d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d f3894e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f3895f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f3896g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final int f3897h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f3898i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final String f3899j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f3900k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final b f3901l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final String f3902m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final long f3903n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final String f3904o;

    /* JADX INFO: renamed from: t0.a$a, reason: collision with other inner class name */
    public static final class C0029a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f3905a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f3906b = "";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f3907c = "";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private c f3908d = c.UNKNOWN;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private d f3909e = d.UNKNOWN_OS;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f3910f = "";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private String f3911g = "";

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f3912h = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f3913i = 0;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private String f3914j = "";

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private long f3915k = 0;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private b f3916l = b.UNKNOWN_EVENT;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private String f3917m = "";

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private long f3918n = 0;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private String f3919o = "";

        C0029a() {
        }

        public a a() {
            return new a(this.f3905a, this.f3906b, this.f3907c, this.f3908d, this.f3909e, this.f3910f, this.f3911g, this.f3912h, this.f3913i, this.f3914j, this.f3915k, this.f3916l, this.f3917m, this.f3918n, this.f3919o);
        }

        public C0029a b(String str) {
            this.f3917m = str;
            return this;
        }

        public C0029a c(String str) {
            this.f3911g = str;
            return this;
        }

        public C0029a d(String str) {
            this.f3919o = str;
            return this;
        }

        public C0029a e(b bVar) {
            this.f3916l = bVar;
            return this;
        }

        public C0029a f(String str) {
            this.f3907c = str;
            return this;
        }

        public C0029a g(String str) {
            this.f3906b = str;
            return this;
        }

        public C0029a h(c cVar) {
            this.f3908d = cVar;
            return this;
        }

        public C0029a i(String str) {
            this.f3910f = str;
            return this;
        }

        public C0029a j(long j2) {
            this.f3905a = j2;
            return this;
        }

        public C0029a k(d dVar) {
            this.f3909e = dVar;
            return this;
        }

        public C0029a l(String str) {
            this.f3914j = str;
            return this;
        }

        public C0029a m(int i2) {
            this.f3913i = i2;
            return this;
        }
    }

    public enum b implements j0.c {
        UNKNOWN_EVENT(0),
        MESSAGE_DELIVERED(1),
        MESSAGE_OPEN(2);


        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final int f3924i;

        b(int i2) {
            this.f3924i = i2;
        }

        @Override // j0.c
        public int a() {
            return this.f3924i;
        }
    }

    public enum c implements j0.c {
        UNKNOWN(0),
        DATA_MESSAGE(1),
        TOPIC(2),
        DISPLAY_NOTIFICATION(3);


        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final int f3930i;

        c(int i2) {
            this.f3930i = i2;
        }

        @Override // j0.c
        public int a() {
            return this.f3930i;
        }
    }

    public enum d implements j0.c {
        UNKNOWN_OS(0),
        ANDROID(1),
        IOS(2),
        WEB(3);


        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final int f3936i;

        d(int i2) {
            this.f3936i = i2;
        }

        @Override // j0.c
        public int a() {
            return this.f3936i;
        }
    }

    a(long j2, String str, String str2, c cVar, d dVar, String str3, String str4, int i2, int i3, String str5, long j3, b bVar, String str6, long j4, String str7) {
        this.f3890a = j2;
        this.f3891b = str;
        this.f3892c = str2;
        this.f3893d = cVar;
        this.f3894e = dVar;
        this.f3895f = str3;
        this.f3896g = str4;
        this.f3897h = i2;
        this.f3898i = i3;
        this.f3899j = str5;
        this.f3900k = j3;
        this.f3901l = bVar;
        this.f3902m = str6;
        this.f3903n = j4;
        this.f3904o = str7;
    }

    public static C0029a p() {
        return new C0029a();
    }

    public String a() {
        return this.f3902m;
    }

    public long b() {
        return this.f3900k;
    }

    public long c() {
        return this.f3903n;
    }

    public String d() {
        return this.f3896g;
    }

    public String e() {
        return this.f3904o;
    }

    public b f() {
        return this.f3901l;
    }

    public String g() {
        return this.f3892c;
    }

    public String h() {
        return this.f3891b;
    }

    public c i() {
        return this.f3893d;
    }

    public String j() {
        return this.f3895f;
    }

    public int k() {
        return this.f3897h;
    }

    public long l() {
        return this.f3890a;
    }

    public d m() {
        return this.f3894e;
    }

    public String n() {
        return this.f3899j;
    }

    public int o() {
        return this.f3898i;
    }
}
