package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
final class D4 implements K4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0281z4 f953a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Q4 f954b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f955c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final L3 f956d;

    private D4(Q4 q4, L3 l3, InterfaceC0281z4 interfaceC0281z4) {
        this.f954b = q4;
        this.f955c = l3.c(interfaceC0281z4);
        this.f956d = l3;
        this.f953a = interfaceC0281z4;
    }

    static D4 j(Q4 q4, L3 l3, InterfaceC0281z4 interfaceC0281z4) {
        return new D4(q4, l3, interfaceC0281z4);
    }

    @Override // com.google.android.gms.internal.measurement.K4
    public final void a(Object obj) {
        this.f954b.g(obj);
        this.f956d.b(obj);
    }

    @Override // com.google.android.gms.internal.measurement.K4
    public final int b(Object obj) {
        Q4 q4 = this.f954b;
        int iB = q4.b(q4.d(obj));
        if (!this.f955c) {
            return iB;
        }
        this.f956d.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.K4
    public final void c(Object obj, Object obj2) {
        M4.f(this.f954b, obj, obj2);
        if (this.f955c) {
            M4.e(this.f956d, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.K4
    public final boolean d(Object obj, Object obj2) {
        if (!this.f954b.d(obj).equals(this.f954b.d(obj2))) {
            return false;
        }
        if (!this.f955c) {
            return true;
        }
        this.f956d.a(obj);
        this.f956d.a(obj2);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.K4
    public final Object e() {
        InterfaceC0281z4 interfaceC0281z4 = this.f953a;
        return interfaceC0281z4 instanceof V3 ? ((V3) interfaceC0281z4).l() : interfaceC0281z4.e().g();
    }

    @Override // com.google.android.gms.internal.measurement.K4
    public final void f(Object obj, InterfaceC0157h5 interfaceC0157h5) {
        this.f956d.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.K4
    public final boolean g(Object obj) {
        this.f956d.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.K4
    public final void h(Object obj, byte[] bArr, int i2, int i3, C0183l3 c0183l3) {
        V3 v3 = (V3) obj;
        if (v3.zzc == R4.c()) {
            v3.zzc = R4.f();
        }
        p013n.b.a(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.measurement.K4
    public final int i(Object obj) {
        int iHashCode = this.f954b.d(obj).hashCode();
        if (!this.f955c) {
            return iHashCode;
        }
        this.f956d.a(obj);
        throw null;
    }
}
