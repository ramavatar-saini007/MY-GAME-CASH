package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0121d implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Iterator f1323a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Iterator f1324b;

    C0121d(C0137f c0137f, Iterator it, Iterator it2) {
        this.f1323a = it;
        this.f1324b = it2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f1323a.hasNext()) {
            return true;
        }
        return this.f1324b.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        if (this.f1323a.hasNext()) {
            return new C0248v(((Integer) this.f1323a.next()).toString());
        }
        if (this.f1324b.hasNext()) {
            return new C0248v((String) this.f1324b.next());
        }
        throw new NoSuchElementException();
    }
}
