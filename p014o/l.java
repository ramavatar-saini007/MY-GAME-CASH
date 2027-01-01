package p014o;

import android.content.Context;
import p015p.b;
import y0.a;

/* JADX INFO: loaded from: classes.dex */
public final class l implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f3230a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f3231b;

    public l(a aVar, a aVar2) {
        this.f3230a = aVar;
        this.f3231b = aVar2;
    }

    public static l a(a aVar, a aVar2) {
        return new l(aVar, aVar2);
    }

    public static k c(Context context, Object obj) {
        return new k(context, (i) obj);
    }

    @Override // y0.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public k get() {
        return c((Context) this.f3230a.get(), this.f3231b.get());
    }
}
