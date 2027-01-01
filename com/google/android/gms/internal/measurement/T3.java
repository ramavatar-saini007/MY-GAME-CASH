package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class T3 extends AbstractC0155h3 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final V3 f1231i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected V3 f1232j;

    protected T3(V3 v3) {
        this.f1231i = v3;
        if (v3.x()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.f1232j = v3.l();
    }

    private static void j(Object obj, Object obj2) {
        H4.a().b(obj.getClass()).c(obj, obj2);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0155h3
    public final /* bridge */ /* synthetic */ AbstractC0155h3 f(byte[] bArr, int i2, int i3) throws C0134e4 {
        l(bArr, 0, i3, K3.f1030c);
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0155h3
    public final /* bridge */ /* synthetic */ AbstractC0155h3 i(byte[] bArr, int i2, int i3, K3 k3) throws C0134e4 {
        l(bArr, 0, i3, k3);
        return this;
    }

    public final T3 k(V3 v3) {
        if (!this.f1231i.equals(v3)) {
            if (!this.f1232j.x()) {
                p();
            }
            j(this.f1232j, v3);
        }
        return this;
    }

    public final T3 l(byte[] bArr, int i2, int i3, K3 k3) throws C0134e4 {
        if (!this.f1232j.x()) {
            p();
        }
        try {
            H4.a().b(this.f1232j.getClass()).h(this.f1232j, bArr, 0, i3, new C0183l3(k3));
            return this;
        } catch (C0134e4 e2) {
            throw e2;
        } catch (IOException e3) {
            throw new RuntimeException("Reading from byte array should not throw IOException.", e3);
        } catch (IndexOutOfBoundsException unused) {
            throw C0134e4.f();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x002e, code lost:
    
        if (r3 != false) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.google.android.gms.internal.measurement.V3 m() {
        /*
            r5 = this;
            com.google.android.gms.internal.measurement.V3 r0 = r5.g()
            r1 = 1
            r2 = 0
            java.lang.Object r3 = r0.C(r1, r2, r2)
            java.lang.Byte r3 = (java.lang.Byte) r3
            byte r3 = r3.byteValue()
            if (r3 != r1) goto L13
            goto L30
        L13:
            if (r3 == 0) goto L31
            com.google.android.gms.internal.measurement.H4 r3 = com.google.android.gms.internal.measurement.H4.a()
            java.lang.Class r4 = r0.getClass()
            com.google.android.gms.internal.measurement.K4 r3 = r3.b(r4)
            boolean r3 = r3.g(r0)
            if (r1 == r3) goto L29
            r1 = r2
            goto L2a
        L29:
            r1 = r0
        L2a:
            r4 = 2
            r0.C(r4, r1, r2)
            if (r3 == 0) goto L31
        L30:
            return r0
        L31:
            com.google.android.gms.internal.measurement.P4 r1 = new com.google.android.gms.internal.measurement.P4
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.T3.m():com.google.android.gms.internal.measurement.V3");
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0274y4
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public V3 g() {
        if (!this.f1232j.x()) {
            return this.f1232j;
        }
        this.f1232j.t();
        return this.f1232j;
    }

    protected final void o() {
        if (this.f1232j.x()) {
            return;
        }
        p();
    }

    protected void p() {
        V3 v3L = this.f1231i.l();
        j(v3L, this.f1232j);
        this.f1232j = v3L;
    }

    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public final T3 clone() {
        T3 t3 = (T3) this.f1231i.C(5, null, null);
        t3.f1232j = g();
        return t3;
    }
}
