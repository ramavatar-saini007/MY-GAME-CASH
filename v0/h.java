package v0;

import android.content.Context;
import d0.C0440d;
import d0.InterfaceC0441e;
import d0.r;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    public interface a {
        String a(Object obj);
    }

    public static C0440d b(String str, String str2) {
        return C0440d.j(f.a(str, str2), f.class);
    }

    public static C0440d c(final String str, final a aVar) {
        return C0440d.k(f.class).b(r.i(Context.class)).f(new d0.h() { // from class: v0.g
            @Override // d0.h
            public final Object a(InterfaceC0441e interfaceC0441e) {
                return h.d(str, aVar, interfaceC0441e);
            }
        }).d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ f d(String str, a aVar, InterfaceC0441e interfaceC0441e) {
        return f.a(str, aVar.a((Context) interfaceC0441e.a(Context.class)));
    }
}
