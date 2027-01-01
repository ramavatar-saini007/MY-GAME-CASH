package D;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
final class L extends N {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Callable f101f;

    /* synthetic */ L(Callable callable, K k2) {
        super();
        this.f101f = callable;
    }

    @Override // D.N
    final String a() {
        try {
            return (String) this.f101f.call();
        } catch (Exception e2) {
            throw new RuntimeException(e2);
        }
    }
}
