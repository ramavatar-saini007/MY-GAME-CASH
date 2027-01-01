package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.j2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0168j2 extends V3 implements A4 {
    private static final C0168j2 zza;
    private int zzd;
    private String zze = "";
    private InterfaceC0110b4 zzf = V3.p();

    static {
        C0168j2 c0168j2 = new C0168j2();
        zza = c0168j2;
        V3.v(C0168j2.class, c0168j2);
    }

    private C0168j2() {
    }

    @Override // com.google.android.gms.internal.measurement.V3
    protected final Object C(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return V3.s(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002\u001b", new Object[]{"zzd", "zze", "zzf", C0217q2.class});
        }
        if (i3 == 3) {
            return new C0168j2();
        }
        AbstractC0140f2 abstractC0140f2 = null;
        if (i3 == 4) {
            return new C0161i2(abstractC0140f2);
        }
        if (i3 != 5) {
            return null;
        }
        return zza;
    }

    public final String E() {
        return this.zze;
    }

    public final List F() {
        return this.zzf;
    }
}
