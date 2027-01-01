package com.google.android.gms.measurement.internal;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0283a implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ String f2004i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ long f2005j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ B0 f2006k;

    RunnableC0283a(B0 b1, String str, long j2) {
        this.f2006k = b1;
        this.f2004i = str;
        this.f2005j = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        B0.i(this.f2006k, this.f2004i, this.f2005j);
    }
}
