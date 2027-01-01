package p013n;

import p015p.b;
import p019t.e;
import p020u.r;
import p020u.v;
import y0.a;

/* JADX INFO: loaded from: classes.dex */
public final class w implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f3199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f3200b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f3201c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f3202d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a f3203e;

    public w(a aVar, a aVar2, a aVar3, a aVar4, a aVar5) {
        this.f3199a = aVar;
        this.f3200b = aVar2;
        this.f3201c = aVar3;
        this.f3202d = aVar4;
        this.f3203e = aVar5;
    }

    public static w a(a aVar, a aVar2, a aVar3, a aVar4, a aVar5) {
        return new w(aVar, aVar2, aVar3, aVar4, aVar5);
    }

    public static u c(p023x.a aVar, p023x.a aVar2, e eVar, r rVar, v vVar) {
        return new u(aVar, aVar2, eVar, rVar, vVar);
    }

    @Override // y0.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public u get() {
        return c((p023x.a) this.f3199a.get(), (p023x.a) this.f3200b.get(), (e) this.f3201c.get(), (r) this.f3202d.get(), (v) this.f3203e.get());
    }
}
