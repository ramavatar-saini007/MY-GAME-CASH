package org.cocos2dx.okhttp3.internal.platform;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.List;
import javax.net.ssl.SSLSocket;
import org.cocos2dx.okhttp3.internal.Util;

/* JADX INFO: loaded from: classes.dex */
class c extends Platform {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Method f3671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Method f3672b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Method f3673c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Class f3674d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Class f3675e;

    private static class a implements InvocationHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List f3676a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f3677b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        String f3678c;

        a(List list) {
            this.f3676a = list;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            String name = method.getName();
            Class<?> returnType = method.getReturnType();
            if (objArr == null) {
                objArr = Util.EMPTY_STRING_ARRAY;
            }
            if (name.equals("supports") && Boolean.TYPE == returnType) {
                return Boolean.TRUE;
            }
            if (name.equals("unsupported") && Void.TYPE == returnType) {
                this.f3677b = true;
                return null;
            }
            if (name.equals("protocols") && objArr.length == 0) {
                return this.f3676a;
            }
            if ((name.equals("selectProtocol") || name.equals("select")) && String.class == returnType && objArr.length == 1) {
                Object obj2 = objArr[0];
                if (obj2 instanceof List) {
                    List list = (List) obj2;
                    int size = list.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        if (this.f3676a.contains(list.get(i2))) {
                            String str = (String) list.get(i2);
                            this.f3678c = str;
                            return str;
                        }
                    }
                    String str2 = (String) this.f3676a.get(0);
                    this.f3678c = str2;
                    return str2;
                }
            }
            if ((!name.equals("protocolSelected") && !name.equals("selected")) || objArr.length != 1) {
                return method.invoke(this, objArr);
            }
            this.f3678c = (String) objArr[0];
            return null;
        }
    }

    c(Method method, Method method2, Method method3, Class cls, Class cls2) {
        this.f3671a = method;
        this.f3672b = method2;
        this.f3673c = method3;
        this.f3674d = cls;
        this.f3675e = cls2;
    }

    public static Platform a() {
        try {
            Class<?> cls = Class.forName("org.eclipse.jetty.alpn.ALPN");
            Class<?> cls2 = Class.forName("org.eclipse.jetty.alpn.ALPN$Provider");
            return new c(cls.getMethod("put", SSLSocket.class, cls2), cls.getMethod("get", SSLSocket.class), cls.getMethod("remove", SSLSocket.class), Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider"), Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider"));
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            return null;
        }
    }

    @Override // org.cocos2dx.okhttp3.internal.platform.Platform
    public void afterHandshake(SSLSocket sSLSocket) {
        try {
            this.f3673c.invoke(null, sSLSocket);
        } catch (IllegalAccessException | InvocationTargetException e2) {
            throw Util.assertionError("unable to remove alpn", e2);
        }
    }

    @Override // org.cocos2dx.okhttp3.internal.platform.Platform
    public void configureTlsExtensions(SSLSocket sSLSocket, String str, List list) {
        try {
            this.f3671a.invoke(null, sSLSocket, Proxy.newProxyInstance(Platform.class.getClassLoader(), new Class[]{this.f3674d, this.f3675e}, new a(Platform.alpnProtocolNames(list))));
        } catch (IllegalAccessException | InvocationTargetException e2) {
            throw Util.assertionError("unable to set alpn", e2);
        }
    }

    @Override // org.cocos2dx.okhttp3.internal.platform.Platform
    public String getSelectedProtocol(SSLSocket sSLSocket) {
        try {
            a aVar = (a) Proxy.getInvocationHandler(this.f3672b.invoke(null, sSLSocket));
            boolean z2 = aVar.f3677b;
            if (!z2 && aVar.f3678c == null) {
                Platform.get().log(4, "ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", null);
                return null;
            }
            if (z2) {
                return null;
            }
            return aVar.f3678c;
        } catch (IllegalAccessException e2) {
            e = e2;
            throw Util.assertionError("unable to get selected protocol", e);
        } catch (InvocationTargetException e3) {
            e = e3;
            throw Util.assertionError("unable to get selected protocol", e);
        }
    }
}
