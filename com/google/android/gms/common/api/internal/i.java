package com.google.android.gms.common.api.internal;

/* JADX INFO: loaded from: classes.dex */
final class i implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ int f836i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ l f837j;

    i(l lVar, int i2) {
        this.f837j = lVar;
        this.f836i = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f837j.k(this.f836i);
    }
}
