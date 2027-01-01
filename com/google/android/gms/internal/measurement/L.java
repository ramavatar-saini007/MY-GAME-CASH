package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class L extends AbstractC0269y {
    protected L() {
        this.f1555a.add(O.ADD);
        this.f1555a.add(O.DIVIDE);
        this.f1555a.add(O.MODULUS);
        this.f1555a.add(O.MULTIPLY);
        this.f1555a.add(O.NEGATE);
        this.f1555a.add(O.POST_DECREMENT);
        this.f1555a.add(O.POST_INCREMENT);
        this.f1555a.add(O.PRE_DECREMENT);
        this.f1555a.add(O.PRE_INCREMENT);
        this.f1555a.add(O.SUBTRACT);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0269y
    public final r a(String str, R1 r1, List list) {
        O o2 = O.ADD;
        int iOrdinal = AbstractC0230s2.e(str).ordinal();
        if (iOrdinal == 0) {
            AbstractC0230s2.h(O.ADD.name(), 2, list);
            r rVarB = r1.b((r) list.get(0));
            r rVarB2 = r1.b((r) list.get(1));
            return ((rVarB instanceof InterfaceC0193n) || (rVarB instanceof C0248v) || (rVarB2 instanceof InterfaceC0193n) || (rVarB2 instanceof C0248v)) ? new C0248v(String.valueOf(rVarB.g()).concat(String.valueOf(rVarB2.g()))) : new C0165j(Double.valueOf(rVarB.f().doubleValue() + rVarB2.f().doubleValue()));
        }
        if (iOrdinal == 21) {
            AbstractC0230s2.h(O.DIVIDE.name(), 2, list);
            return new C0165j(Double.valueOf(r1.b((r) list.get(0)).f().doubleValue() / r1.b((r) list.get(1)).f().doubleValue()));
        }
        if (iOrdinal == 59) {
            AbstractC0230s2.h(O.SUBTRACT.name(), 2, list);
            return new C0165j(Double.valueOf(r1.b((r) list.get(0)).f().doubleValue() + new C0165j(Double.valueOf(-r1.b((r) list.get(1)).f().doubleValue())).f().doubleValue()));
        }
        if (iOrdinal == 52 || iOrdinal == 53) {
            AbstractC0230s2.h(str, 2, list);
            r rVarB3 = r1.b((r) list.get(0));
            r1.b((r) list.get(1));
            return rVarB3;
        }
        if (iOrdinal == 55 || iOrdinal == 56) {
            AbstractC0230s2.h(str, 1, list);
            return r1.b((r) list.get(0));
        }
        switch (iOrdinal) {
            case 44:
                AbstractC0230s2.h(O.MODULUS.name(), 2, list);
                return new C0165j(Double.valueOf(r1.b((r) list.get(0)).f().doubleValue() % r1.b((r) list.get(1)).f().doubleValue()));
            case 45:
                AbstractC0230s2.h(O.MULTIPLY.name(), 2, list);
                return new C0165j(Double.valueOf(r1.b((r) list.get(0)).f().doubleValue() * r1.b((r) list.get(1)).f().doubleValue()));
            case 46:
                AbstractC0230s2.h(O.NEGATE.name(), 1, list);
                return new C0165j(Double.valueOf(-r1.b((r) list.get(0)).f().doubleValue()));
            default:
                return super.b(str);
        }
    }
}
