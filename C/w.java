package C;

import a0.AbstractC0091i;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static w f66e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f67a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ScheduledExecutorService f68b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private q f69c = new q(this, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f70d = 1;

    w(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.f68b = scheduledExecutorService;
        this.f67a = context.getApplicationContext();
    }

    public static synchronized w b(Context context) {
        try {
            if (f66e == null) {
                R.e.a();
                f66e = new w(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new L.a("MessengerIpcClient"))));
            }
        } catch (Throwable th) {
            throw th;
        }
        return f66e;
    }

    private final synchronized int f() {
        int i2;
        i2 = this.f70d;
        this.f70d = i2 + 1;
        return i2;
    }

    private final synchronized AbstractC0091i g(t tVar) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                String strValueOf = String.valueOf(tVar);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 9);
                sb.append("Queueing ");
                sb.append(strValueOf);
                Log.d("MessengerIpcClient", sb.toString());
            }
            if (!this.f69c.g(tVar)) {
                q qVar = new q(this, null);
                this.f69c = qVar;
                qVar.g(tVar);
            }
        } catch (Throwable th) {
            throw th;
        }
        return tVar.f63b.a();
    }

    public final AbstractC0091i c(int i2, Bundle bundle) {
        return g(new s(f(), 2, bundle));
    }

    public final AbstractC0091i d(int i2, Bundle bundle) {
        return g(new v(f(), 1, bundle));
    }
}
