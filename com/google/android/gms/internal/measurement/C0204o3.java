package com.google.android.gms.internal.measurement;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.o3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0204o3 extends AbstractC0218q3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f1402a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f1403b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ AbstractC0273y3 f1404c;

    C0204o3(AbstractC0273y3 abstractC0273y3) {
        this.f1404c = abstractC0273y3;
        this.f1403b = abstractC0273y3.h();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0231s3
    public final byte a() {
        int i2 = this.f1402a;
        if (i2 >= this.f1403b) {
            throw new NoSuchElementException();
        }
        this.f1402a = i2 + 1;
        return this.f1404c.g(i2);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f1402a < this.f1403b;
    }
}
