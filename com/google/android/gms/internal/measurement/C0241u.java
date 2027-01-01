package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0241u implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f1517a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ C0248v f1518b;

    C0241u(C0248v c0248v) {
        this.f1518b = c0248v;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f1517a < this.f1518b.f1528i.length();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        int i2 = this.f1517a;
        C0248v c0248v = this.f1518b;
        if (i2 >= c0248v.f1528i.length()) {
            throw new NoSuchElementException();
        }
        String str = c0248v.f1528i;
        this.f1517a = i2 + 1;
        return new C0248v(String.valueOf(str.charAt(i2)));
    }
}
