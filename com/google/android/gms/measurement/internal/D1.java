package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.B5;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class D1 implements B5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f1613a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ E1 f1614b;

    D1(E1 e1, String str) {
        this.f1614b = e1;
        this.f1613a = str;
    }

    @Override // com.google.android.gms.internal.measurement.B5
    public final String h(String str) {
        Map map = (Map) this.f1614b.f1621d.get(this.f1613a);
        if (map == null || !map.containsKey(str)) {
            return null;
        }
        return (String) map.get(str);
    }
}
