package p020u;

import java.util.concurrent.Executor;
import p015p.b;
import p021v.InterfaceC0445d;
import y0.a;

/* JADX INFO: loaded from: classes.dex */
public final class w implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f4008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f4009b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f4010c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f4011d;

    public w(a aVar, a aVar2, a aVar3, a aVar4) {
        this.f4008a = aVar;
        this.f4009b = aVar2;
        this.f4010c = aVar3;
        this.f4011d = aVar4;
    }

    public static w a(a aVar, a aVar2, a aVar3, a aVar4) {
        return new w(aVar, aVar2, aVar3, aVar4);
    }

    public static v c(Executor executor, InterfaceC0445d interfaceC0445d, x xVar, p022w.b bVar) {
        return new v(executor, interfaceC0445d, xVar, bVar);
    }

    @Override // y0.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public v get() {
        return c((Executor) this.f4008a.get(), (InterfaceC0445d) this.f4009b.get(), (x) this.f4010c.get(), (p022w.b) this.f4011d.get());
    }
}
