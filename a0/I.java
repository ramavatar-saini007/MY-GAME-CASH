package a0;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
final class I implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ H f572i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ Callable f573j;

    I(H h2, Callable callable) {
        this.f572i = h2;
        this.f573j = callable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f572i.q(this.f573j.call());
        } catch (Exception e2) {
            this.f572i.p(e2);
        } catch (Throwable th) {
            this.f572i.p(new RuntimeException(th));
        }
    }
}
