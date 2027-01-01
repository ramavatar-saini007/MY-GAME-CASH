package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.g4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0149g4 extends AbstractC0169j3 implements RandomAccess, InterfaceC0156h4 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final C0149g4 f1362k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final InterfaceC0156h4 f1363l;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final List f1364j;

    static {
        C0149g4 c0149g4 = new C0149g4(10);
        f1362k = c0149g4;
        c0149g4.b();
        f1363l = c0149g4;
    }

    public C0149g4(int i2) {
        this.f1364j = new ArrayList(i2);
    }

    private static String h(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        return obj instanceof AbstractC0273y3 ? ((AbstractC0273y3) obj).w(AbstractC0118c4.f1317b) : AbstractC0118c4.g((byte[]) obj);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ void add(int i2, Object obj) {
        d();
        this.f1364j.add(i2, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0169j3, java.util.AbstractList, java.util.List
    public final boolean addAll(int i2, Collection collection) {
        d();
        if (collection instanceof InterfaceC0156h4) {
            collection = ((InterfaceC0156h4) collection).f();
        }
        boolean zAddAll = this.f1364j.addAll(i2, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0169j3, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        d();
        this.f1364j.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0156h4
    public final InterfaceC0156h4 e() {
        return c() ? new V4(this) : this;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0156h4
    public final List f() {
        return Collections.unmodifiableList(this.f1364j);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final String get(int i2) {
        Object obj = this.f1364j.get(i2);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof AbstractC0273y3) {
            AbstractC0273y3 abstractC0273y3 = (AbstractC0273y3) obj;
            String strW = abstractC0273y3.w(AbstractC0118c4.f1317b);
            if (abstractC0273y3.r()) {
                this.f1364j.set(i2, strW);
            }
            return strW;
        }
        byte[] bArr = (byte[]) obj;
        String strG = AbstractC0118c4.g(bArr);
        if (AbstractC0118c4.h(bArr)) {
            this.f1364j.set(i2, strG);
        }
        return strG;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0110b4
    public final /* bridge */ /* synthetic */ InterfaceC0110b4 i(int i2) {
        if (i2 < size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i2);
        arrayList.addAll(this.f1364j);
        return new C0149g4(arrayList);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0156h4
    public final void n(AbstractC0273y3 abstractC0273y3) {
        d();
        this.f1364j.add(abstractC0273y3);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0156h4
    public final Object q(int i2) {
        return this.f1364j.get(i2);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0169j3, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i2) {
        d();
        Object objRemove = this.f1364j.remove(i2);
        ((AbstractList) this).modCount++;
        return h(objRemove);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i2, Object obj) {
        d();
        return h(this.f1364j.set(i2, (String) obj));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f1364j.size();
    }

    private C0149g4(ArrayList arrayList) {
        this.f1364j = arrayList;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0169j3, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(size(), collection);
    }
}
