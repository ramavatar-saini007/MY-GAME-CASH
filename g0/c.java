package g0;

import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f2859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f2860b;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f2861a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map f2862b = null;

        b(String str) {
            this.f2861a = str;
        }

        public c a() {
            return new c(this.f2861a, this.f2862b == null ? Collections.emptyMap() : Collections.unmodifiableMap(new HashMap(this.f2862b)));
        }

        public b b(Annotation annotation) {
            if (this.f2862b == null) {
                this.f2862b = new HashMap();
            }
            this.f2862b.put(annotation.annotationType(), annotation);
            return this;
        }
    }

    public static b a(String str) {
        return new b(str);
    }

    public static c d(String str) {
        return new c(str, Collections.emptyMap());
    }

    public String b() {
        return this.f2859a;
    }

    public Annotation c(Class cls) {
        return (Annotation) this.f2860b.get(cls);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f2859a.equals(cVar.f2859a) && this.f2860b.equals(cVar.f2860b);
    }

    public int hashCode() {
        return (this.f2859a.hashCode() * 31) + this.f2860b.hashCode();
    }

    public String toString() {
        return "FieldDescriptor{name=" + this.f2859a + ", properties=" + this.f2860b.values() + "}";
    }

    private c(String str, Map map) {
        this.f2859a = str;
        this.f2860b = map;
    }
}
