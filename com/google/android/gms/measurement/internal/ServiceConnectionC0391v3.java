package com.google.android.gms.measurement.internal;

import D.C0038b;
import G.AbstractC0055c;
import G.AbstractC0066n;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.v3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ServiceConnectionC0391v3 implements ServiceConnection, AbstractC0055c.a, AbstractC0055c.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile boolean f2467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile C0295c1 f2468b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ C0396w3 f2469c;

    protected ServiceConnectionC0391v3(C0396w3 c0396w3) {
        this.f2469c = c0396w3;
    }

    @Override // G.AbstractC0055c.a
    public final void a(int i2) {
        AbstractC0066n.d("MeasurementServiceConnection.onConnectionSuspended");
        this.f2469c.f2093a.f().q().a("Service connection suspended");
        this.f2469c.f2093a.c().z(new RunnableC0381t3(this));
    }

    public final void c(Intent intent) {
        this.f2469c.h();
        Context contextD = this.f2469c.f2093a.d();
        J.b bVarB = J.b.b();
        synchronized (this) {
            try {
                if (this.f2467a) {
                    this.f2469c.f2093a.f().v().a("Connection attempt already in progress");
                    return;
                }
                this.f2469c.f2093a.f().v().a("Using local app measurement service");
                this.f2467a = true;
                bVarB.a(contextD, intent, this.f2469c.f2479c, 129);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d() {
        this.f2469c.h();
        Context contextD = this.f2469c.f2093a.d();
        synchronized (this) {
            try {
                if (this.f2467a) {
                    this.f2469c.f2093a.f().v().a("Connection attempt already in progress");
                    return;
                }
                if (this.f2468b != null && (this.f2468b.a() || this.f2468b.c())) {
                    this.f2469c.f2093a.f().v().a("Already awaiting connection attempt");
                    return;
                }
                this.f2468b = new C0295c1(contextD, Looper.getMainLooper(), this, this);
                this.f2469c.f2093a.f().v().a("Connecting to remote service");
                this.f2467a = true;
                AbstractC0066n.i(this.f2468b);
                this.f2468b.q();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // G.AbstractC0055c.b
    public final void e(C0038b c0038b) {
        AbstractC0066n.d("MeasurementServiceConnection.onConnectionFailed");
        C0315g1 c0315g1E = this.f2469c.f2093a.E();
        if (c0315g1E != null) {
            c0315g1E.w().b("Service connection failed", c0038b);
        }
        synchronized (this) {
            this.f2467a = false;
            this.f2468b = null;
        }
        this.f2469c.f2093a.c().z(new RunnableC0386u3(this));
    }

    @Override // G.AbstractC0055c.a
    public final void f(Bundle bundle) {
        AbstractC0066n.d("MeasurementServiceConnection.onConnected");
        synchronized (this) {
            try {
                AbstractC0066n.i(this.f2468b);
                this.f2469c.f2093a.c().z(new RunnableC0376s3(this, (W.f) this.f2468b.D()));
            } catch (DeadObjectException | IllegalStateException unused) {
                this.f2468b = null;
                this.f2467a = false;
            }
        }
    }

    public final void g() {
        if (this.f2468b != null && (this.f2468b.c() || this.f2468b.a())) {
            this.f2468b.j();
        }
        this.f2468b = null;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        AbstractC0066n.d("MeasurementServiceConnection.onServiceConnected");
        synchronized (this) {
            if (iBinder == null) {
                this.f2467a = false;
                this.f2469c.f2093a.f().r().a("Service connected with null binder");
                return;
            }
            W.f w1 = null;
            try {
                String interfaceDescriptor = iBinder.getInterfaceDescriptor();
                if ("com.google.android.gms.measurement.internal.IMeasurementService".equals(interfaceDescriptor)) {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
                    w1 = iInterfaceQueryLocalInterface instanceof W.f ? (W.f) iInterfaceQueryLocalInterface : new W0(iBinder);
                    this.f2469c.f2093a.f().v().a("Bound to IMeasurementService interface");
                } else {
                    this.f2469c.f2093a.f().r().b("Got binder with a wrong descriptor", interfaceDescriptor);
                }
            } catch (RemoteException unused) {
                this.f2469c.f2093a.f().r().a("Service connect failed to get IMeasurementService");
            }
            if (w1 == null) {
                this.f2467a = false;
                try {
                    J.b.b().c(this.f2469c.f2093a.d(), this.f2469c.f2479c);
                } catch (IllegalArgumentException unused2) {
                }
            } else {
                this.f2469c.f2093a.c().z(new RunnableC0367q3(this, w1));
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        AbstractC0066n.d("MeasurementServiceConnection.onServiceDisconnected");
        this.f2469c.f2093a.f().q().a("Service disconnected");
        this.f2469c.f2093a.c().z(new RunnableC0371r3(this, componentName));
    }
}
