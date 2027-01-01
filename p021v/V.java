package p021v;

import android.content.Context;
import p015p.b;
import y0.a;

/* JADX INFO: loaded from: classes.dex */
public final class V implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f4053a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f4054b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f4055c;

    public V(a aVar, a aVar2, a aVar3) {
        this.f4053a = aVar;
        this.f4054b = aVar2;
        this.f4055c = aVar3;
    }

    public static V a(a aVar, a aVar2, a aVar3) {
        return new V(aVar, aVar2, aVar3);
    }

    public static U c(Context context, String str, int i2) {
        return new U(context, str, i2);
    }

    @Override // y0.a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public U get() {
        return c((Context) this.f4053a.get(), (String) this.f4054b.get(), ((Integer) this.f4055c.get()).intValue());
    }
}
