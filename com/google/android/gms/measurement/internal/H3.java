package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class H3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private G3 f1674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ M3 f1675b;

    H3(M3 m3) {
        this.f1675b = m3;
    }

    final void a(long j2) {
        this.f1674a = new G3(this, this.f1675b.f2093a.a().a(), j2);
        this.f1675b.f1775c.postDelayed(this.f1674a, 2000L);
    }

    final void b() {
        this.f1675b.h();
        G3 g3 = this.f1674a;
        if (g3 != null) {
            this.f1675b.f1775c.removeCallbacks(g3);
        }
        this.f1675b.f2093a.F().f2431r.a(false);
    }
}
