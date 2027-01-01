package com.google.firebase.installations;

import a0.j;

/* JADX INFO: loaded from: classes.dex */
class f implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final j f2558a;

    public f(j jVar) {
        this.f2558a = jVar;
    }

    @Override // com.google.firebase.installations.h
    public boolean a(p0.d dVar) {
        if (!dVar.l() && !dVar.k() && !dVar.i()) {
            return false;
        }
        this.f2558a.e(dVar.d());
        return true;
    }

    @Override // com.google.firebase.installations.h
    public boolean b(Exception exc) {
        return false;
    }
}
