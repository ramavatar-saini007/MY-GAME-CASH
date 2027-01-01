package F;

import com.google.android.gms.common.api.internal.LifecycleCallback;

/* JADX INFO: loaded from: classes.dex */
final class y implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ LifecycleCallback f189i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ String f190j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ z f191k;

    y(z zVar, LifecycleCallback lifecycleCallback, String str) {
        this.f191k = zVar;
        this.f189i = lifecycleCallback;
        this.f190j = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z zVar = this.f191k;
        if (zVar.f194b > 0) {
            this.f189i.f(zVar.f195c != null ? zVar.f195c.getBundle(this.f190j) : null);
        }
        if (this.f191k.f194b >= 2) {
            this.f189i.j();
        }
        if (this.f191k.f194b >= 3) {
            this.f189i.h();
        }
        if (this.f191k.f194b >= 4) {
            this.f189i.k();
        }
        if (this.f191k.f194b >= 5) {
            this.f189i.g();
        }
    }
}
