package com.google.android.gms.common.api.internal;

/* JADX INFO: loaded from: classes.dex */
final class j implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ k f838i;

    j(k kVar) {
        this.f838i = kVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l lVar = this.f838i.f839a;
        lVar.f841b.k(lVar.f841b.getClass().getName().concat(" disconnecting because it was signed out."));
    }
}
