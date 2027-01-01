package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.os.StrictMode;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class W2 implements C2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map f1270a = new p000a.a();

    static W2 b(Context context, String str, Runnable runnable) {
        if (AbstractC0244u2.b()) {
            throw null;
        }
        synchronized (W2.class) {
            p013n.b.a(f1270a.get(null));
            StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
            try {
                throw null;
            } catch (Throwable th) {
                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                throw th;
            }
        }
    }

    static synchronized void c() {
        Map map = f1270a;
        Iterator it = map.values().iterator();
        if (it.hasNext()) {
            p013n.b.a(it.next());
            throw null;
        }
        map.clear();
    }
}
