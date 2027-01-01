package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.u4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0246u4 {
    C0246u4() {
    }

    public static final int a(int i2, Object obj, Object obj2) {
        C0239t4 c0239t4 = (C0239t4) obj;
        p013n.b.a(obj2);
        if (c0239t4.isEmpty()) {
            return 0;
        }
        Iterator it = c0239t4.entrySet().iterator();
        if (!it.hasNext()) {
            return 0;
        }
        Map.Entry entry = (Map.Entry) it.next();
        entry.getKey();
        entry.getValue();
        throw null;
    }

    public static final Object b(Object obj, Object obj2) {
        C0239t4 c0239t4B = (C0239t4) obj;
        C0239t4 c0239t4 = (C0239t4) obj2;
        if (!c0239t4.isEmpty()) {
            if (!c0239t4B.f()) {
                c0239t4B = c0239t4B.b();
            }
            c0239t4B.e(c0239t4);
        }
        return c0239t4B;
    }
}
