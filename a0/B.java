package a0;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class B implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ AbstractC0091i f557i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ C f558j;

    B(C c2, AbstractC0091i abstractC0091i) {
        this.f558j = c2;
        this.f557i = abstractC0091i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            AbstractC0091i abstractC0091iA = this.f558j.f560b.a(this.f557i.i());
            if (abstractC0091iA == null) {
                this.f558j.b(new NullPointerException("Continuation returned null"));
                return;
            }
            Executor executor = k.f576b;
            abstractC0091iA.e(executor, this.f558j);
            abstractC0091iA.d(executor, this.f558j);
            abstractC0091iA.a(executor, this.f558j);
        } catch (C0089g e2) {
            if (e2.getCause() instanceof Exception) {
                this.f558j.b((Exception) e2.getCause());
            } else {
                this.f558j.b(e2);
            }
        } catch (CancellationException unused) {
            this.f558j.a();
        } catch (Exception e3) {
            this.f558j.b(e3);
        }
    }
}
