package com.google.android.gms.common.api.internal;

import android.app.Dialog;

/* JADX INFO: loaded from: classes.dex */
final class y extends F.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Dialog f881a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ z f882b;

    y(z zVar, Dialog dialog) {
        this.f882b = zVar;
        this.f881a = dialog;
    }

    @Override // F.o
    public final void a() {
        this.f882b.f884j.o();
        if (this.f881a.isShowing()) {
            this.f881a.dismiss();
        }
    }
}
