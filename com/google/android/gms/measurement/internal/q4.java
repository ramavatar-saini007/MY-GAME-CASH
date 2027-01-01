package com.google.android.gms.measurement.internal;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;

/* JADX INFO: loaded from: classes.dex */
public final class q4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final K1 f2368a;

    public q4(K1 k1) {
        this.f2368a = k1;
    }

    final void a(String str, Bundle bundle) {
        String string;
        this.f2368a.c().h();
        if (this.f2368a.o()) {
            return;
        }
        if (bundle.isEmpty()) {
            string = null;
        } else {
            if (true == str.isEmpty()) {
                str = "auto";
            }
            Uri.Builder builder = new Uri.Builder();
            builder.path(str);
            for (String str2 : bundle.keySet()) {
                builder.appendQueryParameter(str2, bundle.getString(str2));
            }
            string = builder.build().toString();
        }
        if (TextUtils.isEmpty(string)) {
            return;
        }
        this.f2368a.F().f2435v.b(string);
        this.f2368a.F().f2436w.b(this.f2368a.a().a());
    }

    final void b() {
        this.f2368a.c().h();
        if (d()) {
            if (e()) {
                this.f2368a.F().f2435v.b(null);
                Bundle bundle = new Bundle();
                bundle.putString("source", "(not set)");
                bundle.putString("medium", "(not set)");
                bundle.putString("_cis", "intent");
                bundle.putLong("_cc", 1L);
                this.f2368a.I().u("auto", "_cmpx", bundle);
            } else {
                String strA = this.f2368a.F().f2435v.a();
                if (TextUtils.isEmpty(strA)) {
                    this.f2368a.f().t().a("Cache still valid but referrer not found");
                } else {
                    long jA = ((this.f2368a.F().f2436w.a() / 3600000) - 1) * 3600000;
                    Uri uri = Uri.parse(strA);
                    Bundle bundle2 = new Bundle();
                    Pair pair = new Pair(uri.getPath(), bundle2);
                    for (String str : uri.getQueryParameterNames()) {
                        bundle2.putString(str, uri.getQueryParameter(str));
                    }
                    ((Bundle) pair.second).putLong("_cc", jA);
                    Object obj = pair.first;
                    this.f2368a.I().u(obj == null ? "app" : (String) obj, "_cmp", (Bundle) pair.second);
                }
                this.f2368a.F().f2435v.b(null);
            }
            this.f2368a.F().f2436w.b(0L);
        }
    }

    final void c() {
        if (d() && e()) {
            this.f2368a.F().f2435v.b(null);
        }
    }

    final boolean d() {
        return this.f2368a.F().f2436w.a() > 0;
    }

    final boolean e() {
        return d() && this.f2368a.a().a() - this.f2368a.F().f2436w.a() > this.f2368a.z().r(null, V0.f1877S);
    }
}
