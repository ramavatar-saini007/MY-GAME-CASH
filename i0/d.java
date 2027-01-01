package i0;

import g0.f;
import g0.g;
import java.io.Writer;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes.dex */
public final class d implements h0.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final g0.d f2865e = new g0.d() { // from class: i0.a
        @Override // g0.d
        public final void a(Object obj, Object obj2) {
            d.l(obj, (g0.e) obj2);
        }
    };

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final f f2866f = new f() { // from class: i0.b
        @Override // g0.f
        public final void a(Object obj, Object obj2) {
            ((g) obj2).a((String) obj);
        }
    };

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final f f2867g = new f() { // from class: i0.c
        @Override // g0.f
        public final void a(Object obj, Object obj2) {
            d.n((Boolean) obj, (g) obj2);
        }
    };

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final b f2868h = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f2869a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f2870b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private g0.d f2871c = f2865e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f2872d = false;

    class a implements g0.a {
        a() {
        }

        @Override // g0.a
        public void a(Object obj, Writer writer) {
            e eVar = new e(writer, d.this.f2869a, d.this.f2870b, d.this.f2871c, d.this.f2872d);
            eVar.h(obj, false);
            eVar.p();
        }
    }

    private static final class b implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final DateFormat f2874a;

        static {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
            f2874a = simpleDateFormat;
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        }

        private b() {
        }

        @Override // g0.f
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(Date date, g gVar) {
            gVar.a(f2874a.format(date));
        }

        /* synthetic */ b(a aVar) {
            this();
        }
    }

    public d() {
        p(String.class, f2866f);
        p(Boolean.class, f2867g);
        p(Date.class, f2868h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void l(Object obj, g0.e eVar) {
        throw new g0.b("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void n(Boolean bool, g gVar) {
        gVar.c(bool.booleanValue());
    }

    public g0.a i() {
        return new a();
    }

    public d j(h0.a aVar) {
        aVar.a(this);
        return this;
    }

    public d k(boolean z2) {
        this.f2872d = z2;
        return this;
    }

    @Override // h0.b
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public d a(Class cls, g0.d dVar) {
        this.f2869a.put(cls, dVar);
        this.f2870b.remove(cls);
        return this;
    }

    public d p(Class cls, f fVar) {
        this.f2870b.put(cls, fVar);
        this.f2869a.remove(cls);
        return this;
    }
}
