package org.cocos2dx.okhttp3;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import org.cocos2dx.okhttp3.internal.NamedRunnable;
import org.cocos2dx.okhttp3.internal.Util;
import org.cocos2dx.okhttp3.internal.cache.CacheInterceptor;
import org.cocos2dx.okhttp3.internal.connection.ConnectInterceptor;
import org.cocos2dx.okhttp3.internal.connection.StreamAllocation;
import org.cocos2dx.okhttp3.internal.http.BridgeInterceptor;
import org.cocos2dx.okhttp3.internal.http.CallServerInterceptor;
import org.cocos2dx.okhttp3.internal.http.RealInterceptorChain;
import org.cocos2dx.okhttp3.internal.http.RetryAndFollowUpInterceptor;
import org.cocos2dx.okhttp3.internal.platform.Platform;
import org.cocos2dx.okio.AsyncTimeout;
import org.cocos2dx.okio.Timeout;

/* JADX INFO: loaded from: classes.dex */
final class b implements Call {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final OkHttpClient f3509i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final RetryAndFollowUpInterceptor f3510j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final AsyncTimeout f3511k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private EventListener f3512l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final Request f3513m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final boolean f3514n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f3515o;

    class a extends AsyncTimeout {
        a() {
        }

        @Override // org.cocos2dx.okio.AsyncTimeout
        protected void timedOut() {
            b.this.cancel();
        }
    }

    /* JADX INFO: renamed from: org.cocos2dx.okhttp3.b$b, reason: collision with other inner class name */
    final class C0020b extends NamedRunnable {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final Callback f3517i;

        C0020b(Callback callback) {
            super("OkHttp %s", b.this.i());
            this.f3517i = callback;
        }

        @Override // org.cocos2dx.okhttp3.internal.NamedRunnable
        protected void execute() {
            Throwable th;
            boolean z2;
            IOException e2;
            b.this.f3511k.enter();
            try {
                try {
                    z2 = true;
                    try {
                        this.f3517i.onResponse(b.this, b.this.e());
                    } catch (IOException e3) {
                        e2 = e3;
                        IOException iOExceptionK = b.this.k(e2);
                        if (z2) {
                            Platform.get().log(4, "Callback failure for " + b.this.l(), iOExceptionK);
                        } else {
                            b.this.f3512l.callFailed(b.this, iOExceptionK);
                            this.f3517i.onFailure(b.this, iOExceptionK);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        b.this.cancel();
                        if (!z2) {
                            this.f3517i.onFailure(b.this, new IOException("canceled due to " + th));
                        }
                        throw th;
                    }
                } catch (IOException e4) {
                    e2 = e4;
                    z2 = false;
                } catch (Throwable th3) {
                    th = th3;
                    z2 = false;
                }
                b.this.f3509i.dispatcher().finished(this);
            } catch (Throwable th4) {
                b.this.f3509i.dispatcher().finished(this);
                throw th4;
            }
        }

        void k(ExecutorService executorService) {
            try {
                try {
                    executorService.execute(this);
                } catch (RejectedExecutionException e2) {
                    InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                    interruptedIOException.initCause(e2);
                    b.this.f3512l.callFailed(b.this, interruptedIOException);
                    this.f3517i.onFailure(b.this, interruptedIOException);
                    b.this.f3509i.dispatcher().finished(this);
                }
            } catch (Throwable th) {
                b.this.f3509i.dispatcher().finished(this);
                throw th;
            }
        }

        b l() {
            return b.this;
        }

        String m() {
            return b.this.f3513m.url().host();
        }
    }

    private b(OkHttpClient okHttpClient, Request request, boolean z2) {
        this.f3509i = okHttpClient;
        this.f3513m = request;
        this.f3514n = z2;
        this.f3510j = new RetryAndFollowUpInterceptor(okHttpClient, z2);
        a aVar = new a();
        this.f3511k = aVar;
        aVar.timeout(okHttpClient.callTimeoutMillis(), TimeUnit.MILLISECONDS);
    }

