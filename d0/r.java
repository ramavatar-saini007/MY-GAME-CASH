package d0;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f2835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f2836b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f2837c;

    private r(Class cls, int i2, int i3) {
        this.f2835a = (Class) D.c(cls, "Null dependency anInterface.");
        this.f2836b = i2;
        this.f2837c = i3;
    }

    private static String a(int i2) {
        if (i2 == 0) {
            return "direct";
        }
        if (i2 == 1) {
            return "provider";
        }
        if (i2 == 2) {
            return "deferred";
        }
        throw new AssertionError("Unsupported injection: " + i2);
    }

    public static r g(Class cls) {
        return new r(cls, 0, 0);
    }

    public static r h(Class cls) {
        return new r(cls, 0, 1);
    }

    public static r i(Class cls) {
        return new r(cls, 1, 0);
    }

    public static r j(Class cls) {
        return new r(cls, 1, 1);
    }

    public static r k(Class cls) {
        return new r(cls, 2, 0);
    }

    public Class b() {
        return this.f2835a;
    }

    public boolean c() {
        return this.f2837c == 2;
    }

    public boolean d() {
        return this.f2837c == 0;
    }

    public boolean e() {
        return this.f2836b == 1;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return this.f2835a == rVar.f2835a && this.f2836b == rVar.f2836b && this.f2837c == rVar.f2837c;
    }

    public boolean f() {
        return this.f2836b == 2;
    }

    public int hashCode() {
        return ((((this.f2835a.hashCode() ^ 1000003) * 1000003) ^ this.f2836b) * 1000003) ^ this.f2837c;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Dependency{anInterface=");
        sb.append(this.f2835a);
        sb.append(", type=");
        int i2 = this.f2836b;
        if (i2 == 1) {
            str = "required";
        } else {
            str = i2 == 0 ? "optional" : "set";
        }
        sb.append(str);
        sb.append(", injection=");
        sb.append(a(this.f2837c));
        sb.append("}");
        return sb.toString();
    }
}
