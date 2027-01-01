package com.google.firebase.messaging;

import android.content.Context;
import android.content.SharedPreferences;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
final class c0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static WeakReference f2691d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SharedPreferences f2692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Y f2693b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Executor f2694c;

    private c0(SharedPreferences sharedPreferences, Executor executor) {
        this.f2694c = executor;
        this.f2692a = sharedPreferences;
    }

    public static synchronized c0 b(Context context, Executor executor) {
        c0 c0Var;
        try {
            WeakReference weakReference = f2691d;
            c0Var = weakReference != null ? (c0) weakReference.get() : null;
            if (c0Var == null) {
                c0Var = new c0(context.getSharedPreferences("com.google.android.gms.appid", 0), executor);
                c0Var.d();
                f2691d = new WeakReference(c0Var);
            }
        } catch (Throwable th) {
            throw th;
        }
        return c0Var;
    }

    private synchronized void d() {
        this.f2693b = Y.d(this.f2692a, "topic_operation_queue", ",", this.f2694c);
    }

    synchronized boolean a(b0 b0Var) {
        return this.f2693b.b(b0Var.e());
    }

    synchronized b0 c() {
        return b0.a(this.f2693b.f());
    }

    synchronized boolean e(b0 b0Var) {
        return this.f2693b.g(b0Var.e());
    }
}
