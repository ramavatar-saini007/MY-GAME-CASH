package I;

import F.i;
import G.C0072u;
import G.InterfaceC0071t;
import G.r;
import a0.AbstractC0091i;
import a0.j;
import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class d extends E.d implements InterfaceC0071t {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final E.a.g f370k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final E.a.AbstractC0000a f371l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final E.a f372m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f373n = 0;

    static {
        E.a.g gVar = new E.a.g();
        f370k = gVar;
        c cVar = new c();
        f371l = cVar;
        f372m = new E.a("ClientTelemetry.API", cVar, gVar);
    }

    public d(Context context, C0072u c0072u) {
        super(context, f372m, c0072u, E.d.a.f157c);
    }

    @Override // G.InterfaceC0071t
    public final AbstractC0091i a(final r rVar) {
        com.google.android.gms.common.api.internal.c.a aVarA = com.google.android.gms.common.api.internal.c.a();
        aVarA.d(Q.d.f416a);
        aVarA.c(false);
        aVarA.b(new i() { // from class: I.b
            @Override // F.i
            public final void a(Object obj, Object obj2) {
                r rVar2 = rVar;
                int i2 = d.f373n;
                ((a) ((e) obj).D()).L(rVar2);
                ((j) obj2).c(null);
            }
        });
        return c(aVarA.a());
    }
}
