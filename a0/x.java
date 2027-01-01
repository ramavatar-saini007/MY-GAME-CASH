package a0;

import G.AbstractC0066n;

/* JADX INFO: loaded from: classes.dex */
final class x implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ AbstractC0091i f597i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ y f598j;

    x(y yVar, AbstractC0091i abstractC0091i) {
        this.f598j = yVar;
        this.f597i = abstractC0091i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f598j.f600b) {
            try {
                y yVar = this.f598j;
                if (yVar.f601c != null) {
                    yVar.f601c.b((Exception) AbstractC0066n.i(this.f597i.h()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
