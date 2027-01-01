package l0;

import a0.AbstractC0091i;
import android.content.Context;
import android.util.Base64OutputStream;
import d0.C0440d;
import d0.InterfaceC0441e;
import java.io.ByteArrayOutputStream;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class g implements j, k {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final ThreadFactory f2944f = new ThreadFactory() { // from class: l0.c
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return g.m(runnable);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n0.b f2945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f2946b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final n0.b f2947c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set f2948d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Executor f2949e;

    private g(final Context context, final String str, Set set, n0.b bVar) {
        this(new n0.b() { // from class: l0.d
            @Override // n0.b
            public final Object get() {
                return g.k(context, str);
            }
        }, set, new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), f2944f), bVar, context);
    }

    public static C0440d h() {
        return C0440d.d(g.class, j.class, k.class).b(d0.r.i(Context.class)).b(d0.r.i(b0.d.class)).b(d0.r.k(h.class)).b(d0.r.j(v0.i.class)).f(new d0.h() { // from class: l0.b
            @Override // d0.h
            public final Object a(InterfaceC0441e interfaceC0441e) {
                return g.i(interfaceC0441e);
            }
        }).d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ g i(InterfaceC0441e interfaceC0441e) {
        return new g((Context) interfaceC0441e.a(Context.class), ((b0.d) interfaceC0441e.a(b0.d.class)).n(), interfaceC0441e.c(h.class), interfaceC0441e.b(v0.i.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String j() {
        String string;
        synchronized (this) {
            try {
                r rVar = (r) this.f2945a.get();
                List listC = rVar.c();
                rVar.b();
                JSONArray jSONArray = new JSONArray();
                for (int i2 = 0; i2 < listC.size(); i2++) {
                    s sVar = (s) listC.get(i2);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("agent", sVar.c());
                    jSONObject.put("dates", new JSONArray((Collection) sVar.b()));
                    jSONArray.put(jSONObject);
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("heartbeats", jSONArray);
                jSONObject2.put("version", "2");
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream, 11);
                try {
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(base64OutputStream);
                    try {
                        gZIPOutputStream.write(jSONObject2.toString().getBytes("UTF-8"));
                        gZIPOutputStream.close();
                        base64OutputStream.close();
                        string = byteArrayOutputStream.toString("UTF-8");
                    } catch (Throwable th) {
                        try {
                            gZIPOutputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    try {
                        base64OutputStream.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            } catch (Throwable th5) {
                throw th5;
            }
        }
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ r k(Context context, String str) {
        return new r(context, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Void l() {
        synchronized (this) {
            ((r) this.f2945a.get()).k(System.currentTimeMillis(), ((v0.i) this.f2947c.get()).a());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Thread m(Runnable runnable) {
        return new Thread(runnable, "heartbeat-information-executor");
    }

    @Override // l0.j
    public AbstractC0091i a() {
        return !p005f.m.a(this.f2946b) ? a0.l.e("") : a0.l.c(this.f2949e, new Callable() { // from class: l0.e
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f2942a.j();
            }
        });
    }

    @Override // l0.k
    public synchronized k.a b(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        r rVar = (r) this.f2945a.get();
        if (!rVar.i(jCurrentTimeMillis)) {
            return k.a.NONE;
        }
        rVar.g();
        return k.a.GLOBAL;
    }

    public AbstractC0091i n() {
        if (this.f2948d.size() <= 0) {
            return a0.l.e(null);
        }
        return !p005f.m.a(this.f2946b) ? a0.l.e(null) : a0.l.c(this.f2949e, new Callable() { // from class: l0.f
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.f2943a.l();
            }
        });
    }

    g(n0.b bVar, Set set, Executor executor, n0.b bVar2, Context context) {
        this.f2945a = bVar;
        this.f2948d = set;
        this.f2949e = executor;
        this.f2947c = bVar2;
        this.f2946b = context;
    }
}
