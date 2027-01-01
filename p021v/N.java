package p021v;

import p015p.b;
import y0.a;

/* JADX INFO: loaded from: classes.dex */
public final class N implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f4038a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f4039b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f4040c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f4041d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a f4042e;

    public N(a aVar, a aVar2, a aVar3, a aVar4, a aVar5) {
        this.f4038a = aVar;
        this.f4039b = aVar2;
        this.f4040c = aVar3;
        this.f4041d = aVar4;
        this.f4042e = aVar5;
    }

    public static N a(a aVar, a aVar2, a aVar3, a aVar4, a aVar5) {
        return new N(aVar, aVar2, aVar3, aVar4, aVar5);
    }

    public static M c(p023x.a aVar, p023x.a aVar2, Object obj, Object obj2, a aVar3) {
        return new M(aVar, aVar2, (AbstractC0446e) obj, (U) obj2, aVar3);
    }

    @Override // y0.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public M get() {
        return c((p023x.a) this.f4038a.get(), (p023x.a) this.f4039b.get(), this.f4040c.get(), this.f4041d.get(), this.f4042e);
    }
}
