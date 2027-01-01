package com.google.firebase.installations;

import a0.j;

/* JADX INFO: loaded from: classes.dex */
class e implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final i f2556a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j f2557b;

    public e(i iVar, j jVar) {
        this.f2556a = iVar;
        this.f2557b = jVar;
    }

    @Override // com.google.firebase.installations.h
    public boolean a(p0.d dVar) {
        if (!dVar.k() || this.f2556a.f(dVar)) {
            return false;
        }
        this.f2557b.c(g.a().b(dVar.b()).d(dVar.c()).c(dVar.h()).a());
        return true;
    }

    @Override // com.google.firebase.installations.h
    public boolean b(Exception exc) {
        this.f2557b.d(exc);
        return true;
    }
}
