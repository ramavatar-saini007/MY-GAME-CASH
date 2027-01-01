package com.google.android.gms.measurement.internal;

import G.AbstractC0066n;
import com.google.android.gms.internal.measurement.C0153h1;
import com.google.android.gms.internal.measurement.C0202o1;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;
import org.cocos2dx.lib.Cocos2dxHelper;
import org.cocos2dx.okhttp3.internal.platform.Platform;

/* JADX INFO: loaded from: classes.dex */
abstract class u4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f2452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f2453b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Boolean f2454c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    Boolean f2455d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    Long f2456e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    Long f2457f;

    u4(String str, int i2) {
        this.f2452a = str;
        this.f2453b = i2;
    }

    private static Boolean d(String str, int i2, boolean z2, String str2, List list, String str3, C0315g1 c0315g1) {
        if (i2 == 7) {
            if (list == null || list.isEmpty()) {
                return null;
            }
        } else if (str2 == null) {
            return null;
        }
        if (!z2 && i2 != 2) {
            str = str.toUpperCase(Locale.ENGLISH);
        }
        switch (i2 - 1) {
            case 1:
                if (str3 == null) {
                    return null;
                }
                try {
                    return Boolean.valueOf(Pattern.compile(str3, true != z2 ? 66 : 0).matcher(str).matches());
                } catch (PatternSyntaxException unused) {
                    if (c0315g1 != null) {
                        c0315g1.w().b("Invalid regular expression in REGEXP audience filter. expression", str3);
                    }
                    return null;
                }
            case Cocos2dxHelper.NETWORK_TYPE_WWAN /* 2 */:
                return Boolean.valueOf(str.startsWith(str2));
            case 3:
                return Boolean.valueOf(str.endsWith(str2));
            case Platform.INFO /* 4 */:
                return Boolean.valueOf(str.contains(str2));
            case Platform.WARN /* 5 */:
                return Boolean.valueOf(str.equals(str2));
            case 6:
                if (list == null) {
                    return null;
                }
                return Boolean.valueOf(list.contains(str));
            default:
                return null;
        }
    }

    static Boolean e(BigDecimal bigDecimal, C0153h1 c0153h1, double d2) {
        BigDecimal bigDecimal2;
        BigDecimal bigDecimal3;
        BigDecimal bigDecimal4;
        AbstractC0066n.i(c0153h1);
        if (c0153h1.J()) {
            if (c0153h1.O() != 1) {
                if (c0153h1.O() == 5) {
                    if (!c0153h1.N() || !c0153h1.M()) {
                        return null;
                    }
                } else if (!c0153h1.K()) {
                    return null;
                }
                int iO = c0153h1.O();
                if (c0153h1.O() == 5) {
                    if (d4.N(c0153h1.H()) && d4.N(c0153h1.G())) {
                        try {
                            BigDecimal bigDecimal5 = new BigDecimal(c0153h1.H());
                            bigDecimal4 = new BigDecimal(c0153h1.G());
                            bigDecimal3 = bigDecimal5;
                            bigDecimal2 = null;
                        } catch (NumberFormatException unused) {
                        }
                    }
                    return null;
                }
                if (!d4.N(c0153h1.F())) {
                    return null;
                }
                try {
                    bigDecimal2 = new BigDecimal(c0153h1.F());
                    bigDecimal3 = null;
                    bigDecimal4 = null;
                } catch (NumberFormatException unused2) {
                }
                if (iO == 5) {
                    if (bigDecimal3 == null) {
                        return null;
                    }
                } else if (bigDecimal2 == null) {
                    return null;
                }
                int i2 = iO - 1;
                if (i2 == 1) {
                    if (bigDecimal2 == null) {
                        return null;
                    }
                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) < 0);
                }
                if (i2 == 2) {
                    if (bigDecimal2 == null) {
                        return null;
                    }
                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) > 0);
                }
                if (i2 != 3) {
                    if (i2 == 4 && bigDecimal3 != null) {
                        return Boolean.valueOf(bigDecimal.compareTo(bigDecimal3) >= 0 && bigDecimal.compareTo(bigDecimal4) <= 0);
                    }
                    return null;
                }
                if (bigDecimal2 == null) {
                    return null;
                }
                if (d2 != 0.0d) {
                    return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2.subtract(new BigDecimal(d2).multiply(new BigDecimal(2)))) > 0 && bigDecimal.compareTo(bigDecimal2.add(new BigDecimal(d2).multiply(new BigDecimal(2)))) < 0);
                }
                return Boolean.valueOf(bigDecimal.compareTo(bigDecimal2) == 0);
            }
        }
        return null;
    }

    static Boolean f(String str, C0202o1 c0202o1, C0315g1 c0315g1) {
        List list;
        AbstractC0066n.i(c0202o1);
        if (str == null || !c0202o1.L() || c0202o1.M() == 1) {
            return null;
        }
        if (c0202o1.M() == 7) {
            if (c0202o1.D() == 0) {
                return null;
            }
        } else if (!c0202o1.K()) {
            return null;
        }
        int iM = c0202o1.M();
        boolean zI = c0202o1.I();
        String strG = (zI || iM == 2 || iM == 7) ? c0202o1.G() : c0202o1.G().toUpperCase(Locale.ENGLISH);
        if (c0202o1.D() == 0) {
            list = null;
        } else {
            List listH = c0202o1.H();
            if (!zI) {
                ArrayList arrayList = new ArrayList(listH.size());
                Iterator it = listH.iterator();
                while (it.hasNext()) {
                    arrayList.add(((String) it.next()).toUpperCase(Locale.ENGLISH));
                }
                listH = Collections.unmodifiableList(arrayList);
            }
            list = listH;
        }
        return d(str, iM, zI, strG, list, iM == 2 ? strG : null, c0315g1);
    }

    static Boolean g(double d2, C0153h1 c0153h1) {
        try {
            return e(new BigDecimal(d2), c0153h1, Math.ulp(d2));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    static Boolean h(long j2, C0153h1 c0153h1) {
        try {
            return e(new BigDecimal(j2), c0153h1, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    static Boolean i(String str, C0153h1 c0153h1) {
        if (!d4.N(str)) {
            return null;
        }
        try {
            return e(new BigDecimal(str), c0153h1, 0.0d);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    static Boolean j(Boolean bool, boolean z2) {
        if (bool == null) {
            return null;
        }
        return Boolean.valueOf(bool.booleanValue() != z2);
    }

    abstract int a();

    abstract boolean b();

    abstract boolean c();
}
