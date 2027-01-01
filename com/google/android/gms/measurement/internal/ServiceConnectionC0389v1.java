package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.v1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ServiceConnectionC0389v1 implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2463a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ C0394w1 f2464b;

    ServiceConnectionC0389v1(C0394w1 c0394w1, String str) {
        this.f2464b = c0394w1;
        this.f2463a = str;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        if (iBinder == null) {
            this.f2464b.f2473a.f().w().a("Install Referrer connection returned with null binder");
            return;
        }
        try {
            com.google.android.gms.internal.measurement.V vE = com.google.android.gms.internal.measurement.U.e(iBinder);
            if (vE == null) {
                this.f2464b.f2473a.f().w().a("Install Referrer Service implementation was not found");
            } else {
                this.f2464b.f2473a.f().v().a("Install Referrer Service connected");
                this.f2464b.f2473a.c().z(new RunnableC0384u1(this, vE, this));
            }
        } catch (RuntimeException e2) {
            this.f2464b.f2473a.f().w().b("Exception occurred while calling Install Referrer API", e2);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        this.f2464b.f2473a.f().v().a("Install Referrer Service disconnected");
    }
}
