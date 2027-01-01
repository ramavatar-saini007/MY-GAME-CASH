package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class N extends AbstractC0269y {
    protected N() {
        this.f1555a.add(O.ASSIGN);
        this.f1555a.add(O.CONST);
        this.f1555a.add(O.CREATE_ARRAY);
        this.f1555a.add(O.CREATE_OBJECT);
        this.f1555a.add(O.EXPRESSION_LIST);
        this.f1555a.add(O.GET);
        this.f1555a.add(O.GET_INDEX);
        this.f1555a.add(O.GET_PROPERTY);
        this.f1555a.add(O.NULL);
        this.f1555a.add(O.SET_PROPERTY);
        this.f1555a.add(O.TYPEOF);
        this.f1555a.add(O.UNDEFINED);
        this.f1555a.add(O.VAR);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0269y
    public final r a(String str, R1 r1, List list) {
        String str2;
        int i2 = 0;
        O o2 = O.ADD;
        int iOrdinal = AbstractC0230s2.e(str).ordinal();
        if (iOrdinal == 3) {
            AbstractC0230s2.h(O.ASSIGN.name(), 2, list);
            r rVarB = r1.b((r) list.get(0));
            if (!(rVarB instanceof C0248v)) {
                throw new IllegalArgumentException(String.format("Expected string for assign var. got %s", rVarB.getClass().getCanonicalName()));
            }
            if (!r1.h(rVarB.g())) {
                throw new IllegalArgumentException(String.format("Attempting to assign undefined value %s", rVarB.g()));
            }
            r rVarB2 = r1.b((r) list.get(1));
            r1.g(rVarB.g(), rVarB2);
            return rVarB2;
        }
        if (iOrdinal == 14) {
            AbstractC0230s2.i(O.CONST.name(), 2, list);
            if (list.size() % 2 != 0) {
                throw new IllegalArgumentException(String.format("CONST requires an even number of arguments, found %s", Integer.valueOf(list.size())));
            }
            for (int i3 = 0; i3 < list.size() - 1; i3 += 2) {
                r rVarB3 = r1.b((r) list.get(i3));
                if (!(rVarB3 instanceof C0248v)) {
                    throw new IllegalArgumentException(String.format("Expected string for const name. got %s", rVarB3.getClass().getCanonicalName()));
                }
                r1.f(rVarB3.g(), r1.b((r) list.get(i3 + 1)));
            }
            return r.f1470a;
        }
        if (iOrdinal == 24) {
            AbstractC0230s2.i(O.EXPRESSION_LIST.name(), 1, list);
            r rVarB4 = r.f1470a;
            while (i2 < list.size()) {
                rVarB4 = r1.b((r) list.get(i2));
                if (rVarB4 instanceof C0151h) {
                    throw new IllegalStateException("ControlValue cannot be in an expression list");
                }
                i2++;
            }
            return rVarB4;
        }
        if (iOrdinal == 33) {
            AbstractC0230s2.h(O.GET.name(), 1, list);
            r rVarB5 = r1.b((r) list.get(0));
            if (rVarB5 instanceof C0248v) {
                return r1.d(rVarB5.g());
            }
            throw new IllegalArgumentException(String.format("Expected string for get var. got %s", rVarB5.getClass().getCanonicalName()));
        }
        if (iOrdinal == 49) {
            AbstractC0230s2.h(O.NULL.name(), 0, list);
            return r.f1471b;
        }
        if (iOrdinal == 58) {
            AbstractC0230s2.h(O.SET_PROPERTY.name(), 3, list);
            r rVarB6 = r1.b((r) list.get(0));
            r rVarB7 = r1.b((r) list.get(1));
            r rVarB8 = r1.b((r) list.get(2));
            if (rVarB6 == r.f1470a || rVarB6 == r.f1471b) {
                throw new IllegalStateException(String.format("Can't set property %s of %s", rVarB7.g(), rVarB6.g()));
            }
            if ((rVarB6 instanceof C0137f) && (rVarB7 instanceof C0165j)) {
                ((C0137f) rVarB6).B(rVarB7.f().intValue(), rVarB8);
            } else if (rVarB6 instanceof InterfaceC0193n) {
                ((InterfaceC0193n) rVarB6).r(rVarB7.g(), rVarB8);
            }
            return rVarB8;
        }
        if (iOrdinal == 17) {
            if (list.isEmpty()) {
                return new C0137f();
            }
            C0137f c0137f = new C0137f();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                r rVarB9 = r1.b((r) it.next());
                if (rVarB9 instanceof C0151h) {
                    throw new IllegalStateException("Failed to evaluate array element");
                }
                c0137f.B(i2, rVarB9);
                i2++;
            }
            return c0137f;
        }
        if (iOrdinal == 18) {
            if (list.isEmpty()) {
                return new C0200o();
            }
            if (list.size() % 2 != 0) {
                throw new IllegalArgumentException(String.format("CREATE_OBJECT requires an even number of arguments, found %s", Integer.valueOf(list.size())));
            }
            C0200o c0200o = new C0200o();
            while (i2 < list.size() - 1) {
                r rVarB10 = r1.b((r) list.get(i2));
                r rVarB11 = r1.b((r) list.get(i2 + 1));
                if ((rVarB10 instanceof C0151h) || (rVarB11 instanceof C0151h)) {
                    throw new IllegalStateException("Failed to evaluate map entry");
                }
                c0200o.r(rVarB10.g(), rVarB11);
                i2 += 2;
            }
            return c0200o;
        }
        if (iOrdinal == 35 || iOrdinal == 36) {
            AbstractC0230s2.h(O.GET_PROPERTY.name(), 2, list);
            r rVarB12 = r1.b((r) list.get(0));
            r rVarB13 = r1.b((r) list.get(1));
            if ((rVarB12 instanceof C0137f) && AbstractC0230s2.k(rVarB13)) {
                return ((C0137f) rVarB12).u(rVarB13.f().intValue());
            }
            if (rVarB12 instanceof InterfaceC0193n) {
                return ((InterfaceC0193n) rVarB12).p(rVarB13.g());
            }
            if (rVarB12 instanceof C0248v) {
                if ("length".equals(rVarB13.g())) {
                    return new C0165j(Double.valueOf(rVarB12.g().length()));
                }
                if (AbstractC0230s2.k(rVarB13) && rVarB13.f().doubleValue() < rVarB12.g().length()) {
                    return new C0248v(String.valueOf(rVarB12.g().charAt(rVarB13.f().intValue())));
                }
            }
            return r.f1470a;
        }
        switch (iOrdinal) {
            case 62:
                AbstractC0230s2.h(O.TYPEOF.name(), 1, list);
                r rVarB14 = r1.b((r) list.get(0));
                if (rVarB14 instanceof C0255w) {
                    str2 = "undefined";
                } else if (rVarB14 instanceof C0144g) {
                    str2 = "boolean";
                } else if (rVarB14 instanceof C0165j) {
                    str2 = "number";
                } else if (rVarB14 instanceof C0248v) {
                    str2 = "string";
                } else if (rVarB14 instanceof C0214q) {
                    str2 = "function";
                } else {
                    if ((rVarB14 instanceof C0227s) || (rVarB14 instanceof C0151h)) {
                        throw new IllegalArgumentException(String.format("Unsupported value type %s in typeof", rVarB14));
                    }
                    str2 = "object";
                }
                return new C0248v(str2);
            case 63:
                AbstractC0230s2.h(O.UNDEFINED.name(), 0, list);
                return r.f1470a;
            case 64:
                AbstractC0230s2.i(O.VAR.name(), 1, list);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    r rVarB15 = r1.b((r) it2.next());
                    if (!(rVarB15 instanceof C0248v)) {
                        throw new IllegalArgumentException(String.format("Expected string for var name. got %s", rVarB15.getClass().getCanonicalName()));
                    }
                    r1.e(rVarB15.g(), r.f1470a);
                }
                return r.f1470a;
            default:
                return super.b(str);
        }
    }
}
