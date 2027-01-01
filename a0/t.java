package a0;

/* JADX INFO: loaded from: classes.dex */
final class t implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ u f588i;

    t(u uVar) {
        this.f588i = uVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.f588i.f590b) {
            try {
                u uVar = this.f588i;
                if (uVar.f591c != null) {
                    uVar.f591c.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
