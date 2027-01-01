package com.google.android.gms.internal.measurement;

import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Locale;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.y3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0273y3 implements Iterable, Serializable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final AbstractC0273y3 f1567j = new C0252v3(AbstractC0118c4.f1319d);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final Comparator f1568k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final C0266x3 f1569l;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f1570i = 0;

    static {
        int i2 = AbstractC0176k3.f1384a;
        f1569l = new C0266x3(null);
        f1568k = new C0211p3();
    }

    AbstractC0273y3() {
    }

    static int s(int i2, int i3, int i4) {
        int i5 = i3 - i2;
        if ((i2 | i3 | i5 | (i4 - i3)) >= 0) {
            return i5;
        }
        if (i2 < 0) {
            throw new IndexOutOfBoundsException("Beginning index: " + i2 + " < 0");
        }
        if (i3 < i2) {
            throw new IndexOutOfBoundsException("Beginning index larger than ending index: " + i2 + ", " + i3);
        }
        throw new IndexOutOfBoundsException("End index: " + i3 + " >= " + i4);
    }

    public static AbstractC0273y3 u(byte[] bArr, int i2, int i3) {
        s(i2, i2 + i3, bArr.length);
        byte[] bArr2 = new byte[i3];
        System.arraycopy(bArr, i2, bArr2, 0, i3);
        return new C0252v3(bArr2);
    }

    public static AbstractC0273y3 v(String str) {
        return new C0252v3(str.getBytes(AbstractC0118c4.f1317b));
    }

    public abstract byte d(int i2);

    public abstract boolean equals(Object obj);

    abstract byte g(int i2);

    public abstract int h();

    public final int hashCode() {
        int iJ = this.f1570i;
        if (iJ == 0) {
            int iH = h();
            iJ = j(iH, 0, iH);
            if (iJ == 0) {
                iJ = 1;
            }
            this.f1570i = iJ;
        }
        return iJ;
    }

    @Override // java.lang.Iterable
    public final /* synthetic */ Iterator iterator() {
        return new C0204o3(this);
    }

    protected abstract int j(int i2, int i3, int i4);

    public abstract AbstractC0273y3 k(int i2, int i3);

    protected abstract String l(Charset charset);

    abstract void p(AbstractC0197n3 abstractC0197n3);

    public abstract boolean r();

    protected final int t() {
        return this.f1570i;
    }

    public final String toString() {
        return String.format(Locale.ROOT, "<ByteString@%s size=%d contents=\"%s\">", Integer.toHexString(System.identityHashCode(this)), Integer.valueOf(h()), h() <= 50 ? O4.a(this) : O4.a(k(0, 47)).concat("..."));
    }

    public final String w(Charset charset) {
        return h() == 0 ? "" : l(charset);
    }
}
