package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.l2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0182l2 extends V3 implements A4 {
    private static final C0182l2 zza;
    private int zzd;
    private InterfaceC0110b4 zze = V3.p();
    private C0154h2 zzf;

    static {
        C0182l2 c0182l2 = new C0182l2();
        zza = c0182l2;
        V3.v(C0182l2.class, c0182l2);
    }

    private C0182l2() {
    }

    @Override // com.google.android.gms.internal.measurement.V3
    protected final Object C(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return V3.s(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u001b\u0002ဉ\u0000", new Object[]{"zzd", "zze", C0217q2.class, "zzf"});
        }
        if (i3 == 3) {
            return new C0182l2();
        }
        AbstractC0140f2 abstractC0140f2 = null;
        if (i3 == 4) {
            return new C0175k2(abstractC0140f2);
        }
        if (i3 != 5) {
            return null;
        }
        return zza;
    }

    public final C0154h2 D() {
        C0154h2 c0154h2 = this.zzf;
        return c0154h2 == null ? C0154h2.F() : c0154h2;
    }

    public final List F() {
        return this.zze;
    }
}
