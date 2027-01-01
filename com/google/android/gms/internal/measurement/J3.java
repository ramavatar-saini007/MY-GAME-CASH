package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
final class J3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f1014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f1015b;

    J3(Object obj, int i2) {
        this.f1014a = obj;
        this.f1015b = i2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof J3)) {
            return false;
        }
        J3 j3 = (J3) obj;
        return this.f1014a == j3.f1014a && this.f1015b == j3.f1015b;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.f1014a) * 65535) + this.f1015b;
    }
}
