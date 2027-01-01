package com.google.android.gms.measurement.internal;

import W.EnumC0078a;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.C0128d6;
import com.google.android.gms.internal.measurement.InterfaceC0180l0;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.x2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0400x2 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ InterfaceC0180l0 f2489i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ J2 f2490j;

    RunnableC0400x2(J2 j2, InterfaceC0180l0 interfaceC0180l0) {
        this.f2490j = j2;
        this.f2489i = interfaceC0180l0;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0089  */
    /* JADX WARN: Code duplicated, block: B:23:0x009b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    public final void run() {
        Long lValueOf;
        M3 m3M = this.f2490j.f2093a.M();
        C0128d6.c();
        if (!m3M.f2093a.z().B(null, V0.f1930w0)) {
            m3M.f2093a.f().x().a("getSessionId has been disabled.");
        } else {
            if (m3M.f2093a.F().q().i(EnumC0078a.ANALYTICS_STORAGE)) {
                if (!m3M.f2093a.F().v(m3M.f2093a.a().a()) && m3M.f2093a.F().f2429p.a() != 0) {
                    lValueOf = Long.valueOf(m3M.f2093a.F().f2429p.a());
                }
                if (lValueOf != null) {
                    this.f2490j.f2093a.N().I(this.f2489i, lValueOf.longValue());
                }
                try {
                    this.f2489i.p(null);
                } catch (RemoteException e2) {
                    this.f2490j.f2093a.f().r().b("getSessionId failed with exception", e2);
                    return;
                }
            }
            m3M.f2093a.f().x().a("Analytics storage consent denied; will not get session id");
        }
        lValueOf = null;
        if (lValueOf != null) {
            this.f2490j.f2093a.N().I(this.f2489i, lValueOf.longValue());
        } else {
            this.f2489i.p(null);
        }
    }
}
