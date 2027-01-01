package d0;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: d0.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0440d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2792a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f2793b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f2794c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f2795d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f2796e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final h f2797f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Set f2798g;

    /* JADX INFO: renamed from: d0.d$b */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f2799a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Set f2800b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Set f2801c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f2802d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f2803e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private h f2804f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private Set f2805g;

        /* JADX INFO: Access modifiers changed from: private */
        public b g() {
            this.f2803e = 1;
            return this;
        }

        private b i(int i2) {
            D.d(this.f2802d == 0, "Instantiation type has already been set.");
            this.f2802d = i2;
            return this;
        }

        private void j(Class cls) {
            D.a(!this.f2800b.contains(cls), "Components are not allowed to depend on interfaces they themselves provide.");
        }

        public b b(r rVar) {
            D.c(rVar, "Null dependency");
            j(rVar.b());
            this.f2801c.add(rVar);
            return this;
        }

        public b c() {
            return i(1);
        }

        public C0440d d() {
            D.d(this.f2804f != null, "Missing required property: factory.");
            return new C0440d(this.f2799a, new HashSet(this.f2800b), new HashSet(this.f2801c), this.f2802d, this.f2803e, this.f2804f, this.f2805g);
        }

        public b e() {
            return i(2);
        }

        public b f(h hVar) {
            this.f2804f = (h) D.c(hVar, "Null factory");
            return this;
        }

        public b h(String str) {
            this.f2799a = str;
            return this;
        }

        private b(Class cls, Class... clsArr) {
            this.f2799a = null;
            HashSet hashSet = new HashSet();
            this.f2800b = hashSet;
            this.f2801c = new HashSet();
            this.f2802d = 0;
            this.f2803e = 0;
            this.f2805g = new HashSet();
            D.c(cls, "Null interface");
            hashSet.add(cls);
            for (Class cls2 : clsArr) {
                D.c(cls2, "Null interface");
            }
            Collections.addAll(this.f2800b, clsArr);
        }
    }

    public static b c(Class cls) {
        return new b(cls, new Class[0]);
    }

    public static b d(Class cls, Class... clsArr) {
        return new b(cls, clsArr);
    }

    public static C0440d j(final Object obj, Class cls) {
        return k(cls).f(new h() { // from class: d0.b
            @Override // d0.h
            public final Object a(InterfaceC0441e interfaceC0441e) {
                return C0440d.o(obj, interfaceC0441e);
            }
        }).d();
    }

    public static b k(Class cls) {
        return c(cls).g();
    }

    public static C0440d q(final Object obj, Class cls, Class... clsArr) {
        return d(cls, clsArr).f(new h() { // from class: d0.c
            @Override // d0.h
            public final Object a(InterfaceC0441e interfaceC0441e) {
                return C0440d.p(obj, interfaceC0441e);
            }
        }).d();
    }

    public Set e() {
        return this.f2794c;
    }

    public h f() {
        return this.f2797f;
    }

    public String g() {
        return this.f2792a;
    }

    public Set h() {
        return this.f2793b;
    }

    public Set i() {
        return this.f2798g;
    }

    public boolean l() {
        return this.f2795d == 1;
    }

    public boolean m() {
        return this.f2795d == 2;
    }

    public boolean n() {
        return this.f2796e == 0;
    }

    public C0440d r(h hVar) {
        return new C0440d(this.f2792a, this.f2793b, this.f2794c, this.f2795d, this.f2796e, hVar, this.f2798g);
    }

    public String toString() {
        return "Component<" + Arrays.toString(this.f2793b.toArray()) + ">{" + this.f2795d + ", type=" + this.f2796e + ", deps=" + Arrays.toString(this.f2794c.toArray()) + "}";
    }

    private C0440d(String str, Set set, Set set2, int i2, int i3, h hVar, Set set3) {
        this.f2792a = str;
        this.f2793b = Collections.unmodifiableSet(set);
        this.f2794c = Collections.unmodifiableSet(set2);
        this.f2795d = i2;
        this.f2796e = i3;
        this.f2797f = hVar;
        this.f2798g = Collections.unmodifiableSet(set3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object o(Object obj, InterfaceC0441e interfaceC0441e) {
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object p(Object obj, InterfaceC0441e interfaceC0441e) {
        return obj;
    }
}
