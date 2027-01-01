package com.google.android.gms.measurement.internal;

import G.AbstractC0066n;

/* JADX INFO: loaded from: classes.dex */
final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final String f2369a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f2370b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final long f2371c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final long f2372d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final long f2373e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final long f2374f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final long f2375g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final Long f2376h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final Long f2377i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final Long f2378j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final Boolean f2379k;

    r(String str, String str2, long j2, long j3, long j4, long j5, long j6, Long l2, Long l3, Long l4, Boolean bool) {
        AbstractC0066n.e(str);
        AbstractC0066n.e(str2);
        AbstractC0066n.a(j2 >= 0);
        AbstractC0066n.a(j3 >= 0);
        AbstractC0066n.a(j4 >= 0);
        AbstractC0066n.a(j6 >= 0);
        this.f2369a = str;
        this.f2370b = str2;
        this.f2371c = j2;
        this.f2372d = j3;
        this.f2373e = j4;
        this.f2374f = j5;
        this.f2375g = j6;
        this.f2376h = l2;
        this.f2377i = l3;
        this.f2378j = l4;
        this.f2379k = bool;
    }

    final r a(Long l2, Long l3, Boolean bool) {
        return new r(this.f2369a, this.f2370b, this.f2371c, this.f2372d, this.f2373e, this.f2374f, this.f2375g, this.f2376h, l2, l3, (bool == null || bool.booleanValue()) ? bool : null);
    }

    final r b(long j2, long j3) {
        return new r(this.f2369a, this.f2370b, this.f2371c, this.f2372d, this.f2373e, this.f2374f, j2, Long.valueOf(j3), this.f2377i, this.f2378j, this.f2379k);
    }

    final r c(long j2) {
        return new r(this.f2369a, this.f2370b, this.f2371c, this.f2372d, this.f2373e, j2, this.f2375g, this.f2376h, this.f2377i, this.f2378j, this.f2379k);
    }
}
