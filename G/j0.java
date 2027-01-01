package G;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class j0 extends AbstractC0060h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final HashMap f325f = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Context f326g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile Handler f327h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final i0 f328i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final J.b f329j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f330k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final long f331l;

    j0(Context context, Looper looper) {
        i0 i0Var = new i0(this, null);
        this.f328i = i0Var;
        this.f326g = context.getApplicationContext();
        this.f327h = new S.e(looper, i0Var);
        this.f329j = J.b.b();
        this.f330k = 5000L;
        this.f331l = 300000L;
    }

    @Override // G.AbstractC0060h
    protected final void d(e0 e0Var, ServiceConnection serviceConnection, String str) {
        AbstractC0066n.j(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.f325f) {
            try {
                g0 g0Var = (g0) this.f325f.get(e0Var);
                if (g0Var == null) {
                    throw new IllegalStateException("Nonexistent connection status for service config: " + e0Var.toString());
                }
                if (!g0Var.h(serviceConnection)) {
                    throw new IllegalStateException("Trying to unbind a GmsServiceConnection  that was not bound before.  config=" + e0Var.toString());
                }
                g0Var.f(serviceConnection, str);
                if (g0Var.i()) {
                    this.f327h.sendMessageDelayed(this.f327h.obtainMessage(0, e0Var), this.f330k);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // G.AbstractC0060h
    protected final boolean f(e0 e0Var, ServiceConnection serviceConnection, String str, Executor executor) {
        boolean zJ;
        AbstractC0066n.j(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.f325f) {
            try {
                g0 g0Var = (g0) this.f325f.get(e0Var);
                if (g0Var == null) {
                    g0Var = new g0(this, e0Var);
                    g0Var.d(serviceConnection, serviceConnection, str);
                    g0Var.e(str, executor);
                    this.f325f.put(e0Var, g0Var);
                } else {
                    this.f327h.removeMessages(0, e0Var);
                    if (g0Var.h(serviceConnection)) {
                        throw new IllegalStateException("Trying to bind a GmsServiceConnection that was already connected before.  config=" + e0Var.toString());
                    }
                    g0Var.d(serviceConnection, serviceConnection, str);
                    int iA = g0Var.a();
                    if (iA == 1) {
                        serviceConnection.onServiceConnected(g0Var.b(), g0Var.c());
                    } else if (iA == 2) {
                        g0Var.e(str, executor);
                    }
                }
                zJ = g0Var.j();
            } catch (Throwable th) {
                throw th;
            }
        }
        return zJ;
    }
}
