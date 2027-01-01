package com.google.android.gms.measurement.internal;

import android.os.Bundle;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.h1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0320h1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2144b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f2145c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bundle f2146d;

    public C0320h1(String str, String str2, Bundle bundle, long j2) {
        this.f2143a = str;
        this.f2144b = str2;
        this.f2146d = bundle;
        this.f2145c = j2;
    }

    public static C0320h1 b(C0387v c0387v) {
        return new C0320h1(c0387v.f2458i, c0387v.f2460k, c0387v.f2459j.h(), c0387v.f2461l);
    }

    public final C0387v a() {
        return new C0387v(this.f2143a, new C0377t(new Bundle(this.f2146d)), this.f2144b, this.f2145c);
    }

    public final String toString() {
        return "origin=" + this.f2144b + ",name=" + this.f2143a + ",params=" + this.f2146d.toString();
    }
}
