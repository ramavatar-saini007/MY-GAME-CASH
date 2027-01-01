package com.google.android.gms.internal.measurement;

import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
final class D implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ AbstractC0172k f944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ R1 f945b;

    D(AbstractC0172k abstractC0172k, R1 r1) {
        this.f944a = abstractC0172k;
        this.f945b = r1;
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        r rVar = (r) obj;
        r rVar2 = (r) obj2;
        AbstractC0172k abstractC0172k = this.f944a;
        R1 r1 = this.f945b;
        if (rVar instanceof C0255w) {
            return !(rVar2 instanceof C0255w) ? 1 : 0;
        }
        if (rVar2 instanceof C0255w) {
            return -1;
        }
        return abstractC0172k == null ? rVar.g().compareTo(rVar2.g()) : (int) AbstractC0230s2.a(abstractC0172k.a(r1, Arrays.asList(rVar, rVar2)).f().doubleValue());
    }
}
