package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.util.Log;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.e0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class BinderC0130e0 extends AbstractBinderC0173k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference f1332a = new AtomicReference();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f1333b;

    public static final Object M(Bundle bundle, Class cls) {
        Object obj;
        if (bundle == null || (obj = bundle.get("r")) == null) {
            return null;
        }
        try {
            return cls.cast(obj);
        } catch (ClassCastException e2) {
            Log.w("AM", String.format("Unexpected object type. Expected, Received: %s, %s", cls.getCanonicalName(), obj.getClass().getCanonicalName()), e2);
            throw e2;
        }
    }

    public final String L(long j2) {
        return (String) M(e(j2), String.class);
    }

    public final Bundle e(long j2) {
        Bundle bundle;
        synchronized (this.f1332a) {
            if (!this.f1333b) {
                try {
                    this.f1332a.wait(j2);
                } catch (InterruptedException unused) {
                    return null;
                }
            }
            bundle = (Bundle) this.f1332a.get();
        }
        return bundle;
    }

    public final Long f(long j2) {
        return (Long) M(e(j2), Long.class);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0180l0
    public final void p(Bundle bundle) {
        synchronized (this.f1332a) {
            try {
                try {
                    this.f1332a.set(bundle);
                    this.f1333b = true;
                    this.f1332a.notify();
                } catch (Throwable th) {
                    this.f1332a.notify();
                    throw th;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
