package com.google.android.gms.measurement.internal;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.e2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC0306e2 extends AbstractC0301d2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f2101b;

    AbstractC0306e2(K1 k1) {
        super(k1);
        this.f2093a.i();
    }

    protected void i() {
    }

    protected abstract boolean j();

    protected final void k() {
        if (!n()) {
            throw new IllegalStateException("Not initialized");
        }
    }

    public final void l() {
        if (this.f2101b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        if (j()) {
            return;
        }
        this.f2093a.g();
        this.f2101b = true;
    }

    public final void m() {
        if (this.f2101b) {
            throw new IllegalStateException("Can't initialize twice");
        }
        i();
        this.f2093a.g();
        this.f2101b = true;
    }

    final boolean n() {
        return this.f2101b;
    }
}
