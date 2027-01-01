package a0;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
final class n implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CountDownLatch f577a = new CountDownLatch(1);

    /* synthetic */ n(m mVar) {
    }

    @Override // a0.InterfaceC0085c
    public final void a() {
        this.f577a.countDown();
    }

    @Override // a0.InterfaceC0087e
    public final void b(Exception exc) {
        this.f577a.countDown();
    }

    @Override // a0.InterfaceC0088f
    public final void c(Object obj) {
        this.f577a.countDown();
    }

    public final void d() throws InterruptedException {
        this.f577a.await();
    }

    public final boolean e(long j2, TimeUnit timeUnit) {
        return this.f577a.await(j2, timeUnit);
    }
}
