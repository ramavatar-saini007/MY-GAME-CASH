package com.google.android.gms.measurement.internal;

import android.content.ServiceConnection;
import android.net.Uri;
import android.os.Bundle;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.u1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0384u1 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ com.google.android.gms.internal.measurement.V f2444i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ ServiceConnection f2445j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ ServiceConnectionC0389v1 f2446k;

    RunnableC0384u1(ServiceConnectionC0389v1 serviceConnectionC0389v1, com.google.android.gms.internal.measurement.V v2, ServiceConnection serviceConnection) {
        this.f2446k = serviceConnectionC0389v1;
        this.f2444i = v2;
        this.f2445j = serviceConnection;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x010d  */
    /* JADX WARN: Code duplicated, block: B:40:0x0124  */
    @Override // java.lang.Runnable
    public final void run() {
        ServiceConnectionC0389v1 serviceConnectionC0389v1 = this.f2446k;
        C0394w1 c0394w1 = serviceConnectionC0389v1.f2464b;
        String str = serviceConnectionC0389v1.f2463a;
        com.google.android.gms.internal.measurement.V v2 = this.f2444i;
        ServiceConnection serviceConnection = this.f2445j;
        c0394w1.f2473a.c().h();
        Bundle bundle = new Bundle();
        bundle.putString("package_name", str);
        Bundle bundle2 = null;
        try {
            Bundle bundleV = v2.v(bundle);
            if (bundleV == null) {
                c0394w1.f2473a.f().r().a("Install Referrer Service returned a null response");
            } else {
                bundle2 = bundleV;
            }
        } catch (Exception e2) {
            c0394w1.f2473a.f().r().b("Exception occurred while retrieving the Install Referrer", e2.getMessage());
        }
        c0394w1.f2473a.c().h();
        K1.t();
        if (bundle2 != null) {
            long j2 = bundle2.getLong("install_begin_timestamp_seconds", 0L) * 1000;
            if (j2 == 0) {
                c0394w1.f2473a.f().w().a("Service response is missing Install Referrer install timestamp");
            } else {
                String string = bundle2.getString("install_referrer");
                if (string == null || string.isEmpty()) {
                    c0394w1.f2473a.f().r().a("No referrer defined in Install Referrer response");
                } else {
                    c0394w1.f2473a.f().v().b("InstallReferrer API result", string);
                    Bundle bundleT0 = c0394w1.f2473a.N().t0(Uri.parse("?".concat(string)));
                    if (bundleT0 == null) {
                        c0394w1.f2473a.f().r().a("No campaign params defined in Install Referrer result");
                    } else {
                        String string2 = bundleT0.getString("medium");
                        if (string2 == null || "(not set)".equalsIgnoreCase(string2) || "organic".equalsIgnoreCase(string2)) {
                            if (j2 == c0394w1.f2473a.F().f2419f.a()) {
                                c0394w1.f2473a.f().v().a("Logging Install Referrer campaign from module while it may have already been logged.");
                            }
                            if (c0394w1.f2473a.o()) {
                                c0394w1.f2473a.F().f2419f.b(j2);
                                c0394w1.f2473a.f().v().b("Logging Install Referrer campaign from gmscore with ", "referrer API v2");
                                bundleT0.putString("_cis", "referrer API v2");
                                c0394w1.f2473a.I().t("auto", "_cmp", bundleT0, str);
                            }
                        } else {
                            long j3 = bundle2.getLong("referrer_click_timestamp_seconds", 0L) * 1000;
                            if (j3 == 0) {
                                c0394w1.f2473a.f().r().a("Install Referrer is missing click timestamp for ad campaign");
                            } else {
                                bundleT0.putLong("click_timestamp", j3);
                                if (j2 == c0394w1.f2473a.F().f2419f.a()) {
                                    c0394w1.f2473a.f().v().a("Logging Install Referrer campaign from module while it may have already been logged.");
                                }
                                if (c0394w1.f2473a.o()) {
                                    c0394w1.f2473a.F().f2419f.b(j2);
                                    c0394w1.f2473a.f().v().b("Logging Install Referrer campaign from gmscore with ", "referrer API v2");
                                    bundleT0.putString("_cis", "referrer API v2");
                                    c0394w1.f2473a.I().t("auto", "_cmp", bundleT0, str);
                                }
                            }
                        }
                    }
                }
            }
        }
        J.b.b().c(c0394w1.f2473a.d(), serviceConnection);
    }
}
