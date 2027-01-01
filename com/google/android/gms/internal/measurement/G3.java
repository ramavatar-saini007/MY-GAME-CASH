package com.google.android.gms.internal.measurement;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class G3 extends AbstractC0197n3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Logger f982b = Logger.getLogger(G3.class.getName());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f983c = AbstractC0103a5.C();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    H3 f984a;

    /* synthetic */ G3(F3 f3) {
    }

    static int A(InterfaceC0281z4 interfaceC0281z4, K4 k4) {
        int iF = ((AbstractC0162i3) interfaceC0281z4).f(k4);
        return a(iF) + iF;
    }

    public static int B(String str) {
        int length;
        try {
            length = AbstractC0150g5.c(str);
        } catch (C0143f5 unused) {
            length = str.getBytes(AbstractC0118c4.f1317b).length;
        }
        return a(length) + length;
    }

    public static int C(int i2) {
        return a(i2 << 3);
    }

    public static int a(int i2) {
        if ((i2 & (-128)) == 0) {
            return 1;
        }
        if ((i2 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i2) == 0) {
            return 3;
        }
        return (i2 & (-268435456)) == 0 ? 4 : 5;
    }

    public static int b(long j2) {
        int i2;
        if (((-128) & j2) == 0) {
            return 1;
        }
        if (j2 < 0) {
            return 10;
        }
        if (((-34359738368L) & j2) != 0) {
            j2 >>>= 28;
            i2 = 6;
        } else {
            i2 = 2;
        }
        if (((-2097152) & j2) != 0) {
            i2 += 2;
            j2 >>>= 14;
        }
        return (j2 & (-16384)) != 0 ? i2 + 1 : i2;
    }

    public static G3 c(byte[] bArr) {
        return new D3(bArr, 0, bArr.length);
    }

    public static int x(AbstractC0273y3 abstractC0273y3) {
        int iH = abstractC0273y3.h();
        return a(iH) + iH;
    }

    static int y(int i2, InterfaceC0281z4 interfaceC0281z4, K4 k4) {
        int iA = a(i2 << 3);
        return iA + iA + ((AbstractC0162i3) interfaceC0281z4).f(k4);
    }

    public static int z(int i2) {
        if (i2 >= 0) {
            return a(i2);
        }
        return 10;
    }

    public final void d() {
        if (g() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    final void e(String str, C0143f5 c0143f5) throws E3 {
        f982b.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) c0143f5);
        byte[] bytes = str.getBytes(AbstractC0118c4.f1317b);
        try {
            int length = bytes.length;
            u(length);
            q(bytes, 0, length);
        } catch (IndexOutOfBoundsException e2) {
            throw new E3(e2);
        }
    }

    public abstract int g();

    public abstract void h(byte b2);

    public abstract void i(int i2, boolean z2);

    public abstract void j(int i2, AbstractC0273y3 abstractC0273y3);

    public abstract void k(int i2, int i3);

    public abstract void l(int i2);

    public abstract void m(int i2, long j2);

    public abstract void n(long j2);

    public abstract void o(int i2, int i3);

    public abstract void p(int i2);

    public abstract void q(byte[] bArr, int i2, int i3);

    public abstract void r(int i2, String str);

    public abstract void s(int i2, int i3);

    public abstract void t(int i2, int i3);

    public abstract void u(int i2);

    public abstract void v(int i2, long j2);

    public abstract void w(long j2);
}
