package E;

import D.C0040d;
import G.AbstractC0055c;
import G.AbstractC0066n;
import G.C0056d;
import G.InterfaceC0061i;
import android.content.Context;
import android.os.Looper;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AbstractC0000a f143a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f144b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f145c;

    /* JADX INFO: renamed from: E.a$a, reason: collision with other inner class name */
    public static abstract class AbstractC0000a extends e {
        public f a(Context context, Looper looper, C0056d c0056d, Object obj, E.e.a aVar, E.e.b bVar) {
            return b(context, looper, c0056d, obj, aVar, bVar);
        }

        public f b(Context context, Looper looper, C0056d c0056d, Object obj, F.c cVar, F.h hVar) {
            throw new UnsupportedOperationException("buildClient must be implemented");
        }
    }

    public interface b {
    }

    public static class c {
    }

    public interface d {
    }

    public static abstract class e {
    }

    public interface f extends b {
        boolean a();

        C0040d[] b();

        boolean c();

        String d();

        String e();

        Set g();

        void h(AbstractC0055c.e eVar);

        void i(AbstractC0055c.InterfaceC0002c interfaceC0002c);

        void j();

        void k(String str);

        boolean l();

        boolean n();

        void o(InterfaceC0061i interfaceC0061i, Set set);

        int p();
    }

    public static final class g extends c {
    }

    public a(String str, AbstractC0000a abstractC0000a, g gVar) {
        AbstractC0066n.j(abstractC0000a, "Cannot construct an Api with a null ClientBuilder");
        AbstractC0066n.j(gVar, "Cannot construct an Api with a null ClientKey");
        this.f145c = str;
        this.f143a = abstractC0000a;
        this.f144b = gVar;
    }

    public final AbstractC0000a a() {
        return this.f143a;
    }

    public final String b() {
        return this.f145c;
    }
}
