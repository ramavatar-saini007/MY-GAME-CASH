package a0;

/* JADX INFO: loaded from: classes.dex */
final class v implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ AbstractC0091i f592i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ w f593j;

    v(w wVar, AbstractC0091i abstractC0091i) {
        this.f593j = wVar;
        this.f592i = abstractC0091i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f593j.f595b) {
            try {
                w wVar = this.f593j;
                if (wVar.f596c != null) {
                    wVar.f596c.a(this.f592i);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
