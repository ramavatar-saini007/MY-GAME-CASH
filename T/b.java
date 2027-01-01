package T;

import java.io.Closeable;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Closeable {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final b f426i = new b(false, null);

    private b(boolean z2, d dVar) {
    }

    public static b c(boolean z2, c cVar) {
        return f426i;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
