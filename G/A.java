package G;

import android.content.Intent;

/* JADX INFO: loaded from: classes.dex */
final class A extends B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Intent f196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ F.e f197b;

    A(Intent intent, F.e eVar, int i2) {
        this.f196a = intent;
        this.f197b = eVar;
    }

    @Override // G.B
    public final void a() {
        Intent intent = this.f196a;
        if (intent != null) {
            this.f197b.startActivityForResult(intent, 2);
        }
    }
}
