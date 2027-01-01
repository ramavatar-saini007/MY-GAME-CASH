package F;

import D.C0038b;
import G.AbstractC0066n;
import G.C0056d;
import G.I;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class v extends Y.d implements E.e.a, E.e.b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final E.a.AbstractC0000a f181h = X.d.f464c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f182a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f183b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final E.a.AbstractC0000a f184c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set f185d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final C0056d f186e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private X.e f187f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private u f188g;

    public v(Context context, Handler handler, C0056d c0056d) {
        E.a.AbstractC0000a abstractC0000a = f181h;
        this.f182a = context;
        this.f183b = handler;
        this.f186e = (C0056d) AbstractC0066n.j(c0056d, "ClientSettings must not be null");
        this.f185d = c0056d.e();
        this.f184c = abstractC0000a;
    }

    static /* bridge */ /* synthetic */ void N(v vVar, Y.l lVar) {
        C0038b c0038bD = lVar.d();
        if (c0038bD.k()) {
            I i2 = (I) AbstractC0066n.i(lVar.g());
            C0038b c0038bD2 = i2.d();
            if (!c0038bD2.k()) {
                String strValueOf = String.valueOf(c0038bD2);
                Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(strValueOf), new Exception());
                vVar.f188g.c(c0038bD2);
                vVar.f187f.j();
                return;
            }
            vVar.f188g.a(i2.g(), vVar.f185d);
        } else {
            vVar.f188g.c(c0038bD);
        }
        vVar.f187f.j();
    }

    @Override // Y.f
    public final void C(Y.l lVar) {
        this.f183b.post(new t(this, lVar));
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [E.a$f, X.e] */
    public final void O(u uVar) {
        X.e eVar = this.f187f;
        if (eVar != null) {
            eVar.j();
        }
        this.f186e.i(Integer.valueOf(System.identityHashCode(this)));
        E.a.AbstractC0000a abstractC0000a = this.f184c;
        Context context = this.f182a;
        Looper looper = this.f183b.getLooper();
        C0056d c0056d = this.f186e;
        this.f187f = abstractC0000a.a(context, looper, c0056d, c0056d.f(), this, this);
        this.f188g = uVar;
        Set set = this.f185d;
        if (set == null || set.isEmpty()) {
            this.f183b.post(new s(this));
        } else {
            this.f187f.m();
        }
    }

    public final void P() {
        X.e eVar = this.f187f;
        if (eVar != null) {
            eVar.j();
        }
    }

    @Override // F.c
    public final void a(int i2) {
        this.f187f.j();
    }

    @Override // F.h
    public final void e(C0038b c0038b) {
        this.f188g.c(c0038b);
    }

    @Override // F.c
    public final void f(Bundle bundle) {
        this.f187f.f(this);
    }
}
