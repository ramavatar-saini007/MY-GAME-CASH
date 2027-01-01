package com.google.android.gms.measurement.internal;

import android.util.Log;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.d1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC0300d1 implements Runnable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ int f2087i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ String f2088j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final /* synthetic */ Object f2089k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final /* synthetic */ Object f2090l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final /* synthetic */ Object f2091m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final /* synthetic */ C0315g1 f2092n;

    RunnableC0300d1(C0315g1 c0315g1, int i2, String str, Object obj, Object obj2, Object obj3) {
        this.f2092n = c0315g1;
        this.f2087i = i2;
        this.f2088j = str;
        this.f2089k = obj;
        this.f2090l = obj2;
        this.f2091m = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0379t1 c0379t1F = this.f2092n.f2093a.F();
        if (!c0379t1F.n()) {
            Log.println(6, this.f2092n.C(), "Persisted config not initialized. Not logging error/warn");
            return;
        }
        C0315g1 c0315g1 = this.f2092n;
        if (c0315g1.f2117c == 0) {
            if (c0315g1.f2093a.z().H()) {
                C0315g1 c0315g2 = this.f2092n;
                c0315g2.f2093a.e();
                c0315g2.f2117c = 'C';
            } else {
                C0315g1 c0315g3 = this.f2092n;
                c0315g3.f2093a.e();
                c0315g3.f2117c = 'c';
            }
        }
        C0315g1 c0315g4 = this.f2092n;
        if (c0315g4.f2118d < 0) {
            c0315g4.f2093a.z().q();
            c0315g4.f2118d = 74029L;
        }
        char cCharAt = "01VDIWEA?".charAt(this.f2087i);
        C0315g1 c0315g5 = this.f2092n;
        String strSubstring = "2" + cCharAt + c0315g5.f2117c + c0315g5.f2118d + ":" + C0315g1.A(true, this.f2088j, this.f2089k, this.f2090l, this.f2091m);
        if (strSubstring.length() > 1024) {
            strSubstring = this.f2088j.substring(0, 1024);
        }
        C0369r1 c0369r1 = c0379t1F.f2417d;
        if (c0369r1 != null) {
            c0369r1.b(strSubstring, 1L);
        }
    }
}
