package com.google.android.gms.common.api.internal;

import D.C0038b;
import G.AbstractC0066n;
import android.app.Dialog;
import android.app.PendingIntent;
import com.google.android.gms.common.api.GoogleApiActivity;

/* JADX INFO: loaded from: classes.dex */
final class z implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final x f883i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ A f884j;

    z(A a2, x xVar) {
        this.f884j = a2;
        this.f883i = xVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f884j.f790b) {
            C0038b c0038bB = this.f883i.b();
            if (c0038bB.j()) {
                A a2 = this.f884j;
                a2.f794a.startActivityForResult(GoogleApiActivity.a(a2.b(), (PendingIntent) AbstractC0066n.i(c0038bB.h()), this.f883i.a(), false), 1);
                return;
            }
            A a3 = this.f884j;
            if (a3.f793e.b(a3.b(), c0038bB.d(), null) != null) {
                A a4 = this.f884j;
                a4.f793e.x(a4.b(), this.f884j.f794a, c0038bB.d(), 2, this.f884j);
            } else {
                if (c0038bB.d() != 18) {
                    this.f884j.l(c0038bB, this.f883i.a());
                    return;
                }
                A a5 = this.f884j;
                Dialog dialogS = a5.f793e.s(a5.b(), this.f884j);
                A a6 = this.f884j;
                a6.f793e.t(a6.b().getApplicationContext(), new y(this, dialogS));
            }
        }
    }
}
