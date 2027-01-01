package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
final class J implements I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final R1 f1004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f1005b;

    public J(R1 r1, String str) {
        this.f1004a = r1;
        this.f1005b = str;
    }

    @Override // com.google.android.gms.internal.measurement.I
    public final R1 a(r rVar) {
        this.f1004a.e(this.f1005b, rVar);
        return this.f1004a;
    }
}
