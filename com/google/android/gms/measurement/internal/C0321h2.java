package com.google.android.gms.measurement.internal;

import G.AbstractC0066n;
import android.content.Context;
import android.os.Bundle;
import com.google.android.gms.internal.measurement.C0215q0;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.h2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0321h2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Context f2147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f2148b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    String f2149c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    String f2150d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Boolean f2151e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    long f2152f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    C0215q0 f2153g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f2154h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final Long f2155i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    String f2156j;

    public C0321h2(Context context, C0215q0 c0215q0, Long l2) {
        this.f2154h = true;
        AbstractC0066n.i(context);
        Context applicationContext = context.getApplicationContext();
        AbstractC0066n.i(applicationContext);
        this.f2147a = applicationContext;
        this.f2155i = l2;
        if (c0215q0 != null) {
            this.f2153g = c0215q0;
            this.f2148b = c0215q0.f1424n;
            this.f2149c = c0215q0.f1423m;
            this.f2150d = c0215q0.f1422l;
            this.f2154h = c0215q0.f1421k;
            this.f2152f = c0215q0.f1420j;
            this.f2156j = c0215q0.f1426p;
            Bundle bundle = c0215q0.f1425o;
            if (bundle != null) {
                this.f2151e = Boolean.valueOf(bundle.getBoolean("dataCollectionDefaultEnabled", true));
            }
        }
    }
}
