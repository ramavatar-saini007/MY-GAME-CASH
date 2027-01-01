package a0;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class w implements D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f595b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InterfaceC0086d f596c;

    public w(Executor executor, InterfaceC0086d interfaceC0086d) {
        this.f594a = executor;
        this.f596c = interfaceC0086d;
    }

    @Override // a0.D
    public final void d(AbstractC0091i abstractC0091i) {
        synchronized (this.f595b) {
            try {
                if (this.f596c == null) {
                    return;
                }
                this.f594a.execute(new v(this, abstractC0091i));
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
