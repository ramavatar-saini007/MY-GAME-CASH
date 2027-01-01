package a0;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class s implements InterfaceC0088f, InterfaceC0087e, InterfaceC0085c, D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0083a f586b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final H f587c;

    public s(Executor executor, InterfaceC0083a interfaceC0083a, H h2) {
        this.f585a = executor;
        this.f586b = interfaceC0083a;
        this.f587c = h2;
    }

    @Override // a0.InterfaceC0085c
    public final void a() {
        this.f587c.r();
    }

    @Override // a0.InterfaceC0087e
    public final void b(Exception exc) {
        this.f587c.p(exc);
    }

    @Override // a0.InterfaceC0088f
    public final void c(Object obj) {
        this.f587c.q(obj);
    }

    @Override // a0.D
    public final void d(AbstractC0091i abstractC0091i) {
        this.f585a.execute(new r(this, abstractC0091i));
    }
}
