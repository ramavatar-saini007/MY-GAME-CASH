package p020u;

import java.util.Iterator;
import java.util.concurrent.Executor;
import p013n.p;
import p021v.InterfaceC0445d;
import p022w.b;

/* JADX INFO: loaded from: classes.dex */
public class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f4004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0445d f4005b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final x f4006c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final b f4007d;

    v(Executor executor, InterfaceC0445d interfaceC0445d, x xVar, b bVar) {
        this.f4004a = executor;
        this.f4005b = interfaceC0445d;
        this.f4006c = xVar;
        this.f4007d = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object d() {
        Iterator it = this.f4005b.l().iterator();
        while (it.hasNext()) {
            this.f4006c.a((p) it.next(), 1);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e() {
        this.f4007d.c(new b.a() { // from class: u.u
            @Override // w.b.a
            public final Object execute() {
                return this.f4003a.d();
            }
        });
    }

    public void c() {
        this.f4004a.execute(new Runnable() { // from class: u.t
            @Override // java.lang.Runnable
            public final void run() {
                this.f4002i.e();
            }
        });
    }
}
