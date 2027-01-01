package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.e3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0133e3 implements InterfaceC0117c3 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    volatile InterfaceC0117c3 f1334i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    volatile boolean f1335j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    Object f1336k;

    C0133e3(InterfaceC0117c3 interfaceC0117c3) {
        interfaceC0117c3.getClass();
        this.f1334i = interfaceC0117c3;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0117c3
    public final Object a() {
        if (!this.f1335j) {
            synchronized (this) {
                try {
                    if (!this.f1335j) {
                        InterfaceC0117c3 interfaceC0117c3 = this.f1334i;
                        interfaceC0117c3.getClass();
                        Object objA = interfaceC0117c3.a();
                        this.f1336k = objA;
                        this.f1335j = true;
                        this.f1334i = null;
                        return objA;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f1336k;
    }

    public final String toString() {
        Object obj = this.f1334i;
        StringBuilder sb = new StringBuilder();
        sb.append("Suppliers.memoize(");
        if (obj == null) {
            obj = "<supplier that returned " + this.f1336k + ">";
        }
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }
}
