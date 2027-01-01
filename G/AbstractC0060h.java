package G;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: G.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0060h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f319a = 4225;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f320b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static j0 f321c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static HandlerThread f322d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static boolean f323e = false;

    public static int a() {
        return f319a;
    }

    public static AbstractC0060h b(Context context) {
        synchronized (f320b) {
            try {
                if (f321c == null) {
                    f321c = new j0(context.getApplicationContext(), f323e ? c().getLooper() : context.getMainLooper());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f321c;
    }

    public static HandlerThread c() {
        synchronized (f320b) {
            try {
                HandlerThread handlerThread = f322d;
                if (handlerThread != null) {
                    return handlerThread;
                }
                HandlerThread handlerThread2 = new HandlerThread("GoogleApiHandler", 9);
                f322d = handlerThread2;
                handlerThread2.start();
                return f322d;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    protected abstract void d(e0 e0Var, ServiceConnection serviceConnection, String str);

    public final void e(String str, String str2, int i2, ServiceConnection serviceConnection, String str3, boolean z2) {
        d(new e0(str, str2, i2, z2), serviceConnection, str3);
    }

    protected abstract boolean f(e0 e0Var, ServiceConnection serviceConnection, String str, Executor executor);
}
