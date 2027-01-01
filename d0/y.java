package d0;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
class y implements n0.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Set f2847b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile Set f2846a = Collections.newSetFromMap(new ConcurrentHashMap());

    y(Collection collection) {
        this.f2846a.addAll(collection);
    }

    static y b(Collection collection) {
        return new y((Set) collection);
    }

    private synchronized void d() {
        try {
            Iterator it = this.f2846a.iterator();
            while (it.hasNext()) {
                this.f2847b.add(((n0.b) it.next()).get());
            }
            this.f2846a = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    synchronized void a(n0.b bVar) {
        try {
            if (this.f2847b == null) {
                this.f2846a.add(bVar);
            } else {
                this.f2847b.add(bVar.get());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // n0.b
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Set get() {
        if (this.f2847b == null) {
            synchronized (this) {
                try {
                    if (this.f2847b == null) {
                        this.f2847b = Collections.newSetFromMap(new ConcurrentHashMap());
                        d();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return Collections.unmodifiableSet(this.f2847b);
    }
}
