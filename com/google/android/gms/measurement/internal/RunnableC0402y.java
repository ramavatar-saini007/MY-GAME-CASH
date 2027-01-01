package com.google.android.gms.measurement.internal;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0402y implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ String f2494i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ long f2495j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ B0 f2496k;

    RunnableC0402y(B0 b1, String str, long j2) {
        this.f2496k = b1;
        this.f2494i = str;
        this.f2495j = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        B0.j(this.f2496k, this.f2494i, this.f2495j);
    }
}
