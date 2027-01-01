package com.google.android.gms.measurement.internal;

import G.AbstractC0066n;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.j1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0330j1 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final InterfaceC0325i1 f2175i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f2176j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Throwable f2177k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final byte[] f2178l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final String f2179m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final Map f2180n;

    /* synthetic */ RunnableC0330j1(String str, InterfaceC0325i1 interfaceC0325i1, int i2, Throwable th, byte[] bArr, Map map, W.h hVar) {
        AbstractC0066n.i(interfaceC0325i1);
        this.f2175i = interfaceC0325i1;
        this.f2176j = i2;
        this.f2177k = th;
        this.f2178l = bArr;
        this.f2179m = str;
        this.f2180n = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f2175i.a(this.f2179m, this.f2176j, this.f2177k, this.f2178l, this.f2180n);
    }
}
