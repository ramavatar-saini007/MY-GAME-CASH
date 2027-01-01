package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class T2 {
    public static r a(C0217q2 c0217q2) {
        if (c0217q2 == null) {
            return r.f1470a;
        }
        int iM = c0217q2.M() - 1;
        if (iM == 1) {
            return c0217q2.L() ? new C0248v(c0217q2.G()) : r.f1477h;
        }
        if (iM == 2) {
            return c0217q2.K() ? new C0165j(Double.valueOf(c0217q2.D())) : new C0165j(null);
        }
        if (iM == 3) {
            return c0217q2.J() ? new C0144g(Boolean.valueOf(c0217q2.I())) : new C0144g(null);
        }
        if (iM != 4) {
            throw new IllegalArgumentException("Unknown type found. Cannot convert entity");
        }
        List listH = c0217q2.H();
        ArrayList arrayList = new ArrayList();
        Iterator it = listH.iterator();
        while (it.hasNext()) {
            arrayList.add(a((C0217q2) it.next()));
        }
        return new C0227s(c0217q2.F(), arrayList);
    }

    public static r b(Object obj) {
        if (obj == null) {
            return r.f1471b;
        }
        if (obj instanceof String) {
            return new C0248v((String) obj);
        }
        if (obj instanceof Double) {
            return new C0165j((Double) obj);
        }
        if (obj instanceof Long) {
            return new C0165j(Double.valueOf(((Long) obj).doubleValue()));
        }
        if (obj instanceof Integer) {
            return new C0165j(Double.valueOf(((Integer) obj).doubleValue()));
        }
        if (obj instanceof Boolean) {
            return new C0144g((Boolean) obj);
        }
        if (!(obj instanceof Map)) {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Invalid value type");
            }
            C0137f c0137f = new C0137f();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                c0137f.B(c0137f.t(), b(it.next()));
            }
            return c0137f;
        }
        C0200o c0200o = new C0200o();
        Map map = (Map) obj;
        for (Object string : map.keySet()) {
            r rVarB = b(map.get(string));
            if (string != null) {
                if (!(string instanceof String)) {
                    string = string.toString();
                }
                c0200o.r((String) string, rVarB);
            }
        }
        return c0200o;
    }
}
