package p019t;

import java.util.concurrent.Executor;
import java.util.logging.Logger;
import p011l.h;
import p013n.j;
import p013n.p;
import p013n.u;
import p014o.e;
import p014o.m;
import p020u.x;
import p021v.InterfaceC0445d;
import p022w.b;

/* JADX INFO: loaded from: classes.dex */
public class c implements e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Logger f3873f = Logger.getLogger(u.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x f3874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Executor f3875b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f3876c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final InterfaceC0445d f3877d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final b f3878e;

    public c(Executor executor, e eVar, x xVar, InterfaceC0445d interfaceC0445d, b bVar) {
        this.f3875b = executor;
        this.f3876c = eVar;
        this.f3874a = xVar;
        this.f3877d = interfaceC0445d;
        this.f3878e = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object d(p pVar, j jVar) {
        this.f3877d.m(pVar, jVar);
        this.f3874a.a(pVar, 1);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(final p pVar, h hVar, j jVar) {
        try {
            m mVarA = this.f3876c.a(pVar.b());
            if (mVarA == null) {
                String str = String.format("Transport backend '%s' is not registered", pVar.b());
                f3873f.warning(str);
                hVar.a(new IllegalArgumentException(str));
            } else {
                final j jVarA = mVarA.a(jVar);
                this.f3878e.c(new b.a() { // from class: t.b
                    @Override // w.b.a
                    public final Object execute() {
                        return this.f3870a.d(pVar, jVarA);
                    }
                });
                hVar.a(null);
            }
        } catch (Exception e2) {
            f3873f.warning("Error scheduling event " + e2.getMessage());
            hVar.a(e2);
        }
    }

    @Override // p019t.e
    public void a(final p pVar, final j jVar, final h hVar) {
        this.f3875b.execute(new Runnable() { // from class: t.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f3866i.e(pVar, hVar, jVar);
            }
        });
    }
}
