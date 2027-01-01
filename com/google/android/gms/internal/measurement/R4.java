package com.google.android.gms.internal.measurement;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class R4 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final R4 f1214f = new R4(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f1215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int[] f1216b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Object[] f1217c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f1218d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f1219e;

    private R4(int i2, int[] iArr, Object[] objArr, boolean z2) {
        this.f1215a = i2;
        this.f1216b = iArr;
        this.f1217c = objArr;
        this.f1219e = z2;
    }

    public static R4 c() {
        return f1214f;
    }

    static R4 e(R4 r4, R4 r5) {
        int i2 = r4.f1215a + r5.f1215a;
        int[] iArrCopyOf = Arrays.copyOf(r4.f1216b, i2);
        System.arraycopy(r5.f1216b, 0, iArrCopyOf, r4.f1215a, r5.f1215a);
        Object[] objArrCopyOf = Arrays.copyOf(r4.f1217c, i2);
        System.arraycopy(r5.f1217c, 0, objArrCopyOf, r4.f1215a, r5.f1215a);
        return new R4(i2, iArrCopyOf, objArrCopyOf, true);
    }

    static R4 f() {
        return new R4(0, new int[8], new Object[8], true);
    }

    private final void l(int i2) {
        int[] iArr = this.f1216b;
        if (i2 > iArr.length) {
            int i3 = this.f1215a;
            int i4 = i3 + (i3 / 2);
            if (i4 >= i2) {
                i2 = i4;
            }
            if (i2 < 8) {
                i2 = 8;
            }
            this.f1216b = Arrays.copyOf(iArr, i2);
            this.f1217c = Arrays.copyOf(this.f1217c, i2);
        }
    }

    public final int a() {
        int iA;
        int iB;
        int iA2;
        int i2 = this.f1218d;
        if (i2 != -1) {
            return i2;
        }
        int iA3 = 0;
        for (int i3 = 0; i3 < this.f1215a; i3++) {
            int i4 = this.f1216b[i3];
            int i5 = i4 >>> 3;
            int i6 = i4 & 7;
            if (i6 != 0) {
                if (i6 != 1) {
                    if (i6 == 2) {
                        AbstractC0273y3 abstractC0273y3 = (AbstractC0273y3) this.f1217c[i3];
                        int iA4 = G3.a(i5 << 3);
                        int iH = abstractC0273y3.h();
                        iA3 += iA4 + G3.a(iH) + iH;
                    } else if (i6 == 3) {
                        int iC = G3.C(i5);
                        iA = iC + iC;
                        iB = ((R4) this.f1217c[i3]).a();
                    } else {
                        if (i6 != 5) {
                            throw new IllegalStateException(C0134e4.a());
                        }
                        ((Integer) this.f1217c[i3]).intValue();
                        iA2 = G3.a(i5 << 3) + 4;
                    }
                } else {
                    ((Long) this.f1217c[i3]).longValue();
                    iA2 = G3.a(i5 << 3) + 8;
                }
                iA3 += iA2;
            } else {
                long jLongValue = ((Long) this.f1217c[i3]).longValue();
                iA = G3.a(i5 << 3);
                iB = G3.b(jLongValue);
            }
            iA2 = iA + iB;
            iA3 += iA2;
        }
        this.f1218d = iA3;
        return iA3;
    }

    public final int b() {
        int i2 = this.f1218d;
        if (i2 != -1) {
            return i2;
        }
        int iA = 0;
        for (int i3 = 0; i3 < this.f1215a; i3++) {
            int i4 = this.f1216b[i3];
            AbstractC0273y3 abstractC0273y3 = (AbstractC0273y3) this.f1217c[i3];
            int iA2 = G3.a(8);
            int iH = abstractC0273y3.h();
            iA += iA2 + iA2 + G3.a(16) + G3.a(i4 >>> 3) + G3.a(24) + G3.a(iH) + iH;
        }
        this.f1218d = iA;
        return iA;
    }

    final R4 d(R4 r4) {
        if (r4.equals(f1214f)) {
            return this;
        }
        g();
        int i2 = this.f1215a + r4.f1215a;
        l(i2);
        System.arraycopy(r4.f1216b, 0, this.f1216b, this.f1215a, r4.f1215a);
        System.arraycopy(r4.f1217c, 0, this.f1217c, this.f1215a, r4.f1215a);
        this.f1215a = i2;
        return this;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof R4)) {
            return false;
        }
        R4 r4 = (R4) obj;
        int i2 = this.f1215a;
        if (i2 == r4.f1215a) {
            int[] iArr = this.f1216b;
            int[] iArr2 = r4.f1216b;
            for (int i3 = 0; i3 < i2; i3++) {
                if (iArr[i3] == iArr2[i3]) {
                }
            }
            Object[] objArr = this.f1217c;
            Object[] objArr2 = r4.f1217c;
            int i4 = this.f1215a;
            for (int i5 = 0; i5 < i4; i5++) {
                if (objArr[i5].equals(objArr2[i5])) {
                }
            }
            return true;
        }
        return false;
    }

    final void g() {
        if (!this.f1219e) {
            throw new UnsupportedOperationException();
        }
    }

    public final void h() {
        this.f1219e = false;
    }

    public final int hashCode() {
        int i2 = this.f1215a;
        int i3 = (i2 + 527) * 31;
        int[] iArr = this.f1216b;
        int iHashCode = 17;
        int i4 = 17;
        for (int i5 = 0; i5 < i2; i5++) {
            i4 = (i4 * 31) + iArr[i5];
        }
        int i6 = (i3 + i4) * 31;
        Object[] objArr = this.f1217c;
        int i7 = this.f1215a;
        for (int i8 = 0; i8 < i7; i8++) {
            iHashCode = (iHashCode * 31) + objArr[i8].hashCode();
        }
        return i6 + iHashCode;
    }

    final void i(StringBuilder sb, int i2) {
        for (int i3 = 0; i3 < this.f1215a; i3++) {
            B4.b(sb, i2, String.valueOf(this.f1216b[i3] >>> 3), this.f1217c[i3]);
        }
    }

    final void j(int i2, Object obj) {
        g();
        l(this.f1215a + 1);
        int[] iArr = this.f1216b;
        int i3 = this.f1215a;
        iArr[i3] = i2;
        this.f1217c[i3] = obj;
        this.f1215a = i3 + 1;
    }

    public final void k(InterfaceC0157h5 interfaceC0157h5) {
        if (this.f1215a != 0) {
            for (int i2 = 0; i2 < this.f1215a; i2++) {
                int i3 = this.f1216b[i2];
                Object obj = this.f1217c[i2];
                int i4 = i3 >>> 3;
                int i5 = i3 & 7;
                if (i5 == 0) {
                    interfaceC0157h5.I(i4, ((Long) obj).longValue());
                } else if (i5 == 1) {
                    interfaceC0157h5.v(i4, ((Long) obj).longValue());
                } else if (i5 == 2) {
                    interfaceC0157h5.s(i4, (AbstractC0273y3) obj);
                } else if (i5 == 3) {
                    interfaceC0157h5.p(i4);
                    ((R4) obj).k(interfaceC0157h5);
                    interfaceC0157h5.H(i4);
                } else {
                    if (i5 != 5) {
                        throw new RuntimeException(C0134e4.a());
                    }
                    interfaceC0157h5.A(i4, ((Integer) obj).intValue());
                }
            }
        }
    }
}
