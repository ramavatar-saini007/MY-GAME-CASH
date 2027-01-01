package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.c0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0114c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Z f1314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile Z f1315b;

    static {
        C0106b0 c0106b0 = new C0106b0(null);
        f1314a = c0106b0;
        f1315b = c0106b0;
    }

    public static Z a() {
        return f1315b;
    }
}
