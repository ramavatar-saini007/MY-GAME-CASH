package com.google.android.gms.internal.measurement;

import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.f3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0141f3 implements Serializable, InterfaceC0117c3 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final Object f1344i;

    C0141f3(Object obj) {
        this.f1344i = obj;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0117c3
    public final Object a() {
        return this.f1344i;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0141f3)) {
            return false;
        }
        Object obj2 = this.f1344i;
        Object obj3 = ((C0141f3) obj).f1344i;
        return obj2 == obj3 || obj2.equals(obj3);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f1344i});
    }

    public final String toString() {
        return "Suppliers.ofInstance(" + this.f1344i + ")";
    }
}
