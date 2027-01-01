package c0;

import G.AbstractC0066n;
import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.V0;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public class b implements a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile a f732c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final V.a f733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Map f734b;

    b(V.a aVar) {
        AbstractC0066n.i(aVar);
        this.f733a = aVar;
        this.f734b = new ConcurrentHashMap();
    }

    public static a c(b0.d dVar, Context context, k0.d dVar2) {
        AbstractC0066n.i(dVar);
        AbstractC0066n.i(context);
        AbstractC0066n.i(dVar2);
        AbstractC0066n.i(context.getApplicationContext());
        if (f732c == null) {
            synchronized (b.class) {
                try {
                    if (f732c == null) {
                        Bundle bundle = new Bundle(1);
                        if (dVar.t()) {
                            dVar2.b(b0.a.class, new Executor() { // from class: c0.c
                                @Override // java.util.concurrent.Executor
                                public final void execute(Runnable runnable) {
                                    runnable.run();
                                }
                            }, new k0.b() { // from class: c0.d
                                @Override // k0.b
                                public final void a(k0.a aVar) {
                                    b.d(aVar);
                                }
                            });
                            bundle.putBoolean("dataCollectionDefaultEnabled", dVar.s());
                        }
                        f732c = new b(V0.q(context, null, null, null, bundle).n());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f732c;
    }

    static /* synthetic */ void d(k0.a aVar) {
        throw null;
    }

    @Override // c0.a
    public void a(String str, String str2, Object obj) {
        if (com.google.firebase.analytics.connector.internal.b.d(str) && com.google.firebase.analytics.connector.internal.b.e(str, str2)) {
            this.f733a.b(str, str2, obj);
        }
    }

    @Override // c0.a
    public void b(String str, String str2, Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (com.google.firebase.analytics.connector.internal.b.d(str) && com.google.firebase.analytics.connector.internal.b.c(str2, bundle) && com.google.firebase.analytics.connector.internal.b.b(str, str2, bundle)) {
            com.google.firebase.analytics.connector.internal.b.a(str, str2, bundle);
            this.f733a.a(str, str2, bundle);
        }
    }
}
