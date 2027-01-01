package G;

import D.C0038b;
import android.os.Bundle;

/* JADX INFO: loaded from: classes.dex */
public final class Z extends K {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ AbstractC0055c f229g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Z(AbstractC0055c abstractC0055c, int i2, Bundle bundle) {
        super(abstractC0055c, i2, null);
        this.f229g = abstractC0055c;
    }

    @Override // G.K
    protected final void f(C0038b c0038b) {
        if (this.f229g.t() && AbstractC0055c.h0(this.f229g)) {
            AbstractC0055c.d0(this.f229g, 16);
        } else {
            this.f229g.f254p.b(c0038b);
            this.f229g.L(c0038b);
        }
    }

    @Override // G.K
    protected final boolean g() {
        this.f229g.f254p.b(C0038b.f109m);
        return true;
    }
}
