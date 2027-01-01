package com.google.android.gms.measurement.internal;

import G.AbstractC0066n;
import android.content.SharedPreferences;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.s1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0374s1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f2402b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f2403c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ C0379t1 f2404d;

    public C0374s1(C0379t1 c0379t1, String str, String str2) {
        this.f2404d = c0379t1;
        AbstractC0066n.e(str);
        this.f2401a = str;
    }

    public final String a() {
        if (!this.f2402b) {
            this.f2402b = true;
            this.f2403c = this.f2404d.o().getString(this.f2401a, null);
        }
        return this.f2403c;
    }

    public final void b(String str) {
        SharedPreferences.Editor editorEdit = this.f2404d.o().edit();
        editorEdit.putString(this.f2401a, str);
        editorEdit.apply();
        this.f2403c = str;
    }
}
