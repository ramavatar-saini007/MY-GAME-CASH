package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0238t3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Map f1510a = new HashMap();

    public final void a(String str, Callable callable) {
        this.f1510a.put(str, callable);
    }
}
