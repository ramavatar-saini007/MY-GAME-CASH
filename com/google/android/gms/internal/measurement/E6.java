package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.Iterator;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes.dex */
public final class E6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final TreeMap f965a = new TreeMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final TreeMap f966b = new TreeMap();

    private static final int c(R1 r1, C0214q c0214q, r rVar) {
        r rVarA = c0214q.a(r1, Collections.singletonList(rVar));
        if (rVarA instanceof C0165j) {
            return AbstractC0230s2.b(rVarA.f().doubleValue());
        }
        return -1;
    }

    public final void a(String str, int i2, C0214q c0214q, String str2) {
        TreeMap treeMap;
        if ("create".equals(str2)) {
            treeMap = this.f966b;
        } else {
            if (!"edit".equals(str2)) {
                throw new IllegalStateException("Unknown callback type: ".concat(String.valueOf(str2)));
            }
            treeMap = this.f965a;
        }
        if (treeMap.containsKey(Integer.valueOf(i2))) {
            i2 = ((Integer) treeMap.lastKey()).intValue() + 1;
        }
        treeMap.put(Integer.valueOf(i2), c0214q);
    }

    public final void b(R1 r1, C0113c c0113c) {
        C0198n4 c0198n4 = new C0198n4(c0113c);
        for (Integer num : this.f965a.keySet()) {
            C0105b c0105bClone = c0113c.b().clone();
            int iC = c(r1, (C0214q) this.f965a.get(num), c0198n4);
            if (iC == 2 || iC == -1) {
                c0113c.f(c0105bClone);
            }
        }
        Iterator it = this.f966b.keySet().iterator();
        while (it.hasNext()) {
            c(r1, (C0214q) this.f966b.get((Integer) it.next()), c0198n4);
        }
    }
}
