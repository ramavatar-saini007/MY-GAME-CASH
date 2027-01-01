package com.google.android.gms.internal.measurement;

import java.io.Serializable;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.d3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0125d3 implements Serializable, InterfaceC0117c3 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final InterfaceC0117c3 f1325i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    volatile transient boolean f1326j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    transient Object f1327k;

    C0125d3(InterfaceC0117c3 interfaceC0117c3) {
        interfaceC0117c3.getClass();
        this.f1325i = interfaceC0117c3;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0117c3
    public final Object a() {
        if (!this.f1326j) {
            synchronized (this) {
                try {
                    if (!this.f1326j) {
                        Object objA = this.f1325i.a();
                        this.f1327k = objA;
                        this.f1326j = true;
                        return objA;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f1327k;
    }

    public final String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder();
        sb.append("Suppliers.memoize(");
        if (this.f1326j) {
            obj = "<supplier that returned " + this.f1327k + ">";
        } else {
            obj = this.f1325i;
        }
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }
}
