package L;

import G.AbstractC0066n;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes.dex */
public class a implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ThreadFactory f399b = Executors.defaultThreadFactory();

    public a(String str) {
        AbstractC0066n.j(str, "Name must not be null");
        this.f398a = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread threadNewThread = this.f399b.newThread(new b(runnable, 0));
        threadNewThread.setName(this.f398a);
        return threadNewThread;
    }
}
