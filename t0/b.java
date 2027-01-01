package t0;

import com.google.firebase.messaging.K;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final b f3937b = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t0.a f3938a;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private t0.a f3939a = null;

        a() {
        }

        public b a() {
            return new b(this.f3939a);
        }

        public a b(t0.a aVar) {
            this.f3939a = aVar;
            return this;
        }
    }

    b(t0.a aVar) {
        this.f3938a = aVar;
    }

    public static a b() {
        return new a();
    }

    public t0.a a() {
        return this.f3938a;
    }

    public byte[] c() {
        return K.a(this);
    }
}
