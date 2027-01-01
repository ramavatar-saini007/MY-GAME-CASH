package p024y;

import android.util.SparseArray;
import java.util.HashMap;
import p011l.d;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static SparseArray f4112a = new SparseArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static HashMap f4113b;

    static {
        HashMap map = new HashMap();
        f4113b = map;
        map.put(d.DEFAULT, 0);
        f4113b.put(d.VERY_LOW, 1);
        f4113b.put(d.HIGHEST, 2);
        for (d dVar : f4113b.keySet()) {
            f4112a.append(((Integer) f4113b.get(dVar)).intValue(), dVar);
        }
    }

    public static int a(d dVar) {
        Integer num = (Integer) f4113b.get(dVar);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalStateException("PriorityMapping is missing known Priority value " + dVar);
    }

    public static d b(int i2) {
        d dVar = (d) f4112a.get(i2);
        if (dVar != null) {
            return dVar;
        }
        throw new IllegalArgumentException("Unknown Priority for value " + i2);
    }
}
