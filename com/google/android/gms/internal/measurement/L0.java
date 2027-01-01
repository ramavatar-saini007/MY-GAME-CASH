package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
abstract class L0 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final long f1034i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final long f1035j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final boolean f1036k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final /* synthetic */ V0 f1037l;

    L0(V0 v1, boolean z2) {
        this.f1037l = v1;
        this.f1034i = v1.f1243b.a();
        this.f1035j = v1.f1243b.b();
        this.f1036k = z2;
    }

    abstract void a();

    protected void b() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f1037l.f1248g) {
            b();
            return;
        }
        try {
            a();
        } catch (Exception e2) {
            this.f1037l.h(e2, false, this.f1036k);
            b();
        }
    }
}
