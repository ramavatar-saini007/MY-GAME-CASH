package a0;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class A implements D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f554a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f555b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InterfaceC0088f f556c;

    public A(Executor executor, InterfaceC0088f interfaceC0088f) {
        this.f554a = executor;
        this.f556c = interfaceC0088f;
    }

    @Override // a0.D
    public final void d(AbstractC0091i abstractC0091i) {
        if (abstractC0091i.m()) {
            synchronized (this.f555b) {
                try {
                    if (this.f556c == null) {
                        return;
                    }
                    this.f554a.execute(new z(this, abstractC0091i));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
