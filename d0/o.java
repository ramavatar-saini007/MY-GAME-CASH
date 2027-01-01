package d0;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public class o extends AbstractC0437a implements f0.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final n0.b f2817h = new n0.b() { // from class: d0.k
        @Override // n0.b
        public final Object get() {
            return Collections.emptySet();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f2818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f2819b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f2820c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List f2821d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final v f2822e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final AtomicReference f2823f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final j f2824g;

    public static b h(Executor executor) {
        return new b(executor);
    }

    private void i(List list) {
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            Iterator it = this.f2821d.iterator();
            while (it.hasNext()) {
                try {
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((n0.b) it.next()).get();
                    if (componentRegistrar != null) {
                        list.addAll(this.f2824g.a(componentRegistrar));
                        it.remove();
                    }
                } catch (w e2) {
                    it.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e2);
                }
            }
            if (this.f2818a.isEmpty()) {
                q.a(list);
            } else {
                ArrayList arrayList2 = new ArrayList(this.f2818a.keySet());
                arrayList2.addAll(list);
                q.a(arrayList2);
            }
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                final C0440d c0440d = (C0440d) it2.next();
                this.f2818a.put(c0440d, new x(new n0.b() { // from class: d0.l
                    @Override // n0.b
                    public final Object get() {
                        return this.f2811a.m(c0440d);
                    }
                }));
            }
            arrayList.addAll(r(list));
            arrayList.addAll(s());
            q();
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            ((Runnable) it3.next()).run();
        }
        p();
    }

    private void j(Map map, boolean z2) {
        for (Map.Entry entry : map.entrySet()) {
            C0440d c0440d = (C0440d) entry.getKey();
            n0.b bVar = (n0.b) entry.getValue();
            if (c0440d.l() || (c0440d.m() && z2)) {
                bVar.get();
            }
        }
        this.f2822e.d();
    }

    private static List l(Iterable iterable) {
        ArrayList arrayList = new ArrayList();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object m(C0440d c0440d) {
        return c0440d.f().a(new E(c0440d, this));
    }

    private void p() {
        Boolean bool = (Boolean) this.f2823f.get();
        if (bool != null) {
            j(this.f2818a, bool.booleanValue());
        }
    }

    private void q() {
        for (C0440d c0440d : this.f2818a.keySet()) {
            for (r rVar : c0440d.e()) {
                if (rVar.f() && !this.f2820c.containsKey(rVar.b())) {
                    this.f2820c.put(rVar.b(), y.b(Collections.emptySet()));
                } else if (this.f2819b.containsKey(rVar.b())) {
                    continue;
                } else {
                    if (rVar.e()) {
                        throw new z(String.format("Unsatisfied dependency for component %s: %s", c0440d, rVar.b()));
                    }
                    if (!rVar.f()) {
                        this.f2819b.put(rVar.b(), C.c());
                    }
                }
            }
        }
    }

    private List r(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C0440d c0440d = (C0440d) it.next();
            if (c0440d.n()) {
                final n0.b bVar = (n0.b) this.f2818a.get(c0440d);
                for (Class cls : c0440d.h()) {
                    if (this.f2819b.containsKey(cls)) {
                        final C c2 = (C) ((n0.b) this.f2819b.get(cls));
                        arrayList.add(new Runnable() { // from class: d0.m
                            @Override // java.lang.Runnable
                            public final void run() {
                                c2.f(bVar);
                            }
                        });
                    } else {
                        this.f2819b.put(cls, bVar);
                    }
                }
            }
        }
        return arrayList;
    }

    private List s() {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        for (Map.Entry entry : this.f2818a.entrySet()) {
            C0440d c0440d = (C0440d) entry.getKey();
            if (!c0440d.n()) {
                n0.b bVar = (n0.b) entry.getValue();
                for (Class cls : c0440d.h()) {
                    if (!map.containsKey(cls)) {
                        map.put(cls, new HashSet());
                    }
                    ((Set) map.get(cls)).add(bVar);
                }
            }
        }
        for (Map.Entry entry2 : map.entrySet()) {
            if (this.f2820c.containsKey(entry2.getKey())) {
                final y yVar = (y) this.f2820c.get(entry2.getKey());
                for (final n0.b bVar2 : (Set) entry2.getValue()) {
                    arrayList.add(new Runnable() { // from class: d0.n
                        @Override // java.lang.Runnable
                        public final void run() {
                            yVar.a(bVar2);
                        }
                    });
                }
            } else {
                this.f2820c.put((Class) entry2.getKey(), y.b((Collection) entry2.getValue()));
            }
        }
        return arrayList;
    }

    @Override // d0.AbstractC0437a, d0.InterfaceC0441e
    public /* bridge */ /* synthetic */ Object a(Class cls) {
        return super.a(cls);
    }

    @Override // d0.InterfaceC0441e
    public synchronized n0.b b(Class cls) {
        D.c(cls, "Null interface requested.");
        return (n0.b) this.f2819b.get(cls);
    }

    @Override // d0.AbstractC0437a, d0.InterfaceC0441e
    public /* bridge */ /* synthetic */ Set c(Class cls) {
        return super.c(cls);
    }

    @Override // d0.InterfaceC0441e
    public synchronized n0.b d(Class cls) {
        y yVar = (y) this.f2820c.get(cls);
        if (yVar != null) {
            return yVar;
        }
        return f2817h;
    }

    public void k(boolean z2) {
        HashMap map;
        if (F.x.a(this.f2823f, null, Boolean.valueOf(z2))) {
            synchronized (this) {
                map = new HashMap(this.f2818a);
            }
            j(map, z2);
        }
    }

    private o(Executor executor, Iterable iterable, Collection collection, j jVar) {
        this.f2818a = new HashMap();
        this.f2819b = new HashMap();
        this.f2820c = new HashMap();
        this.f2823f = new AtomicReference();
        v vVar = new v(executor);
        this.f2822e = vVar;
        this.f2824g = jVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(C0440d.q(vVar, v.class, k0.d.class, k0.c.class));
        arrayList.add(C0440d.q(this, f0.a.class, new Class[0]));
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            C0440d c0440d = (C0440d) it.next();
            if (c0440d != null) {
                arrayList.add(c0440d);
            }
        }
        this.f2821d = l(iterable);
        i(arrayList);
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Executor f2825a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List f2826b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final List f2827c = new ArrayList();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private j f2828d = j.f2810a;

        b(Executor executor) {
            this.f2825a = executor;
        }

        public b b(C0440d c0440d) {
            this.f2827c.add(c0440d);
            return this;
        }

        public b c(final ComponentRegistrar componentRegistrar) {
            this.f2826b.add(new n0.b() { // from class: d0.p
                @Override // n0.b
                public final Object get() {
                    return o.b.f(componentRegistrar);
                }
            });
            return this;
        }

        public b d(Collection collection) {
            this.f2826b.addAll(collection);
            return this;
        }

        public o e() {
            return new o(this.f2825a, this.f2826b, this.f2827c, this.f2828d);
        }

        public b g(j jVar) {
            this.f2828d = jVar;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ ComponentRegistrar f(ComponentRegistrar componentRegistrar) {
            return componentRegistrar;
        }
    }
}
