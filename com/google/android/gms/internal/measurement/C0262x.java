package com.google.android.gms.internal.measurement;

import java.util.List;
import org.cocos2dx.okhttp3.internal.platform.Platform;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0262x extends AbstractC0269y {
    public C0262x() {
        this.f1555a.add(O.BITWISE_AND);
        this.f1555a.add(O.BITWISE_LEFT_SHIFT);
        this.f1555a.add(O.BITWISE_NOT);
        this.f1555a.add(O.BITWISE_OR);
        this.f1555a.add(O.BITWISE_RIGHT_SHIFT);
        this.f1555a.add(O.BITWISE_UNSIGNED_RIGHT_SHIFT);
        this.f1555a.add(O.BITWISE_XOR);
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0269y
    public final r a(String str, R1 r1, List list) {
        O o2 = O.ADD;
        switch (AbstractC0230s2.e(str).ordinal()) {
            case Platform.INFO /* 4 */:
                AbstractC0230s2.h(O.BITWISE_AND.name(), 2, list);
                return new C0165j(Double.valueOf(AbstractC0230s2.b(r1.b((r) list.get(0)).f().doubleValue()) & AbstractC0230s2.b(r1.b((r) list.get(1)).f().doubleValue())));
            case Platform.WARN /* 5 */:
                AbstractC0230s2.h(O.BITWISE_LEFT_SHIFT.name(), 2, list);
                return new C0165j(Double.valueOf(AbstractC0230s2.b(r1.b((r) list.get(0)).f().doubleValue()) << ((int) (AbstractC0230s2.d(r1.b((r) list.get(1)).f().doubleValue()) & 31))));
            case 6:
                AbstractC0230s2.h(O.BITWISE_NOT.name(), 1, list);
                return new C0165j(Double.valueOf(~AbstractC0230s2.b(r1.b((r) list.get(0)).f().doubleValue())));
            case 7:
                AbstractC0230s2.h(O.BITWISE_OR.name(), 2, list);
                return new C0165j(Double.valueOf(AbstractC0230s2.b(r1.b((r) list.get(0)).f().doubleValue()) | AbstractC0230s2.b(r1.b((r) list.get(1)).f().doubleValue())));
            case 8:
                AbstractC0230s2.h(O.BITWISE_RIGHT_SHIFT.name(), 2, list);
                return new C0165j(Double.valueOf(AbstractC0230s2.b(r1.b((r) list.get(0)).f().doubleValue()) >> ((int) (AbstractC0230s2.d(r1.b((r) list.get(1)).f().doubleValue()) & 31))));
            case 9:
                AbstractC0230s2.h(O.BITWISE_UNSIGNED_RIGHT_SHIFT.name(), 2, list);
                return new C0165j(Double.valueOf(AbstractC0230s2.d(r1.b((r) list.get(0)).f().doubleValue()) >>> ((int) (AbstractC0230s2.d(r1.b((r) list.get(1)).f().doubleValue()) & 31))));
            case 10:
                AbstractC0230s2.h(O.BITWISE_XOR.name(), 2, list);
                return new C0165j(Double.valueOf(AbstractC0230s2.b(r1.b((r) list.get(0)).f().doubleValue()) ^ AbstractC0230s2.b(r1.b((r) list.get(1)).f().doubleValue())));
            default:
                return super.b(str);
        }
    }
}
