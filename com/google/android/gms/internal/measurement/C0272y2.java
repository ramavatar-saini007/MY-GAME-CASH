package com.google.android.gms.internal.measurement;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.StrictMode;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.y2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0272y2 implements C2 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final Map f1558h = new p000a.a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String[] f1559i = {"key", "value"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ContentResolver f1560a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Uri f1561b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Runnable f1562c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ContentObserver f1563d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f1564e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile Map f1565f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List f1566g;

    private C0272y2(ContentResolver contentResolver, Uri uri, Runnable runnable) {
        C0265x2 c0265x2 = new C0265x2(this, null);
        this.f1563d = c0265x2;
        this.f1564e = new Object();
        this.f1566g = new ArrayList();
        contentResolver.getClass();
        uri.getClass();
        this.f1560a = contentResolver;
        this.f1561b = uri;
        this.f1562c = runnable;
        contentResolver.registerContentObserver(uri, false, c0265x2);
    }

    public static C0272y2 b(ContentResolver contentResolver, Uri uri, Runnable runnable) {
        C0272y2 c0272y2;
        synchronized (C0272y2.class) {
            Map map = f1558h;
            c0272y2 = (C0272y2) map.get(uri);
            if (c0272y2 == null) {
                try {
                    C0272y2 c0272y3 = new C0272y2(contentResolver, uri, runnable);
                    try {
                        map.put(uri, c0272y3);
                    } catch (SecurityException unused) {
                    }
                    c0272y2 = c0272y3;
                } catch (SecurityException unused2) {
                }
            }
        }
        return c0272y2;
    }

    static synchronized void e() {
        try {
            for (C0272y2 c0272y2 : f1558h.values()) {
                c0272y2.f1560a.unregisterContentObserver(c0272y2.f1563d);
            }
            f1558h.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.measurement.C2
    public final /* bridge */ /* synthetic */ Object a(String str) {
        return (String) c().get(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [android.os.StrictMode$ThreadPolicy] */
    /* JADX WARN: Type inference failed for: r0v7, types: [android.os.StrictMode$ThreadPolicy] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    public final Map c() {
        ?? r1;
        Map map;
        Map map2 = this.f1565f;
        ?? r2 = map2;
        if (map2 == null) {
            synchronized (this.f1564e) {
                Map map3 = this.f1565f;
                r1 = map3;
                if (map3 == null) {
                    ?? AllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                    try {
                        try {
                            map = (Map) A2.a(new B2() { // from class: com.google.android.gms.internal.measurement.w2
                                @Override // com.google.android.gms.internal.measurement.B2
                                public final Object a() {
                                    return this.f1543a.d();
                                }
                            });
                            StrictMode.setThreadPolicy(AllowThreadDiskReads);
                        } catch (SQLiteException | IllegalStateException | SecurityException unused) {
                            Log.e("ConfigurationContentLdr", "PhenotypeFlag unable to load ContentProvider, using default values");
                            StrictMode.setThreadPolicy(AllowThreadDiskReads);
                            map = null;
                        }
                        this.f1565f = map;
                        AllowThreadDiskReads = map;
                        r1 = AllowThreadDiskReads;
                    } catch (Throwable th) {
                        StrictMode.setThreadPolicy(AllowThreadDiskReads);
                        throw th;
                    }
                }
            }
            r2 = r1;
        }
        return r2 != 0 ? r2 : Collections.emptyMap();
    }

    final /* synthetic */ Map d() {
        Cursor cursorQuery = this.f1560a.query(this.f1561b, f1559i, null, null, null);
        if (cursorQuery == null) {
            return Collections.emptyMap();
        }
        try {
            int count = cursorQuery.getCount();
            if (count == 0) {
                return Collections.emptyMap();
            }
            Map aVar = count <= 256 ? new p000a.a(count) : new HashMap(count, 1.0f);
            while (cursorQuery.moveToNext()) {
                aVar.put(cursorQuery.getString(0), cursorQuery.getString(1));
            }
            return aVar;
        } finally {
            cursorQuery.close();
        }
    }

    public final void f() {
        synchronized (this.f1564e) {
            this.f1565f = null;
            this.f1562c.run();
        }
        synchronized (this) {
            try {
                Iterator it = this.f1566g.iterator();
                if (it.hasNext()) {
                    p013n.b.a(it.next());
                    throw null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
