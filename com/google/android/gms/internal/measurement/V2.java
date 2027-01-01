package com.google.android.gms.internal.measurement;

import android.content.Context;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class V2 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static volatile S2 f1252h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ int f1256l = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final R2 f1257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f1258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f1259c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile int f1260d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile Object f1261e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f1262f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Object f1251g = new Object();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final AtomicReference f1253i = new AtomicReference();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final X2 f1254j = new X2(M2.f1042a, null);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final AtomicInteger f1255k = new AtomicInteger();

    /* synthetic */ V2(R2 r2, String str, Object obj, boolean z2, U2 u2) {
        if (r2.f1206b == null) {
            throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
        }
        this.f1257a = r2;
        this.f1258b = str;
        this.f1259c = obj;
        this.f1262f = true;
    }

    public static void d() {
        f1255k.incrementAndGet();
    }

    public static void e(final Context context) {
        if (f1252h == null) {
            Object obj = f1251g;
            synchronized (obj) {
                try {
                    if (f1252h == null) {
                        synchronized (obj) {
                            try {
                                S2 s2 = f1252h;
                                Context applicationContext = context.getApplicationContext();
                                if (applicationContext != null) {
                                    context = applicationContext;
                                }
                                if (s2 == null || s2.a() != context) {
                                    C0272y2.e();
                                    W2.c();
                                    F2.e();
                                    f1252h = new C0251v2(context, AbstractC0148g3.a(new InterfaceC0117c3() { // from class: com.google.android.gms.internal.measurement.L2
                                        @Override // com.google.android.gms.internal.measurement.InterfaceC0117c3
                                        public final Object a() {
                                            Context context2 = context;
                                            int i2 = V2.f1256l;
                                            return H2.a(context2);
                                        }
                                    }));
                                    f1255k.incrementAndGet();
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    abstract Object a(Object obj);

    /* JADX WARN: Code duplicated, block: B:29:0x0078  */
    /* JADX WARN: Code duplicated, block: B:31:0x007b  */
    /* JADX WARN: Code duplicated, block: B:32:0x007c A[Catch: all -> 0x0054, TryCatch #0 {all -> 0x0054, blocks: (B:12:0x001c, B:14:0x0020, B:16:0x0026, B:18:0x002f, B:20:0x003d, B:26:0x0069, B:28:0x0073, B:44:0x00a4, B:46:0x00b4, B:48:0x00c8, B:49:0x00cb, B:50:0x00cf, B:32:0x007c, B:34:0x0082, B:38:0x0094, B:40:0x009a, B:43:0x00a2, B:37:0x0092, B:24:0x0059, B:51:0x00d4, B:52:0x00d9, B:53:0x00da), top: B:59:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0082 A[Catch: all -> 0x0054, TryCatch #0 {all -> 0x0054, blocks: (B:12:0x001c, B:14:0x0020, B:16:0x0026, B:18:0x002f, B:20:0x003d, B:26:0x0069, B:28:0x0073, B:44:0x00a4, B:46:0x00b4, B:48:0x00c8, B:49:0x00cb, B:50:0x00cf, B:32:0x007c, B:34:0x0082, B:38:0x0094, B:40:0x009a, B:43:0x00a2, B:37:0x0092, B:24:0x0059, B:51:0x00d4, B:52:0x00d9, B:53:0x00da), top: B:59:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0090  */
    /* JADX WARN: Code duplicated, block: B:37:0x0092 A[Catch: all -> 0x0054, TryCatch #0 {all -> 0x0054, blocks: (B:12:0x001c, B:14:0x0020, B:16:0x0026, B:18:0x002f, B:20:0x003d, B:26:0x0069, B:28:0x0073, B:44:0x00a4, B:46:0x00b4, B:48:0x00c8, B:49:0x00cb, B:50:0x00cf, B:32:0x007c, B:34:0x0082, B:38:0x0094, B:40:0x009a, B:43:0x00a2, B:37:0x0092, B:24:0x0059, B:51:0x00d4, B:52:0x00d9, B:53:0x00da), top: B:59:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:40:0x009a A[Catch: all -> 0x0054, TryCatch #0 {all -> 0x0054, blocks: (B:12:0x001c, B:14:0x0020, B:16:0x0026, B:18:0x002f, B:20:0x003d, B:26:0x0069, B:28:0x0073, B:44:0x00a4, B:46:0x00b4, B:48:0x00c8, B:49:0x00cb, B:50:0x00cf, B:32:0x007c, B:34:0x0082, B:38:0x0094, B:40:0x009a, B:43:0x00a2, B:37:0x0092, B:24:0x0059, B:51:0x00d4, B:52:0x00d9, B:53:0x00da), top: B:59:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:41:0x009f  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a2 A[Catch: all -> 0x0054, TryCatch #0 {all -> 0x0054, blocks: (B:12:0x001c, B:14:0x0020, B:16:0x0026, B:18:0x002f, B:20:0x003d, B:26:0x0069, B:28:0x0073, B:44:0x00a4, B:46:0x00b4, B:48:0x00c8, B:49:0x00cb, B:50:0x00cf, B:32:0x007c, B:34:0x0082, B:38:0x0094, B:40:0x009a, B:43:0x00a2, B:37:0x0092, B:24:0x0059, B:51:0x00d4, B:52:0x00d9, B:53:0x00da), top: B:59:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:46:0x00b4 A[Catch: all -> 0x0054, TryCatch #0 {all -> 0x0054, blocks: (B:12:0x001c, B:14:0x0020, B:16:0x0026, B:18:0x002f, B:20:0x003d, B:26:0x0069, B:28:0x0073, B:44:0x00a4, B:46:0x00b4, B:48:0x00c8, B:49:0x00cb, B:50:0x00cf, B:32:0x007c, B:34:0x0082, B:38:0x0094, B:40:0x009a, B:43:0x00a2, B:37:0x0092, B:24:0x0059, B:51:0x00d4, B:52:0x00d9, B:53:0x00da), top: B:59:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00c8 A[Catch: all -> 0x0054, TryCatch #0 {all -> 0x0054, blocks: (B:12:0x001c, B:14:0x0020, B:16:0x0026, B:18:0x002f, B:20:0x003d, B:26:0x0069, B:28:0x0073, B:44:0x00a4, B:46:0x00b4, B:48:0x00c8, B:49:0x00cb, B:50:0x00cf, B:32:0x007c, B:34:0x0082, B:38:0x0094, B:40:0x009a, B:43:0x00a2, B:37:0x0092, B:24:0x0059, B:51:0x00d4, B:52:0x00d9, B:53:0x00da), top: B:59:0x001c }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00cb A[Catch: all -> 0x0054, TryCatch #0 {all -> 0x0054, blocks: (B:12:0x001c, B:14:0x0020, B:16:0x0026, B:18:0x002f, B:20:0x003d, B:26:0x0069, B:28:0x0073, B:44:0x00a4, B:46:0x00b4, B:48:0x00c8, B:49:0x00cb, B:50:0x00cf, B:32:0x007c, B:34:0x0082, B:38:0x0094, B:40:0x009a, B:43:0x00a2, B:37:0x0092, B:24:0x0059, B:51:0x00d4, B:52:0x00d9, B:53:0x00da), top: B:59:0x001c }] */
    public final Object b() {
        C0272y2 c0272y2B;
        Object objA;
        String str;
        String strC;
        AbstractC0101a3 abstractC0101a3;
        String strA;
        Object objA2;
        if (!this.f1262f && this.f1258b == null) {
            throw new NullPointerException("flagName must not be null");
        }
        int i2 = f1255k.get();
        if (this.f1260d < i2) {
            synchronized (this) {
                try {
                    if (this.f1260d < i2) {
                        S2 s2 = f1252h;
                        if (s2 == null) {
                            throw new IllegalStateException("Must call PhenotypeFlag.init() first");
                        }
                        R2 r2 = this.f1257a;
                        boolean z2 = r2.f1210f;
                        if (r2.f1206b != null) {
                            if (I2.a(s2.a(), this.f1257a.f1206b)) {
                                boolean z3 = this.f1257a.f1212h;
                                c0272y2B = C0272y2.b(s2.a().getContentResolver(), this.f1257a.f1206b, new Runnable() { // from class: com.google.android.gms.internal.measurement.K2
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        V2.d();
                                    }
                                });
                            }
                            if (c0272y2B != null || (objA2 = c0272y2B.a(c())) == null) {
                                objA = null;
                            } else {
                                objA = a(objA2);
                            }
                            if (objA == null) {
                                if (this.f1257a.f1209e) {
                                    objA = null;
                                } else {
                                    F2 f2B = F2.b(s2.a());
                                    if (this.f1257a.f1209e) {
                                        str = null;
                                    } else {
                                        str = this.f1258b;
                                    }
                                    strC = f2B.a(str);
                                    if (strC != null) {
                                        objA = a(strC);
                                    } else {
                                        objA = null;
                                    }
                                }
                                if (objA == null) {
                                    objA = this.f1259c;
                                }
                            }
                            abstractC0101a3 = (AbstractC0101a3) s2.b().a();
                            if (abstractC0101a3.b()) {
                                C0279z2 c0279z2 = (C0279z2) abstractC0101a3.a();
                                R2 r3 = this.f1257a;
                                strA = c0279z2.a(r3.f1206b, null, r3.f1208d, this.f1258b);
                                if (strA == null) {
                                    objA = this.f1259c;
                                } else {
                                    objA = a(strA);
                                }
                            }
                            this.f1261e = objA;
                            this.f1260d = i2;
                        } else {
                            Context contextA = s2.a();
                            String str2 = this.f1257a.f1205a;
                            W2.b(contextA, null, new Runnable() { // from class: com.google.android.gms.internal.measurement.K2
                                @Override // java.lang.Runnable
                                public final void run() {
                                    V2.d();
                                }
                            });
                        }
                        c0272y2B = null;
                        if (c0272y2B != null) {
                            objA = null;
                        } else {
                            objA = null;
                        }
                        if (objA == null) {
                            if (this.f1257a.f1209e) {
                                F2 f2B2 = F2.b(s2.a());
                                if (this.f1257a.f1209e) {
                                    str = null;
                                } else {
                                    str = this.f1258b;
                                }
                                strC = f2B2.a(str);
                                if (strC != null) {
                                    objA = a(strC);
                                } else {
                                    objA = null;
                                }
                            } else {
                                objA = null;
                            }
                            if (objA == null) {
                                objA = this.f1259c;
                            }
                        }
                        abstractC0101a3 = (AbstractC0101a3) s2.b().a();
                        if (abstractC0101a3.b()) {
                            C0279z2 c0279z3 = (C0279z2) abstractC0101a3.a();
                            R2 r4 = this.f1257a;
                            strA = c0279z3.a(r4.f1206b, null, r4.f1208d, this.f1258b);
                            if (strA == null) {
                                objA = this.f1259c;
                            } else {
                                objA = a(strA);
                            }
                        }
                        this.f1261e = objA;
                        this.f1260d = i2;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f1261e;
    }

    public final String c() {
        String str = this.f1257a.f1208d;
        return this.f1258b;
    }
}
