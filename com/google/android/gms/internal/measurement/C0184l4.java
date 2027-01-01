package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.l4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0184l4 extends AbstractC0205o4 {
    /* synthetic */ C0184l4(AbstractC0177k4 abstractC0177k4) {
        super(null);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0205o4
    final void a(Object obj, long j2) {
        ((InterfaceC0110b4) AbstractC0103a5.k(obj, j2)).b();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0205o4
    final void b(Object obj, Object obj2, long j2) {
        InterfaceC0110b4 interfaceC0110b4I = (InterfaceC0110b4) AbstractC0103a5.k(obj, j2);
        InterfaceC0110b4 interfaceC0110b4 = (InterfaceC0110b4) AbstractC0103a5.k(obj2, j2);
        int size = interfaceC0110b4I.size();
        int size2 = interfaceC0110b4.size();
        if (size > 0 && size2 > 0) {
            if (!interfaceC0110b4I.c()) {
                interfaceC0110b4I = interfaceC0110b4I.i(size2 + size);
            }
            interfaceC0110b4I.addAll(interfaceC0110b4);
        }
        if (size > 0) {
            interfaceC0110b4 = interfaceC0110b4I;
        }
        AbstractC0103a5.x(obj, j2, interfaceC0110b4);
    }
}
