package a0;

import G.AbstractC0066n;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class H extends AbstractC0091i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f566a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final E f567b = new E();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f568c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile boolean f569d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Object f570e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Exception f571f;

    H() {
    }

    private final void u() {
        AbstractC0066n.m(this.f568c, "Task is not yet complete");
    }

    private final void v() {
        if (this.f569d) {
            throw new CancellationException("Task is already canceled.");
        }
    }

    private final void w() {
        if (this.f568c) {
            throw C0084b.a(this);
        }
    }

    private final void x() {
        synchronized (this.f566a) {
            try {
                if (this.f568c) {
                    this.f567b.b(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // a0.AbstractC0091i
    public final AbstractC0091i a(Executor executor, InterfaceC0085c interfaceC0085c) {
        this.f567b.a(new u(executor, interfaceC0085c));
        x();
        return this;
    }

    @Override // a0.AbstractC0091i
    public final AbstractC0091i b(InterfaceC0086d interfaceC0086d) {
        this.f567b.a(new w(k.f575a, interfaceC0086d));
        x();
        return this;
    }

    @Override // a0.AbstractC0091i
    public final AbstractC0091i c(Executor executor, InterfaceC0086d interfaceC0086d) {
        this.f567b.a(new w(executor, interfaceC0086d));
        x();
        return this;
    }

    @Override // a0.AbstractC0091i
    public final AbstractC0091i d(Executor executor, InterfaceC0087e interfaceC0087e) {
        this.f567b.a(new y(executor, interfaceC0087e));
        x();
        return this;
    }

    @Override // a0.AbstractC0091i
    public final AbstractC0091i e(Executor executor, InterfaceC0088f interfaceC0088f) {
        this.f567b.a(new A(executor, interfaceC0088f));
        x();
        return this;
    }

    @Override // a0.AbstractC0091i
    public final AbstractC0091i f(Executor executor, InterfaceC0083a interfaceC0083a) {
        H h2 = new H();
        this.f567b.a(new q(executor, interfaceC0083a, h2));
        x();
        return h2;
    }

    @Override // a0.AbstractC0091i
    public final AbstractC0091i g(Executor executor, InterfaceC0083a interfaceC0083a) {
        H h2 = new H();
        this.f567b.a(new s(executor, interfaceC0083a, h2));
        x();
        return h2;
    }

    @Override // a0.AbstractC0091i
    public final Exception h() {
        Exception exc;
        synchronized (this.f566a) {
            exc = this.f571f;
        }
        return exc;
    }

    @Override // a0.AbstractC0091i
    public final Object i() {
        Object obj;
        synchronized (this.f566a) {
            try {
                u();
                v();
                Exception exc = this.f571f;
                if (exc != null) {
                    throw new C0089g(exc);
                }
                obj = this.f570e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    @Override // a0.AbstractC0091i
    public final Object j(Class cls) {
        Object obj;
        synchronized (this.f566a) {
            try {
                u();
                v();
                if (cls.isInstance(this.f571f)) {
                    throw ((Throwable) cls.cast(this.f571f));
                }
                Exception exc = this.f571f;
                if (exc != null) {
                    throw new C0089g(exc);
                }
                obj = this.f570e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    @Override // a0.AbstractC0091i
    public final boolean k() {
        return this.f569d;
    }

    @Override // a0.AbstractC0091i
    public final boolean l() {
        boolean z2;
        synchronized (this.f566a) {
            z2 = this.f568c;
        }
        return z2;
    }

    @Override // a0.AbstractC0091i
    public final boolean m() {
        boolean z2;
        synchronized (this.f566a) {
            try {
                z2 = false;
                if (this.f568c && !this.f569d && this.f571f == null) {
                    z2 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z2;
    }

    @Override // a0.AbstractC0091i
    public final AbstractC0091i n(InterfaceC0090h interfaceC0090h) {
        Executor executor = k.f575a;
        H h2 = new H();
        this.f567b.a(new C(executor, interfaceC0090h, h2));
        x();
        return h2;
    }

    @Override // a0.AbstractC0091i
    public final AbstractC0091i o(Executor executor, InterfaceC0090h interfaceC0090h) {
        H h2 = new H();
        this.f567b.a(new C(executor, interfaceC0090h, h2));
        x();
        return h2;
    }

    public final void p(Exception exc) {
        AbstractC0066n.j(exc, "Exception must not be null");
        synchronized (this.f566a) {
            w();
            this.f568c = true;
            this.f571f = exc;
        }
        this.f567b.b(this);
    }

    public final void q(Object obj) {
        synchronized (this.f566a) {
            w();
            this.f568c = true;
            this.f570e = obj;
        }
        this.f567b.b(this);
    }

    public final boolean r() {
        synchronized (this.f566a) {
            try {
                if (this.f568c) {
                    return false;
                }
                this.f568c = true;
                this.f569d = true;
                this.f567b.b(this);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean s(Exception exc) {
        AbstractC0066n.j(exc, "Exception must not be null");
        synchronized (this.f566a) {
            try {
                if (this.f568c) {
                    return false;
                }
                this.f568c = true;
                this.f571f = exc;
                this.f567b.b(this);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean t(Object obj) {
        synchronized (this.f566a) {
            try {
                if (this.f568c) {
                    return false;
                }
                this.f568c = true;
                this.f570e = obj;
                this.f567b.b(this);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
