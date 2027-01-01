package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.b6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0112b6 implements InterfaceC0104a6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final V2 f1297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final V2 f1298b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final V2 f1299c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final V2 f1300d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final V2 f1301e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final V2 f1302f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final V2 f1303g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final V2 f1304h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final V2 f1305i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final V2 f1306j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final V2 f1307k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final V2 f1308l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final V2 f1309m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final V2 f1310n;

    static {
        R2 r2A = new R2(J2.a("com.google.android.gms.measurement")).b().a();
        f1297a = r2A.f("measurement.redaction.app_instance_id", true);
        f1298b = r2A.f("measurement.redaction.client_ephemeral_aiid_generation", true);
        f1299c = r2A.f("measurement.redaction.config_redacted_fields", true);
        f1300d = r2A.f("measurement.redaction.device_info", true);
        f1301e = r2A.f("measurement.redaction.e_tag", true);
        f1302f = r2A.f("measurement.redaction.enhanced_uid", true);
        f1303g = r2A.f("measurement.redaction.populate_ephemeral_app_instance_id", true);
        f1304h = r2A.f("measurement.redaction.google_signals", true);
        f1305i = r2A.f("measurement.redaction.no_aiid_in_config_request", true);
        f1306j = r2A.f("measurement.redaction.retain_major_os_version", true);
        f1307k = r2A.f("measurement.redaction.scion_payload_generator", true);
        f1308l = r2A.f("measurement.redaction.upload_redacted_fields", true);
        f1309m = r2A.f("measurement.redaction.upload_subdomain_override", true);
        f1310n = r2A.f("measurement.redaction.user_id", true);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0104a6
    public final boolean a() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0104a6
    public final boolean b() {
        return ((Boolean) f1298b.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0104a6
    public final boolean c() {
        return ((Boolean) f1301e.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0104a6
    public final boolean d() {
        return ((Boolean) f1306j.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0104a6
    public final boolean e() {
        return ((Boolean) f1307k.b()).booleanValue();
    }
}
