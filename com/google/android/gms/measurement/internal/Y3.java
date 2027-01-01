package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
final class Y3 implements i4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ b4 f1993a;

    Y3(b4 b4Var) {
        this.f1993a = b4Var;
    }

    @Override // com.google.android.gms.measurement.internal.i4
    public final void a(String str, String str2, Bundle bundle) {
        if (!TextUtils.isEmpty(str)) {
            this.f1993a.c().z(new X3(this, str, "_err", bundle));
            return;
        }
        b4 b4Var = this.f1993a;
        if (b4Var.f2053l != null) {
            b4Var.f2053l.f().r().b("AppId not known when logging event", "_err");
        }
    }
}
