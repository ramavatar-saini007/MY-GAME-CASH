package a0;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class C implements InterfaceC0088f, InterfaceC0087e, InterfaceC0085c, D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f559a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0090h f560b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final H f561c;

    public C(Executor executor, InterfaceC0090h interfaceC0090h, H h2) {
        this.f559a = executor;
        this.f560b = interfaceC0090h;
        this.f561c = h2;
    }

    @Override // a0.InterfaceC0085c
    public final void a() {
        this.f561c.r();
    }

    @Override // a0.InterfaceC0087e
    public final void b(Exception exc) {
        this.f561c.p(exc);
    }

    @Override // a0.InterfaceC0088f
    public final void c(Object obj) {
        this.f561c.q(obj);
    }

    @Override // a0.D
    public final void d(AbstractC0091i abstractC0091i) {
        this.f559a.execute(new B(this, abstractC0091i));
    }
}
