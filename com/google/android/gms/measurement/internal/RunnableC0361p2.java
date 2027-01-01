package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.p2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0361p2 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ String f2334i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ String f2335j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ long f2336k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final /* synthetic */ Bundle f2337l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ boolean f2338m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final /* synthetic */ boolean f2339n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final /* synthetic */ boolean f2340o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final /* synthetic */ String f2341p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ J2 f2342q;

    RunnableC0361p2(J2 j2, String str, String str2, long j3, Bundle bundle, boolean z2, boolean z3, boolean z4, String str3) {
        this.f2342q = j2;
        this.f2334i = str;
        this.f2335j = str2;
        this.f2336k = j3;
        this.f2337l = bundle;
        this.f2338m = z2;
        this.f2339n = z3;
        this.f2340o = z4;
        this.f2341p = str3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f2342q.w(this.f2334i, this.f2335j, this.f2336k, this.f2337l, this.f2338m, this.f2339n, this.f2340o, this.f2341p);
    }
}
