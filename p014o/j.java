package p014o;

import android.content.Context;
import p015p.b;
import y0.a;

/* JADX INFO: loaded from: classes.dex */
public final class j implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f3222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f3223b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f3224c;

    public j(a aVar, a aVar2, a aVar3) {
        this.f3222a = aVar;
        this.f3223b = aVar2;
        this.f3224c = aVar3;
    }

    public static j a(a aVar, a aVar2, a aVar3) {
        return new j(aVar, aVar2, aVar3);
    }

    public static i c(Context context, p023x.a aVar, p023x.a aVar2) {
        return new i(context, aVar, aVar2);
    }

    @Override // y0.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public i get() {
        return c((Context) this.f3222a.get(), (p023x.a) this.f3223b.get(), (p023x.a) this.f3224c.get());
    }
}
