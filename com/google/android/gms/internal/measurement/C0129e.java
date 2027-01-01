package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0129e implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f1330a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ C0137f f1331b;

    C0129e(C0137f c0137f) {
        this.f1331b = c0137f;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f1330a < this.f1331b.t();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        if (this.f1330a < this.f1331b.t()) {
            C0137f c0137f = this.f1331b;
            int i2 = this.f1330a;
            this.f1330a = i2 + 1;
            return c0137f.u(i2);
        }
        throw new NoSuchElementException("Out of bounds index: " + this.f1330a);
    }
}
