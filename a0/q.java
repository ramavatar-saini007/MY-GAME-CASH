package a0;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class q implements D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f580a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0083a f581b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final H f582c;

    public q(Executor executor, InterfaceC0083a interfaceC0083a, H h2) {
        this.f580a = executor;
        this.f581b = interfaceC0083a;
        this.f582c = h2;
    }

    @Override // a0.D
    public final void d(AbstractC0091i abstractC0091i) {
        this.f580a.execute(new p(this, abstractC0091i));
    }
}
