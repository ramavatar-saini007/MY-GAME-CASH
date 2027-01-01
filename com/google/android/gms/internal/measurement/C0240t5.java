package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0240t5 implements InterfaceC0233s5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final V2 f1513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final V2 f1514b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final V2 f1515c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final V2 f1516d;

    static {
        R2 r2A = new R2(J2.a("com.google.android.gms.measurement")).a();
        f1513a = r2A.f("measurement.client.consent_state_v1", true);
        f1514b = r2A.f("measurement.client.3p_consent_state_v1", true);
        f1515c = r2A.f("measurement.service.consent_state_v1_W36", true);
        f1516d = r2A.d("measurement.service.storage_consent_support_version", 203600L);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0233s5
    public final long a() {
        return ((Long) f1516d.b()).longValue();
    }
}
