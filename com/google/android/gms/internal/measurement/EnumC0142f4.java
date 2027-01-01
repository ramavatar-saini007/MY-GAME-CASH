package com.google.android.gms.internal.measurement;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'm' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.f4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0142f4 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final EnumC0142f4 f1345l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final EnumC0142f4 f1346m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final EnumC0142f4 f1347n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final EnumC0142f4 f1348o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final EnumC0142f4 f1349p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final EnumC0142f4 f1350q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final EnumC0142f4 f1351r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final EnumC0142f4 f1352s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final EnumC0142f4 f1353t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final EnumC0142f4 f1354u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final /* synthetic */ EnumC0142f4[] f1355v;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Class f1356i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Class f1357j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Object f1358k;

    static {
        EnumC0142f4 enumC0142f4 = new EnumC0142f4("VOID", 0, Void.class, Void.class, null);
        f1345l = enumC0142f4;
        Class cls = Integer.TYPE;
        EnumC0142f4 enumC0142f5 = new EnumC0142f4("INT", 1, cls, Integer.class, 0);
        f1346m = enumC0142f5;
        EnumC0142f4 enumC0142f6 = new EnumC0142f4("LONG", 2, Long.TYPE, Long.class, 0L);
        f1347n = enumC0142f6;
        EnumC0142f4 enumC0142f7 = new EnumC0142f4("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        f1348o = enumC0142f7;
        EnumC0142f4 enumC0142f8 = new EnumC0142f4("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        f1349p = enumC0142f8;
        EnumC0142f4 enumC0142f9 = new EnumC0142f4("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        f1350q = enumC0142f9;
        EnumC0142f4 enumC0142f10 = new EnumC0142f4("STRING", 6, String.class, String.class, "");
        f1351r = enumC0142f10;
        EnumC0142f4 enumC0142f11 = new EnumC0142f4("BYTE_STRING", 7, AbstractC0273y3.class, AbstractC0273y3.class, AbstractC0273y3.f1567j);
        f1352s = enumC0142f11;
        EnumC0142f4 enumC0142f12 = new EnumC0142f4("ENUM", 8, cls, Integer.class, null);
        f1353t = enumC0142f12;
        EnumC0142f4 enumC0142f13 = new EnumC0142f4("MESSAGE", 9, Object.class, Object.class, null);
        f1354u = enumC0142f13;
        f1355v = new EnumC0142f4[]{enumC0142f4, enumC0142f5, enumC0142f6, enumC0142f7, enumC0142f8, enumC0142f9, enumC0142f10, enumC0142f11, enumC0142f12, enumC0142f13};
    }

    private EnumC0142f4(String str, int i2, Class cls, Class cls2, Object obj) {
        super(str, i2);
        this.f1356i = cls;
        this.f1357j = cls2;
        this.f1358k = obj;
    }

    public static EnumC0142f4[] values() {
        return (EnumC0142f4[]) f1355v.clone();
    }

    public final Class a() {
        return this.f1357j;
    }
}
