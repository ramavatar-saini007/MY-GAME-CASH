package j0;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class f implements g0.e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Charset f2904f = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final g0.c f2905g = g0.c.a("key").b(j0.a.b().c(1).a()).a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final g0.c f2906h = g0.c.a("value").b(j0.a.b().c(2).a()).a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final g0.d f2907i = new g0.d() { // from class: j0.e
        @Override // g0.d
        public final void a(Object obj, Object obj2) {
            f.t((Map.Entry) obj, (g0.e) obj2);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private OutputStream f2908a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f2909b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map f2910c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final g0.d f2911d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final i f2912e = new i(this);

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f2913a;

        static {
            int[] iArr = new int[d.a.values().length];
            f2913a = iArr;
            try {
                iArr[d.a.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2913a[d.a.SIGNED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2913a[d.a.FIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    f(OutputStream outputStream, Map map, Map map2, g0.d dVar) {
        this.f2908a = outputStream;
        this.f2909b = map;
        this.f2910c = map2;
        this.f2911d = dVar;
    }

    private static ByteBuffer m(int i2) {
        return ByteBuffer.allocate(i2).order(ByteOrder.LITTLE_ENDIAN);
    }

    private long n(g0.d dVar, Object obj) throws IOException {
        b bVar = new b();
        try {
            OutputStream outputStream = this.f2908a;
            this.f2908a = bVar;
            try {
                dVar.a(obj, this);
                this.f2908a = outputStream;
                long jC = bVar.c();
                bVar.close();
                return jC;
            } catch (Throwable th) {
                this.f2908a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                bVar.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    private f o(g0.d dVar, g0.c cVar, Object obj, boolean z2) throws IOException {
        long jN = n(dVar, obj);
        if (z2 && jN == 0) {
            return this;
        }
        u((s(cVar) << 3) | 2);
        v(jN);
        dVar.a(obj, this);
        return this;
    }

    private f p(g0.f fVar, g0.c cVar, Object obj, boolean z2) {
        this.f2912e.d(cVar, z2);
        fVar.a(obj, this.f2912e);
        return this;
    }

    private static d r(g0.c cVar) {
        d dVar = (d) cVar.c(d.class);
        if (dVar != null) {
            return dVar;
        }
        throw new g0.b("Field has no @Protobuf config");
    }

    private static int s(g0.c cVar) {
        d dVar = (d) cVar.c(d.class);
        if (dVar != null) {
            return dVar.tag();
        }
        throw new g0.b("Field has no @Protobuf config");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void t(Map.Entry entry, g0.e eVar) {
        eVar.e(f2905g, entry.getKey());
        eVar.e(f2906h, entry.getValue());
    }

    private void u(int i2) throws IOException {
        while ((i2 & (-128)) != 0) {
            this.f2908a.write((i2 & 127) | 128);
            i2 >>>= 7;
        }
        this.f2908a.write(i2 & 127);
    }

    private void v(long j2) throws IOException {
        while (((-128) & j2) != 0) {
            this.f2908a.write((((int) j2) & 127) | 128);
            j2 >>>= 7;
        }
        this.f2908a.write(((int) j2) & 127);
    }

    g0.e c(g0.c cVar, double d2, boolean z2) throws IOException {
        if (z2 && d2 == 0.0d) {
            return this;
        }
        u((s(cVar) << 3) | 1);
        this.f2908a.write(m(8).putDouble(d2).array());
        return this;
    }

    @Override // g0.e
    public g0.e e(g0.c cVar, Object obj) {
        return g(cVar, obj, true);
    }

    g0.e f(g0.c cVar, float f2, boolean z2) throws IOException {
        if (z2 && f2 == 0.0f) {
            return this;
        }
        u((s(cVar) << 3) | 5);
        this.f2908a.write(m(4).putFloat(f2).array());
        return this;
    }

    g0.e g(g0.c cVar, Object obj, boolean z2) throws IOException {
        if (obj == null) {
            return this;
        }
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (z2 && charSequence.length() == 0) {
                return this;
            }
            u((s(cVar) << 3) | 2);
            byte[] bytes = charSequence.toString().getBytes(f2904f);
            u(bytes.length);
            this.f2908a.write(bytes);
            return this;
        }
        if (obj instanceof Collection) {
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                g(cVar, it.next(), false);
            }
            return this;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                o(f2907i, cVar, (Map.Entry) it2.next(), false);
            }
            return this;
        }
        if (obj instanceof Double) {
            return c(cVar, ((Double) obj).doubleValue(), z2);
        }
        if (obj instanceof Float) {
            return f(cVar, ((Float) obj).floatValue(), z2);
        }
        if (obj instanceof Number) {
            return k(cVar, ((Number) obj).longValue(), z2);
        }
        if (obj instanceof Boolean) {
            return l(cVar, ((Boolean) obj).booleanValue(), z2);
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            if (z2 && bArr.length == 0) {
                return this;
            }
            u((s(cVar) << 3) | 2);
            u(bArr.length);
            this.f2908a.write(bArr);
            return this;
        }
        g0.d dVar = (g0.d) this.f2909b.get(obj.getClass());
        if (dVar != null) {
            return o(dVar, cVar, obj, z2);
        }
        g0.f fVar = (g0.f) this.f2910c.get(obj.getClass());
        if (fVar != null) {
            return p(fVar, cVar, obj, z2);
        }
        if (obj instanceof c) {
            return b(cVar, ((c) obj).a());
        }
        return obj instanceof Enum ? b(cVar, ((Enum) obj).ordinal()) : o(this.f2911d, cVar, obj, z2);
    }

    @Override // g0.e
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public f b(g0.c cVar, int i2) {
        return i(cVar, i2, true);
    }

    f i(g0.c cVar, int i2, boolean z2) throws IOException {
        if (z2 && i2 == 0) {
            return this;
        }
        d dVarR = r(cVar);
        int i3 = a.f2913a[dVarR.intEncoding().ordinal()];
        if (i3 == 1) {
            u(dVarR.tag() << 3);
            u(i2);
        } else if (i3 == 2) {
            u(dVarR.tag() << 3);
            u((i2 << 1) ^ (i2 >> 31));
        } else if (i3 == 3) {
            u((dVarR.tag() << 3) | 5);
            this.f2908a.write(m(4).putInt(i2).array());
        }
        return this;
    }

    @Override // g0.e
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public f d(g0.c cVar, long j2) {
        return k(cVar, j2, true);
    }

    f k(g0.c cVar, long j2, boolean z2) throws IOException {
        if (z2 && j2 == 0) {
            return this;
        }
        d dVarR = r(cVar);
        int i2 = a.f2913a[dVarR.intEncoding().ordinal()];
        if (i2 == 1) {
            u(dVarR.tag() << 3);
            v(j2);
        } else if (i2 == 2) {
            u(dVarR.tag() << 3);
            v((j2 >> 63) ^ (j2 << 1));
        } else if (i2 == 3) {
            u((dVarR.tag() << 3) | 1);
            this.f2908a.write(m(8).putLong(j2).array());
        }
        return this;
    }

    f l(g0.c cVar, boolean z2, boolean z3) {
        return i(cVar, z2 ? 1 : 0, z3);
    }

    f q(Object obj) {
        if (obj == null) {
            return this;
        }
        g0.d dVar = (g0.d) this.f2909b.get(obj.getClass());
        if (dVar != null) {
            dVar.a(obj, this);
            return this;
        }
        throw new g0.b("No encoder for " + obj.getClass());
    }
}
