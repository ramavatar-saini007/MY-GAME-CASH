package com.google.android.gms.measurement.internal;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.f3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0312f3 extends AbstractC0353o {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ C0396w3 f2115e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C0312f3(C0396w3 c0396w3, InterfaceC0311f2 interfaceC0311f2) {
        super(interfaceC0311f2);
        this.f2115e = c0396w3;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC0353o
    public final void c() {
        C0396w3 c0396w3 = this.f2115e;
        c0396w3.h();
        if (c0396w3.z()) {
            c0396w3.f2093a.f().v().a("Inactivity, disconnecting from the service");
            c0396w3.Q();
        }
    }
}
