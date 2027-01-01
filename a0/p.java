package a0;

/* JADX INFO: loaded from: classes.dex */
final class p implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ AbstractC0091i f578i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ q f579j;

    p(q qVar, AbstractC0091i abstractC0091i) {
        this.f579j = qVar;
        this.f578i = abstractC0091i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f578i.k()) {
            this.f579j.f582c.r();
            return;
        }
        try {
            this.f579j.f582c.q(this.f579j.f581b.a(this.f578i));
        } catch (C0089g e2) {
            if (e2.getCause() instanceof Exception) {
                this.f579j.f582c.p((Exception) e2.getCause());
            } else {
                this.f579j.f582c.p(e2);
            }
        } catch (Exception e3) {
            this.f579j.f582c.p(e3);
        }
    }
}
