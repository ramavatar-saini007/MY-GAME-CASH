package com.google.android.gms.internal.measurement;

import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
final class T4 implements ListIterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final ListIterator f1233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f1234b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ V4 f1235c;

    T4(V4 v4, int i2) {
        this.f1235c = v4;
        this.f1234b = i2;
        this.f1233a = v4.f1263i.listIterator(i2);
    }

    @Override // java.util.ListIterator
    public final /* synthetic */ void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f1233a.hasNext();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f1233a.hasPrevious();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return (String) this.f1233a.next();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f1233a.nextIndex();
    }

    @Override // java.util.ListIterator
    public final /* bridge */ /* synthetic */ Object previous() {
        return (String) this.f1233a.previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f1233a.previousIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.ListIterator
    public final /* synthetic */ void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
