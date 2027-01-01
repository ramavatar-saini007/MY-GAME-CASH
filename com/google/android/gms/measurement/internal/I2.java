package com.google.android.gms.measurement.internal;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
final class I2 implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ J2 f1688a;

    /* synthetic */ I2(J2 j2, W.v vVar) {
        this.f1688a = j2;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        K1 k1;
        Uri data;
        try {
            try {
                this.f1688a.f2093a.f().v().a("onActivityCreated");
                Intent intent = activity.getIntent();
                if (intent == null || (data = intent.getData()) == null || !data.isHierarchical()) {
                    k1 = this.f1688a.f2093a;
                } else {
                    this.f1688a.f2093a.N();
                    String stringExtra = intent.getStringExtra("android.intent.extra.REFERRER_NAME");
                    this.f1688a.f2093a.c().z(new H2(this, bundle == null, data, ("android-app://com.google.android.googlequicksearchbox/https/www.google.com".equals(stringExtra) || "https://www.google.com".equals(stringExtra) || "android-app://com.google.appcrawler".equals(stringExtra)) ? "gs" : "auto", data.getQueryParameter("referrer")));
                    k1 = this.f1688a.f2093a;
                }
            } catch (RuntimeException e2) {
                this.f1688a.f2093a.f().r().b("Throwable caught in onActivityCreated", e2);
                k1 = this.f1688a.f2093a;
            }
            W2 w2K = k1.K();
        } finally {
            this.f1688a.f2093a.K().y(activity, bundle);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        this.f1688a.f2093a.K().z(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        this.f1688a.f2093a.K().A(activity);
        M3 m3M = this.f1688a.f2093a.M();
        m3M.f2093a.c().z(new E3(m3M, m3M.f2093a.a().b()));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        M3 m3M = this.f1688a.f2093a.M();
        m3M.f2093a.c().z(new D3(m3M, m3M.f2093a.a().b()));
        this.f1688a.f2093a.K().B(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        this.f1688a.f2093a.K().C(activity, bundle);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }
}
