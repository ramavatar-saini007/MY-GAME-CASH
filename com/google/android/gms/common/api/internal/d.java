package com.google.android.gms.common.api.internal;

import a0.AbstractC0091i;
import a0.InterfaceC0086d;

/* JADX INFO: loaded from: classes.dex */
final class d implements InterfaceC0086d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ a0.j f828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ e f829b;

    d(e eVar, a0.j jVar) {
        this.f829b = eVar;
        this.f828a = jVar;
    }

    @Override // a0.InterfaceC0086d
    public final void a(AbstractC0091i abstractC0091i) {
        this.f829b.f831b.remove(this.f828a);
    }
}
