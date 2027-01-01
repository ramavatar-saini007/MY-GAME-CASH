package com.google.android.datatransport.cct;

import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;
import p013n.h;

/* JADX INFO: loaded from: classes.dex */
public final class a implements h {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final String f737c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final String f738d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f739e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Set f740f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f741g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final a f742h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f744b;

    static {
        String strA = e.a("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        f737c = strA;
        String strA2 = e.a("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        f738d = strA2;
        String strA3 = e.a("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        f739e = strA3;
        f740f = Collections.unmodifiableSet(new HashSet(Arrays.asList(p011l.b.b("proto"), p011l.b.b("json"))));
        f741g = new a(strA, null);
        f742h = new a(strA2, strA3);
    }

    public a(String str, String str2) {
        this.f743a = str;
        this.f744b = str2;
    }

    public static a e(byte[] bArr) {
        String str = new String(bArr, Charset.forName("UTF-8"));
        if (!str.startsWith("1$")) {
            throw new IllegalArgumentException("Version marker missing from extras");
        }
        String[] strArrSplit = str.substring(2).split(Pattern.quote("\\"), 2);
        if (strArrSplit.length != 2) {
            throw new IllegalArgumentException("Extra is not a valid encoded LegacyFlgDestination");
        }
        String str2 = strArrSplit[0];
        if (str2.isEmpty()) {
            throw new IllegalArgumentException("Missing endpoint in CCTDestination extras");
        }
        String str3 = strArrSplit[1];
        if (str3.isEmpty()) {
            str3 = null;
        }
        return new a(str2, str3);
    }

    @Override // p013n.g
    public byte[] a() {
        return d();
    }

    @Override // p013n.h
    public Set b() {
        return f740f;
    }

    @Override // p013n.g
    public String c() {
        return "cct";
    }

    public byte[] d() {
        String str = this.f744b;
        if (str == null && this.f743a == null) {
            return null;
        }
        String str2 = this.f743a;
        if (str == null) {
            str = "";
        }
        return String.format("%s%s%s%s", "1$", str2, "\\", str).getBytes(Charset.forName("UTF-8"));
    }

    public String f() {
        return this.f744b;
    }

    public String g() {
        return this.f743a;
    }
}
