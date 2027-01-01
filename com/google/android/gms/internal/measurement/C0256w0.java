package com.google.android.gms.internal.measurement;

import G.AbstractC0066n;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.w0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0256w0 extends L0 {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ String f1538m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final /* synthetic */ String f1539n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final /* synthetic */ Context f1540o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final /* synthetic */ Bundle f1541p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final /* synthetic */ V0 f1542q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C0256w0(V0 v1, String str, String str2, Context context, Bundle bundle) {
        super(v1, true);
        this.f1542q = v1;
        this.f1538m = str;
        this.f1539n = str2;
        this.f1540o = context;
        this.f1541p = bundle;
    }

    @Override // com.google.android.gms.internal.measurement.L0
    public final void a() {
        String str;
        String str2;
        String str3;
        try {
            if (this.f1542q.k(this.f1538m, this.f1539n)) {
                str3 = this.f1539n;
                str2 = this.f1538m;
                str = this.f1542q.f1242a;
            } else {
                str = null;
                str2 = null;
                str3 = null;
            }
            AbstractC0066n.i(this.f1540o);
            V0 v1 = this.f1542q;
            v1.f1250i = v1.p(this.f1540o, true);
            if (this.f1542q.f1250i == null) {
                Log.w(this.f1542q.f1242a, "Failed to connect to measurement client.");
                return;
            }
            int iA = DynamiteModule.a(this.f1540o, ModuleDescriptor.MODULE_ID);
            int iB = DynamiteModule.b(this.f1540o, ModuleDescriptor.MODULE_ID);
            ((InterfaceC0159i0) AbstractC0066n.i(this.f1542q.f1250i)).initialize(N.b.L(this.f1540o), new C0215q0(74029L, Math.max(iA, iB), iB < iA, str, str2, str3, this.f1541p, W.m.a(this.f1540o)), this.f1034i);
        } catch (Exception e2) {
            this.f1542q.h(e2, true, false);
        }
    }
}
