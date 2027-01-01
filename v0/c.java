package v0;

import d0.C0440d;
import d0.InterfaceC0441e;
import d0.r;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class c implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f4098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d f4099b;

    c(Set set, d dVar) {
        this.f4098a = e(set);
        this.f4099b = dVar;
    }

    public static C0440d c() {
        return C0440d.c(i.class).b(r.k(f.class)).f(new d0.h() { // from class: v0.b
            @Override // d0.h
            public final Object a(InterfaceC0441e interfaceC0441e) {
                return c.d(interfaceC0441e);
            }
        }).d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ i d(InterfaceC0441e interfaceC0441e) {
        return new c(interfaceC0441e.c(f.class), d.a());
    }

    private static String e(Set set) {
        StringBuilder sb = new StringBuilder();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            f fVar = (f) it.next();
            sb.append(fVar.b());
            sb.append('/');
            sb.append(fVar.c());
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    @Override // v0.i
    public String a() {
        if (this.f4099b.b().isEmpty()) {
            return this.f4098a;
        }
        return this.f4098a + ' ' + e(this.f4099b.b());
    }
}
