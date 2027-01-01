package F;

import G.AbstractC0066n;
import android.app.Activity;

/* JADX INFO: loaded from: classes.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f169a;

    public d(Activity activity) {
        AbstractC0066n.j(activity, "Activity must not be null");
        this.f169a = activity;
    }

    public final Activity a() {
        return (Activity) this.f169a;
    }

    public final p006g.b b() {
        p013n.b.a(this.f169a);
        return null;
    }

    public final boolean c() {
        return this.f169a instanceof Activity;
    }

    public final boolean d() {
        return false;
    }
}
