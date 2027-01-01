package p013n;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
class n implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f3184a;

    static class a implements Runnable {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final Runnable f3185i;

        a(Runnable runnable) {
            this.f3185i = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f3185i.run();
            } catch (Exception e2) {
                p017r.a.d("Executor", "Background execution failure.", e2);
            }
        }
    }

    n(Executor executor) {
        this.f3184a = executor;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f3184a.execute(new a(runnable));
    }
}
