package org.cocos2dx.okhttp3.internal.platform;

import android.os.Build;
import android.util.Log;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.NoSuchAlgorithmException;
import java.security.Security;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import org.cocos2dx.okhttp3.internal.Util;
import org.cocos2dx.okhttp3.internal.tls.CertificateChainCleaner;
import org.cocos2dx.okhttp3.internal.tls.TrustRootIndex;

/* JADX INFO: loaded from: classes.dex */
class a extends Platform {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f3656a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f3657b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f3658c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d f3659d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d f3660e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c f3661f = c.b();

    /* JADX INFO: renamed from: org.cocos2dx.okhttp3.internal.platform.a$a, reason: collision with other inner class name */
    static final class C0023a extends CertificateChainCleaner {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f3662a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Method f3663b;

        C0023a(Object obj, Method method) {
            this.f3662a = obj;
            this.f3663b = method;
        }

        @Override // org.cocos2dx.okhttp3.internal.tls.CertificateChainCleaner
        public List clean(List list, String str) throws SSLPeerUnverifiedException {
            try {
                return (List) this.f3663b.invoke(this.f3662a, (X509Certificate[]) list.toArray(new X509Certificate[list.size()]), "RSA", str);
            } catch (IllegalAccessException e2) {
                throw new AssertionError(e2);
            } catch (InvocationTargetException e3) {
                SSLPeerUnverifiedException sSLPeerUnverifiedException = new SSLPeerUnverifiedException(e3.getMessage());
                sSLPeerUnverifiedException.initCause(e3);
                throw sSLPeerUnverifiedException;
            }
        }

        public boolean equals(Object obj) {
            return obj instanceof C0023a;
        }

        public int hashCode() {
            return 0;
        }
    }

    static final class b implements TrustRootIndex {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final X509TrustManager f3664a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Method f3665b;

        b(X509TrustManager x509TrustManager, Method method) {
            this.f3665b = method;
            this.f3664a = x509TrustManager;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f3664a.equals(bVar.f3664a) && this.f3665b.equals(bVar.f3665b);
        }

        @Override // org.cocos2dx.okhttp3.internal.tls.TrustRootIndex
        public X509Certificate findByIssuerAndSignature(X509Certificate x509Certificate) {
            try {
                TrustAnchor trustAnchor = (TrustAnchor) this.f3665b.invoke(this.f3664a, x509Certificate);
                if (trustAnchor != null) {
                    return trustAnchor.getTrustedCert();
                }
                return null;
            } catch (IllegalAccessException e2) {
                throw Util.assertionError("unable to get issues and signature", e2);
            } catch (InvocationTargetException unused) {
                return null;
            }
        }

        public int hashCode() {
            return this.f3664a.hashCode() + (this.f3665b.hashCode() * 31);
        }
    }

    static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Method f3666a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Method f3667b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Method f3668c;

        c(Method method, Method method2, Method method3) {
            this.f3666a = method;
            this.f3667b = method2;
            this.f3668c = method3;
        }

        static c b() throws NoSuchMethodException {
            Method method;
            Method method2;
            Method method3 = null;
            try {
                Class<?> cls = Class.forName("dalvik.system.CloseGuard");
                Method method4 = cls.getMethod("get", null);
                method2 = cls.getMethod("open", String.class);
                method = cls.getMethod("warnIfOpen", null);
                method3 = method4;
            } catch (Exception unused) {
                method = null;
                method2 = null;
            }
            return new c(method3, method2, method);
        }

        Object a(String str) {
            Method method = this.f3666a;
            if (method != null) {
                try {
                    Object objInvoke = method.invoke(null, null);
                    this.f3667b.invoke(objInvoke, str);
                    return objInvoke;
                } catch (Exception unused) {
                }
            }
            return null;
        }

