package com.google.android.gms.internal.measurement;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes.dex */
final class H4 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final H4 f991c = new H4();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentMap f993b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final L4 f992a = new C0232s4();

    private H4() {
    }

    public static H4 a() {
        return f991c;
    }

    public final K4 b(Class cls) {
        AbstractC0118c4.f(cls, "messageType");
        K4 k4A = (K4) this.f993b.get(cls);
        if (k4A == null) {
            k4A = this.f992a.a(cls);
            AbstractC0118c4.f(cls, "messageType");
            AbstractC0118c4.f(k4A, "schema");
            K4 k4 = (K4) this.f993b.putIfAbsent(cls, k4A);
            if (k4 != null) {
                return k4;
            }
        }
        return k4A;
    }
}
