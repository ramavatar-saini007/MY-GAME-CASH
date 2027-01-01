package p019t;

import android.content.Context;
import p015p.b;
import p015p.d;
import p020u.f;
import p020u.x;
import p021v.InterfaceC0445d;
import y0.a;

/* JADX INFO: loaded from: classes.dex */
public final class i implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f3885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f3886b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f3887c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a f3888d;

    public i(a aVar, a aVar2, a aVar3, a aVar4) {
        this.f3885a = aVar;
        this.f3886b = aVar2;
        this.f3887c = aVar3;
        this.f3888d = aVar4;
    }

    public static i a(a aVar, a aVar2, a aVar3, a aVar4) {
        return new i(aVar, aVar2, aVar3, aVar4);
    }

    public static x c(Context context, InterfaceC0445d interfaceC0445d, f fVar, p023x.a aVar) {
        return (x) d.c(h.a(context, interfaceC0445d, fVar, aVar), "Cannot return null from a non-@Nullable @Provides method");
    }

    @Override // y0.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public x get() {
        return c((Context) this.f3885a.get(), (InterfaceC0445d) this.f3886b.get(), (f) this.f3887c.get(), (p023x.a) this.f3888d.get());
    }
}
