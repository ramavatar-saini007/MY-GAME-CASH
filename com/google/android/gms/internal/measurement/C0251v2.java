package com.google.android.gms.internal.measurement;

import android.content.Context;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.v2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0251v2 extends S2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0117c3 f1534b;

    C0251v2(Context context, InterfaceC0117c3 interfaceC0117c3) {
        if (context == null) {
            throw new NullPointerException("Null context");
        }
        this.f1533a = context;
        this.f1534b = interfaceC0117c3;
    }

    @Override // com.google.android.gms.internal.measurement.S2
    final Context a() {
        return this.f1533a;
    }

    @Override // com.google.android.gms.internal.measurement.S2
    final InterfaceC0117c3 b() {
        return this.f1534b;
    }

    public final boolean equals(Object obj) {
        InterfaceC0117c3 interfaceC0117c3;
        if (obj == this) {
            return true;
        }
        if (obj instanceof S2) {
            S2 s2 = (S2) obj;
            if (this.f1533a.equals(s2.a()) && ((interfaceC0117c3 = this.f1534b) != null ? interfaceC0117c3.equals(s2.b()) : s2.b() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f1533a.hashCode() ^ 1000003) * 1000003;
        InterfaceC0117c3 interfaceC0117c3 = this.f1534b;
        return iHashCode ^ (interfaceC0117c3 == null ? 0 : interfaceC0117c3.hashCode());
    }

    public final String toString() {
        return "FlagsContext{context=" + this.f1533a.toString() + ", hermeticFileOverrides=" + String.valueOf(this.f1534b) + "}";
    }
}
