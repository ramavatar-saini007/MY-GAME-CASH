package F;

/* JADX INFO: loaded from: classes.dex */
final class t implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ Y.l f179i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ v f180j;

    t(v vVar, Y.l lVar) {
        this.f180j = vVar;
        this.f179i = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v.N(this.f180j, this.f179i);
    }
}
