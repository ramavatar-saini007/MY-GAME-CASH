package M;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static e f404b = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private d f405a = null;

    public static d a(Context context) {
        return f404b.b(context);
    }

    public final synchronized d b(Context context) {
        try {
            if (this.f405a == null) {
                if (context.getApplicationContext() != null) {
                    context = context.getApplicationContext();
                }
                this.f405a = new d(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f405a;
    }
}
