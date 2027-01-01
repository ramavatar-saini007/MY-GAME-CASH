package com.google.android.datatransport.cct;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import p012m.j;
import p012m.k;
import p012m.l;
import p012m.n;
import p012m.o;
import p012m.p;
import p013n.i;
import p014o.f;
import p014o.g;
import p014o.m;

/* JADX INFO: loaded from: classes.dex */
final class d implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g0.a f746a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConnectivityManager f747b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f748c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final URL f749d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final p023x.a f750e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final p023x.a f751f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f752g;

    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final URL f753a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final j f754b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final String f755c;

        a(URL url, j jVar, String str) {
            this.f753a = url;
            this.f754b = jVar;
            this.f755c = str;
        }

        a a(URL url) {
            return new a(url, this.f754b, this.f755c);
        }
    }

    static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f756a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final URL f757b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final long f758c;

        b(int i2, URL url, long j2) {
            this.f756a = i2;
            this.f757b = url;
            this.f758c = j2;
        }
    }

    d(Context context, p023x.a aVar, p023x.a aVar2, int i2) {
        this.f746a = j.b();
        this.f748c = context;
        this.f747b = (ConnectivityManager) context.getSystemService("connectivity");
        this.f749d = n(com.google.android.datatransport.cct.a.f737c);
        this.f750e = aVar2;
        this.f751f = aVar;
        this.f752g = i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public b e(a aVar) throws IOException {
        p017r.a.f("CctTransportBackend", "Making request to: %s", aVar.f753a);
        HttpURLConnection httpURLConnection = (HttpURLConnection) aVar.f753a.openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(this.f752g);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod("POST");
        httpURLConnection.setRequestProperty("User-Agent", String.format("datatransport/%s android/", "3.1.8"));
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String str = aVar.f755c;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    this.f746a.a(aVar.f754b, new BufferedWriter(new OutputStreamWriter(gZIPOutputStream)));
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    p017r.a.f("CctTransportBackend", "Status Code: %d", Integer.valueOf(responseCode));
                    p017r.a.b("CctTransportBackend", "Content-Type: %s", httpURLConnection.getHeaderField("Content-Type"));
                    p017r.a.b("CctTransportBackend", "Content-Encoding: %s", httpURLConnection.getHeaderField("Content-Encoding"));
                    if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                        return new b(responseCode, new URL(httpURLConnection.getHeaderField("Location")), 0L);
                    }
                    if (responseCode != 200) {
                        return new b(responseCode, null, 0L);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        InputStream inputStreamM = m(inputStream, httpURLConnection.getHeaderField("Content-Encoding"));
                        try {
                            b bVar = new b(responseCode, null, n.b(new BufferedReader(new InputStreamReader(inputStreamM))).c());
                            if (inputStreamM != null) {
                                inputStreamM.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            return bVar;
                        } catch (Throwable th) {
                            if (inputStreamM != null) {
                                try {
                                    inputStreamM.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                            }
                        }
                        throw th3;
                    }
                } catch (Throwable th5) {
                    try {
                        gZIPOutputStream.close();
                    } catch (Throwable th6) {
                        th5.addSuppressed(th6);
                    }
                    throw th5;
                }
            } catch (Throwable th7) {
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (Throwable th8) {
                        th7.addSuppressed(th8);
                    }
                }
                throw th7;
            }
        } catch (g0.b e2) {
            e = e2;
            p017r.a.d("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new b(400, null, 0L);
        } catch (ConnectException e3) {
            e = e3;
            p017r.a.d("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new b(500, null, 0L);
        } catch (UnknownHostException e4) {
            e = e4;
            p017r.a.d("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new b(500, null, 0L);
        } catch (IOException e5) {
            e = e5;
            p017r.a.d("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new b(400, null, 0L);
        }
    }

    private static int f(NetworkInfo networkInfo) {
        if (networkInfo == null) {
            return o.b.UNKNOWN_MOBILE_SUBTYPE.b();
        }
        int subtype = networkInfo.getSubtype();
        if (subtype == -1) {
            return o.b.COMBINED.b();
        }
        if (o.b.a(subtype) != null) {
            return subtype;
        }
        return 0;
    }

    private static int g(NetworkInfo networkInfo) {
        return networkInfo == null ? o.c.NONE.b() : networkInfo.getType();
    }

    private static int h(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e2) {
            p017r.a.d("CctTransportBackend", "Unable to find version code for package", e2);
            return -1;
        }
    }

    private j i(f fVar) {
        l.a aVarJ;
        HashMap map = new HashMap();
        for (p013n.j jVar : fVar.b()) {
            String strJ = jVar.j();
            if (map.containsKey(strJ)) {
                ((List) map.get(strJ)).add(jVar);
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(jVar);
                map.put(strJ, arrayList);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            p013n.j jVar2 = (p013n.j) ((List) entry.getValue()).get(0);
            m.m.a aVarB = p012m.m.a().f(p.DEFAULT).g(this.f751f.a()).h(this.f750e.a()).b(k.a().c(k.b.ANDROID_FIREBASE).b(p012m.a.a().m(Integer.valueOf(jVar2.g("sdk-version"))).j(jVar2.b("model")).f(jVar2.b("hardware")).d(jVar2.b("device")).l(jVar2.b("product")).k(jVar2.b("os-uild")).h(jVar2.b("manufacturer")).e(jVar2.b("fingerprint")).c(jVar2.b("country")).g(jVar2.b("locale")).i(jVar2.b("mcc_mnc")).b(jVar2.b("application_build")).a()).a());
            try {
                aVarB.i(Integer.parseInt((String) entry.getKey()));
            } catch (NumberFormatException unused) {
                aVarB.j((String) entry.getKey());
            }
            ArrayList arrayList3 = new ArrayList();
            for (p013n.j jVar3 : (List) entry.getValue()) {
                i iVarE = jVar3.e();
                p011l.b bVarB = iVarE.b();
                if (bVarB.equals(p011l.b.b("proto"))) {
                    aVarJ = l.j(iVarE.a());
                } else if (bVarB.equals(p011l.b.b("json"))) {
                    aVarJ = l.i(new String(iVarE.a(), Charset.forName("UTF-8")));
                } else {
                    p017r.a.g("CctTransportBackend", "Received event of unsupported encoding %s. Skipping...", bVarB);
                }
                aVarJ.c(jVar3.f()).d(jVar3.k()).h(jVar3.h("tz-offset")).e(o.a().c(o.c.a(jVar3.g("net-type"))).b(o.b.a(jVar3.g("mobile-subtype"))).a());
                if (jVar3.d() != null) {
                    aVarJ.b(jVar3.d());
                }
                arrayList3.add(aVarJ.a());
            }
            aVarB.c(arrayList3);
            arrayList2.add(aVarB.a());
        }
        return j.a(arrayList2);
    }

    private static TelephonyManager j(Context context) {
        return (TelephonyManager) context.getSystemService("phone");
    }

    static long k() {
        Calendar.getInstance();
        return TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / 1000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ a l(a aVar, b bVar) {
        URL url = bVar.f757b;
        if (url == null) {
            return null;
        }
        p017r.a.b("CctTransportBackend", "Following redirect to: %s", url);
        return aVar.a(bVar.f757b);
    }

    private static InputStream m(InputStream inputStream, String str) {
        return "gzip".equals(str) ? new GZIPInputStream(inputStream) : inputStream;
    }

    private static URL n(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e2) {
            throw new IllegalArgumentException("Invalid url: " + str, e2);
        }
    }

    @Override // p014o.m
    public p013n.j a(p013n.j jVar) {
        NetworkInfo activeNetworkInfo = this.f747b.getActiveNetworkInfo();
        return jVar.l().a("sdk-version", Build.VERSION.SDK_INT).c("model", Build.MODEL).c("hardware", Build.HARDWARE).c("device", Build.DEVICE).c("product", Build.PRODUCT).c("os-uild", Build.ID).c("manufacturer", Build.MANUFACTURER).c("fingerprint", Build.FINGERPRINT).b("tz-offset", k()).a("net-type", g(activeNetworkInfo)).a("mobile-subtype", f(activeNetworkInfo)).c("country", Locale.getDefault().getCountry()).c("locale", Locale.getDefault().getLanguage()).c("mcc_mnc", j(this.f748c).getSimOperator()).c("application_build", Integer.toString(h(this.f748c))).d();
    }

    @Override // p014o.m
    public g b(f fVar) {
        j jVarI = i(fVar);
        URL urlN = this.f749d;
        String strF = null;
        if (fVar.c() != null) {
            try {
                com.google.android.datatransport.cct.a aVarE = com.google.android.datatransport.cct.a.e(fVar.c());
                strF = aVarE.f() != null ? aVarE.f() : null;
                if (aVarE.g() != null) {
                    urlN = n(aVarE.g());
                }
            } catch (IllegalArgumentException unused) {
                return g.a();
            }
        }
        try {
            b bVar = (b) p018s.b.a(5, new a(urlN, jVarI, strF), new p018s.a() { // from class: com.google.android.datatransport.cct.b
                @Override // p018s.a
                public final Object a(Object obj) {
                    return this.f745a.e((d.a) obj);
                }
            }, new p018s.c() { // from class: com.google.android.datatransport.cct.c
                @Override // p018s.c
                public final Object a(Object obj, Object obj2) {
                    return d.l((d.a) obj, (d.b) obj2);
                }
            });
            int i2 = bVar.f756a;
            if (i2 == 200) {
                return g.e(bVar.f758c);
            }
            if (i2 < 500 && i2 != 404) {
                return i2 == 400 ? g.d() : g.a();
            }
            return g.f();
        } catch (IOException e2) {
            p017r.a.d("CctTransportBackend", "Could not make request to the backend", e2);
            return g.f();
        }
    }

    d(Context context, p023x.a aVar, p023x.a aVar2) {
        this(context, aVar, aVar2, 130000);
    }
}
