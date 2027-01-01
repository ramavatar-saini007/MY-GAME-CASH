package com.google.android.gms.measurement.internal;

import G.AbstractC0066n;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.k1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0335k1 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final URL f2195i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final byte[] f2196j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final InterfaceC0325i1 f2197k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final String f2198l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final Map f2199m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final /* synthetic */ C0340l1 f2200n;

    public RunnableC0335k1(C0340l1 c0340l1, String str, URL url, byte[] bArr, Map map, InterfaceC0325i1 interfaceC0325i1) {
        this.f2200n = c0340l1;
        AbstractC0066n.e(str);
        AbstractC0066n.i(url);
        AbstractC0066n.i(interfaceC0325i1);
        this.f2195i = url;
        this.f2196j = bArr;
        this.f2197k = interfaceC0325i1;
        this.f2198l = str;
        this.f2199m = map;
    }

    /* JADX WARN: Code duplicated, block: B:75:0x014f  */
    /* JADX WARN: Code duplicated, block: B:85:0x018d  */
    /* JADX WARN: Code duplicated, block: B:89:0x0133 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x0171 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x0109: MOVE (r12 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY]) (LINE:266), block:B:54:0x0108 */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x010d: MOVE (r12 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY]) (LINE:270), block:B:55:0x010b */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        Throwable th;
        HttpURLConnection httpURLConnection;
        Map map;
        IOException e2;
        Map map2;
        int i2;
        RunnableC0330j1 runnableC0330j1;
        I1 i1C;
        IOException iOException;
        int i3;
        Map map3;
        Map map4;
        InputStream inputStream;
        this.f2200n.g();
        OutputStream outputStream = null;
        try {
            C0340l1 c0340l1 = this.f2200n;
            URLConnection uRLConnectionOpenConnection = this.f2195i.openConnection();
            if (!(uRLConnectionOpenConnection instanceof HttpURLConnection)) {
                throw new IOException("Failed to obtain HTTP connection");
            }
            httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection.setDefaultUseCaches(false);
            c0340l1.f2093a.z();
            httpURLConnection.setConnectTimeout(60000);
            c0340l1.f2093a.z();
            httpURLConnection.setReadTimeout(61000);
            httpURLConnection.setInstanceFollowRedirects(false);
            httpURLConnection.setDoInput(true);
            try {
                Map map5 = this.f2199m;
                if (map5 != null) {
                    for (Map.Entry entry : map5.entrySet()) {
                        httpURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                    }
                }
                if (this.f2196j != null) {
                    byte[] bArrO = this.f2200n.f1818b.g0().O(this.f2196j);
                    C0305e1 c0305e1V = this.f2200n.f2093a.f().v();
                    int length = bArrO.length;
                    c0305e1V.b("Uploading data. size", Integer.valueOf(length));
                    httpURLConnection.setDoOutput(true);
                    httpURLConnection.addRequestProperty("Content-Encoding", "gzip");
                    httpURLConnection.setFixedLengthStreamingMode(length);
                    httpURLConnection.connect();
                    OutputStream outputStream2 = httpURLConnection.getOutputStream();
                    try {
                        outputStream2.write(bArrO);
                        outputStream2.close();
                    } catch (IOException e3) {
                        e2 = e3;
                        map2 = null;
                        outputStream = outputStream2;
                        iOException = e2;
                        i3 = 0;
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (IOException e4) {
                                this.f2200n.f2093a.f().r().c("Error closing HTTP compressed POST connection output stream. appId", C0315g1.z(this.f2198l), e4);
                            }
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        i1C = this.f2200n.f2093a.c();
                        runnableC0330j1 = new RunnableC0330j1(this.f2198l, this.f2197k, i3, iOException, null, map2, null);
                        i1C.z(runnableC0330j1);
                    } catch (Throwable th2) {
                        th = th2;
                        map = null;
                        outputStream = outputStream2;
                        i2 = 0;
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (IOException e5) {
                                this.f2200n.f2093a.f().r().c("Error closing HTTP compressed POST connection output stream. appId", C0315g1.z(this.f2198l), e5);
                            }
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        this.f2200n.f2093a.c().z(new RunnableC0330j1(this.f2198l, this.f2197k, i2, null, null, map, null));
                        throw th;
                    }
                }
                int responseCode = httpURLConnection.getResponseCode();
                try {
                    try {
                        Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
                        try {
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            inputStream = httpURLConnection.getInputStream();
                            try {
                                byte[] bArr = new byte[1024];
                                while (true) {
                                    int i4 = inputStream.read(bArr);
                                    if (i4 <= 0) {
                                        break;
                                    } else {
                                        byteArrayOutputStream.write(bArr, 0, i4);
                                    }
                                }
                                byte[] byteArray = byteArrayOutputStream.toByteArray();
                                inputStream.close();
                                httpURLConnection.disconnect();
                                i1C = this.f2200n.f2093a.c();
                                runnableC0330j1 = new RunnableC0330j1(this.f2198l, this.f2197k, responseCode, null, byteArray, headerFields, null);
                                i1C.z(runnableC0330j1);
                            } catch (Throwable th3) {
                                th = th3;
                                if (inputStream != null) {
                                    inputStream.close();
                                }
                                throw th;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            inputStream = null;
                        }
                    } catch (IOException e6) {
                        iOException = e6;
                        i3 = responseCode;
                        map2 = map4;
                        if (outputStream != null) {
                            outputStream.close();
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        i1C = this.f2200n.f2093a.c();
                        runnableC0330j1 = new RunnableC0330j1(this.f2198l, this.f2197k, i3, iOException, null, map2, null);
                    } catch (Throwable th5) {
                        th = th5;
                        i2 = responseCode;
                        map = map3;
                        if (outputStream != null) {
                            outputStream.close();
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        this.f2200n.f2093a.c().z(new RunnableC0330j1(this.f2198l, this.f2197k, i2, null, null, map, null));
                        throw th;
                    }
                } catch (IOException e7) {
                    map2 = null;
                    iOException = e7;
                    i3 = responseCode;
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    i1C = this.f2200n.f2093a.c();
                    runnableC0330j1 = new RunnableC0330j1(this.f2198l, this.f2197k, i3, iOException, null, map2, null);
                } catch (Throwable th6) {
                    th = th6;
                    map = null;
                    i2 = responseCode;
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    this.f2200n.f2093a.c().z(new RunnableC0330j1(this.f2198l, this.f2197k, i2, null, null, map, null));
                    throw th;
                }
            } catch (IOException e8) {
                map2 = null;
                iOException = e8;
                i3 = 0;
                if (outputStream != null) {
                    outputStream.close();
                }
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                i1C = this.f2200n.f2093a.c();
                runnableC0330j1 = new RunnableC0330j1(this.f2198l, this.f2197k, i3, iOException, null, map2, null);
                i1C.z(runnableC0330j1);
            } catch (Throwable th7) {
                map = null;
                th = th7;
            }
        } catch (IOException e9) {
            e2 = e9;
            httpURLConnection = null;
            map2 = null;
        } catch (Throwable th8) {
            th = th8;
            httpURLConnection = null;
            map = null;
        }
    }
}
