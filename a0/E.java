package a0;

import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: loaded from: classes.dex */
final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f562a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Queue f563b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f564c;

    E() {
    }

    public final void a(D d2) {
        synchronized (this.f562a) {
            try {
                if (this.f563b == null) {
                    this.f563b = new ArrayDeque();
                }
                this.f563b.add(d2);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(AbstractC0091i abstractC0091i) {
        D d2;
        synchronized (this.f562a) {
            if (this.f563b != null && !this.f564c) {
                this.f564c = true;
                while (true) {
                    synchronized (this.f562a) {
                        try {
                            d2 = (D) this.f563b.poll();
                            if (d2 == null) {
                                this.f564c = false;
                                return;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    d2.d(abstractC0091i);
                }
            }
        }
    }
}
