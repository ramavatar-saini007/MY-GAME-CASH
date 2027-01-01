package com.google.android.gms.measurement.internal;

import G.AbstractC0066n;
import W.EnumC0078a;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.text.TextUtils;
import com.google.android.gms.internal.measurement.g6;
import com.google.android.gms.internal.measurement.m6;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.cocos2dx.lib.Cocos2dxHelper;
import org.cocos2dx.okhttp3.internal.platform.Platform;

/* JADX INFO: loaded from: classes.dex */
public final class X0 extends AbstractC0399x1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f1956c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f1957d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f1958e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f1959f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f1960g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f1961h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f1962i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private List f1963j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f1964k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f1965l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f1966m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f1967n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f1968o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f1969p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f1970q;

    X0(K1 k1, long j2) {
        super(k1);
        this.f1969p = 0L;
        this.f1970q = null;
        this.f1962i = j2;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:35:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:36:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:37:0x0101  */
    /* JADX WARN: Code duplicated, block: B:38:0x0111  */
    /* JADX WARN: Code duplicated, block: B:39:0x0121  */
    /* JADX WARN: Code duplicated, block: B:40:0x0131  */
    /* JADX WARN: Code duplicated, block: B:41:0x0141  */
    /* JADX WARN: Code duplicated, block: B:42:0x0151  */
    /* JADX WARN: Code duplicated, block: B:45:0x016b  */
    /* JADX WARN: Code duplicated, block: B:48:0x018b  */
    /* JADX WARN: Code duplicated, block: B:51:0x0194 A[Catch: IllegalStateException -> 0x01bb, TryCatch #3 {IllegalStateException -> 0x01bb, blocks: (B:46:0x0173, B:49:0x018c, B:51:0x0194, B:55:0x01b2, B:54:0x01ae, B:59:0x01bf, B:61:0x01d5, B:63:0x01da, B:62:0x01d8), top: B:90:0x0173 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:54:0x01ae A[Catch: IllegalStateException -> 0x01bb, TryCatch #3 {IllegalStateException -> 0x01bb, blocks: (B:46:0x0173, B:49:0x018c, B:51:0x0194, B:55:0x01b2, B:54:0x01ae, B:59:0x01bf, B:61:0x01d5, B:63:0x01da, B:62:0x01d8), top: B:90:0x0173 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x01bf A[Catch: IllegalStateException -> 0x01bb, TryCatch #3 {IllegalStateException -> 0x01bb, blocks: (B:46:0x0173, B:49:0x018c, B:51:0x0194, B:55:0x01b2, B:54:0x01ae, B:59:0x01bf, B:61:0x01d5, B:63:0x01da, B:62:0x01d8), top: B:90:0x0173 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x01d5 A[Catch: IllegalStateException -> 0x01bb, TryCatch #3 {IllegalStateException -> 0x01bb, blocks: (B:46:0x0173, B:49:0x018c, B:51:0x0194, B:55:0x01b2, B:54:0x01ae, B:59:0x01bf, B:61:0x01d5, B:63:0x01da, B:62:0x01d8), top: B:90:0x0173 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x01d8 A[Catch: IllegalStateException -> 0x01bb, TryCatch #3 {IllegalStateException -> 0x01bb, blocks: (B:46:0x0173, B:49:0x018c, B:51:0x0194, B:55:0x01b2, B:54:0x01ae, B:59:0x01bf, B:61:0x01d5, B:63:0x01da, B:62:0x01d8), top: B:90:0x0173 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0208  */
    /* JADX WARN: Code duplicated, block: B:71:0x020e  */
    /* JADX WARN: Code duplicated, block: B:72:0x021e  */
    /* JADX WARN: Code duplicated, block: B:75:0x0228  */
    /* JADX WARN: Code duplicated, block: B:78:0x023d  */
    /* JADX WARN: Code duplicated, block: B:80:0x0241  */
    /* JADX WARN: Code duplicated, block: B:82:0x024e  */
    /* JADX WARN: Code duplicated, block: B:92:0x023d A[SYNTHETIC] */
    @Override // com.google.android.gms.measurement.internal.AbstractC0399x1
    protected final void l() {
        String str;
        String string;
        boolean z2;
        int iX;
        List listY;
        Iterator it;
        String strB;
        String str2;
        Context contextD;
        String strR;
        String packageName = this.f2093a.d().getPackageName();
        PackageManager packageManager = this.f2093a.d().getPackageManager();
        int i2 = Integer.MIN_VALUE;
        String installerPackageName = "unknown";
        String str3 = "Unknown";
        try {
            if (packageManager != null) {
                try {
                    installerPackageName = packageManager.getInstallerPackageName(packageName);
                } catch (IllegalArgumentException unused) {
                    this.f2093a.f().r().b("Error retrieving app installer package name. appId", C0315g1.z(packageName));
                }
                if (installerPackageName == null) {
                    installerPackageName = "manual_install";
                } else if ("com.android.vending".equals(installerPackageName)) {
                    installerPackageName = "";
                }
                try {
                    PackageInfo packageInfo = packageManager.getPackageInfo(this.f2093a.d().getPackageName(), 0);
                    if (packageInfo != null) {
                        CharSequence applicationLabel = packageManager.getApplicationLabel(packageInfo.applicationInfo);
                        string = !TextUtils.isEmpty(applicationLabel) ? applicationLabel.toString() : "Unknown";
                        try {
                            str3 = packageInfo.versionName;
                            i2 = packageInfo.versionCode;
                        } catch (PackageManager.NameNotFoundException unused2) {
                            str = str3;
                            str3 = string;
                            this.f2093a.f().r().c("Error retrieving package info. appId, appName", C0315g1.z(packageName), str3);
                            string = str3;
                            str3 = str;
                        }
                    }
                } catch (PackageManager.NameNotFoundException unused3) {
                    str = "Unknown";
                }
                this.f1956c = packageName;
                this.f1959f = installerPackageName;
                this.f1957d = str3;
                this.f1958e = i2;
                this.f1960g = string;
                this.f1961h = 0L;
                if (TextUtils.isEmpty(this.f2093a.O()) && "am".equals(this.f2093a.P())) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                iX = this.f2093a.x();
                switch (iX) {
                    case Cocos2dxHelper.NETWORK_TYPE_NONE /* 0 */:
                        this.f2093a.f().v().a("App measurement collection enabled");
                        break;
                    case 1:
                        this.f2093a.f().u().a("App measurement deactivated via the manifest");
                        break;
                    case Cocos2dxHelper.NETWORK_TYPE_WWAN /* 2 */:
                        this.f2093a.f().v().a("App measurement deactivated via the init parameters");
                        break;
                    case 3:
                        this.f2093a.f().u().a("App measurement disabled by setAnalyticsCollectionEnabled(false)");
                        break;
                    case Platform.INFO /* 4 */:
                        this.f2093a.f().u().a("App measurement disabled via the manifest");
                        break;
                    case Platform.WARN /* 5 */:
                        this.f2093a.f().v().a("App measurement disabled via the init parameters");
                        break;
                    case 6:
                        this.f2093a.f().x().a("App measurement deactivated via resources. This method is being deprecated. Please refer to https://firebase.google.com/support/guides/disable-analytics");
                        break;
                    case 7:
                        this.f2093a.f().u().a("App measurement disabled via the global data collection setting");
                        break;
                    default:
                        this.f2093a.f().u().a("App measurement disabled due to denied storage consent");
                        break;
                }
                this.f1966m = "";
                this.f1967n = "";
                this.f2093a.e();
                if (z2) {
                    this.f1967n = this.f2093a.O();
                }
                strB = W.x.b(this.f2093a.d(), "google_app_id", this.f2093a.R());
                this.f1966m = true != TextUtils.isEmpty(strB) ? strB : "";
                if (!TextUtils.isEmpty(strB)) {
                    contextD = this.f2093a.d();
                    strR = this.f2093a.R();
                    AbstractC0066n.i(contextD);
                    Resources resources = contextD.getResources();
                    if (!TextUtils.isEmpty(strR)) {
                        strR = W.m.a(contextD);
                    }
                    this.f1967n = W.m.b("admob_app_id", resources, strR);
                }
                if (iX == 0) {
                    C0305e1 c0305e1V = this.f2093a.f().v();
                    String str4 = this.f1956c;
                    if (TextUtils.isEmpty(this.f1966m)) {
                        str2 = this.f1967n;
                    } else {
                        str2 = this.f1966m;
                    }
                    c0305e1V.c("App measurement enabled for app package, google app id", str4, str2);
                }
                this.f1963j = null;
                this.f2093a.e();
                listY = this.f2093a.z().y("analytics.safelisted_events");
                if (listY != null) {
                    this.f1963j = listY;
                } else if (listY.isEmpty()) {
                    this.f2093a.f().x().a("Safelisted event list is empty. Ignoring");
                } else {
                    it = listY.iterator();
                    do {
                        if (it.hasNext()) {
                            this.f1963j = listY;
                        }
                    } while (this.f2093a.N().Q("safelisted event", (String) it.next()));
                }
                if (packageManager != null) {
                    this.f1965l = M.b.a(this.f2093a.d()) ? 1 : 0;
                } else {
                    this.f1965l = 0;
                }
            }
            this.f2093a.f().r().b("PackageManager is null, app identity information might be inaccurate. appId", C0315g1.z(packageName));
            strB = W.x.b(this.f2093a.d(), "google_app_id", this.f2093a.R());
            this.f1966m = true != TextUtils.isEmpty(strB) ? strB : "";
            if (!TextUtils.isEmpty(strB)) {
                contextD = this.f2093a.d();
                strR = this.f2093a.R();
                AbstractC0066n.i(contextD);
                Resources resources2 = contextD.getResources();
                if (!TextUtils.isEmpty(strR)) {
                    strR = W.m.a(contextD);
                }
                this.f1967n = W.m.b("admob_app_id", resources2, strR);
            }
            if (iX == 0) {
                C0305e1 c0305e1V2 = this.f2093a.f().v();
                String str5 = this.f1956c;
                if (TextUtils.isEmpty(this.f1966m)) {
                    str2 = this.f1967n;
                } else {
                    str2 = this.f1966m;
                }
                c0305e1V2.c("App measurement enabled for app package, google app id", str5, str2);
            }
        } catch (IllegalStateException e2) {
            this.f2093a.f().r().c("Fetching Google App Id failed with exception. appId", C0315g1.z(packageName), e2);
        }
        string = "Unknown";
        this.f1956c = packageName;
        this.f1959f = installerPackageName;
        this.f1957d = str3;
        this.f1958e = i2;
        this.f1960g = string;
        this.f1961h = 0L;
        if (TextUtils.isEmpty(this.f2093a.O())) {
            z2 = false;
        } else {
            z2 = false;
        }
        iX = this.f2093a.x();
        switch (iX) {
            case Cocos2dxHelper.NETWORK_TYPE_NONE /* 0 */:
                this.f2093a.f().v().a("App measurement collection enabled");
                break;
            case 1:
                this.f2093a.f().u().a("App measurement deactivated via the manifest");
                break;
            case Cocos2dxHelper.NETWORK_TYPE_WWAN /* 2 */:
                this.f2093a.f().v().a("App measurement deactivated via the init parameters");
                break;
            case 3:
                this.f2093a.f().u().a("App measurement disabled by setAnalyticsCollectionEnabled(false)");
                break;
            case Platform.INFO /* 4 */:
                this.f2093a.f().u().a("App measurement disabled via the manifest");
                break;
            case Platform.WARN /* 5 */:
                this.f2093a.f().v().a("App measurement disabled via the init parameters");
                break;
            case 6:
                this.f2093a.f().x().a("App measurement deactivated via resources. This method is being deprecated. Please refer to https://firebase.google.com/support/guides/disable-analytics");
                break;
            case 7:
                this.f2093a.f().u().a("App measurement disabled via the global data collection setting");
                break;
            default:
                this.f2093a.f().u().a("App measurement disabled due to denied storage consent");
                break;
        }
        this.f1966m = "";
        this.f1967n = "";
        this.f2093a.e();
        if (z2) {
            this.f1967n = this.f2093a.O();
        }
        this.f1963j = null;
        this.f2093a.e();
        listY = this.f2093a.z().y("analytics.safelisted_events");
        if (listY != null) {
            this.f1963j = listY;
        } else if (listY.isEmpty()) {
            this.f2093a.f().x().a("Safelisted event list is empty. Ignoring");
        } else {
            it = listY.iterator();
            do {
                if (it.hasNext()) {
                    this.f1963j = listY;
                }
            } while (this.f2093a.N().Q("safelisted event", (String) it.next()));
        }
        if (packageManager != null) {
            this.f1965l = M.b.a(this.f2093a.d()) ? 1 : 0;
        } else {
            this.f1965l = 0;
        }
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC0399x1
    protected final boolean n() {
        return true;
    }

    final int o() {
        i();
        return this.f1965l;
    }

    final int p() {
        i();
        return this.f1958e;
    }

    final o4 q(String str) {
        String str2;
        long j2;
        String str3;
        List list;
        h();
        String strS = s();
        String strT = t();
        i();
        String str4 = this.f1957d;
        i();
        long j3 = this.f1958e;
        i();
        AbstractC0066n.i(this.f1959f);
        String str5 = this.f1959f;
        this.f2093a.z().q();
        i();
        h();
        long j4 = this.f1961h;
        if (j4 == 0) {
            j4 j4VarN = this.f2093a.N();
            Context contextD = this.f2093a.d();
            String packageName = this.f2093a.d().getPackageName();
            j4VarN.h();
            AbstractC0066n.i(contextD);
            AbstractC0066n.e(packageName);
            PackageManager packageManager = contextD.getPackageManager();
            MessageDigest messageDigestT = j4.t();
            long jQ0 = -1;
            if (messageDigestT == null) {
                j4VarN.f2093a.f().r().a("Could not get MD5 instance");
            } else {
                if (packageManager != null) {
                    try {
                        if (j4VarN.V(contextD, packageName)) {
                            jQ0 = 0;
                        } else {
                            Signature[] signatureArr = M.e.a(contextD).e(j4VarN.f2093a.d().getPackageName(), 64).signatures;
                            if (signatureArr == null || signatureArr.length <= 0) {
                                j4VarN.f2093a.f().w().a("Could not get signatures");
                            } else {
                                jQ0 = j4.q0(messageDigestT.digest(signatureArr[0].toByteArray()));
                            }
                        }
                    } catch (PackageManager.NameNotFoundException e2) {
                        j4VarN.f2093a.f().r().b("Package name not found", e2);
                        j4 = 0;
                    }
                }
                j4 = 0;
                this.f1961h = j4;
            }
            j4 = jQ0;
            this.f1961h = j4;
        }
        long j5 = j4;
        boolean zO = this.f2093a.o();
        boolean z2 = !this.f2093a.F().f2430q;
        h();
        if (this.f2093a.o()) {
            m6.c();
            if (this.f2093a.z().B(null, V0.f1890c0)) {
                this.f2093a.f().v().a("Disabled IID for tests.");
            } else {
                try {
                    Class<?> clsLoadClass = this.f2093a.d().getClassLoader().loadClass("com.google.firebase.analytics.FirebaseAnalytics");
                    if (clsLoadClass != null) {
                        try {
                            Object objInvoke = clsLoadClass.getDeclaredMethod("getInstance", Context.class).invoke(null, this.f2093a.d());
                            if (objInvoke == null) {
                                str2 = null;
                            } else {
                                try {
                                    str2 = (String) clsLoadClass.getDeclaredMethod("getFirebaseInstanceId", null).invoke(objInvoke, null);
                                } catch (Exception unused) {
                                    this.f2093a.f().x().a("Failed to retrieve Firebase Instance Id");
                                    str2 = null;
                                }
                            }
                        } catch (Exception unused2) {
                            this.f2093a.f().y().a("Failed to obtain Firebase Analytics instance");
                        }
                    }
                } catch (ClassNotFoundException unused3) {
                }
            }
            str2 = null;
        } else {
            str2 = null;
        }
        K1 k1 = this.f2093a;
        long jA = k1.F().f2418e.a();
        long jMin = jA == 0 ? k1.f1722G : Math.min(k1.f1722G, jA);
        i();
        int i2 = this.f1965l;
        boolean zA = this.f2093a.z().A();
        C0379t1 c0379t1F = this.f2093a.F();
        c0379t1F.h();
        boolean z3 = c0379t1F.o().getBoolean("deferred_analytics_collection", false);
        i();
        String str6 = this.f1967n;
        Boolean boolT = this.f2093a.z().t("google_analytics_default_allow_ad_personalization_signals");
        Boolean boolValueOf = boolT == null ? null : Boolean.valueOf(!boolT.booleanValue());
        long j6 = this.f1962i;
        List list2 = this.f1963j;
        String strH = this.f2093a.F().q().h();
        if (this.f1964k == null) {
            j2 = j6;
            if (this.f2093a.z().B(null, V0.f1920r0)) {
                this.f1964k = this.f2093a.N().q();
            } else {
                this.f1964k = "";
            }
        } else {
            j2 = j6;
        }
        String str7 = this.f1964k;
        g6.c();
        String str8 = null;
        if (this.f2093a.z().B(null, V0.f1914o0)) {
            h();
            if (this.f1969p == 0) {
                str3 = str6;
                list = list2;
            } else {
                str3 = str6;
                list = list2;
                long jA2 = this.f2093a.a().a() - this.f1969p;
                if (this.f1968o != null && jA2 > 86400000 && this.f1970q == null) {
                    v();
                }
            }
            if (this.f1968o == null) {
                v();
            }
            str8 = this.f1968o;
        } else {
            str3 = str6;
            list = list2;
        }
        return new o4(strS, strT, str4, j3, str5, 74029L, j5, str, zO, z2, str2, 0L, jMin, i2, zA, z3, str3, boolValueOf, j2, list, (String) null, strH, str7, str8);
    }

    final String r() {
        i();
        return this.f1967n;
    }

    final String s() {
        i();
        AbstractC0066n.i(this.f1956c);
        return this.f1956c;
    }

    final String t() {
        h();
        i();
        AbstractC0066n.i(this.f1966m);
        return this.f1966m;
    }

    final List u() {
        return this.f1963j;
    }

    final void v() {
        String str;
        h();
        if (this.f2093a.F().q().i(EnumC0078a.ANALYTICS_STORAGE)) {
            byte[] bArr = new byte[16];
            this.f2093a.N().u().nextBytes(bArr);
            str = String.format(Locale.US, "%032x", new BigInteger(1, bArr));
        } else {
            this.f2093a.f().q().a("Analytics Storage consent is not granted");
            str = null;
        }
        this.f2093a.f().q().a(String.format("Resetting session stitching token to %s", str == null ? "null" : "not null"));
        this.f1968o = str;
        this.f1969p = this.f2093a.a().a();
    }

    final boolean w(String str) {
        String str2 = this.f1970q;
        boolean z2 = false;
        if (str2 != null && !str2.equals(str)) {
            z2 = true;
        }
        this.f1970q = str;
        return z2;
    }
}
