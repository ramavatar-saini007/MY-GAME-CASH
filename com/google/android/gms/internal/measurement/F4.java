package com.google.android.gms.internal.measurement;

/* JADX INFO: loaded from: classes.dex */
abstract class F4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final E4 f975a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final E4 f976b;

    static {
        E4 e4 = null;
        try {
            e4 = (E4) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f975a = e4;
        f976b = new E4();
    }

    static E4 a() {
        return f975a;
    }

    static E4 b() {
        return f976b;
    }
}
