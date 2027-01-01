package com.google.android.gms.measurement.internal;

import G.AbstractC0066n;
import android.content.SharedPreferences;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.q1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0365q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2356a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f2357b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f2358c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f2359d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ C0379t1 f2360e;

    public C0365q1(C0379t1 c0379t1, String str, long j2) {
        this.f2360e = c0379t1;
        AbstractC0066n.e(str);
        this.f2356a = str;
        this.f2357b = j2;
    }

    public final long a() {
        if (!this.f2358c) {
            this.f2358c = true;
            this.f2359d = this.f2360e.o().getLong(this.f2356a, this.f2357b);
        }
        return this.f2359d;
    }

    public final void b(long j2) {
        SharedPreferences.Editor editorEdit = this.f2360e.o().edit();
        editorEdit.putLong(this.f2356a, j2);
        editorEdit.apply();
        this.f2359d = j2;
    }
}
