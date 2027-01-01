package a0;

/* JADX INFO: loaded from: classes.dex */
final class z implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ AbstractC0091i f602i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ A f603j;

    z(A a2, AbstractC0091i abstractC0091i) {
        this.f603j = a2;
        this.f602i = abstractC0091i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f603j.f555b) {
            try {
                A a2 = this.f603j;
                if (a2.f556c != null) {
                    a2.f556c.c(this.f602i.i());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
