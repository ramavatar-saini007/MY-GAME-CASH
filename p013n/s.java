package p013n;

import p011l.b;
import p011l.c;
import p011l.e;
import p011l.f;
import p011l.h;

/* JADX INFO: loaded from: classes.dex */
final class s implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p f3189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f3190b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f3191c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final e f3192d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final t f3193e;

    s(p pVar, String str, b bVar, e eVar, t tVar) {
        this.f3189a = pVar;
        this.f3190b = str;
        this.f3191c = bVar;
        this.f3192d = eVar;
        this.f3193e = tVar;
    }

    @Override // p011l.f
    public void a(c cVar) {
        d(cVar, new h() { // from class: n.r
            @Override // p011l.h
            public final void a(Exception exc) {
                s.c(exc);
            }
        });
    }

    public void d(c cVar, h hVar) {
        this.f3193e.a(o.a().e(this.f3189a).c(cVar).f(this.f3190b).d(this.f3192d).b(this.f3191c).a(), hVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void c(Exception exc) {
    }
}
