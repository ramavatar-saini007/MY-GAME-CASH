package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0269y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final List f1555a = new ArrayList();

    protected AbstractC0269y() {
    }

    public abstract r a(String str, R1 r1, List list);

    final r b(String str) {
        if (this.f1555a.contains(AbstractC0230s2.e(str))) {
            throw new UnsupportedOperationException("Command not implemented: ".concat(String.valueOf(str)));
        }
        throw new IllegalArgumentException("Command not supported");
    }
}
