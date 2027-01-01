package u0;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final u0.a f4012a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile u0.a f4013b;

    /* JADX INFO: renamed from: u0.b$b, reason: collision with other inner class name */
    private static class C0030b implements u0.a {
        private C0030b() {
        }

        @Override // u0.a
        public ExecutorService a(ThreadFactory threadFactory, c cVar) {
            return b(1, threadFactory, cVar);
        }

        public ExecutorService b(int i2, ThreadFactory threadFactory, c cVar) {
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(i2, i2, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), threadFactory);
            threadPoolExecutor.allowCoreThreadTimeOut(true);
            return Executors.unconfigurableExecutorService(threadPoolExecutor);
        }
    }

    static {
        C0030b c0030b = new C0030b();
        f4012a = c0030b;
        f4013b = c0030b;
    }

    public static u0.a a() {
        return f4013b;
    }
}
