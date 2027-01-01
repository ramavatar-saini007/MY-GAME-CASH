package d0;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
abstract class q {

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final C0440d f2830a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Set f2831b = new HashSet();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Set f2832c = new HashSet();

        b(C0440d c0440d) {
            this.f2830a = c0440d;
        }

        void a(b bVar) {
            this.f2831b.add(bVar);
        }

        void b(b bVar) {
            this.f2832c.add(bVar);
        }

        C0440d c() {
            return this.f2830a;
        }

        Set d() {
            return this.f2831b;
        }

        boolean e() {
            return this.f2831b.isEmpty();
        }

        boolean f() {
            return this.f2832c.isEmpty();
        }

        void g(b bVar) {
            this.f2832c.remove(bVar);
        }
    }

    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class f2833a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f2834b;

        public boolean equals(Object obj) {
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return cVar.f2833a.equals(this.f2833a) && cVar.f2834b == this.f2834b;
        }

        public int hashCode() {
            return ((this.f2833a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.f2834b).hashCode();
        }

        private c(Class cls, boolean z2) {
            this.f2833a = cls;
            this.f2834b = z2;
        }
    }

    static void a(List list) {
        Set<b> setC = c(list);
        Set setB = b(setC);
        int i2 = 0;
        while (!setB.isEmpty()) {
            b bVar = (b) setB.iterator().next();
            setB.remove(bVar);
            i2++;
            for (b bVar2 : bVar.d()) {
                bVar2.g(bVar);
                if (bVar2.f()) {
                    setB.add(bVar2);
                }
            }
        }
        if (i2 == list.size()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (b bVar3 : setC) {
            if (!bVar3.f() && !bVar3.e()) {
                arrayList.add(bVar3.c());
            }
        }
        throw new s(arrayList);
    }

    private static Set b(Set set) {
        HashSet hashSet = new HashSet();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            if (bVar.f()) {
                hashSet.add(bVar);
            }
        }
        return hashSet;
    }

    private static Set c(List list) {
        Set<b> set;
        HashMap map = new HashMap(list.size());
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                Iterator it2 = map.values().iterator();
                while (it2.hasNext()) {
                    for (b bVar : (Set) it2.next()) {
                        for (r rVar : bVar.c().e()) {
                            if (rVar.d() && (set = (Set) map.get(new c(rVar.b(), rVar.f()))) != null) {
                                for (b bVar2 : set) {
                                    bVar.a(bVar2);
                                    bVar2.b(bVar);
                                }
                            }
                        }
                    }
                }
                HashSet hashSet = new HashSet();
                Iterator it3 = map.values().iterator();
                while (it3.hasNext()) {
                    hashSet.addAll((Set) it3.next());
                }
                return hashSet;
            }
            C0440d c0440d = (C0440d) it.next();
            b bVar3 = new b(c0440d);
            for (Class cls : c0440d.h()) {
                c cVar = new c(cls, !c0440d.n());
                if (!map.containsKey(cVar)) {
                    map.put(cVar, new HashSet());
                }
                Set set2 = (Set) map.get(cVar);
                if (!set2.isEmpty() && !cVar.f2834b) {
                    throw new IllegalArgumentException(String.format("Multiple components provide %s.", cls));
                }
                set2.add(bVar3);
            }
        }
    }
}
