package com.google.android.gms.internal.measurement;

import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.n4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0198n4 extends C0200o {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final C0113c f1398j;

    public C0198n4(C0113c c0113c) {
        this.f1398j = c0113c;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:23:0x0051  */
    @Override // com.google.android.gms.internal.measurement.C0200o, com.google.android.gms.internal.measurement.r
    public final r l(String str, R1 r1, List list) {
        byte b2;
        switch (str) {
            case "getEventName":
                b2 = 0;
                break;
            case "getTimestamp":
                b2 = 3;
                break;
            case "getParamValue":
                b2 = 1;
                break;
            case "getParams":
                b2 = 2;
                break;
            case "setParamValue":
                b2 = 5;
                break;
            case "setEventName":
                b2 = 4;
                break;
            default:
                b2 = -1;
                break;
        }
        if (b2 == 0) {
            AbstractC0230s2.h("getEventName", 0, list);
            return new C0248v(this.f1398j.b().d());
        }
        if (b2 == 1) {
            AbstractC0230s2.h("getParamValue", 1, list);
            return T2.b(this.f1398j.b().c(r1.b((r) list.get(0)).g()));
        }
        if (b2 == 2) {
            AbstractC0230s2.h("getParams", 0, list);
            Map mapE = this.f1398j.b().e();
            C0200o c0200o = new C0200o();
            for (String str2 : mapE.keySet()) {
                c0200o.r(str2, T2.b(mapE.get(str2)));
            }
            return c0200o;
        }
        if (b2 == 3) {
            AbstractC0230s2.h("getTimestamp", 0, list);
            return new C0165j(Double.valueOf(this.f1398j.b().a()));
        }
        if (b2 != 4) {
            if (b2 != 5) {
                return super.l(str, r1, list);
            }
            AbstractC0230s2.h("setParamValue", 2, list);
            String strG = r1.b((r) list.get(0)).g();
            r rVarB = r1.b((r) list.get(1));
            this.f1398j.b().g(strG, AbstractC0230s2.f(rVarB));
            return rVarB;
        }
        AbstractC0230s2.h("setEventName", 1, list);
        r rVarB2 = r1.b((r) list.get(0));
        if (r.f1470a.equals(rVarB2) || r.f1471b.equals(rVarB2)) {
            throw new IllegalArgumentException("Illegal event name");
        }
        this.f1398j.b().f(rVarB2.g());
        return new C0248v(rVarB2.g());
    }
}
