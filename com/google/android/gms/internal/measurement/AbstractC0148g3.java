package com.google.android.gms.internal.measurement;

import java.io.Serializable;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.g3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0148g3 {
    public static InterfaceC0117c3 a(InterfaceC0117c3 interfaceC0117c3) {
        if ((interfaceC0117c3 instanceof C0133e3) || (interfaceC0117c3 instanceof C0125d3)) {
            return interfaceC0117c3;
        }
        return interfaceC0117c3 instanceof Serializable ? new C0125d3(interfaceC0117c3) : new C0133e3(interfaceC0117c3);
    }

    public static InterfaceC0117c3 b(Object obj) {
        return new C0141f3(obj);
    }
}
