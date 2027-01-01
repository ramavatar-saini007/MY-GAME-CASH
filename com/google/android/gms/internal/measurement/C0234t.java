package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0234t implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f1491a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ C0248v f1492b;

    C0234t(C0248v c0248v) {
        this.f1492b = c0248v;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f1491a < this.f1492b.f1528i.length();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        int i2 = this.f1491a;
        if (i2 >= this.f1492b.f1528i.length()) {
            throw new NoSuchElementException();
        }
        this.f1491a = i2 + 1;
        return new C0248v(String.valueOf(i2));
    }
}
