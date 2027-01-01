package G;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public abstract class V {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Object f220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f221b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ AbstractC0055c f222c;

    public V(AbstractC0055c abstractC0055c, Object obj) {
        this.f222c = abstractC0055c;
        this.f220a = obj;
    }

    protected abstract void a(Object obj);

    protected abstract void b();

    public final void c() {
        Object obj;
        synchronized (this) {
            try {
                obj = this.f220a;
                if (this.f221b) {
                    Log.w("GmsClient", "Callback proxy " + toString() + " being reused. This is not safe.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (obj != null) {
            a(obj);
        }
        synchronized (this) {
            this.f221b = true;
        }
        e();
    }

    public final void d() {
        synchronized (this) {
            this.f220a = null;
        }
    }

    public final void e() {
        d();
        synchronized (this.f222c.f256r) {
            this.f222c.f256r.remove(this);
        }
    }
}
