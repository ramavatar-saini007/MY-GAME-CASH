package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.h1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0153h1 extends V3 implements A4 {
    private static final C0153h1 zza;
    private int zzd;
    private int zze;
    private boolean zzf;
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";

    static {
        C0153h1 c0153h1 = new C0153h1();
        zza = c0153h1;
        V3.v(C0153h1.class, c0153h1);
    }

    private C0153h1() {
    }

    public static C0153h1 E() {
        return zza;
    }

    @Override // com.google.android.gms.internal.measurement.V3
    protected final Object C(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return V3.s(zza, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဌ\u0000\u0002ဇ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004", new Object[]{"zzd", "zze", C0139f1.f1343a, "zzf", "zzg", "zzh", "zzi"});
        }
        if (i3 == 3) {
            return new C0153h1();
        }
        W0 w1 = null;
        if (i3 == 4) {
            return new C0123d1(w1);
        }
        if (i3 != 5) {
            return null;
        }
        return zza;
    }

    public final String F() {
        return this.zzg;
    }

    public final String G() {
        return this.zzi;
    }

    public final String H() {
        return this.zzh;
    }

    public final boolean I() {
        return this.zzf;
    }

    public final boolean J() {
        return (this.zzd & 1) != 0;
    }

    public final boolean K() {
        return (this.zzd & 4) != 0;
    }

    public final boolean L() {
        return (this.zzd & 2) != 0;
    }

    public final boolean M() {
        return (this.zzd & 16) != 0;
    }

    public final boolean N() {
        return (this.zzd & 8) != 0;
    }

    public final int O() {
        int iA = AbstractC0146g1.a(this.zze);
        if (iA == 0) {
            return 1;
        }
        return iA;
    }
}
