package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
final class S3 implements InterfaceC0267x4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final S3 f1224a = new S3();

    private S3() {
    }

    public static S3 c() {
        return f1224a;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0267x4
    public final InterfaceC0260w4 a(Class cls) {
        if (!V3.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        try {
            return (InterfaceC0260w4) V3.B(cls.asSubclass(V3.class)).C(3, null, null);
        } catch (Exception e2) {
            throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0267x4
    public final boolean b(Class cls) {
        return V3.class.isAssignableFrom(cls);
    }
}
