package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
final class J4 implements InterfaceC0260w4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0281z4 f1016a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f1017b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object[] f1018c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f1019d;

    J4(InterfaceC0281z4 interfaceC0281z4, String str, Object[] objArr) {
        this.f1016a = interfaceC0281z4;
        this.f1017b = str;
        this.f1018c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f1019d = cCharAt;
            return;
        }
        int i2 = cCharAt & 8191;
        int i3 = 13;
        int i4 = 1;
        while (true) {
            int i5 = i4 + 1;
            char cCharAt2 = str.charAt(i4);
            if (cCharAt2 < 55296) {
                this.f1019d = i2 | (cCharAt2 << i3);
                return;
            } else {
                i2 |= (cCharAt2 & 8191) << i3;
                i3 += 13;
                i4 = i5;
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0260w4
    public final InterfaceC0281z4 a() {
        return this.f1016a;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0260w4
    public final boolean b() {
        return (this.f1019d & 2) == 2;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0260w4
    public final int c() {
        return (this.f1019d & 1) == 1 ? 1 : 2;
    }

    final String d() {
        return this.f1017b;
    }

    final Object[] e() {
        return this.f1018c;
    }
}
