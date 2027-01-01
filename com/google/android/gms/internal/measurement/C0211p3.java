package com.google.android.gms.internal.measurement;

import java.util.Comparator;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.p3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0211p3 implements Comparator {
    C0211p3() {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object obj, Object obj2) {
        AbstractC0273y3 abstractC0273y3 = (AbstractC0273y3) obj;
        AbstractC0273y3 abstractC0273y4 = (AbstractC0273y3) obj2;
        C0204o3 c0204o3 = new C0204o3(abstractC0273y3);
        C0204o3 c0204o4 = new C0204o3(abstractC0273y4);
        while (c0204o3.hasNext() && c0204o4.hasNext()) {
            int iCompareTo = Integer.valueOf(c0204o3.a() & 255).compareTo(Integer.valueOf(c0204o4.a() & 255));
            if (iCompareTo != 0) {
                return iCompareTo;
            }
        }
        return Integer.valueOf(abstractC0273y3.h()).compareTo(Integer.valueOf(abstractC0273y4.h()));
    }
}
