package a0;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class u implements D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f590b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InterfaceC0085c f591c;

    public u(Executor executor, InterfaceC0085c interfaceC0085c) {
        this.f589a = executor;
        this.f591c = interfaceC0085c;
    }

    @Override // a0.D
    public final void d(AbstractC0091i abstractC0091i) {
        if (abstractC0091i.k()) {
            synchronized (this.f590b) {
                try {
                    if (this.f591c == null) {
                        return;
                    }
                    this.f589a.execute(new t(this));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
