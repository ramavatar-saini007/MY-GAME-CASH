package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.v4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC0253v4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final C0246u4 f1536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final C0246u4 f1537b;

    static {
        C0246u4 c0246u4 = null;
        try {
            c0246u4 = (C0246u4) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f1536a = c0246u4;
        f1537b = new C0246u4();
    }

    static C0246u4 a() {
        return f1536a;
    }

    static C0246u4 b() {
        return f1537b;
    }
}
