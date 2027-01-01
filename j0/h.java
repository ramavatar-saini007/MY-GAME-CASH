package j0;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f2914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f2915b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final g0.d f2916c;

    public static final class a implements h0.b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final g0.d f2917d = new g0.d() { // from class: j0.g
            @Override // g0.d
            public final void a(Object obj, Object obj2) {
                h.a.e(obj, (g0.e) obj2);
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map f2918a = new HashMap();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map f2919b = new HashMap();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private g0.d f2920c = f2917d;

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void e(Object obj, g0.e eVar) {
            throw new g0.b("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
        }

        public h c() {
            return new h(new HashMap(this.f2918a), new HashMap(this.f2919b), this.f2920c);
        }

        public a d(h0.a aVar) {
            aVar.a(this);
            return this;
        }

        @Override // h0.b
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public a a(Class cls, g0.d dVar) {
            this.f2918a.put(cls, dVar);
            this.f2919b.remove(cls);
            return this;
        }
    }

    h(Map map, Map map2, g0.d dVar) {
        this.f2914a = map;
        this.f2915b = map2;
        this.f2916c = dVar;
    }

    public static a a() {
        return new a();
    }

    public void b(Object obj, OutputStream outputStream) {
        new f(outputStream, this.f2914a, this.f2915b, this.f2916c).q(obj);
    }

    public byte[] c(Object obj) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            b(obj, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }
}
