package com.google.android.gms.measurement.internal;

import G.AbstractC0066n;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.Iterator;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0363q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f2349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f2350b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final String f2351c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final long f2352d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final long f2353e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final C0377t f2354f;

    C0363q(K1 k1, String str, String str2, String str3, long j2, long j3, Bundle bundle) {
        C0377t c0377t;
        AbstractC0066n.e(str2);
        AbstractC0066n.e(str3);
        this.f2349a = str2;
        this.f2350b = str3;
        this.f2351c = true == TextUtils.isEmpty(str) ? null : str;
        this.f2352d = j2;
        this.f2353e = j3;
        if (j3 != 0 && j3 > j2) {
            k1.f().w().b("Event created with reverse previous/current timestamps. appId", C0315g1.z(str2));
        }
        if (bundle == null || bundle.isEmpty()) {
            c0377t = new C0377t(new Bundle());
        } else {
            Bundle bundle2 = new Bundle(bundle);
            Iterator<String> it = bundle2.keySet().iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next == null) {
                    k1.f().r().a("Param name can't be null");
                    it.remove();
                } else {
                    Object objO = k1.N().o(next, bundle2.get(next));
                    if (objO == null) {
                        k1.f().w().b("Param value can't be null", k1.D().e(next));
                        it.remove();
                    } else {
                        k1.N().C(bundle2, next, objO);
                    }
                }
            }
            c0377t = new C0377t(bundle2);
        }
        this.f2354f = c0377t;
    }

    final C0363q a(K1 k1, long j2) {
        return new C0363q(k1, this.f2351c, this.f2349a, this.f2350b, this.f2352d, j2, this.f2354f);
    }

    public final String toString() {
        return "Event{appId='" + this.f2349a + "', name='" + this.f2350b + "', params=" + this.f2354f.toString() + "}";
    }

    private C0363q(K1 k1, String str, String str2, String str3, long j2, long j3, C0377t c0377t) {
        AbstractC0066n.e(str2);
        AbstractC0066n.e(str3);
        AbstractC0066n.i(c0377t);
        this.f2349a = str2;
        this.f2350b = str3;
        this.f2351c = true == TextUtils.isEmpty(str) ? null : str;
        this.f2352d = j2;
        this.f2353e = j3;
        if (j3 != 0 && j3 > j2) {
            k1.f().w().c("Event created with reverse previous/current timestamps. appId, name", C0315g1.z(str2), C0315g1.z(str3));
        }
        this.f2354f = c0377t;
    }
}
