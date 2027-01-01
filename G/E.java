package G;

import D.C0047k;
import android.content.Context;
import android.util.SparseIntArray;

/* JADX INFO: loaded from: classes.dex */
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SparseIntArray f200a = new SparseIntArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private C0047k f201b;

    public E(C0047k c0047k) {
        AbstractC0066n.i(c0047k);
        this.f201b = c0047k;
    }

    public final int a(Context context, int i2) {
        return this.f200a.get(i2, -1);
    }

    public final int b(Context context, E.a.f fVar) {
        AbstractC0066n.i(context);
        AbstractC0066n.i(fVar);
        int i2 = 0;
        if (!fVar.n()) {
            return 0;
        }
        int iP = fVar.p();
        int iA = a(context, iP);
        if (iA == -1) {
            int i3 = 0;
            while (true) {
                if (i3 >= this.f200a.size()) {
                    i2 = -1;
                    break;
                }
                int iKeyAt = this.f200a.keyAt(i3);
                if (iKeyAt > iP && this.f200a.get(iKeyAt) == 0) {
                    break;
                }
                i3++;
            }
            iA = i2 == -1 ? this.f201b.h(context, iP) : i2;
            this.f200a.put(iP, iA);
        }
        return iA;
    }

    public final void c() {
        this.f200a.clear();
    }
}
