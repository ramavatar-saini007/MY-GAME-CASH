package p020u;

import android.content.Context;
import java.util.concurrent.Executor;
import p014o.e;
import p015p.b;
import p021v.InterfaceC0444c;
import p021v.InterfaceC0445d;
import y0.a;

/* JADX INFO: loaded from: classes.dex */
public final class s implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f3993a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f3994b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f3995c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f3996d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final a f3997e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final a f3998f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final a f3999g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final a f4000h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final a f4001i;

    public s(a aVar, a aVar2, a aVar3, a aVar4, a aVar5, a aVar6, a aVar7, a aVar8, a aVar9) {
        this.f3993a = aVar;
        this.f3994b = aVar2;
        this.f3995c = aVar3;
        this.f3996d = aVar4;
        this.f3997e = aVar5;
        this.f3998f = aVar6;
        this.f3999g = aVar7;
        this.f4000h = aVar8;
        this.f4001i = aVar9;
    }

    public static s a(a aVar, a aVar2, a aVar3, a aVar4, a aVar5, a aVar6, a aVar7, a aVar8, a aVar9) {
        return new s(aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7, aVar8, aVar9);
    }

    public static r c(Context context, e eVar, InterfaceC0445d interfaceC0445d, x xVar, Executor executor, p022w.b bVar, p023x.a aVar, p023x.a aVar2, InterfaceC0444c interfaceC0444c) {
        return new r(context, eVar, interfaceC0445d, xVar, executor, bVar, aVar, aVar2, interfaceC0444c);
    }

    @Override // y0.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public r get() {
        return c((Context) this.f3993a.get(), (e) this.f3994b.get(), (InterfaceC0445d) this.f3995c.get(), (x) this.f3996d.get(), (Executor) this.f3997e.get(), (p022w.b) this.f3998f.get(), (p023x.a) this.f3999g.get(), (p023x.a) this.f4000h.get(), (InterfaceC0444c) this.f4001i.get());
    }
}
