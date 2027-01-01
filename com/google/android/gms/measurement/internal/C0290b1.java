package com.google.android.gms.measurement.internal;

import G.AbstractC0066n;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.b1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0290b1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static final AtomicReference f2024b = new AtomicReference();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected static final AtomicReference f2025c = new AtomicReference();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected static final AtomicReference f2026d = new AtomicReference();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final W.g f2027a;

    public C0290b1(W.g gVar) {
        this.f2027a = gVar;
    }

    private static final String g(String str, String[] strArr, String[] strArr2, AtomicReference atomicReference) {
        String str2;
        AbstractC0066n.i(strArr);
        AbstractC0066n.i(strArr2);
        AbstractC0066n.i(atomicReference);
        AbstractC0066n.a(strArr.length == strArr2.length);
        for (int i2 = 0; i2 < strArr.length; i2++) {
            Object obj = strArr[i2];
            if (str == obj || str.equals(obj)) {
                synchronized (atomicReference) {
                    try {
                        String[] strArr3 = (String[]) atomicReference.get();
                        if (strArr3 == null) {
                            strArr3 = new String[strArr2.length];
                            atomicReference.set(strArr3);
                        }
                        str2 = strArr3[i2];
                        if (str2 == null) {
                            str2 = strArr2[i2] + "(" + strArr[i2] + ")";
                            strArr3[i2] = str2;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return str2;
            }
        }
        return str;
    }

    protected final String a(Object[] objArr) {
        if (objArr == null) {
            return "[]";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (Object obj : objArr) {
            String strB = obj instanceof Bundle ? b((Bundle) obj) : String.valueOf(obj);
            if (strB != null) {
                if (sb.length() != 1) {
                    sb.append(", ");
                }
                sb.append(strB);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    protected final String b(Bundle bundle) {
        String strA;
        if (bundle == null) {
            return null;
        }
        if (!this.f2027a.a()) {
            return bundle.toString();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Bundle[{");
        for (String str : bundle.keySet()) {
            if (sb.length() != 8) {
                sb.append(", ");
            }
            sb.append(e(str));
            sb.append("=");
            Object obj = bundle.get(str);
            if (obj instanceof Bundle) {
                strA = a(new Object[]{obj});
            } else if (obj instanceof Object[]) {
                strA = a((Object[]) obj);
            } else {
                strA = obj instanceof ArrayList ? a(((ArrayList) obj).toArray()) : String.valueOf(obj);
            }
            sb.append(strA);
        }
        sb.append("}]");
        return sb.toString();
    }

    protected final String c(C0387v c0387v) {
        String string;
        if (!this.f2027a.a()) {
            return c0387v.toString();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("origin=");
        sb.append(c0387v.f2460k);
        sb.append(",name=");
        sb.append(d(c0387v.f2458i));
        sb.append(",params=");
        C0377t c0377t = c0387v.f2459j;
        if (c0377t == null) {
            string = null;
        } else {
            string = !this.f2027a.a() ? c0377t.toString() : b(c0377t.h());
        }
        sb.append(string);
        return sb.toString();
    }

    protected final String d(String str) {
        if (str == null) {
            return null;
        }
        return !this.f2027a.a() ? str : g(str, W.q.f444c, W.q.f442a, f2024b);
    }

    protected final String e(String str) {
        if (str == null) {
            return null;
        }
        return !this.f2027a.a() ? str : g(str, W.r.f447b, W.r.f446a, f2025c);
    }

    protected final String f(String str) {
        if (str == null) {
            return null;
        }
        if (!this.f2027a.a()) {
            return str;
        }
        if (!str.startsWith("_exp_")) {
            return g(str, W.s.f451b, W.s.f450a, f2026d);
        }
        return "experiment_id(" + str + ")";
    }
}
