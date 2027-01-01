package com.google.android.gms.measurement.internal;

import G.AbstractC0066n;
import android.os.Handler;
import com.google.android.gms.internal.measurement.HandlerC0122d0;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC0353o {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static volatile Handler f2283d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC0311f2 f2284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Runnable f2285b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile long f2286c;

    AbstractC0353o(InterfaceC0311f2 interfaceC0311f2) {
        AbstractC0066n.i(interfaceC0311f2);
        this.f2284a = interfaceC0311f2;
        this.f2285b = new RunnableC0348n(this, interfaceC0311f2);
    }

    private final Handler f() {
        Handler handler;
        if (f2283d != null) {
            return f2283d;
        }
        synchronized (AbstractC0353o.class) {
            try {
                if (f2283d == null) {
                    f2283d = new HandlerC0122d0(this.f2284a.d().getMainLooper());
                }
                handler = f2283d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    final void b() {
        this.f2286c = 0L;
        f().removeCallbacks(this.f2285b);
    }

    public abstract void c();

    public final void d(long j2) {
        b();
        if (j2 >= 0) {
            this.f2286c = this.f2284a.a().a();
            if (f().postDelayed(this.f2285b, j2)) {
                return;
            }
            this.f2284a.f().r().b("Failed to schedule delayed post. time", Long.valueOf(j2));
        }
    }

    public final boolean e() {
        return this.f2286c != 0;
    }
}
