package com.google.android.gms.internal.measurement;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0237t2 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    static HashMap f1502f;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static Object f1507k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static boolean f1508l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Uri f1497a = Uri.parse("content://com.google.android.gsf.gservices");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Uri f1498b = Uri.parse("content://com.google.android.gsf.gservices/prefix");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Pattern f1499c = Pattern.compile("^(1|true|t|on|yes|y)$", 2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Pattern f1500d = Pattern.compile("^(0|false|f|off|no|n)$", 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final AtomicBoolean f1501e = new AtomicBoolean();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final HashMap f1503g = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    static final HashMap f1504h = new HashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    static final HashMap f1505i = new HashMap();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    static final HashMap f1506j = new HashMap();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    static final String[] f1509m = new String[0];

    public static String a(ContentResolver contentResolver, String str, String str2) {
        synchronized (AbstractC0237t2.class) {
            try {
                String str3 = null;
                if (f1502f == null) {
                    f1501e.set(false);
                    f1502f = new HashMap();
                    f1507k = new Object();
                    f1508l = false;
                    contentResolver.registerContentObserver(f1497a, true, new C0223r2(null));
                } else if (f1501e.getAndSet(false)) {
                    f1502f.clear();
                    f1503g.clear();
                    f1504h.clear();
                    f1505i.clear();
                    f1506j.clear();
                    f1507k = new Object();
                    f1508l = false;
                }
                Object obj = f1507k;
                if (f1502f.containsKey(str)) {
                    String str4 = (String) f1502f.get(str);
                    if (str4 != null) {
                        str3 = str4;
                    }
                    return str3;
                }
                int length = f1509m.length;
                Cursor cursorQuery = contentResolver.query(f1497a, null, null, new String[]{str}, null);
                if (cursorQuery == null) {
                    return null;
                }
                try {
                    if (!cursorQuery.moveToFirst()) {
                        c(obj, str, null);
                        return null;
                    }
                    String string = cursorQuery.getString(1);
                    if (string != null && string.equals(null)) {
                        string = null;
                    }
                    c(obj, str, string);
                    return string != null ? string : null;
                } finally {
                    cursorQuery.close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static void c(Object obj, String str, String str2) {
        synchronized (AbstractC0237t2.class) {
            try {
                if (obj == f1507k) {
                    f1502f.put(str, str2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
