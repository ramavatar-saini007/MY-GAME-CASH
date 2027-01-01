package p013n;

import p011l.b;
import p011l.c;
import p011l.e;

/* JADX INFO: loaded from: classes.dex */
abstract class o {

    public static abstract class a {
        public abstract o a();

        abstract a b(b bVar);

        abstract a c(c cVar);

        abstract a d(e eVar);

        public abstract a e(p pVar);

        public abstract a f(String str);
    }

    o() {
    }

    public static a a() {
        return new d.b();
    }

    public abstract b b();

    abstract c c();

    public byte[] d() {
        return (byte[]) e().a(c().b());
    }

    abstract e e();

    public abstract p f();

    public abstract String g();
}
