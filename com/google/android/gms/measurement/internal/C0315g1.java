package com.google.android.gms.measurement.internal;

import G.AbstractC0066n;
import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.g1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0315g1 extends AbstractC0306e2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private char f2117c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f2118d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f2119e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final C0305e1 f2120f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final C0305e1 f2121g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final C0305e1 f2122h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final C0305e1 f2123i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final C0305e1 f2124j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final C0305e1 f2125k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final C0305e1 f2126l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final C0305e1 f2127m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final C0305e1 f2128n;

    C0315g1(K1 k1) {
        super(k1);
        this.f2117c = (char) 0;
        this.f2118d = -1L;
        this.f2120f = new C0305e1(this, 6, false, false);
        this.f2121g = new C0305e1(this, 6, true, false);
        this.f2122h = new C0305e1(this, 6, false, true);
        this.f2123i = new C0305e1(this, 5, false, false);
        this.f2124j = new C0305e1(this, 5, true, false);
        this.f2125k = new C0305e1(this, 5, false, true);
        this.f2126l = new C0305e1(this, 4, false, false);
        this.f2127m = new C0305e1(this, 3, false, false);
        this.f2128n = new C0305e1(this, 2, false, false);
    }

    static String A(boolean z2, String str, Object obj, Object obj2, Object obj3) {
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String strB = B(z2, obj);
        String strB2 = B(z2, obj2);
        String strB3 = B(z2, obj3);
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
            str2 = ": ";
        }
        String str3 = ", ";
        if (!TextUtils.isEmpty(strB)) {
            sb.append(str2);
            sb.append(strB);
            str2 = ", ";
        }
        if (TextUtils.isEmpty(strB2)) {
            str3 = str2;
        } else {
            sb.append(str2);
            sb.append(strB2);
        }
        if (!TextUtils.isEmpty(strB3)) {
            sb.append(str3);
            sb.append(strB3);
        }
        return sb.toString();
    }

    static String B(boolean z2, Object obj) {
        String className;
        if (obj == null) {
            return "";
        }
        if (obj instanceof Integer) {
            obj = Long.valueOf(((Integer) obj).intValue());
        }
        if (obj instanceof Long) {
            if (!z2) {
                return obj.toString();
            }
            Long l2 = (Long) obj;
            if (Math.abs(l2.longValue()) < 100) {
                return obj.toString();
            }
            String str = obj.toString().charAt(0) == '-' ? "-" : "";
            String strValueOf = String.valueOf(Math.abs(l2.longValue()));
            return str + Math.round(Math.pow(10.0d, strValueOf.length() - 1)) + "..." + str + Math.round(Math.pow(10.0d, strValueOf.length()) - 1.0d);
        }
        if (obj instanceof Boolean) {
            return obj.toString();
        }
        if (!(obj instanceof Throwable)) {
            if (obj instanceof C0310f1) {
                return ((C0310f1) obj).f2114a;
            }
            return z2 ? "-" : obj.toString();
        }
        Throwable th = (Throwable) obj;
        StringBuilder sb = new StringBuilder(z2 ? th.getClass().getName() : th.toString());
        String strG = G(K1.class.getCanonicalName());
        for (StackTraceElement stackTraceElement : th.getStackTrace()) {
            if (!stackTraceElement.isNativeMethod() && (className = stackTraceElement.getClassName()) != null && G(className).equals(strG)) {
                sb.append(": ");
                sb.append(stackTraceElement);
                break;
            }
        }
        return sb.toString();
    }

    private static String G(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        int iLastIndexOf = str.lastIndexOf(46);
        return iLastIndexOf == -1 ? str : str.substring(0, iLastIndexOf);
    }

    protected static Object z(String str) {
        if (str == null) {
            return null;
        }
        return new C0310f1(str);
    }

    protected final String C() {
        String str;
        synchronized (this) {
            try {
                if (this.f2119e == null) {
                    if (this.f2093a.Q() != null) {
                        this.f2119e = this.f2093a.Q();
                    } else {
                        this.f2119e = this.f2093a.z().w();
                    }
                }
                AbstractC0066n.i(this.f2119e);
                str = this.f2119e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return str;
    }

    protected final void F(int i2, boolean z2, boolean z3, String str, Object obj, Object obj2, Object obj3) {
        if (!z2 && Log.isLoggable(C(), i2)) {
            Log.println(i2, C(), A(false, str, obj, obj2, obj3));
        }
        if (z3 || i2 < 5) {
            return;
        }
        AbstractC0066n.i(str);
        I1 i1G = this.f2093a.G();
        if (i1G == null) {
            Log.println(6, C(), "Scheduler not set. Not logging error/warn");
        } else if (i1G.n()) {
            i1G.z(new RunnableC0300d1(this, i2 >= 9 ? 8 : i2, str, obj, obj2, obj3));
        } else {
            Log.println(6, C(), "Scheduler not initialized. Not logging error/warn");
        }
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC0306e2
    protected final boolean j() {
        return false;
    }

    public final C0305e1 q() {
        return this.f2127m;
    }

    public final C0305e1 r() {
        return this.f2120f;
    }

    public final C0305e1 s() {
        return this.f2122h;
    }

    public final C0305e1 t() {
        return this.f2121g;
    }

    public final C0305e1 u() {
        return this.f2126l;
    }

    public final C0305e1 v() {
        return this.f2128n;
    }

    public final C0305e1 w() {
        return this.f2123i;
    }

    public final C0305e1 x() {
        return this.f2125k;
    }

    public final C0305e1 y() {
        return this.f2124j;
    }
}
