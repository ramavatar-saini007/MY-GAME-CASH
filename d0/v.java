package d0;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
class v implements k0.d, k0.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f2840a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Queue f2841b = new ArrayDeque();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f2842c;

    v(Executor executor) {
        this.f2842c = executor;
    }

    private synchronized Set e(k0.a aVar) {
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void f(Map.Entry entry, k0.a aVar) {
        ((k0.b) entry.getKey()).a(aVar);
    }

    @Override // k0.d
    public void a(Class cls, k0.b bVar) {
        b(cls, this.f2842c, bVar);
    }

    @Override // k0.d
    public synchronized void b(Class cls, Executor executor, k0.b bVar) {
        try {
            D.b(cls);
            D.b(bVar);
            D.b(executor);
            if (!this.f2840a.containsKey(cls)) {
                this.f2840a.put(cls, new ConcurrentHashMap());
            }
            ((ConcurrentHashMap) this.f2840a.get(cls)).put(bVar, executor);
        } catch (Throwable th) {
            throw th;
        }
    }

    void d() {
        Queue queue;
        synchronized (this) {
            try {
                queue = this.f2841b;
                if (queue != null) {
                    this.f2841b = null;
                } else {
                    queue = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (queue != null) {
            Iterator it = queue.iterator();
            while (it.hasNext()) {
                p013n.b.a(it.next());
                g(null);
            }
        }
    }

    public void g(final k0.a aVar) {
        D.b(aVar);
        synchronized (this) {
            try {
                Queue queue = this.f2841b;
                if (queue != null) {
                    queue.add(aVar);
                    return;
                }
                for (final Map.Entry entry : e(aVar)) {
                    ((Executor) entry.getValue()).execute(new Runnable(entry, aVar) { // from class: d0.u

                        /* JADX INFO: renamed from: i, reason: collision with root package name */
                        public final /* synthetic */ Map.Entry f2839i;

                        @Override // java.lang.Runnable
                        public final void run() {
                            v.f(this.f2839i, null);
                        }
                    });
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
