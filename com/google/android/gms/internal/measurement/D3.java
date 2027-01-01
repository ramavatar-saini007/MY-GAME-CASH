package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
final class D3 extends G3 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final byte[] f950d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f951e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f952f;

    D3(byte[] bArr, int i2, int i3) {
        super(null);
        if (bArr == null) {
            throw new NullPointerException("buffer");
        }
        int length = bArr.length;
        if (((length - i3) | i3) < 0) {
            throw new IllegalArgumentException(String.format("Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(length), 0, Integer.valueOf(i3)));
        }
        this.f950d = bArr;
        this.f952f = 0;
        this.f951e = i3;
    }

    public final void D(byte[] bArr, int i2, int i3) {
        try {
            System.arraycopy(bArr, 0, this.f950d, this.f952f, i3);
            this.f952f += i3;
        } catch (IndexOutOfBoundsException e2) {
            throw new E3(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f952f), Integer.valueOf(this.f951e), Integer.valueOf(i3)), e2);
        }
    }

    public final void E(String str) throws E3 {
        int i2 = this.f952f;
        try {
            int iA = G3.a(str.length() * 3);
            int iA2 = G3.a(str.length());
            if (iA2 != iA) {
                u(AbstractC0150g5.c(str));
                byte[] bArr = this.f950d;
                int i3 = this.f952f;
                this.f952f = AbstractC0150g5.b(str, bArr, i3, this.f951e - i3);
                return;
            }
            int i4 = i2 + iA2;
            this.f952f = i4;
            int iB = AbstractC0150g5.b(str, this.f950d, i4, this.f951e - i4);
            this.f952f = i2;
            u((iB - i2) - iA2);
            this.f952f = iB;
        } catch (C0143f5 e2) {
            this.f952f = i2;
            e(str, e2);
        } catch (IndexOutOfBoundsException e3) {
            throw new E3(e3);
        }
    }

    @Override // com.google.android.gms.internal.measurement.G3
    public final int g() {
        return this.f951e - this.f952f;
    }

    @Override // com.google.android.gms.internal.measurement.G3
    public final void h(byte b2) throws E3 {
        try {
            byte[] bArr = this.f950d;
            int i2 = this.f952f;
            this.f952f = i2 + 1;
            bArr[i2] = b2;
        } catch (IndexOutOfBoundsException e2) {
            throw new E3(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f952f), Integer.valueOf(this.f951e), 1), e2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.G3
    public final void i(int i2, boolean z2) throws E3 {
        u(i2 << 3);
        h(z2 ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.measurement.G3
    public final void j(int i2, AbstractC0273y3 abstractC0273y3) throws E3 {
        u((i2 << 3) | 2);
        u(abstractC0273y3.h());
        abstractC0273y3.p(this);
    }

    @Override // com.google.android.gms.internal.measurement.G3
    public final void k(int i2, int i3) throws E3 {
        u((i2 << 3) | 5);
        l(i3);
    }

    @Override // com.google.android.gms.internal.measurement.G3
    public final void l(int i2) throws E3 {
        try {
            byte[] bArr = this.f950d;
            int i3 = this.f952f;
            int i4 = i3 + 1;
            this.f952f = i4;
            bArr[i3] = (byte) (i2 & 255);
            int i5 = i3 + 2;
            this.f952f = i5;
            bArr[i4] = (byte) ((i2 >> 8) & 255);
            int i6 = i3 + 3;
            this.f952f = i6;
            bArr[i5] = (byte) ((i2 >> 16) & 255);
            this.f952f = i3 + 4;
            bArr[i6] = (byte) ((i2 >> 24) & 255);
        } catch (IndexOutOfBoundsException e2) {
            throw new E3(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f952f), Integer.valueOf(this.f951e), 1), e2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.G3
    public final void m(int i2, long j2) throws E3 {
        u((i2 << 3) | 1);
        n(j2);
    }

    @Override // com.google.android.gms.internal.measurement.G3
    public final void n(long j2) throws E3 {
        try {
            byte[] bArr = this.f950d;
            int i2 = this.f952f;
            int i3 = i2 + 1;
            this.f952f = i3;
            bArr[i2] = (byte) (((int) j2) & 255);
            int i4 = i2 + 2;
            this.f952f = i4;
            bArr[i3] = (byte) (((int) (j2 >> 8)) & 255);
            int i5 = i2 + 3;
            this.f952f = i5;
            bArr[i4] = (byte) (((int) (j2 >> 16)) & 255);
            int i6 = i2 + 4;
            this.f952f = i6;
            bArr[i5] = (byte) (((int) (j2 >> 24)) & 255);
            int i7 = i2 + 5;
            this.f952f = i7;
            bArr[i6] = (byte) (((int) (j2 >> 32)) & 255);
            int i8 = i2 + 6;
            this.f952f = i8;
            bArr[i7] = (byte) (((int) (j2 >> 40)) & 255);
            int i9 = i2 + 7;
            this.f952f = i9;
            bArr[i8] = (byte) (((int) (j2 >> 48)) & 255);
            this.f952f = i2 + 8;
            bArr[i9] = (byte) (((int) (j2 >> 56)) & 255);
        } catch (IndexOutOfBoundsException e2) {
            throw new E3(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f952f), Integer.valueOf(this.f951e), 1), e2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.G3
    public final void o(int i2, int i3) throws E3 {
        u(i2 << 3);
        p(i3);
    }

    @Override // com.google.android.gms.internal.measurement.G3
    public final void p(int i2) throws E3 {
        if (i2 >= 0) {
            u(i2);
        } else {
            w(i2);
        }
    }

    @Override // com.google.android.gms.internal.measurement.G3
    public final void q(byte[] bArr, int i2, int i3) {
        D(bArr, 0, i3);
    }

    @Override // com.google.android.gms.internal.measurement.G3
    public final void r(int i2, String str) throws E3 {
        u((i2 << 3) | 2);
        E(str);
    }

    @Override // com.google.android.gms.internal.measurement.G3
    public final void s(int i2, int i3) throws E3 {
        u((i2 << 3) | i3);
    }

    @Override // com.google.android.gms.internal.measurement.G3
    public final void t(int i2, int i3) throws E3 {
        u(i2 << 3);
        u(i3);
    }

    @Override // com.google.android.gms.internal.measurement.G3
    public final void u(int i2) throws E3 {
        while ((i2 & (-128)) != 0) {
            try {
                byte[] bArr = this.f950d;
                int i3 = this.f952f;
                this.f952f = i3 + 1;
                bArr[i3] = (byte) ((i2 & 127) | 128);
                i2 >>>= 7;
            } catch (IndexOutOfBoundsException e2) {
                throw new E3(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f952f), Integer.valueOf(this.f951e), 1), e2);
            }
        }
        byte[] bArr2 = this.f950d;
        int i4 = this.f952f;
        this.f952f = i4 + 1;
        bArr2[i4] = (byte) i2;
    }

    @Override // com.google.android.gms.internal.measurement.G3
    public final void v(int i2, long j2) throws E3 {
        u(i2 << 3);
        w(j2);
    }

    @Override // com.google.android.gms.internal.measurement.G3
    public final void w(long j2) throws E3 {
        if (G3.f983c && this.f951e - this.f952f >= 10) {
            while ((j2 & (-128)) != 0) {
                byte[] bArr = this.f950d;
                int i2 = this.f952f;
                this.f952f = i2 + 1;
                AbstractC0103a5.s(bArr, i2, (byte) ((((int) j2) & 127) | 128));
                j2 >>>= 7;
            }
            byte[] bArr2 = this.f950d;
            int i3 = this.f952f;
            this.f952f = 1 + i3;
            AbstractC0103a5.s(bArr2, i3, (byte) j2);
            return;
        }
        while ((j2 & (-128)) != 0) {
            try {
                byte[] bArr3 = this.f950d;
                int i4 = this.f952f;
                this.f952f = i4 + 1;
                bArr3[i4] = (byte) ((((int) j2) & 127) | 128);
                j2 >>>= 7;
            } catch (IndexOutOfBoundsException e2) {
                throw new E3(String.format("Pos: %d, limit: %d, len: %d", Integer.valueOf(this.f952f), Integer.valueOf(this.f951e), 1), e2);
            }
        }
        byte[] bArr4 = this.f950d;
        int i5 = this.f952f;
        this.f952f = i5 + 1;
        bArr4[i5] = (byte) j2;
    }
}
