package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
final class G implements I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final R1 f977a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f978b;

    public G(R1 r1, String str) {
        this.f977a = r1;
        this.f978b = str;
    }

    @Override // com.google.android.gms.internal.measurement.I
    public final R1 a(r rVar) {
        R1 r1A = this.f977a.a();
        r1A.f(this.f978b, rVar);
        return r1A;
    }
}
