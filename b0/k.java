package b0;

import G.AbstractC0065m;
import G.AbstractC0066n;
import G.C0069q;
import K.m;
import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f654a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f655b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f656c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f657d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f658e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f659f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f660g;

    private k(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        AbstractC0066n.m(!m.a(str), "ApplicationId must be set.");
        this.f655b = str;
        this.f654a = str2;
        this.f656c = str3;
        this.f657d = str4;
        this.f658e = str5;
        this.f659f = str6;
        this.f660g = str7;
    }

    public static k a(Context context) {
        C0069q c0069q = new C0069q(context);
        String strA = c0069q.a("google_app_id");
        if (TextUtils.isEmpty(strA)) {
            return null;
        }
        return new k(strA, c0069q.a("google_api_key"), c0069q.a("firebase_database_url"), c0069q.a("ga_trackingId"), c0069q.a("gcm_defaultSenderId"), c0069q.a("google_storage_bucket"), c0069q.a("project_id"));
    }

    public String b() {
        return this.f654a;
    }

    public String c() {
        return this.f655b;
    }

    public String d() {
        return this.f658e;
    }

    public String e() {
        return this.f660g;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return AbstractC0065m.a(this.f655b, kVar.f655b) && AbstractC0065m.a(this.f654a, kVar.f654a) && AbstractC0065m.a(this.f656c, kVar.f656c) && AbstractC0065m.a(this.f657d, kVar.f657d) && AbstractC0065m.a(this.f658e, kVar.f658e) && AbstractC0065m.a(this.f659f, kVar.f659f) && AbstractC0065m.a(this.f660g, kVar.f660g);
    }

    public int hashCode() {
        return AbstractC0065m.b(this.f655b, this.f654a, this.f656c, this.f657d, this.f658e, this.f659f, this.f660g);
    }

    public String toString() {
        return AbstractC0065m.c(this).a("applicationId", this.f655b).a("apiKey", this.f654a).a("databaseUrl", this.f656c).a("gcmSenderId", this.f658e).a("storageBucket", this.f659f).a("projectId", this.f660g).toString();
    }
}
