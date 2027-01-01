package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes.dex */
final class G2 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ boolean f1658i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ J2 f1659j;

    G2(J2 j2, boolean z2) {
        this.f1659j = j2;
        this.f1658i = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zO = this.f1659j.f2093a.o();
        boolean zN = this.f1659j.f2093a.n();
        this.f1659j.f2093a.k(this.f1658i);
        if (zN == this.f1658i) {
            this.f1659j.f2093a.f().v().b("Default data collection state already set to", Boolean.valueOf(this.f1658i));
        }
        if (this.f1659j.f2093a.o() == zO || this.f1659j.f2093a.o() != this.f1659j.f2093a.n()) {
            this.f1659j.f2093a.f().x().c("Default data collection is different than actual status", Boolean.valueOf(this.f1658i), Boolean.valueOf(zO));
        }
        this.f1659j.P();
    }
}
