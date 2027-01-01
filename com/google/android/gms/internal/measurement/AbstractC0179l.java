package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0179l {
    public static r a(InterfaceC0193n interfaceC0193n, r rVar, R1 r1, List list) {
        if (interfaceC0193n.j(rVar.g())) {
            r rVarP = interfaceC0193n.p(rVar.g());
            if (rVarP instanceof AbstractC0172k) {
                return ((AbstractC0172k) rVarP).a(r1, list);
            }
            throw new IllegalArgumentException(String.format("%s is not a function", rVar.g()));
        }
        if (!"hasOwnProperty".equals(rVar.g())) {
            throw new IllegalArgumentException(String.format("Object has no function %s", rVar.g()));
        }
        AbstractC0230s2.h("hasOwnProperty", 1, list);
        return interfaceC0193n.j(r1.b((r) list.get(0)).g()) ? r.f1475f : r.f1476g;
    }

    public static Iterator b(Map map) {
        return new C0186m(map.keySet().iterator());
    }
}
