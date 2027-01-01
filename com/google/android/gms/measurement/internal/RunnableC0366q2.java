package com.google.android.gms.measurement.internal;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.q2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0366q2 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ String f2361i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ String f2362j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ Object f2363k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final /* synthetic */ long f2364l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ J2 f2365m;

    RunnableC0366q2(J2 j2, String str, String str2, Object obj, long j3) {
        this.f2365m = j2;
        this.f2361i = str;
        this.f2362j = str2;
        this.f2363k = obj;
        this.f2364l = j3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f2365m.M(this.f2361i, this.f2362j, this.f2363k, this.f2364l);
    }
}
