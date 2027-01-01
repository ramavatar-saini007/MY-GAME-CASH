package com.google.android.gms.measurement.internal;

import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0372s implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Iterator f2398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ C0377t f2399b;

    C0372s(C0377t c0377t) {
        this.f2399b = c0377t;
        this.f2398a = c0377t.f2413i.keySet().iterator();
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final String next() {
        return (String) this.f2398a.next();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f2398a.hasNext();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Remove not supported");
    }
}
