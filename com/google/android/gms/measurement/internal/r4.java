package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.A5;
import com.google.android.gms.internal.measurement.C0100a2;
import com.google.android.gms.internal.measurement.C0108b2;
import com.google.android.gms.internal.measurement.C0116c2;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class r4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f2390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f2391b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private C0100a2 f2392c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private BitSet f2393d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private BitSet f2394e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Map f2395f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Map f2396g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ C0288b f2397h;

    /* synthetic */ r4(C0288b c0288b, String str, W.D d2) {
        this.f2397h = c0288b;
        this.f2390a = str;
        this.f2391b = true;
        this.f2393d = new BitSet();
        this.f2394e = new BitSet();
        this.f2395f = new p000a.a();
        this.f2396g = new p000a.a();
    }

    final com.google.android.gms.internal.measurement.G1 a(int i2) {
        ArrayList arrayList;
        List listEmptyList;
        com.google.android.gms.internal.measurement.F1 f1E = com.google.android.gms.internal.measurement.G1.E();
        f1E.r(i2);
        f1E.t(this.f2391b);
        C0100a2 c0100a2 = this.f2392c;
        if (c0100a2 != null) {
            f1E.u(c0100a2);
        }
        com.google.android.gms.internal.measurement.Z1 z1I = C0100a2.I();
        z1I.s(d4.H(this.f2393d));
        z1I.u(d4.H(this.f2394e));
        Map map = this.f2395f;
        if (map == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList(map.size());
            for (Integer num : this.f2395f.keySet()) {
                int iIntValue = num.intValue();
                Long l2 = (Long) this.f2395f.get(num);
                if (l2 != null) {
                    com.google.android.gms.internal.measurement.H1 h1F = com.google.android.gms.internal.measurement.I1.F();
                    h1F.s(iIntValue);
                    h1F.r(l2.longValue());
                    arrayList2.add((com.google.android.gms.internal.measurement.I1) h1F.m());
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList != null) {
            z1I.r(arrayList);
        }
        Map map2 = this.f2396g;
        if (map2 == null) {
            listEmptyList = Collections.emptyList();
        } else {
            ArrayList arrayList3 = new ArrayList(map2.size());
            for (Integer num2 : this.f2396g.keySet()) {
                C0108b2 c0108b2G = C0116c2.G();
                c0108b2G.s(num2.intValue());
                List list = (List) this.f2396g.get(num2);
                if (list != null) {
                    Collections.sort(list);
                    c0108b2G.r(list);
                }
                arrayList3.add((C0116c2) c0108b2G.m());
            }
            listEmptyList = arrayList3;
        }
        z1I.t(listEmptyList);
        f1E.s(z1I);
        return (com.google.android.gms.internal.measurement.G1) f1E.m();
    }

    final void c(u4 u4Var) {
        int iA = u4Var.a();
        Boolean bool = u4Var.f2454c;
        if (bool != null) {
            this.f2394e.set(iA, bool.booleanValue());
        }
        Boolean bool2 = u4Var.f2455d;
        if (bool2 != null) {
            this.f2393d.set(iA, bool2.booleanValue());
        }
        if (u4Var.f2456e != null) {
            Map map = this.f2395f;
            Integer numValueOf = Integer.valueOf(iA);
            Long l2 = (Long) map.get(numValueOf);
            long jLongValue = u4Var.f2456e.longValue() / 1000;
            if (l2 == null || jLongValue > l2.longValue()) {
                this.f2395f.put(numValueOf, Long.valueOf(jLongValue));
            }
        }
        if (u4Var.f2457f != null) {
            Map map2 = this.f2396g;
            Integer numValueOf2 = Integer.valueOf(iA);
            List arrayList = (List) map2.get(numValueOf2);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.f2396g.put(numValueOf2, arrayList);
            }
            if (u4Var.c()) {
                arrayList.clear();
            }
            A5.c();
            C0318h c0318hZ = this.f2397h.f2093a.z();
            String str = this.f2390a;
            U0 u1 = V0.f1883Y;
            if (c0318hZ.B(str, u1) && u4Var.b()) {
                arrayList.clear();
            }
            A5.c();
            if (!this.f2397h.f2093a.z().B(this.f2390a, u1)) {
                arrayList.add(Long.valueOf(u4Var.f2457f.longValue() / 1000));
                return;
            }
            Long lValueOf = Long.valueOf(u4Var.f2457f.longValue() / 1000);
            if (arrayList.contains(lValueOf)) {
                return;
            }
            arrayList.add(lValueOf);
        }
    }

    /* synthetic */ r4(C0288b c0288b, String str, C0100a2 c0100a2, BitSet bitSet, BitSet bitSet2, Map map, Map map2, W.D d2) {
        this.f2397h = c0288b;
        this.f2390a = str;
        this.f2393d = bitSet;
        this.f2394e = bitSet2;
        this.f2395f = map;
        this.f2396g = new p000a.a();
        for (Integer num : map2.keySet()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add((Long) map2.get(num));
            this.f2396g.put(num, arrayList);
        }
        this.f2391b = false;
        this.f2392c = c0100a2;
    }
}
