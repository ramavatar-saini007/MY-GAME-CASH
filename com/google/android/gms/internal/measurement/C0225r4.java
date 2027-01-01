package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.r4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0225r4 implements InterfaceC0267x4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0267x4[] f1479a;

    C0225r4(InterfaceC0267x4... interfaceC0267x4Arr) {
        this.f1479a = interfaceC0267x4Arr;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0267x4
    public final InterfaceC0260w4 a(Class cls) {
        InterfaceC0267x4[] interfaceC0267x4Arr = this.f1479a;
        for (int i2 = 0; i2 < 2; i2++) {
            InterfaceC0267x4 interfaceC0267x4 = interfaceC0267x4Arr[i2];
            if (interfaceC0267x4.b(cls)) {
                return interfaceC0267x4.a(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0267x4
    public final boolean b(Class cls) {
        InterfaceC0267x4[] interfaceC0267x4Arr = this.f1479a;
        for (int i2 = 0; i2 < 2; i2++) {
            if (interfaceC0267x4Arr[i2].b(cls)) {
                return true;
            }
        }
        return false;
    }
}
