package F;

import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class A extends p006g.a implements e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final WeakHashMap f164c = new WeakHashMap();

    public static A d(p006g.b bVar) {
        WeakReference weakReference = (WeakReference) f164c.get(bVar);
        if (weakReference != null) {
        }
        throw null;
    }
}
