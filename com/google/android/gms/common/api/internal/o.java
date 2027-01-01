package com.google.android.gms.common.api.internal;

import D.C0038b;
import G.AbstractC0055c;
import G.InterfaceC0061i;
import android.util.Log;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
final class o implements AbstractC0055c.InterfaceC0002c, F.u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final E.a.f f857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final F.b f858b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private InterfaceC0061i f859c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Set f860d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f861e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ b f862f;

    public o(b bVar, E.a.f fVar, F.b bVar2) {
        this.f862f = bVar;
        this.f857a = fVar;
        this.f858b = bVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        InterfaceC0061i interfaceC0061i;
        if (!this.f861e || (interfaceC0061i = this.f859c) == null) {
            return;
        }
        this.f857a.o(interfaceC0061i, this.f860d);
    }

    @Override // F.u
    public final void a(InterfaceC0061i interfaceC0061i, Set set) {
        if (interfaceC0061i == null || set == null) {
            Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
            c(new C0038b(4));
        } else {
            this.f859c = interfaceC0061i;
            this.f860d = set;
            h();
        }
    }

    @Override // G.AbstractC0055c.InterfaceC0002c
    public final void b(C0038b c0038b) {
        this.f862f.f819p.post(new n(this, c0038b));
    }

    @Override // F.u
    public final void c(C0038b c0038b) {
        l lVar = (l) this.f862f.f815l.get(this.f858b);
        if (lVar != null) {
            lVar.H(c0038b);
        }
    }
}