        boolean c(Object obj) {
            if (obj != null) {
                try {
                    this.f3668c.invoke(obj, null);
                    return true;
                } catch (Exception unused) {
                }
            }
            return false;
        }
    }

    a(Class cls, d dVar, d dVar2, d dVar3, d dVar4) {
        this.f3656a = cls;
        this.f3657b = dVar;
        this.f3658c = dVar2;
        this.f3659d = dVar3;
        this.f3660e = dVar4;
    }

    private boolean a(String str, Class cls, Object obj) {
        try {
            return ((Boolean) cls.getMethod("isCleartextTrafficPermitted", null).invoke(obj, null)).booleanValue();
        } catch (NoSuchMethodException unused) {
            return super.isCleartextTrafficPermitted(str);
        }
    }

    private boolean b(String str, Class cls, Object obj) {
        try {
            return ((Boolean) cls.getMethod("isCleartextTrafficPermitted", String.class).invoke(obj, str)).booleanValue();
        } catch (NoSuchMethodException unused) {
            return a(str, cls, obj);
        }
    }

    public static Platform c() {
        Class<?> cls;
        d dVar;
        d dVar2;
        try {
            try {
                cls = Class.forName("com.android.org.conscrypt.SSLParametersImpl");
            } catch (ClassNotFoundException unused) {
                cls = Class.forName("org.apache.harmony.xnet.provider.jsse.SSLParametersImpl");
            }
            Class<?> cls2 = cls;
            d dVar3 = new d(null, "setUseSessionTickets", Boolean.TYPE);
            d dVar4 = new d(null, "setHostname", String.class);
            if (d()) {
                dVar = new d(byte[].class, "getAlpnSelectedProtocol", new Class[0]);
                dVar2 = new d(null, "setAlpnProtocols", byte[].class);
            } else {
                dVar = null;
                dVar2 = null;
            }
            return new a(cls2, dVar3, dVar4, dVar, dVar2);
        } catch (ClassNotFoundException unused2) {
            return null;
        }
    }

    private static boolean d() {
        if (Security.getProvider("GMSCore_OpenSSL") != null) {
            return true;
        }
        try {
            Class.forName("android.net.Network");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    @Override // org.cocos2dx.okhttp3.internal.platform.Platform
    public CertificateChainCleaner buildCertificateChainCleaner(X509TrustManager x509TrustManager) {
        try {
            Class<?> cls = Class.forName("android.net.http.X509TrustManagerExtensions");
            return new C0023a(cls.getConstructor(X509TrustManager.class).newInstance(x509TrustManager), cls.getMethod("checkServerTrusted", X509Certificate[].class, String.class, String.class));
        } catch (Exception unused) {
            return super.buildCertificateChainCleaner(x509TrustManager);
        }
    }

    @Override // org.cocos2dx.okhttp3.internal.platform.Platform
    public TrustRootIndex buildTrustRootIndex(X509TrustManager x509TrustManager) {
        try {
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            declaredMethod.setAccessible(true);
            return new b(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return super.buildTrustRootIndex(x509TrustManager);
        }
    }

    @Override // org.cocos2dx.okhttp3.internal.platform.Platform
    public void configureTlsExtensions(SSLSocket sSLSocket, String str, List list) {
        if (str != null) {
            this.f3657b.e(sSLSocket, Boolean.TRUE);
            this.f3658c.e(sSLSocket, str);
        }
        d dVar = this.f3660e;
        if (dVar == null || !dVar.g(sSLSocket)) {
            return;
        }
        this.f3660e.f(sSLSocket, Platform.concatLengthPrefixed(list));
    }

    @Override // org.cocos2dx.okhttp3.internal.platform.Platform
    public void connectSocket(Socket socket, InetSocketAddress inetSocketAddress, int i2) throws IOException {
        try {
            socket.connect(inetSocketAddress, i2);
        } catch (AssertionError e2) {
            if (!Util.isAndroidGetsocknameError(e2)) {
                throw e2;
            }
            throw new IOException(e2);
        } catch (ClassCastException e3) {
            if (Build.VERSION.SDK_INT != 26) {
                throw e3;
            }
            IOException iOException = new IOException("Exception in connect");
            iOException.initCause(e3);
            throw iOException;
        } catch (SecurityException e4) {
            IOException iOException2 = new IOException("Exception in connect");
            iOException2.initCause(e4);
            throw iOException2;
        }
    }

    @Override // org.cocos2dx.okhttp3.internal.platform.Platform
    public SSLContext getSSLContext() {
        try {
            if (Build.VERSION.SDK_INT < 22) {
                try {
                    return SSLContext.getInstance("TLSv1.2");
                } catch (NoSuchAlgorithmException unused) {
                }
            }
            try {
                return SSLContext.getInstance("TLS");
            } catch (NoSuchAlgorithmException e2) {
                throw new IllegalStateException("No TLS provider", e2);
            }
        } catch (NoClassDefFoundError unused2) {
        }
    }

    @Override // org.cocos2dx.okhttp3.internal.platform.Platform
    public String getSelectedProtocol(SSLSocket sSLSocket) {
        byte[] bArr;
        d dVar = this.f3659d;
        if (dVar == null || !dVar.g(sSLSocket) || (bArr = (byte[]) this.f3659d.f(sSLSocket, new Object[0])) == null) {
            return null;
        }
        return new String(bArr, Util.UTF_8);
    }

    @Override // org.cocos2dx.okhttp3.internal.platform.Platform
    public Object getStackTraceForCloseable(String str) {
        return this.f3661f.a(str);
    }

    @Override // org.cocos2dx.okhttp3.internal.platform.Platform
    public boolean isCleartextTrafficPermitted(String str) {
        if (Build.VERSION.SDK_INT < 23) {
            return super.isCleartextTrafficPermitted(str);
        }
        try {
            Class<?> cls = Class.forName("android.security.NetworkSecurityPolicy");
            return b(str, cls, cls.getMethod("getInstance", null).invoke(null, null));
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            return super.isCleartextTrafficPermitted(str);
        } catch (IllegalAccessException e2) {
            e = e2;
            throw Util.assertionError("unable to determine cleartext support", e);
        } catch (IllegalArgumentException e3) {
            e = e3;
            throw Util.assertionError("unable to determine cleartext support", e);
        } catch (InvocationTargetException e4) {
            e = e4;
            throw Util.assertionError("unable to determine cleartext support", e);
        }
    }

    @Override // org.cocos2dx.okhttp3.internal.platform.Platform
    public void log(int i2, String str, Throwable th) {
        int iMin;
        int i3 = i2 != 5 ? 3 : 5;
        if (th != null) {
            str = str + '\n' + Log.getStackTraceString(th);
        }
        int length = str.length();
        int i4 = 0;
        while (i4 < length) {
            int iIndexOf = str.indexOf(10, i4);
            if (iIndexOf == -1) {
                iIndexOf = length;
            }
            while (true) {
                iMin = Math.min(iIndexOf, i4 + 4000);
                Log.println(i3, "OkHttp", str.substring(i4, iMin));
                if (iMin >= iIndexOf) {
                    break;
                } else {
                    i4 = iMin;
                }
            }
            i4 = iMin + 1;
        }
    }

    @Override // org.cocos2dx.okhttp3.internal.platform.Platform
    public void logCloseableLeak(String str, Object obj) {
        if (this.f3661f.c(obj)) {
            return;
        }
        log(5, str, null);
    }

    @Override // org.cocos2dx.okhttp3.internal.platform.Platform
    protected X509TrustManager trustManager(SSLSocketFactory sSLSocketFactory) {
        Object fieldOrNull = Platform.readFieldOrNull(sSLSocketFactory, this.f3656a, "sslParameters");
        if (fieldOrNull == null) {
            try {
                fieldOrNull = Platform.readFieldOrNull(sSLSocketFactory, Class.forName("com.google.android.gms.org.conscrypt.SSLParametersImpl", false, sSLSocketFactory.getClass().getClassLoader()), "sslParameters");
            } catch (ClassNotFoundException unused) {
                return super.trustManager(sSLSocketFactory);
            }
        }
        X509TrustManager x509TrustManager = (X509TrustManager) Platform.readFieldOrNull(fieldOrNull, X509TrustManager.class, "x509TrustManager");
        return x509TrustManager != null ? x509TrustManager : (X509TrustManager) Platform.readFieldOrNull(fieldOrNull, X509TrustManager.class, "trustManager");
    }
}
