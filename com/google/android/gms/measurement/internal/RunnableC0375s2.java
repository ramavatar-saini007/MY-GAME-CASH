package com.google.android.gms.measurement.internal;

import G.AbstractC0066n;
import android.os.Bundle;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.s2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0375s2 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ Bundle f2405i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ J2 f2406j;

    RunnableC0375s2(J2 j2, Bundle bundle) {
        this.f2406j = j2;
        this.f2405i = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        J2 j2 = this.f2406j;
        Bundle bundle = this.f2405i;
        j2.h();
        j2.i();
        AbstractC0066n.i(bundle);
        String string = bundle.getString("name");
        String string2 = bundle.getString("origin");
        AbstractC0066n.e(string);
        AbstractC0066n.e(string2);
        AbstractC0066n.i(bundle.get("value"));
        if (!j2.f2093a.o()) {
            j2.f2093a.f().v().a("Conditional property not set since app measurement is disabled");
            return;
        }
        e4 e4Var = new e4(string, bundle.getLong("triggered_timestamp"), bundle.get("value"), string2);
        try {
            C0387v c0387vW0 = j2.f2093a.N().w0(bundle.getString("app_id"), bundle.getString("triggered_event_name"), bundle.getBundle("triggered_event_params"), string2, 0L, true, true);
            j2.f2093a.L().s(new C0298d(bundle.getString("app_id"), string2, e4Var, bundle.getLong("creation_timestamp"), false, bundle.getString("trigger_event_name"), j2.f2093a.N().w0(bundle.getString("app_id"), bundle.getString("timed_out_event_name"), bundle.getBundle("timed_out_event_params"), string2, 0L, true, true), bundle.getLong("trigger_timeout"), c0387vW0, bundle.getLong("time_to_live"), j2.f2093a.N().w0(bundle.getString("app_id"), bundle.getString("expired_event_name"), bundle.getBundle("expired_event_params"), string2, 0L, true, true)));
        } catch (IllegalArgumentException unused) {
        }
    }
}
