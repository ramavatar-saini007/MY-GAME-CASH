package com.google.android.gms.measurement.internal;

import G.AbstractC0066n;
import android.os.Process;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: loaded from: classes.dex */
final class H1 extends Thread {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Object f1665i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final BlockingQueue f1666j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f1667k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final /* synthetic */ I1 f1668l;

    public H1(I1 i1, String str, BlockingQueue blockingQueue) {
        this.f1668l = i1;
        AbstractC0066n.i(str);
        AbstractC0066n.i(blockingQueue);
        this.f1665i = new Object();
        this.f1666j = blockingQueue;
        setName(str);
    }

    private final void b() {
        synchronized (this.f1668l.f1685i) {
            try {
                if (!this.f1667k) {
                    this.f1668l.f1686j.release();
                    this.f1668l.f1685i.notifyAll();
                    I1 i1 = this.f1668l;
                    if (this == i1.f1679c) {
                        i1.f1679c = null;
                    } else if (this == i1.f1680d) {
                        i1.f1680d = null;
                    } else {
                        i1.f2093a.f().r().a("Current scheduler thread is neither worker nor network");
                    }
                    this.f1667k = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void c(InterruptedException interruptedException) {
        this.f1668l.f2093a.f().w().b(String.valueOf(getName()).concat(" was interrupted"), interruptedException);
    }

    public final void a() {
        synchronized (this.f1665i) {
            this.f1665i.notifyAll();
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        boolean z2 = false;
        while (!z2) {
            try {
                this.f1668l.f1686j.acquire();
                z2 = true;
            } catch (InterruptedException e2) {
                c(e2);
            }
        }
        try {
            int threadPriority = Process.getThreadPriority(Process.myTid());
            while (true) {
                G1 g1 = (G1) this.f1666j.poll();
                if (g1 != null) {
                    Process.setThreadPriority(true != g1.f1655j ? 10 : threadPriority);
                    g1.run();
                } else {
                    synchronized (this.f1665i) {
                        if (this.f1666j.peek() == null) {
                            I1.B(this.f1668l);
                            try {
                                this.f1665i.wait(30000L);
                            } catch (InterruptedException e3) {
                                c(e3);
                            }
                        }
                    }
                    synchronized (this.f1668l.f1685i) {
                        if (this.f1666j.peek() == null) {
                            b();
                            b();
                            return;
                        }
                    }
                }
            }
        } catch (Throwable th) {
            b();
            throw th;
        }
    }
}
