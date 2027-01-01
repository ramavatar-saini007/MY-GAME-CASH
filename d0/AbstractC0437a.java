package d0;

import java.util.Set;

/* JADX INFO: renamed from: d0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC0437a implements InterfaceC0441e {
    AbstractC0437a() {
    }

    @Override // d0.InterfaceC0441e
    public Object a(Class cls) {
        n0.b bVarB = b(cls);
        if (bVarB == null) {
            return null;
        }
        return bVarB.get();
    }

    @Override // d0.InterfaceC0441e
    public Set c(Class cls) {
        return (Set) d(cls).get();
    }
}
