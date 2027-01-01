package com.google.firebase.messaging;

import G.AbstractC0065m;
import android.text.TextUtils;
import android.util.Log;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
final class b0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Pattern f2687d = Pattern.compile("[a-zA-Z0-9-_.~%]{1,900}");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f2689b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f2690c;

    private b0(String str, String str2) {
        this.f2688a = d(str2, str);
        this.f2689b = str;
        this.f2690c = str + "!" + str2;
    }

    static b0 a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split("!", -1);
        if (strArrSplit.length != 2) {
            return null;
        }
        return new b0(strArrSplit[0], strArrSplit[1]);
    }

    private static String d(String str, String str2) {
        if (str != null && str.startsWith("/topics/")) {
            Log.w("FirebaseMessaging", String.format("Format /topics/topic-name is deprecated. Only 'topic-name' should be used in %s.", str2));
            str = str.substring(8);
        }
        if (str == null || !f2687d.matcher(str).matches()) {
            throw new IllegalArgumentException(String.format("Invalid topic name: %s does not match the allowed format %s.", str, "[a-zA-Z0-9-_.~%]{1,900}"));
        }
        return str;
    }

    public static b0 f(String str) {
        return new b0("S", str);
    }

    public static b0 g(String str) {
        return new b0("U", str);
    }

    public String b() {
        return this.f2689b;
    }

    public String c() {
        return this.f2688a;
    }

    public String e() {
        return this.f2690c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return this.f2688a.equals(b0Var.f2688a) && this.f2689b.equals(b0Var.f2689b);
    }

    public int hashCode() {
        return AbstractC0065m.b(this.f2689b, this.f2688a);
    }
}
