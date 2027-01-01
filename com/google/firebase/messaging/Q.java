package com.google.firebase.messaging;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class Q extends H.a {
    public static final Parcelable.Creator<Q> CREATOR = new S();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    Bundle f2608i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Map f2609j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private b f2610k;

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f2611a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f2612b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String[] f2613c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final String f2614d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final String f2615e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final String[] f2616f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final String f2617g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final String f2618h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private final String f2619i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final String f2620j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final String f2621k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private final String f2622l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private final String f2623m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private final Uri f2624n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private final String f2625o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private final Integer f2626p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private final Integer f2627q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private final Integer f2628r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private final int[] f2629s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private final Long f2630t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private final boolean f2631u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private final boolean f2632v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        private final boolean f2633w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        private final boolean f2634x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        private final boolean f2635y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        private final long[] f2636z;

        private static String[] b(J j2, String str) {
            Object[] objArrG = j2.g(str);
            if (objArrG == null) {
                return null;
            }
            String[] strArr = new String[objArrG.length];
            for (int i2 = 0; i2 < objArrG.length; i2++) {
                strArr[i2] = String.valueOf(objArrG[i2]);
            }
            return strArr;
        }

        public String a() {
            return this.f2614d;
        }

        public String c() {
            return this.f2611a;
        }

        private b(J j2) {
            this.f2611a = j2.p("gcm.n.title");
            this.f2612b = j2.h("gcm.n.title");
            this.f2613c = b(j2, "gcm.n.title");
            this.f2614d = j2.p("gcm.n.body");
            this.f2615e = j2.h("gcm.n.body");
            this.f2616f = b(j2, "gcm.n.body");
            this.f2617g = j2.p("gcm.n.icon");
            this.f2619i = j2.o();
            this.f2620j = j2.p("gcm.n.tag");
            this.f2621k = j2.p("gcm.n.color");
            this.f2622l = j2.p("gcm.n.click_action");
            this.f2623m = j2.p("gcm.n.android_channel_id");
            this.f2624n = j2.f();
            this.f2618h = j2.p("gcm.n.image");
            this.f2625o = j2.p("gcm.n.ticker");
            this.f2626p = j2.b("gcm.n.notification_priority");
            this.f2627q = j2.b("gcm.n.visibility");
            this.f2628r = j2.b("gcm.n.notification_count");
            this.f2631u = j2.a("gcm.n.sticky");
            this.f2632v = j2.a("gcm.n.local_only");
            this.f2633w = j2.a("gcm.n.default_sound");
            this.f2634x = j2.a("gcm.n.default_vibrate_timings");
            this.f2635y = j2.a("gcm.n.default_light_settings");
            this.f2630t = j2.j("gcm.n.event_time");
            this.f2629s = j2.e();
            this.f2636z = j2.q();
        }
    }

    public Q(Bundle bundle) {
        this.f2608i = bundle;
    }

    public Map d() {
        if (this.f2609j == null) {
            this.f2609j = AbstractC0416e.a.a(this.f2608i);
        }
        return this.f2609j;
    }

    public String g() {
        return this.f2608i.getString("from");
    }

    public b h() {
        if (this.f2610k == null && J.t(this.f2608i)) {
            this.f2610k = new b(new J(this.f2608i));
        }
        return this.f2610k;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        S.c(this, parcel, i2);
    }
}
