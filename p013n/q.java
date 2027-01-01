package p013n;

import java.util.Set;
import p011l.b;
import p011l.e;
import p011l.f;
import p011l.g;

/* JADX INFO: loaded from: classes.dex */
final class q implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f3186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p f3187b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final t f3188c;

    q(Set set, p pVar, t tVar) {
        this.f3186a = set;
        this.f3187b = pVar;
        this.f3188c = tVar;
    }

    @Override // p011l.g
    public f a(String str, Class cls, b bVar, e eVar) {
        if (this.f3186a.contains(bVar)) {
            return new s(this.f3187b, str, bVar, eVar, this.f3188c);
        }
        throw new IllegalArgumentException(String.format("%s is not supported byt this factory. Supported encodings are: %s.", bVar, this.f3186a));
    }
}
