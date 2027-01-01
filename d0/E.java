package d0;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
final class E extends AbstractC0437a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f2781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f2782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f2783c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set f2784d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set f2785e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Set f2786f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final InterfaceC0441e f2787g;

    private static class a implements k0.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Set f2788a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final k0.c f2789b;

        public a(Set set, k0.c cVar) {
            this.f2788a = set;
            this.f2789b = cVar;
        }
    }

    E(C0440d c0440d, InterfaceC0441e interfaceC0441e) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        for (r rVar : c0440d.e()) {
            if (rVar.d()) {
                if (rVar.f()) {
                    hashSet4.add(rVar.b());
                } else {
                    hashSet.add(rVar.b());
                }
            } else if (rVar.c()) {
                hashSet3.add(rVar.b());
            } else if (rVar.f()) {
                hashSet5.add(rVar.b());
            } else {
                hashSet2.add(rVar.b());
            }
        }
        if (!c0440d.i().isEmpty()) {
            hashSet.add(k0.c.class);
        }
        this.f2781a = Collections.unmodifiableSet(hashSet);
        this.f2782b = Collections.unmodifiableSet(hashSet2);
        this.f2783c = Collections.unmodifiableSet(hashSet3);
        this.f2784d = Collections.unmodifiableSet(hashSet4);
        this.f2785e = Collections.unmodifiableSet(hashSet5);
        this.f2786f = c0440d.i();
        this.f2787g = interfaceC0441e;
    }

    @Override // d0.AbstractC0437a, d0.InterfaceC0441e
    public Object a(Class cls) {
        if (!this.f2781a.contains(cls)) {
            throw new t(String.format("Attempting to request an undeclared dependency %s.", cls));
        }
        Object objA = this.f2787g.a(cls);
        return !cls.equals(k0.c.class) ? objA : new a(this.f2786f, (k0.c) objA);
    }

    @Override // d0.InterfaceC0441e
    public n0.b b(Class cls) {
        if (this.f2782b.contains(cls)) {
            return this.f2787g.b(cls);
        }
        throw new t(String.format("Attempting to request an undeclared dependency Provider<%s>.", cls));
    }

    @Override // d0.AbstractC0437a, d0.InterfaceC0441e
    public Set c(Class cls) {
        if (this.f2784d.contains(cls)) {
            return this.f2787g.c(cls);
        }
        throw new t(String.format("Attempting to request an undeclared dependency Set<%s>.", cls));
    }

    @Override // d0.InterfaceC0441e
    public n0.b d(Class cls) {
        if (this.f2785e.contains(cls)) {
            return this.f2787g.d(cls);
        }
        throw new t(String.format("Attempting to request an undeclared dependency Provider<Set<%s>>.", cls));
    }
}
