package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class O3 extends AbstractC0353o {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ P3 f1791e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    O3(P3 p3, InterfaceC0311f2 interfaceC0311f2) {
        super(interfaceC0311f2);
        this.f1791e = p3;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC0353o
    public final void c() {
        this.f1791e.m();
        this.f1791e.f2093a.f().v().a("Starting upload from DelayedRunnable");
        this.f1791e.f1818b.C();
    }
}
