package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.q5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0220q5 implements InterfaceC0213p5 {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final V2 f1431A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final V2 f1432B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final V2 f1433C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final V2 f1434D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final V2 f1435E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final V2 f1436F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final V2 f1437G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final V2 f1438H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final V2 f1439I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final V2 f1440J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final V2 f1441K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final V2 f1442L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final V2 f1443M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final V2 f1444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final V2 f1445b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final V2 f1446c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final V2 f1447d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final V2 f1448e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final V2 f1449f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final V2 f1450g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final V2 f1451h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final V2 f1452i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final V2 f1453j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final V2 f1454k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final V2 f1455l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final V2 f1456m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final V2 f1457n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final V2 f1458o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final V2 f1459p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final V2 f1460q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final V2 f1461r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final V2 f1462s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final V2 f1463t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final V2 f1464u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final V2 f1465v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final V2 f1466w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final V2 f1467x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final V2 f1468y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final V2 f1469z;

    static {
        R2 r2A = new R2(J2.a("com.google.android.gms.measurement")).a();
        f1444a = r2A.d("measurement.ad_id_cache_time", 10000L);
        f1445b = r2A.d("measurement.max_bundles_per_iteration", 100L);
        f1446c = r2A.d("measurement.config.cache_time", 86400000L);
        f1447d = r2A.e("measurement.log_tag", "FA");
        f1448e = r2A.e("measurement.config.url_authority", "app-measurement.com");
        f1449f = r2A.e("measurement.config.url_scheme", "https");
        f1450g = r2A.d("measurement.upload.debug_upload_interval", 1000L);
        f1451h = r2A.d("measurement.lifetimevalue.max_currency_tracked", 4L);
        f1452i = r2A.d("measurement.store.max_stored_events_per_app", 100000L);
        f1453j = r2A.d("measurement.experiment.max_ids", 50L);
        f1454k = r2A.d("measurement.audience.filter_result_max_count", 200L);
        f1455l = r2A.d("measurement.alarm_manager.minimum_interval", 60000L);
        f1456m = r2A.d("measurement.upload.minimum_delay", 500L);
        f1457n = r2A.d("measurement.monitoring.sample_period_millis", 86400000L);
        f1458o = r2A.d("measurement.upload.realtime_upload_interval", 10000L);
        f1459p = r2A.d("measurement.upload.refresh_blacklisted_config_interval", 604800000L);
        f1460q = r2A.d("measurement.config.cache_time.service", 3600000L);
        f1461r = r2A.d("measurement.service_client.idle_disconnect_millis", 5000L);
        f1462s = r2A.e("measurement.log_tag.service", "FA-SVC");
        f1463t = r2A.d("measurement.upload.stale_data_deletion_interval", 86400000L);
        f1464u = r2A.d("measurement.sdk.attribution.cache.ttl", 604800000L);
        f1465v = r2A.d("measurement.redaction.app_instance_id.ttl", 7200000L);
        f1466w = r2A.d("measurement.upload.backoff_period", 43200000L);
        f1467x = r2A.d("measurement.upload.initial_upload_delay_time", 15000L);
        f1468y = r2A.d("measurement.upload.interval", 3600000L);
        f1469z = r2A.d("measurement.upload.max_bundle_size", 65536L);
        f1431A = r2A.d("measurement.upload.max_bundles", 100L);
        f1432B = r2A.d("measurement.upload.max_conversions_per_day", 500L);
        f1433C = r2A.d("measurement.upload.max_error_events_per_day", 1000L);
        f1434D = r2A.d("measurement.upload.max_events_per_bundle", 1000L);
        f1435E = r2A.d("measurement.upload.max_events_per_day", 100000L);
        f1436F = r2A.d("measurement.upload.max_public_events_per_day", 50000L);
        f1437G = r2A.d("measurement.upload.max_queue_time", 2419200000L);
        f1438H = r2A.d("measurement.upload.max_realtime_events_per_day", 10L);
        f1439I = r2A.d("measurement.upload.max_batch_size", 65536L);
        f1440J = r2A.d("measurement.upload.retry_count", 6L);
        f1441K = r2A.d("measurement.upload.retry_time", 1800000L);
        f1442L = r2A.e("measurement.upload.url", "https://app-measurement.com/a");
        f1443M = r2A.d("measurement.upload.window_interval", 3600000L);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0213p5
    public final String A() {
        return (String) f1449f.b();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0213p5
    public final long B() {
        return ((Long) f1459p.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0213p5
    public final long C() {
        return ((Long) f1431A.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0213p5
    public final long D() {
        return ((Long) f1440J.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0213p5
    public final long E() {
        return ((Long) f1433C.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0213p5
    public final long F() {
        return ((Long) f1443M.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0213p5
    public final long G() {
        return ((Long) f1436F.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0213p5
    public final long H() {
        return ((Long) f1466w.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0213p5
    public final long I() {
        return ((Long) f1438H.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0213p5
    public final long J() {
        return ((Long) f1468y.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0213p5
    public final long a() {
        return ((Long) f1444a.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0213p5
    public final long b() {
        return ((Long) f1445b.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0213p5
    public final long c() {
        return ((Long) f1446c.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0213p5
    public final long d() {
        return ((Long) f1450g.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0213p5
    public final long e() {
        return ((Long) f1451h.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0213p5
    public final long f() {
        return ((Long) f1454k.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0213p5
    public final long g() {
        return ((Long) f1455l.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0213p5
    public final long h() {
        return ((Long) f1458o.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0213p5
    public final long i() {
        return ((Long) f1456m.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0213p5
    public final long j() {
        return ((Long) f1457n.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0213p5
    public final long k() {
        return ((Long) f1453j.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0213p5
    public final long l() {
        return ((Long) f1461r.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0213p5
    public final long m() {
        return ((Long) f1464u.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0213p5
    public final String n() {
        return (String) f1442L.b();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0213p5
    public final long o() {
        return ((Long) f1432B.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0213p5
    public final long p() {
        return ((Long) f1441K.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0213p5
    public final long q() {
        return ((Long) f1452i.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0213p5
    public final long r() {
        return ((Long) f1434D.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0213p5
    public final String s() {
        return (String) f1448e.b();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0213p5
    public final long t() {
        return ((Long) f1437G.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0213p5
    public final long u() {
        return ((Long) f1467x.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0213p5
    public final long v() {
        return ((Long) f1469z.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0213p5
    public final long w() {
        return ((Long) f1439I.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0213p5
    public final long x() {
        return ((Long) f1463t.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0213p5
    public final long y() {
        return ((Long) f1465v.b()).longValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0213p5
    public final long z() {
        return ((Long) f1435E.b()).longValue();
    }
}
