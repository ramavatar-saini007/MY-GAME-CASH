package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.c5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0119c5 extends AbstractC0172k {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final B5 f1322k;

    public C0119c5(String str, B5 b5) {
        super("internal.remoteConfig");
        this.f1322k = b5;
        this.f1383j.put("getValue", new N4(this, "getValue", b5));
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0172k
    public final r a(R1 r1, List list) {
        return r.f1470a;
    }
}
