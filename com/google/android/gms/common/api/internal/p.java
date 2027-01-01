package com.google.android.gms.common.api.internal;

import D.C0038b;
import D.C0046j;
import a0.AbstractC0091i;
import android.app.Activity;
import com.google.android.gms.common.api.Status;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class p extends A {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a0.j f863f;

    private p(F.e eVar) {
        super(eVar, C0046j.n());
        this.f863f = new a0.j();
        this.f794a.a("GmsAvailabilityHelper", this);
    }

    public static p t(Activity activity) {
        F.e eVarD = LifecycleCallback.d(activity);
        p pVar = (p) eVarD.b("GmsAvailabilityHelper", p.class);
        if (pVar == null) {
            return new p(eVarD);
        }
        if (pVar.f863f.a().l()) {
            pVar.f863f = new a0.j();
        }
        return pVar;
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void g() {
        super.g();
        this.f863f.d(new CancellationException("Host activity was destroyed before Google Play services could be made available."));
    }

    @Override // com.google.android.gms.common.api.internal.A
    protected final void m(C0038b c0038b, int i2) {
        String strG = c0038b.g();
        if (strG == null) {
            strG = "Error connecting to Google Play services";
        }
        this.f863f.b(new E.b(new Status(c0038b, strG, c0038b.d())));
    }

    @Override // com.google.android.gms.common.api.internal.A
    protected final void n() {
        Activity activityC = this.f794a.c();
        if (activityC == null) {
            this.f863f.d(new E.b(new Status(8)));
            return;
        }
        int iG = this.f793e.g(activityC);
        if (iG == 0) {
            this.f863f.e(null);
        } else {
            if (this.f863f.a().l()) {
                return;
            }
            s(new C0038b(iG, null), 0);
        }
    }

    public final AbstractC0091i u() {
        return this.f863f.a();
    }
}
