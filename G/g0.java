package G;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.StrictMode;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class g0 implements ServiceConnection, k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f312a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f313b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f314c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private IBinder f315d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final e0 f316e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ComponentName f317f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ j0 f318g;

    public g0(j0 j0Var, e0 e0Var) {
        this.f318g = j0Var;
        this.f316e = e0Var;
    }

    public final int a() {
        return this.f313b;
    }

    public final ComponentName b() {
        return this.f317f;
    }

    public final IBinder c() {
        return this.f315d;
    }

    public final void d(ServiceConnection serviceConnection, ServiceConnection serviceConnection2, String str) {
        this.f312a.put(serviceConnection, serviceConnection2);
    }

    public final void e(String str, Executor executor) {
        this.f313b = 3;
        StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
        if (K.k.l()) {
            StrictMode.setVmPolicy(new StrictMode.VmPolicy.Builder(vmPolicy).permitUnsafeIntentLaunch().build());
        }
        try {
            j0 j0Var = this.f318g;
            boolean zD = j0Var.f329j.d(j0Var.f326g, str, this.f316e.c(j0Var.f326g), this, this.f316e.a(), executor);
            this.f314c = zD;
            if (zD) {
                this.f318g.f327h.sendMessageDelayed(this.f318g.f327h.obtainMessage(1, this.f316e), this.f318g.f331l);
            } else {
                this.f313b = 2;
                try {
                    j0 j0Var2 = this.f318g;
                    j0Var2.f329j.c(j0Var2.f326g, this);
                } catch (IllegalArgumentException unused) {
                }
            }
        } finally {
            StrictMode.setVmPolicy(vmPolicy);
        }
    }

    public final void f(ServiceConnection serviceConnection, String str) {
        this.f312a.remove(serviceConnection);
    }

    public final void g(String str) {
        this.f318g.f327h.removeMessages(1, this.f316e);
        j0 j0Var = this.f318g;
        j0Var.f329j.c(j0Var.f326g, this);
        this.f314c = false;
        this.f313b = 2;
    }

    public final boolean h(ServiceConnection serviceConnection) {
        return this.f312a.containsKey(serviceConnection);
    }

    public final boolean i() {
        return this.f312a.isEmpty();
    }

    public final boolean j() {
        return this.f314c;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        synchronized (this.f318g.f325f) {
            try {
                this.f318g.f327h.removeMessages(1, this.f316e);
                this.f315d = iBinder;
                this.f317f = componentName;
                Iterator it = this.f312a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
                }
                this.f313b = 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.f318g.f325f) {
            try {
                this.f318g.f327h.removeMessages(1, this.f316e);
                this.f315d = null;
                this.f317f = componentName;
                Iterator it = this.f312a.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
                }
                this.f313b = 2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
