package com.google.android.gms.measurement.internal;

import G.AbstractC0066n;
import android.app.job.JobParameters;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;

/* JADX INFO: loaded from: classes.dex */
public final class C3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f1610a;

    public C3(Context context) {
        AbstractC0066n.i(context);
        this.f1610a = context;
    }

    private final C0315g1 k() {
        return K1.H(this.f1610a, null, null).f();
    }

    public final int a(final Intent intent, int i2, final int i3) {
        K1 k1H = K1.H(this.f1610a, null, null);
        final C0315g1 c0315g1F = k1H.f();
        if (intent == null) {
            c0315g1F.w().a("AppMeasurementService started with null intent");
            return 2;
        }
        String action = intent.getAction();
        k1H.e();
        c0315g1F.v().c("Local AppMeasurementService called. startId, action", Integer.valueOf(i3), action);
        if ("com.google.android.gms.measurement.UPLOAD".equals(action)) {
            h(new Runnable() { // from class: com.google.android.gms.measurement.internal.A3
                @Override // java.lang.Runnable
                public final void run() {
                    this.f1590i.c(i3, c0315g1F, intent);
                }
            });
        }
        return 2;
    }

    public final IBinder b(Intent intent) {
        if (intent == null) {
            k().r().a("onBind called with null intent");
            return null;
        }
        String action = intent.getAction();
        if ("com.google.android.gms.measurement.START".equals(action)) {
            return new BinderC0296c2(b4.f0(this.f1610a), null);
        }
        k().w().b("onBind received unknown action", action);
        return null;
    }

    final /* synthetic */ void c(int i2, C0315g1 c0315g1, Intent intent) {
        if (((W.z) this.f1610a).b(i2)) {
            c0315g1.v().b("Local AppMeasurementService processed last upload request. StartId", Integer.valueOf(i2));
            k().v().a("Completed wakeful intent.");
            ((W.z) this.f1610a).a(intent);
        }
    }

    final /* synthetic */ void d(C0315g1 c0315g1, JobParameters jobParameters) {
        c0315g1.v().a("AppMeasurementJobService processed last upload request.");
        ((W.z) this.f1610a).c(jobParameters, false);
    }

    public final void e() {
        K1 k1H = K1.H(this.f1610a, null, null);
        C0315g1 c0315g1F = k1H.f();
        k1H.e();
        c0315g1F.v().a("Local AppMeasurementService is starting up");
    }

    public final void f() {
        K1 k1H = K1.H(this.f1610a, null, null);
        C0315g1 c0315g1F = k1H.f();
        k1H.e();
        c0315g1F.v().a("Local AppMeasurementService is shutting down");
    }

    public final void g(Intent intent) {
        if (intent == null) {
            k().r().a("onRebind called with null intent");
        } else {
            k().v().b("onRebind called. action", intent.getAction());
        }
    }

    public final void h(Runnable runnable) {
        b4 b4VarF0 = b4.f0(this.f1610a);
        b4VarF0.c().z(new B3(this, b4VarF0, runnable));
    }

    public final boolean i(final JobParameters jobParameters) {
        K1 k1H = K1.H(this.f1610a, null, null);
        final C0315g1 c0315g1F = k1H.f();
        String string = jobParameters.getExtras().getString("action");
        k1H.e();
        c0315g1F.v().b("Local AppMeasurementJobService called. action", string);
        if (!"com.google.android.gms.measurement.UPLOAD".equals(string)) {
            return true;
        }
        h(new Runnable() { // from class: com.google.android.gms.measurement.internal.z3
            @Override // java.lang.Runnable
            public final void run() {
                this.f2513i.d(c0315g1F, jobParameters);
            }
        });
        return true;
    }

    public final boolean j(Intent intent) {
        if (intent == null) {
            k().r().a("onUnbind called with null intent");
            return true;
        }
        k().v().b("onUnbind called for intent. action", intent.getAction());
        return true;
    }
}
