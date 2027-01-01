package com.google.android.gms.common.api.internal;

import D.C0040d;
import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes.dex */
public final class u extends F.q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f875b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a0.j f876c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final F.j f877d;

    public u(int i2, c cVar, a0.j jVar, F.j jVar2) {
        super(i2);
        this.f876c = jVar;
        this.f875b = cVar;
        this.f877d = jVar2;
        if (i2 == 2 && cVar.c()) {
            throw new IllegalArgumentException("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
        }
    }

    @Override // com.google.android.gms.common.api.internal.w
    public final void a(Status status) {
        this.f876c.d(this.f877d.a(status));
    }

    @Override // com.google.android.gms.common.api.internal.w
    public final void b(Exception exc) {
        this.f876c.d(exc);
    }

    @Override // com.google.android.gms.common.api.internal.w
    public final void c(l lVar) throws DeadObjectException {
        try {
            this.f875b.b(lVar.u(), this.f876c);
        } catch (DeadObjectException e2) {
            throw e2;
        } catch (RemoteException e3) {
            a(w.e(e3));
        } catch (RuntimeException e4) {
            this.f876c.d(e4);
        }
    }

    @Override // com.google.android.gms.common.api.internal.w
    public final void d(e eVar, boolean z2) {
        eVar.b(this.f876c, z2);
    }

    @Override // F.q
    public final boolean f(l lVar) {
        return this.f875b.c();
    }

    @Override // F.q
    public final C0040d[] g(l lVar) {
        return this.f875b.e();
    }
}
