package com.google.android.gms.common.api.internal;

import D.C0040d;
import G.AbstractC0066n;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C0040d[] f821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f822b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f823c;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private F.i f824a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private C0040d[] f826c;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f825b = true;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f827d = 0;

        /* synthetic */ a(F.w wVar) {
        }

        public c a() {
            AbstractC0066n.b(this.f824a != null, "execute parameter required");
            return new s(this, this.f826c, this.f825b, this.f827d);
        }

        public a b(F.i iVar) {
            this.f824a = iVar;
            return this;
        }

        public a c(boolean z2) {
            this.f825b = z2;
            return this;
        }

        public a d(C0040d... c0040dArr) {
            this.f826c = c0040dArr;
            return this;
        }
    }

    protected c(C0040d[] c0040dArr, boolean z2, int i2) {
        this.f821a = c0040dArr;
        boolean z3 = false;
        if (c0040dArr != null && z2) {
            z3 = true;
        }
        this.f822b = z3;
        this.f823c = i2;
    }

    public static a a() {
        return new a(null);
    }

    protected abstract void b(E.a.b bVar, a0.j jVar);

    public boolean c() {
        return this.f822b;
    }

    public final int d() {
        return this.f823c;
    }

    public final C0040d[] e() {
        return this.f821a;
    }
}
