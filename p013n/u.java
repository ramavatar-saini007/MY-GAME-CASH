package p013n;

import android.content.Context;
import java.util.Collections;
import java.util.Set;
import p011l.b;
import p011l.g;
import p011l.h;
import p019t.e;
import p020u.r;
import p020u.v;
import p023x.a;

/* JADX INFO: loaded from: classes.dex */
public class u implements t {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile v f3194e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f3195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f3196b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f3197c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final r f3198d;

    u(a aVar, a aVar2, e eVar, r rVar, v vVar) {
        this.f3195a = aVar;
        this.f3196b = aVar2;
        this.f3197c = eVar;
        this.f3198d = rVar;
        vVar.c();
    }

    private j b(o oVar) {
        return j.a().i(this.f3195a.a()).k(this.f3196b.a()).j(oVar.g()).h(new i(oVar.b(), oVar.d())).g(oVar.c().a()).d();
    }

    public static u c() {
        v vVar = f3194e;
        if (vVar != null) {
            return vVar.g();
        }
        throw new IllegalStateException("Not initialized!");
    }

    private static Set d(g gVar) {
        return gVar instanceof h ? Collections.unmodifiableSet(((h) gVar).b()) : Collections.singleton(b.b("proto"));
    }

    public static void f(Context context) {
        if (f3194e == null) {
            synchronized (u.class) {
                try {
                    if (f3194e == null) {
                        f3194e = f.h().b(context).a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // p013n.t
    public void a(o oVar, h hVar) {
        this.f3197c.a(oVar.f().f(oVar.c().c()), b(oVar), hVar);
    }

    public r e() {
        return this.f3198d;
    }

    public g g(g gVar) {
        return new q(d(gVar), p.a().b(gVar.c()).c(gVar.a()).a(), this);
    }
}
