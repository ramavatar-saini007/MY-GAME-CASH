package com.google.android.gms.measurement.internal;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.b2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0291b2 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ String f2028i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ String f2029j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ String f2030k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final /* synthetic */ long f2031l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ BinderC0296c2 f2032m;

    RunnableC0291b2(BinderC0296c2 binderC0296c2, String str, String str2, String str3, long j2) {
        this.f2032m = binderC0296c2;
        this.f2028i = str;
        this.f2029j = str2;
        this.f2030k = str3;
        this.f2031l = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.f2028i;
        if (str == null) {
            this.f2032m.f2069a.w(this.f2029j, null);
        } else {
            this.f2032m.f2069a.w(this.f2029j, new P2(this.f2030k, str, this.f2031l));
        }
    }
}
