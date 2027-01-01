package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.s4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0232s4 implements L4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final InterfaceC0267x4 f1487b = new C0219q4();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0267x4 f1488a;

    public C0232s4() {
        InterfaceC0267x4 interfaceC0267x4;
        S3 s3C = S3.c();
        try {
            interfaceC0267x4 = (InterfaceC0267x4) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", null).invoke(null, null);
        } catch (Exception unused) {
            interfaceC0267x4 = f1487b;
        }
        C0225r4 c0225r4 = new C0225r4(s3C, interfaceC0267x4);
        AbstractC0118c4.f(c0225r4, "messageInfoFactory");
        this.f1488a = c0225r4;
    }

    private static boolean b(InterfaceC0260w4 interfaceC0260w4) {
        return interfaceC0260w4.c() == 1;
    }

    @Override // com.google.android.gms.internal.measurement.L4
    public final K4 a(Class cls) {
        M4.g(cls);
        InterfaceC0260w4 interfaceC0260w4A = this.f1488a.a(cls);
        if (interfaceC0260w4A.b()) {
            return V3.class.isAssignableFrom(cls) ? D4.j(M4.b(), N3.b(), interfaceC0260w4A.a()) : D4.j(M4.b0(), N3.a(), interfaceC0260w4A.a());
        }
        if (V3.class.isAssignableFrom(cls)) {
            return b(interfaceC0260w4A) ? C4.L(cls, interfaceC0260w4A, F4.b(), AbstractC0205o4.d(), M4.b(), N3.b(), AbstractC0253v4.b()) : C4.L(cls, interfaceC0260w4A, F4.b(), AbstractC0205o4.d(), M4.b(), null, AbstractC0253v4.b());
        }
        return b(interfaceC0260w4A) ? C4.L(cls, interfaceC0260w4A, F4.a(), AbstractC0205o4.c(), M4.b0(), N3.a(), AbstractC0253v4.a()) : C4.L(cls, interfaceC0260w4A, F4.a(), AbstractC0205o4.c(), M4.a(), null, AbstractC0253v4.a());
    }
}
