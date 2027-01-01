package G;

import android.os.Bundle;

/* JADX INFO: renamed from: G.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0072u implements E.a.d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0072u f361b = a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f362a;

    /* JADX INFO: renamed from: G.u$a */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f363a;

        /* synthetic */ a(AbstractC0074w abstractC0074w) {
        }

        public C0072u a() {
            return new C0072u(this.f363a, null);
        }
    }

    /* synthetic */ C0072u(String str, AbstractC0075x abstractC0075x) {
        this.f362a = str;
    }

    public static a a() {
        return new a(null);
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        String str = this.f362a;
        if (str != null) {
            bundle.putString("api", str);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C0072u) {
            return AbstractC0065m.a(this.f362a, ((C0072u) obj).f362a);
        }
        return false;
    }

    public final int hashCode() {
        return AbstractC0065m.b(this.f362a);
    }
}
