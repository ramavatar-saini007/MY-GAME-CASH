package com.google.android.gms.common.api.internal;

import D.C0040d;
import G.AbstractC0065m;

/* JADX INFO: loaded from: classes.dex */
final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final F.b f853a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final C0040d f854b;

    /* synthetic */ m(F.b bVar, C0040d c0040d, F.m mVar) {
        this.f853a = bVar;
        this.f854b = c0040d;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof m)) {
            m mVar = (m) obj;
            if (AbstractC0065m.a(this.f853a, mVar.f853a) && AbstractC0065m.a(this.f854b, mVar.f854b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return AbstractC0065m.b(this.f853a, this.f854b);
    }

    public final String toString() {
        return AbstractC0065m.c(this).a("key", this.f853a).a("feature", this.f854b).toString();
    }
}
