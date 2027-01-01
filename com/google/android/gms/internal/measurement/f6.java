package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
public final class f6 implements InterfaceC0136e6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final V2 f1359a = new R2(J2.a("com.google.android.gms.measurement")).b().a().f("measurement.sessionid.enable_client_session_id", true);

    @Override // com.google.android.gms.internal.measurement.InterfaceC0136e6
    public final boolean a() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0136e6
    public final boolean b() {
        return ((Boolean) f1359a.b()).booleanValue();
    }
}
