package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.database.ContentObserver;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
final class F2 implements C2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static F2 f972c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ContentObserver f974b;

    private F2() {
        this.f973a = null;
        this.f974b = null;
    }

    static F2 b(Context context) {
        F2 f2;
        synchronized (F2.class) {
            try {
                if (f972c == null) {
                    f972c = p003d.e.b(context, "com.google.android.providers.gsf.permission.READ_GSERVICES") == 0 ? new F2(context) : new F2();
                }
                f2 = f972c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return f2;
    }

    static synchronized void e() {
        Context context;
        try {
            F2 f2 = f972c;
            if (f2 != null && (context = f2.f973a) != null && f2.f974b != null) {
                context.getContentResolver().unregisterContentObserver(f972c.f974b);
            }
            f972c = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.measurement.C2
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final String a(final String str) {
        Context context = this.f973a;
        if (context != null && !AbstractC0244u2.a(context)) {
            try {
                return (String) A2.a(new B2() { // from class: com.google.android.gms.internal.measurement.D2
                    @Override // com.google.android.gms.internal.measurement.B2
                    public final Object a() {
                        return this.f948a.d(str);
                    }
                });
            } catch (IllegalStateException | NullPointerException | SecurityException e2) {
                Log.e("GservicesLoader", "Unable to read GServices for: ".concat(String.valueOf(str)), e2);
            }
        }
        return null;
    }

    final /* synthetic */ String d(String str) {
        return AbstractC0237t2.a(this.f973a.getContentResolver(), str, null);
    }

    private F2(Context context) {
        this.f973a = context;
        E2 e2 = new E2(this, null);
        this.f974b = e2;
        context.getContentResolver().registerContentObserver(AbstractC0237t2.f1497a, true, e2);
    }
}
