package a0;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class r implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ AbstractC0091i f583i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ s f584j;

    r(s sVar, AbstractC0091i abstractC0091i) {
        this.f584j = sVar;
        this.f583i = abstractC0091i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            AbstractC0091i abstractC0091i = (AbstractC0091i) this.f584j.f586b.a(this.f583i);
            if (abstractC0091i == null) {
                this.f584j.b(new NullPointerException("Continuation returned null"));
                return;
            }
            Executor executor = k.f576b;
            abstractC0091i.e(executor, this.f584j);
            abstractC0091i.d(executor, this.f584j);
            abstractC0091i.a(executor, this.f584j);
        } catch (C0089g e2) {
            if (e2.getCause() instanceof Exception) {
                this.f584j.f587c.p((Exception) e2.getCause());
            } else {
                this.f584j.f587c.p(e2);
            }
        } catch (Exception e3) {
            this.f584j.f587c.p(e3);
        }
    }
}
