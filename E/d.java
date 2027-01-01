package E;

import F.C0052a;
import F.j;
import F.n;
import F.v;
import G.AbstractC0055c;
import G.AbstractC0066n;
import G.C0056d;
import K.k;
import a0.AbstractC0091i;
import android.accounts.Account;
import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.internal.l;
import java.lang.reflect.InvocationTargetException;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f147a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f148b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final E.a f149c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final E.a.d f150d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final F.b f151e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Looper f152f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f153g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final e f154h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final j f155i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected final com.google.android.gms.common.api.internal.b f156j;

    public static class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f157c = new C0001a().a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final j f158a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Looper f159b;

        /* JADX INFO: renamed from: E.d$a$a, reason: collision with other inner class name */
        public static class C0001a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private j f160a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private Looper f161b;

            public a a() {
                if (this.f160a == null) {
                    this.f160a = new C0052a();
                }
                if (this.f161b == null) {
                    this.f161b = Looper.getMainLooper();
                }
                return new a(this.f160a, this.f161b);
            }
        }

        private a(j jVar, Account account, Looper looper) {
            this.f158a = jVar;
            this.f159b = looper;
        }
    }

    private d(Context context, Activity activity, E.a aVar, E.a.d dVar, a aVar2) {
        AbstractC0066n.j(context, "Null context is not permitted.");
        AbstractC0066n.j(aVar, "Api must not be null.");
        AbstractC0066n.j(aVar2, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        this.f147a = context.getApplicationContext();
        String str = null;
        if (k.k()) {
            try {
                str = (String) Context.class.getMethod("getAttributionTag", null).invoke(context, null);
            } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            }
        }
        this.f148b = str;
        this.f149c = aVar;
        this.f150d = dVar;
        this.f152f = aVar2.f159b;
        F.b bVarA = F.b.a(aVar, dVar, str);
        this.f151e = bVarA;
        this.f154h = new n(this);
        com.google.android.gms.common.api.internal.b bVarX = com.google.android.gms.common.api.internal.b.x(this.f147a);
        this.f156j = bVarX;
        this.f153g = bVarX.m();
        this.f155i = aVar2.f158a;
        if (activity != null && !(activity instanceof GoogleApiActivity) && Looper.myLooper() == Looper.getMainLooper()) {
            com.google.android.gms.common.api.internal.f.u(activity, bVarX, bVarA);
        }
        bVarX.b(this);
    }

    private final AbstractC0091i i(int i2, com.google.android.gms.common.api.internal.c cVar) {
        a0.j jVar = new a0.j();
        this.f156j.D(this, i2, cVar, jVar, this.f155i);
        return jVar.a();
    }

    protected C0056d.a b() {
        C0056d.a aVar = new C0056d.a();
        aVar.d(null);
        aVar.c(Collections.emptySet());
        aVar.e(this.f147a.getClass().getName());
        aVar.b(this.f147a.getPackageName());
        return aVar;
    }

    public AbstractC0091i c(com.google.android.gms.common.api.internal.c cVar) {
        return i(2, cVar);
    }

    public final F.b d() {
        return this.f151e;
    }

    protected String e() {
        return this.f148b;
    }

    public final int f() {
        return this.f153g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final E.a.f g(Looper looper, l lVar) {
        E.a.f fVarA = ((E.a.AbstractC0000a) AbstractC0066n.i(this.f149c.a())).a(this.f147a, looper, b().a(), this.f150d, lVar, lVar);
        String strE = e();
        if (strE != null && (fVarA instanceof AbstractC0055c)) {
            ((AbstractC0055c) fVarA).P(strE);
        }
        if (strE == null || !(fVarA instanceof F.g)) {
            return fVarA;
        }
        p013n.b.a(fVarA);
        throw null;
    }

    public final v h(Context context, Handler handler) {
        return new v(context, handler, b().a());
    }

    public d(Context context, E.a aVar, E.a.d dVar, a aVar2) {
        this(context, null, aVar, dVar, aVar2);
    }
}
