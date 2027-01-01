package a0;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class y implements D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f600b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InterfaceC0087e f601c;

    public y(Executor executor, InterfaceC0087e interfaceC0087e) {
        this.f599a = executor;
        this.f601c = interfaceC0087e;
    }

    @Override // a0.D
    public final void d(AbstractC0091i abstractC0091i) {
        if (abstractC0091i.m() || abstractC0091i.k()) {
            return;
        }
        synchronized (this.f600b) {
            try {
                if (this.f601c == null) {
                    return;
                }
                this.f599a.execute(new x(this, abstractC0091i));
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
