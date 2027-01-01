package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0105b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f1293a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f1294b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f1295c;

    public C0105b(String str, long j2, Map map) {
        this.f1293a = str;
        this.f1294b = j2;
        HashMap map2 = new HashMap();
        this.f1295c = map2;
        if (map != null) {
            map2.putAll(map);
        }
    }

    public final long a() {
        return this.f1294b;
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C0105b clone() {
        return new C0105b(this.f1293a, this.f1294b, new HashMap(this.f1295c));
    }

    public final Object c(String str) {
        if (this.f1295c.containsKey(str)) {
            return this.f1295c.get(str);
        }
        return null;
    }

    public final String d() {
        return this.f1293a;
    }

    public final Map e() {
        return this.f1295c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0105b)) {
            return false;
        }
        C0105b c0105b = (C0105b) obj;
        if (this.f1294b == c0105b.f1294b && this.f1293a.equals(c0105b.f1293a)) {
            return this.f1295c.equals(c0105b.f1295c);
        }
        return false;
    }

    public final void f(String str) {
        this.f1293a = str;
    }

    public final void g(String str, Object obj) {
        if (obj == null) {
            this.f1295c.remove(str);
        } else {
            this.f1295c.put(str, obj);
        }
    }

    public final int hashCode() {
        int iHashCode = this.f1293a.hashCode();
        long j2 = this.f1294b;
        return (((iHashCode * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.f1295c.hashCode();
    }

    public final String toString() {
        return "Event{name='" + this.f1293a + "', timestamp=" + this.f1294b + ", params=" + this.f1295c.toString() + "}";
    }
}
