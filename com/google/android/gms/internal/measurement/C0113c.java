package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0113c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private C0105b f1311a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private C0105b f1312b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List f1313c;

    public C0113c() {
        this.f1311a = new C0105b("", 0L, null);
        this.f1312b = new C0105b("", 0L, null);
        this.f1313c = new ArrayList();
    }

    public final C0105b a() {
        return this.f1311a;
    }

    public final C0105b b() {
        return this.f1312b;
    }

    public final List c() {
        return this.f1313c;
    }

    public final /* bridge */ /* synthetic */ Object clone() {
        C0113c c0113c = new C0113c(this.f1311a.clone());
        Iterator it = this.f1313c.iterator();
        while (it.hasNext()) {
            c0113c.f1313c.add(((C0105b) it.next()).clone());
        }
        return c0113c;
    }

    public final void d(C0105b c0105b) {
        this.f1311a = c0105b;
        this.f1312b = c0105b.clone();
        this.f1313c.clear();
    }

    public final void e(String str, long j2, Map map) {
        this.f1313c.add(new C0105b(str, j2, map));
    }

    public final void f(C0105b c0105b) {
        this.f1312b = c0105b;
    }

    public C0113c(C0105b c0105b) {
        this.f1311a = c0105b;
        this.f1312b = c0105b.clone();
        this.f1313c = new ArrayList();
    }
}
