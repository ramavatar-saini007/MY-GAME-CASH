package com.google.android.gms.internal.measurement;

import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0186m implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Iterator f1393a;

    C0186m(Iterator it) {
        this.f1393a = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f1393a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return new C0248v((String) this.f1393a.next());
    }
}
