package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
final class H implements I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final R1 f986a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f987b;

    public H(R1 r1, String str) {
        this.f986a = r1;
        this.f987b = str;
    }

    @Override // com.google.android.gms.internal.measurement.I
    public final R1 a(r rVar) {
        R1 r1A = this.f986a.a();
        r1A.e(this.f987b, rVar);
        return r1A;
    }
}
