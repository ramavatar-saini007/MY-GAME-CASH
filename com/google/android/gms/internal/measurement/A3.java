package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
final class A3 extends C3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f910b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f911c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f912d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f913e;

    /* synthetic */ A3(byte[] bArr, int i2, int i3, boolean z2, AbstractC0280z3 abstractC0280z3) {
        super(null);
        this.f913e = Integer.MAX_VALUE;
        this.f910b = bArr;
        this.f911c = 0;
    }

    public final int c(int i2) {
        int i3 = this.f913e;
        this.f913e = 0;
        int i4 = this.f911c + this.f912d;
        this.f911c = i4;
        if (i4 > 0) {
            this.f912d = i4;
            this.f911c = 0;
        } else {
            this.f912d = 0;
        }
        return i3;
    }
}
