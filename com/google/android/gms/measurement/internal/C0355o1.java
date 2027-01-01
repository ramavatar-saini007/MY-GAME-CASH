package com.google.android.gms.measurement.internal;

import G.AbstractC0066n;
import android.content.SharedPreferences;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.o1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0355o1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f2289b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f2290c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f2291d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ C0379t1 f2292e;

    public C0355o1(C0379t1 c0379t1, String str, boolean z2) {
        this.f2292e = c0379t1;
        AbstractC0066n.e(str);
        this.f2288a = str;
        this.f2289b = z2;
    }

    public final void a(boolean z2) {
        SharedPreferences.Editor editorEdit = this.f2292e.o().edit();
        editorEdit.putBoolean(this.f2288a, z2);
        editorEdit.apply();
        this.f2291d = z2;
    }

    public final boolean b() {
        if (!this.f2290c) {
            this.f2290c = true;
            this.f2291d = this.f2292e.o().getBoolean(this.f2288a, this.f2289b);
        }
        return this.f2291d;
    }
}
