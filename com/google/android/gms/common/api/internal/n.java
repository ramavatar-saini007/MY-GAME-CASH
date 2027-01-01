package com.google.android.gms.common.api.internal;

import D.C0038b;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
final class n implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ C0038b f855i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ o f856j;

    n(o oVar, C0038b c0038b) {
        this.f856j = oVar;
        this.f855i = c0038b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o oVar = this.f856j;
        l lVar = (l) oVar.f862f.f815l.get(oVar.f858b);
        if (lVar == null) {
            return;
        }
        if (!this.f855i.k()) {
            lVar.G(this.f855i, null);
            return;
        }
        this.f856j.f861e = true;
        if (this.f856j.f857a.l()) {
            this.f856j.h();
            return;
        }
        try {
            o oVar2 = this.f856j;
            oVar2.f857a.o(null, oVar2.f857a.g());
        } catch (SecurityException e2) {
            Log.e("GoogleApiManager", "Failed to get service from broker. ", e2);
            this.f856j.f857a.k("Failed to get service from broker.");
            lVar.G(new C0038b(10), null);
        }
    }
}
