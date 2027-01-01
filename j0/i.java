package j0;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
class i implements g0.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f2921a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f2922b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private g0.c f2923c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f f2924d;

    i(f fVar) {
        this.f2924d = fVar;
    }

    private void b() {
        if (this.f2921a) {
            throw new g0.b("Cannot encode a second value in the ValueEncoderContext");
        }
        this.f2921a = true;
    }

    @Override // g0.g
    public g0.g a(String str) throws IOException {
        b();
        this.f2924d.g(this.f2923c, str, this.f2922b);
        return this;
    }

    @Override // g0.g
    public g0.g c(boolean z2) {
        b();
        this.f2924d.l(this.f2923c, z2, this.f2922b);
        return this;
    }

    void d(g0.c cVar, boolean z2) {
        this.f2921a = false;
        this.f2923c = cVar;
        this.f2922b = z2;
    }
}
