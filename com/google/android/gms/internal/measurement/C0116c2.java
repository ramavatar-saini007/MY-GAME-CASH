package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.c2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0116c2 extends V3 implements A4 {
    private static final C0116c2 zza;
    private int zzd;
    private int zze;
    private InterfaceC0102a4 zzf = V3.n();

    static {
        C0116c2 c0116c2 = new C0116c2();
        zza = c0116c2;
        V3.v(C0116c2.class, c0116c2);
    }

    private C0116c2() {
    }

    public static C0108b2 G() {
        return (C0108b2) zza.z();
    }

    static /* synthetic */ void J(C0116c2 c0116c2, int i2) {
        c0116c2.zzd |= 1;
        c0116c2.zze = i2;
    }

    static /* synthetic */ void K(C0116c2 c0116c2, Iterable iterable) {
        InterfaceC0102a4 interfaceC0102a4 = c0116c2.zzf;
        if (!interfaceC0102a4.c()) {
            c0116c2.zzf = V3.o(interfaceC0102a4);
        }
        AbstractC0162i3.i(iterable, c0116c2.zzf);
    }

    @Override // com.google.android.gms.internal.measurement.V3
    protected final Object C(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return V3.s(zza, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001င\u0000\u0002\u0014", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i3 == 3) {
            return new C0116c2();
        }
        B1 b1 = null;
        if (i3 == 4) {
            return new C0108b2(b1);
        }
        if (i3 != 5) {
            return null;
        }
        return zza;
    }

    public final int D() {
        return this.zzf.size();
    }

    public final int E() {
        return this.zze;
    }

    public final long F(int i2) {
        return this.zzf.a(i2);
    }

    public final List I() {
        return this.zzf;
    }

    public final boolean L() {
        return (this.zzd & 1) != 0;
    }
}
