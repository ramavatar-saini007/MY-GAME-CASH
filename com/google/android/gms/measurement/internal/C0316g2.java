package com.google.android.gms.measurement.internal;

import android.util.Log;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.g2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0316g2 implements W.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ K1 f2129a;

    C0316g2(C0321h2 c0321h2, K1 k1) {
        this.f2129a = k1;
    }

    @Override // W.g
    public final boolean a() {
        return this.f2129a.q() && Log.isLoggable(this.f2129a.f().C(), 3);
    }
}
