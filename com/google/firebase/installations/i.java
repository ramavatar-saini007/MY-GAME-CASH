package com.google.firebase.installations;

import android.text.TextUtils;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f2559b = TimeUnit.HOURS.toSeconds(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f2560c = Pattern.compile("\\AA[\\w-]{38}\\z");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static i f2561d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r0.a f2562a;

    private i(r0.a aVar) {
        this.f2562a = aVar;
    }

    public static i c() {
        return d(r0.b.b());
    }

    public static i d(r0.a aVar) {
        if (f2561d == null) {
            f2561d = new i(aVar);
        }
        return f2561d;
    }

    static boolean g(String str) {
        return f2560c.matcher(str).matches();
    }

    static boolean h(String str) {
        return str.contains(":");
    }

    public long a() {
        return this.f2562a.a();
    }

    public long b() {
        return TimeUnit.MILLISECONDS.toSeconds(a());
    }

    public long e() {
        return (long) (Math.random() * 1000.0d);
    }

    public boolean f(p0.d dVar) {
        return TextUtils.isEmpty(dVar.b()) || dVar.h() + dVar.c() < b() + f2559b;
    }
}
