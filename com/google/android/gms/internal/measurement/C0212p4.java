package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.p4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0212p4 extends AbstractC0169j3 implements RandomAccess, InterfaceC0102a4, G4 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final C0212p4 f1411l;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long[] f1412j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f1413k;

    static {
        C0212p4 c0212p4 = new C0212p4(new long[0], 0);
        f1411l = c0212p4;
        c0212p4.b();
    }

    private C0212p4(long[] jArr, int i2) {
        this.f1412j = jArr;
        this.f1413k = i2;
    }

    public static C0212p4 g() {
        return f1411l;
    }

    private final String j(int i2) {
        return "Index:" + i2 + ", Size:" + this.f1413k;
    }

    private final void k(int i2) {
        if (i2 < 0 || i2 >= this.f1413k) {
            throw new IndexOutOfBoundsException(j(i2));
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0102a4
    public final long a(int i2) {
        k(i2);
        return this.f1412j[i2];
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ void add(int i2, Object obj) {
        int i3;
        long jLongValue = ((Long) obj).longValue();
        d();
        if (i2 < 0 || i2 > (i3 = this.f1413k)) {
            throw new IndexOutOfBoundsException(j(i2));
        }
        long[] jArr = this.f1412j;
        if (i3 < jArr.length) {
            System.arraycopy(jArr, i2, jArr, i2 + 1, i3 - i2);
        } else {
            long[] jArr2 = new long[((i3 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i2);
            System.arraycopy(this.f1412j, i2, jArr2, i2 + 1, this.f1413k - i2);
            this.f1412j = jArr2;
        }
        this.f1412j[i2] = jLongValue;
        this.f1413k++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0169j3, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        d();
        AbstractC0118c4.e(collection);
        if (!(collection instanceof C0212p4)) {
            return super.addAll(collection);
        }
        C0212p4 c0212p4 = (C0212p4) collection;
        int i2 = c0212p4.f1413k;
        if (i2 == 0) {
            return false;
        }
        int i3 = this.f1413k;
        if (Integer.MAX_VALUE - i3 < i2) {
            throw new OutOfMemoryError();
        }
        int i4 = i3 + i2;
        long[] jArr = this.f1412j;
        if (i4 > jArr.length) {
            this.f1412j = Arrays.copyOf(jArr, i4);
        }
        System.arraycopy(c0212p4.f1412j, 0, this.f1412j, this.f1413k, c0212p4.f1413k);
        this.f1413k = i4;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0169j3, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0212p4)) {
            return super.equals(obj);
        }
        C0212p4 c0212p4 = (C0212p4) obj;
        if (this.f1413k != c0212p4.f1413k) {
            return false;
        }
        long[] jArr = c0212p4.f1412j;
        for (int i2 = 0; i2 < this.f1413k; i2++) {
            if (this.f1412j[i2] != jArr[i2]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i2) {
        k(i2);
        return Long.valueOf(this.f1412j[i2]);
    }

    public final void h(long j2) {
        d();
        int i2 = this.f1413k;
        long[] jArr = this.f1412j;
        if (i2 == jArr.length) {
            long[] jArr2 = new long[((i2 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i2);
            this.f1412j = jArr2;
        }
        long[] jArr3 = this.f1412j;
        int i3 = this.f1413k;
        this.f1413k = i3 + 1;
        jArr3[i3] = j2;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0169j3, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int iC = 1;
        for (int i2 = 0; i2 < this.f1413k; i2++) {
            iC = (iC * 31) + AbstractC0118c4.c(this.f1412j[i2]);
        }
        return iC;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int i2 = this.f1413k;
        for (int i3 = 0; i3 < i2; i3++) {
            if (this.f1412j[i3] == jLongValue) {
                return i3;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0110b4
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public final InterfaceC0102a4 i(int i2) {
        if (i2 >= this.f1413k) {
            return new C0212p4(Arrays.copyOf(this.f1412j, i2), this.f1413k);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0169j3, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i2) {
        d();
        k(i2);
        long[] jArr = this.f1412j;
        long j2 = jArr[i2];
        int i3 = this.f1413k;
        if (i2 < i3 - 1) {
            System.arraycopy(jArr, i2 + 1, jArr, i2, (i3 - i2) - 1);
        }
        this.f1413k--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j2);
    }

    @Override // java.util.AbstractList
    protected final void removeRange(int i2, int i3) {
        d();
        if (i3 < i2) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f1412j;
        System.arraycopy(jArr, i3, jArr, i2, this.f1413k - i3);
        this.f1413k -= i3 - i2;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i2, Object obj) {
        long jLongValue = ((Long) obj).longValue();
        d();
        k(i2);
        long[] jArr = this.f1412j;
        long j2 = jArr[i2];
        jArr[i2] = jLongValue;
        return Long.valueOf(j2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f1413k;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0169j3, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        h(((Long) obj).longValue());
        return true;
    }
}
