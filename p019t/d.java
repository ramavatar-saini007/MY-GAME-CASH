package p019t;

import java.util.concurrent.Executor;
import p014o.e;
import p015p.b;
import p020u.x;
import p021v.InterfaceC0445d;
import y0.a;

/* JADX INFO: loaded from: classes.dex */
public final class d implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f3879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f3880b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f3881c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f3882d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a f3883e;

    public d(a aVar, a aVar2, a aVar3, a aVar4, a aVar5) {
        this.f3879a = aVar;
        this.f3880b = aVar2;
        this.f3881c = aVar3;
        this.f3882d = aVar4;
        this.f3883e = aVar5;
    }

    public static d a(a aVar, a aVar2, a aVar3, a aVar4, a aVar5) {
        return new d(aVar, aVar2, aVar3, aVar4, aVar5);
    }

    public static c c(Executor executor, e eVar, x xVar, InterfaceC0445d interfaceC0445d, p022w.b bVar) {
        return new c(executor, eVar, xVar, interfaceC0445d, bVar);
    }

    @Override // y0.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public c get() {
        return c((Executor) this.f3879a.get(), (e) this.f3880b.get(), (x) this.f3881c.get(), (InterfaceC0445d) this.f3882d.get(), (p022w.b) this.f3883e.get());
    }
}
