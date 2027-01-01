package Z;

import G.AbstractC0066n;
import K.g;
import K.m;
import K.o;
import T.h;
import T.i;
import android.content.Context;
import android.os.PowerManager;
import android.os.WorkSource;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final long f485r = TimeUnit.DAYS.toMillis(366);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static volatile ScheduledExecutorService f486s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final Object f487t = new Object();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static volatile e f488u = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final PowerManager.WakeLock f490b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f491c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Future f492d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f493e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Set f494f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f495g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f496h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    T.b f497i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private K.d f498j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private WorkSource f499k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String f500l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final String f501m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Context f502n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Map f503o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private AtomicInteger f504p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final ScheduledExecutorService f505q;

    public a(Context context, int i2, String str) {
        String packageName = context.getPackageName();
        this.f489a = new Object();
        this.f491c = 0;
        this.f494f = new HashSet();
        this.f495g = true;
        this.f498j = g.d();
        this.f503o = new HashMap();
        this.f504p = new AtomicInteger(0);
        AbstractC0066n.j(context, "WakeLock: context must not be null");
        AbstractC0066n.f(str, "WakeLock: wakeLockName must not be empty");
        this.f502n = context.getApplicationContext();
        this.f501m = str;
        this.f497i = null;
        if ("com.google.android.gms".equals(context.getPackageName())) {
            this.f500l = str;
        } else {
            String strValueOf = String.valueOf(str);
            this.f500l = strValueOf.length() != 0 ? "*gcore*:".concat(strValueOf) : new String("*gcore*:");
        }
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if (powerManager == null) {
            StringBuilder sb = new StringBuilder(29);
            sb.append((CharSequence) "expected a non-null reference", 0, 29);
            throw new i(sb.toString());
        }
        PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(i2, str);
        this.f490b = wakeLockNewWakeLock;
        if (o.c(context)) {
            WorkSource workSourceB = o.b(context, m.a(packageName) ? context.getPackageName() : packageName);
            this.f499k = workSourceB;
            if (workSourceB != null) {
                i(wakeLockNewWakeLock, workSourceB);
            }
        }
        ScheduledExecutorService scheduledExecutorServiceUnconfigurableScheduledExecutorService = f486s;
        if (scheduledExecutorServiceUnconfigurableScheduledExecutorService == null) {
            synchronized (f487t) {
                try {
                    scheduledExecutorServiceUnconfigurableScheduledExecutorService = f486s;
                    if (scheduledExecutorServiceUnconfigurableScheduledExecutorService == null) {
                        h.a();
                        scheduledExecutorServiceUnconfigurableScheduledExecutorService = Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1));
                        f486s = scheduledExecutorServiceUnconfigurableScheduledExecutorService;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.f505q = scheduledExecutorServiceUnconfigurableScheduledExecutorService;
    }

    public static /* synthetic */ void e(a aVar) {
        synchronized (aVar.f489a) {
            try {
                if (aVar.b()) {
                    Log.e("WakeLock", String.valueOf(aVar.f500l).concat(" ** IS FORCE-RELEASED ON TIMEOUT **"));
                    aVar.g();
                    if (aVar.b()) {
                        aVar.f491c = 1;
                        aVar.h(0);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final String f(String str) {
        if (this.f495g) {
            TextUtils.isEmpty(null);
        }
        return null;
    }

    private final void g() {
        if (this.f494f.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(this.f494f);
        this.f494f.clear();
        if (arrayList.size() <= 0) {
            return;
        }
        p013n.b.a(arrayList.get(0));
        throw null;
    }

    private final void h(int i2) {
        synchronized (this.f489a) {
            try {
                if (b()) {
                    if (this.f495g) {
                        int i3 = this.f491c - 1;
                        this.f491c = i3;
                        if (i3 > 0) {
                            return;
                        }
                    } else {
                        this.f491c = 0;
                    }
                    g();
                    Iterator it = this.f503o.values().iterator();
                    while (it.hasNext()) {
                        ((d) it.next()).f507a = 0;
                    }
                    this.f503o.clear();
                    Future future = this.f492d;
                    if (future != null) {
                        future.cancel(false);
                        this.f492d = null;
                        this.f493e = 0L;
                    }
                    this.f496h = 0;
                    if (this.f490b.isHeld()) {
                        try {
                            try {
                                this.f490b.release();
                                if (this.f497i != null) {
                                    this.f497i = null;
                                }
                            } catch (RuntimeException e2) {
                                if (!e2.getClass().equals(RuntimeException.class)) {
                                    throw e2;
                                }
                                Log.e("WakeLock", String.valueOf(this.f500l).concat(" failed to release!"), e2);
                                if (this.f497i != null) {
                                    this.f497i = null;
                                }
                            }
                        } catch (Throwable th) {
                            if (this.f497i != null) {
                                this.f497i = null;
                            }
                            throw th;
                        }
                    } else {
                        Log.e("WakeLock", String.valueOf(this.f500l).concat(" should be held!"));
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private static void i(PowerManager.WakeLock wakeLock, WorkSource workSource) {
        try {
            wakeLock.setWorkSource(workSource);
        } catch (ArrayIndexOutOfBoundsException | IllegalArgumentException e2) {
            Log.wtf("WakeLock", e2.toString());
        }
    }

    public void a(long j2) {
        this.f504p.incrementAndGet();
        long jMax = Math.max(Math.min(Long.MAX_VALUE, f485r), 1L);
        if (j2 > 0) {
            jMax = Math.min(j2, jMax);
        }
        synchronized (this.f489a) {
            try {
                if (!b()) {
                    this.f497i = T.b.c(false, null);
                    this.f490b.acquire();
                    this.f498j.b();
                }
                this.f491c++;
                this.f496h++;
                f(null);
                d dVar = (d) this.f503o.get(null);
                if (dVar == null) {
                    dVar = new d(null);
                    this.f503o.put(null, dVar);
                }
                dVar.f507a++;
                long jB = this.f498j.b();
                long j3 = Long.MAX_VALUE - jB > jMax ? jB + jMax : Long.MAX_VALUE;
                if (j3 > this.f493e) {
                    this.f493e = j3;
                    Future future = this.f492d;
                    if (future != null) {
                        future.cancel(false);
                    }
                    this.f492d = this.f505q.schedule(new Runnable() { // from class: Z.b
                        @Override // java.lang.Runnable
                        public final void run() {
                            a.e(this.f506i);
                        }
                    }, jMax, TimeUnit.MILLISECONDS);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean b() {
        boolean z2;
        synchronized (this.f489a) {
            z2 = this.f491c > 0;
        }
        return z2;
    }

    public void c() {
        if (this.f504p.decrementAndGet() < 0) {
            Log.e("WakeLock", String.valueOf(this.f500l).concat(" release without a matched acquire!"));
        }
        synchronized (this.f489a) {
            try {
                f(null);
                if (this.f503o.containsKey(null)) {
                    d dVar = (d) this.f503o.get(null);
                    if (dVar != null) {
                        int i2 = dVar.f507a - 1;
                        dVar.f507a = i2;
                        if (i2 == 0) {
                            this.f503o.remove(null);
                        }
                    }
                } else {
                    Log.w("WakeLock", String.valueOf(this.f500l).concat(" counter does not exist"));
                }
                h(0);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void d(boolean z2) {
        synchronized (this.f489a) {
            this.f495g = z2;
        }
    }
}
