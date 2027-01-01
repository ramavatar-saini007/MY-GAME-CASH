package G;

import android.content.Context;
import android.content.res.Resources;

/* JADX INFO: renamed from: G.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0069q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Resources f357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f358b;

    public C0069q(Context context) {
        AbstractC0066n.i(context);
        Resources resources = context.getResources();
        this.f357a = resources;
        this.f358b = resources.getResourcePackageName(D.p.f136a);
    }

    public String a(String str) {
        int identifier = this.f357a.getIdentifier(str, "string", this.f358b);
        if (identifier == 0) {
            return null;
        }
        return this.f357a.getString(identifier);
    }
}
