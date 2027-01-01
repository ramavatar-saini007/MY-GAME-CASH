package com.google.android.gms.measurement.internal;

import G.AbstractC0066n;
import W.C0079b;
import android.content.SharedPreferences;
import android.util.Pair;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.t1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0379t1 extends AbstractC0306e2 {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    static final Pair f2415y = new Pair("", 0L);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SharedPreferences f2416c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C0369r1 f2417d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0365q1 f2418e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0365q1 f2419f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C0374s1 f2420g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String f2421h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f2422i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f2423j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C0365q1 f2424k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C0355o1 f2425l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C0374s1 f2426m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final C0355o1 f2427n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C0365q1 f2428o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final C0365q1 f2429p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f2430q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final C0355o1 f2431r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final C0355o1 f2432s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final C0365q1 f2433t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final C0374s1 f2434u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final C0374s1 f2435v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final C0365q1 f2436w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final C0360p1 f2437x;

    C0379t1(K1 k1) {
        super(k1);
        this.f2424k = new C0365q1(this, "session_timeout", 1800000L);
        this.f2425l = new C0355o1(this, "start_new_session", true);
        this.f2428o = new C0365q1(this, "last_pause_time", 0L);
        this.f2429p = new C0365q1(this, "session_id", 0L);
        this.f2426m = new C0374s1(this, "non_personalized_ads", null);
        this.f2427n = new C0355o1(this, "allow_remote_dynamite", false);
        this.f2418e = new C0365q1(this, "first_open_time", 0L);
        this.f2419f = new C0365q1(this, "app_install_time", 0L);
        this.f2420g = new C0374s1(this, "app_instance_id", null);
        this.f2431r = new C0355o1(this, "app_backgrounded", false);
        this.f2432s = new C0355o1(this, "deep_link_retrieval_complete", false);
        this.f2433t = new C0365q1(this, "deep_link_retrieval_attempts", 0L);
        this.f2434u = new C0374s1(this, "firebase_feature_rollouts", null);
        this.f2435v = new C0374s1(this, "deferred_attribution_cache", null);
        this.f2436w = new C0365q1(this, "deferred_attribution_cache_timestamp", 0L);
        this.f2437x = new C0360p1(this, "default_event_parameters", null);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC0306e2
    protected final void i() {
        SharedPreferences sharedPreferences = this.f2093a.d().getSharedPreferences("com.google.android.gms.measurement.prefs", 0);
        this.f2416c = sharedPreferences;
        boolean z2 = sharedPreferences.getBoolean("has_been_opened", false);
        this.f2430q = z2;
        if (!z2) {
            SharedPreferences.Editor editorEdit = this.f2416c.edit();
            editorEdit.putBoolean("has_been_opened", true);
            editorEdit.apply();
        }
        this.f2093a.z();
        this.f2417d = new C0369r1(this, "health_monitor", Math.max(0L, ((Long) V0.f1891d.a(null)).longValue()), null);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC0306e2
    protected final boolean j() {
        return true;
    }

    protected final SharedPreferences o() {
        h();
        k();
        AbstractC0066n.i(this.f2416c);
        return this.f2416c;
    }

    final Pair p(String str) {
        h();
        long jB = this.f2093a.a().b();
        String str2 = this.f2421h;
        if (str2 != null && jB < this.f2423j) {
            return new Pair(str2, Boolean.valueOf(this.f2422i));
        }
        this.f2423j = jB + this.f2093a.z().r(str, V0.f1889c);
        p025z.a.b(true);
        try {
            p025z.a.C0032a c0032aA = p025z.a.a(this.f2093a.d());
            this.f2421h = "";
            String strA = c0032aA.a();
            if (strA != null) {
                this.f2421h = strA;
            }
            this.f2422i = c0032aA.b();
        } catch (Exception e2) {
            this.f2093a.f().q().b("Unable to get advertising id", e2);
            this.f2421h = "";
        }
        p025z.a.b(false);
        return new Pair(this.f2421h, Boolean.valueOf(this.f2422i));
    }

    final C0079b q() {
        h();
        return C0079b.b(o().getString("consent_settings", "G1"));
    }

    final Boolean r() {
        h();
        if (o().contains("measurement_enabled")) {
            return Boolean.valueOf(o().getBoolean("measurement_enabled", true));
        }
        return null;
    }

    final void s(Boolean bool) {
        h();
        SharedPreferences.Editor editorEdit = o().edit();
        if (bool != null) {
            editorEdit.putBoolean("measurement_enabled", bool.booleanValue());
        } else {
            editorEdit.remove("measurement_enabled");
        }
        editorEdit.apply();
    }

    final void t(boolean z2) {
        h();
        this.f2093a.f().v().b("App measurement setting deferred collection", Boolean.valueOf(z2));
        SharedPreferences.Editor editorEdit = o().edit();
        editorEdit.putBoolean("deferred_analytics_collection", z2);
        editorEdit.apply();
    }

    final boolean u() {
        SharedPreferences sharedPreferences = this.f2416c;
        if (sharedPreferences == null) {
            return false;
        }
        return sharedPreferences.contains("deferred_analytics_collection");
    }

    final boolean v(long j2) {
        return j2 - this.f2424k.a() > this.f2428o.a();
    }

    final boolean w(int i2) {
        return C0079b.j(i2, o().getInt("consent_source", 100));
    }
}
