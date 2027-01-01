package com.google.android.gms.internal.measurement;

import android.database.ContentObserver;
import android.os.Handler;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.x2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0265x2 extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ C0272y2 f1549a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C0265x2(C0272y2 c0272y2, Handler handler) {
        super(null);
        this.f1549a = c0272y2;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z2) {
        this.f1549a.f();
    }
}
