package com.google.android.gms.measurement.internal;

import G.AbstractC0066n;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class I1 extends AbstractC0306e2 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final AtomicLong f1678l = new AtomicLong(Long.MIN_VALUE);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private H1 f1679c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private H1 f1680d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final PriorityBlockingQueue f1681e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final BlockingQueue f1682f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Thread.UncaughtExceptionHandler f1683g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Thread.UncaughtExceptionHandler f1684h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Object f1685i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Semaphore f1686j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private volatile boolean f1687k;

    I1(K1 k1) {
        super(k1);
        this.f1685i = new Object();
        this.f1686j = new Semaphore(2);
        this.f1681e = new PriorityBlockingQueue();
        this.f1682f = new LinkedBlockingQueue();
        this.f1683g = new F1(this, "Thread death: Uncaught exception on worker thread");
        this.f1684h = new F1(this, "Thread death: Uncaught exception on network thread");
    }

    static /* bridge */ /* synthetic */ boolean B(I1 i1) {
        boolean z2 = i1.f1687k;
        return false;
    }

    private final void D(G1 g1) {
        synchronized (this.f1685i) {
            try {
                this.f1681e.add(g1);
                H1 h1 = this.f1679c;
                if (h1 == null) {
                    H1 h2 = new H1(this, "Measurement Worker", this.f1681e);
                    this.f1679c = h2;
                    h2.setUncaughtExceptionHandler(this.f1683g);
                    this.f1679c.start();
                } else {
                    h1.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void A(Runnable runnable) {
        k();
        AbstractC0066n.i(runnable);
        D(new G1(this, runnable, true, "Task exception on worker thread"));
    }

    public final boolean C() {
        return Thread.currentThread() == this.f1679c;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC0301d2
    public final void g() {
        if (Thread.currentThread() != this.f1680d) {
            throw new IllegalStateException("Call expected from network thread");
        }
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC0301d2
    public final void h() {
        if (Thread.currentThread() != this.f1679c) {
            throw new IllegalStateException("Call expected from worker thread");
        }
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC0306e2
    protected final boolean j() {
        return false;
    }

    final Object r(AtomicReference atomicReference, long j2, String str, Runnable runnable) {
        synchronized (atomicReference) {
            this.f2093a.c().z(runnable);
            try {
                atomicReference.wait(j2);
            } catch (InterruptedException unused) {
                this.f2093a.f().w().a("Interrupted waiting for " + str);
                return null;
            }
        }
        Object obj = atomicReference.get();
        if (obj == null) {
            this.f2093a.f().w().a("Timed out waiting for ".concat(str));
        }
        return obj;
    }

    public final Future s(Callable callable) {
        k();
        AbstractC0066n.i(callable);
        G1 g1 = new G1(this, callable, false, "Task exception on worker thread");
        if (Thread.currentThread() == this.f1679c) {
            if (!this.f1681e.isEmpty()) {
                this.f2093a.f().w().a("Callable skipped the worker queue.");
            }
            g1.run();
        } else {
            D(g1);
        }
        return g1;
    }

    public final Future t(Callable callable) {
        k();
        AbstractC0066n.i(callable);
        G1 g1 = new G1(this, callable, true, "Task exception on worker thread");
        if (Thread.currentThread() == this.f1679c) {
            g1.run();
        } else {
            D(g1);
        }
        return g1;
    }

    public final void y(Runnable runnable) {
        k();
        AbstractC0066n.i(runnable);
        G1 g1 = new G1(this, runnable, false, "Task exception on network thread");
        synchronized (this.f1685i) {
            try {
                this.f1682f.add(g1);
                H1 h1 = this.f1680d;
                if (h1 == null) {
                    H1 h2 = new H1(this, "Measurement Network", this.f1682f);
                    this.f1680d = h2;
                    h2.setUncaughtExceptionHandler(this.f1684h);
                    this.f1680d.start();
                } else {
                    h1.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void z(Runnable runnable) {
        k();
        AbstractC0066n.i(runnable);
        D(new G1(this, runnable, false, "Task exception on worker thread"));
    }
}
