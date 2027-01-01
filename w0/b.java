package w0;

import com.google.firebase.components.ComponentRegistrar;
import d0.C0440d;
import d0.InterfaceC0441e;
import d0.h;
import d0.j;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class b implements j {
    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object c(String str, C0440d c0440d, InterfaceC0441e interfaceC0441e) {
        try {
            c.b(str);
            return c0440d.f().a(interfaceC0441e);
        } finally {
            c.a();
        }
    }

    @Override // d0.j
    public List a(ComponentRegistrar componentRegistrar) {
        ArrayList arrayList = new ArrayList();
        for (final C0440d c0440dR : componentRegistrar.getComponents()) {
            final String strG = c0440dR.g();
            if (strG != null) {
                c0440dR = c0440dR.r(new h() { // from class: w0.a
                    @Override // d0.h
                    public final Object a(InterfaceC0441e interfaceC0441e) {
                        return b.c(strG, c0440dR, interfaceC0441e);
                    }
                });
            }
            arrayList.add(c0440dR);
        }
        return arrayList;
    }
}
