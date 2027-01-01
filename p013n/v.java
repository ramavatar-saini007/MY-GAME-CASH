package p013n;

import android.content.Context;
import java.io.Closeable;
import java.io.IOException;
import p021v.InterfaceC0445d;

/* JADX INFO: loaded from: classes.dex */
abstract class v implements Closeable {

    interface a {
        v a();

        a b(Context context);
    }

    v() {
    }

    abstract InterfaceC0445d c();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        c().close();
    }

    abstract u g();
}
