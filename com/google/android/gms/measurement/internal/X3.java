package com.google.android.gms.measurement.internal;

import G.AbstractC0066n;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
final class X3 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ String f1980i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ String f1981j = "_err";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ Bundle f1982k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final /* synthetic */ Y3 f1983l;

    X3(Y3 y3, String str, String str2, Bundle bundle) {
        this.f1983l = y3;
        this.f1980i = str;
        this.f1982k = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f1983l.f1993a.k((C0387v) AbstractC0066n.i(this.f1983l.f1993a.h0().w0(this.f1980i, this.f1981j, this.f1982k, "auto", this.f1983l.f1993a.a().a(), false, true)), this.f1980i);
    }
}