    private void b() {
        this.f3510j.setCallStackTrace(Platform.get().getStackTraceForCloseable("response.body().close()"));
    }

    static b f(OkHttpClient okHttpClient, Request request, boolean z2) {
        b bVar = new b(okHttpClient, request, z2);
        bVar.f3512l = okHttpClient.eventListenerFactory().create(bVar);
        return bVar;
    }

    @Override // org.cocos2dx.okhttp3.Call
    public void cancel() {
        this.f3510j.cancel();
    }

    @Override // org.cocos2dx.okhttp3.Call
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public b mo0clone() {
        return f(this.f3509i, this.f3513m, this.f3514n);
    }

    Response e() throws IOException {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f3509i.interceptors());
        arrayList.add(this.f3510j);
        arrayList.add(new BridgeInterceptor(this.f3509i.cookieJar()));
        arrayList.add(new CacheInterceptor(this.f3509i.internalCache()));
        arrayList.add(new ConnectInterceptor(this.f3509i));
        if (!this.f3514n) {
            arrayList.addAll(this.f3509i.networkInterceptors());
        }
        arrayList.add(new CallServerInterceptor(this.f3514n));
        Response responseProceed = new RealInterceptorChain(arrayList, null, null, null, 0, this.f3513m, this, this.f3512l, this.f3509i.connectTimeoutMillis(), this.f3509i.readTimeoutMillis(), this.f3509i.writeTimeoutMillis()).proceed(this.f3513m);
        if (!this.f3510j.isCanceled()) {
            return responseProceed;
        }
        Util.closeQuietly(responseProceed);
        throw new IOException("Canceled");
    }

    @Override // org.cocos2dx.okhttp3.Call
    public void enqueue(Callback callback) {
        synchronized (this) {
            if (this.f3515o) {
                throw new IllegalStateException("Already Executed");
            }
            this.f3515o = true;
        }
        b();
        this.f3512l.callStart(this);
        this.f3509i.dispatcher().enqueue(new C0020b(callback));
    }

    @Override // org.cocos2dx.okhttp3.Call
    public Response execute() {
        synchronized (this) {
            if (this.f3515o) {
                throw new IllegalStateException("Already Executed");
            }
            this.f3515o = true;
        }
        b();
        this.f3511k.enter();
        this.f3512l.callStart(this);
        try {
            try {
                this.f3509i.dispatcher().executed(this);
                Response responseE = e();
                if (responseE == null) {
                    throw new IOException("Canceled");
                }
                this.f3509i.dispatcher().finished(this);
                return responseE;
            } catch (IOException e2) {
                IOException iOExceptionK = k(e2);
                this.f3512l.callFailed(this, iOExceptionK);
                throw iOExceptionK;
            }
        } catch (Throwable th) {
            this.f3509i.dispatcher().finished(this);
            throw th;
        }
        this.f3509i.dispatcher().finished(this);
        throw th;
    }

    String i() {
        return this.f3513m.url().redact();
    }

    @Override // org.cocos2dx.okhttp3.Call
    public boolean isCanceled() {
        return this.f3510j.isCanceled();
    }

    @Override // org.cocos2dx.okhttp3.Call
    public synchronized boolean isExecuted() {
        return this.f3515o;
    }

    StreamAllocation j() {
        return this.f3510j.streamAllocation();
    }

    IOException k(IOException iOException) {
        if (!this.f3511k.exit()) {
            return iOException;
        }
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    String l() {
        StringBuilder sb = new StringBuilder();
        sb.append(isCanceled() ? "canceled " : "");
        sb.append(this.f3514n ? "web socket" : "call");
        sb.append(" to ");
        sb.append(i());
        return sb.toString();
    }

    @Override // org.cocos2dx.okhttp3.Call
    public Request request() {
        return this.f3513m;
    }

    @Override // org.cocos2dx.okhttp3.Call
    public Timeout timeout() {
        return this.f3511k;
    }
}
