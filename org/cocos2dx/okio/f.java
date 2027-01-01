package org.cocos2dx.okio;

/* JADX INFO: loaded from: classes.dex */
final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final byte[] f3744a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f3745b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f3746c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    boolean f3747d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f3748e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    f f3749f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    f f3750g;

    f() {
        this.f3744a = new byte[8192];
        this.f3748e = true;
        this.f3747d = false;
    }

    public final void a() {
        f fVar = this.f3750g;
        if (fVar == this) {
            throw new IllegalStateException();
        }
        if (fVar.f3748e) {
            int i2 = this.f3746c - this.f3745b;
            if (i2 > (8192 - fVar.f3746c) + (fVar.f3747d ? 0 : fVar.f3745b)) {
                return;
            }
            g(fVar, i2);
            b();
            g.a(this);
        }
    }

    public final f b() {
        f fVar = this.f3749f;
        f fVar2 = fVar != this ? fVar : null;
        f fVar3 = this.f3750g;
        fVar3.f3749f = fVar;
        this.f3749f.f3750g = fVar3;
        this.f3749f = null;
        this.f3750g = null;
        return fVar2;
    }

    public final f c(f fVar) {
        fVar.f3750g = this;
        fVar.f3749f = this.f3749f;
        this.f3749f.f3750g = fVar;
        this.f3749f = fVar;
        return fVar;
    }

    final f d() {
        this.f3747d = true;
        return new f(this.f3744a, this.f3745b, this.f3746c, true, false);
    }

    public final f e(int i2) {
        f fVarB;
        if (i2 <= 0 || i2 > this.f3746c - this.f3745b) {
            throw new IllegalArgumentException();
        }
        if (i2 >= 1024) {
            fVarB = d();
        } else {
            fVarB = g.b();
            System.arraycopy(this.f3744a, this.f3745b, fVarB.f3744a, 0, i2);
        }
        fVarB.f3746c = fVarB.f3745b + i2;
        this.f3745b += i2;
        this.f3750g.c(fVarB);
        return fVarB;
    }

    final f f() {
        return new f((byte[]) this.f3744a.clone(), this.f3745b, this.f3746c, false, true);
    }

    public final void g(f fVar, int i2) {
        if (!fVar.f3748e) {
            throw new IllegalArgumentException();
        }
        int i3 = fVar.f3746c;
        if (i3 + i2 > 8192) {
            if (fVar.f3747d) {
                throw new IllegalArgumentException();
            }
            int i4 = fVar.f3745b;
            if ((i3 + i2) - i4 > 8192) {
                throw new IllegalArgumentException();
            }
            byte[] bArr = fVar.f3744a;
            System.arraycopy(bArr, i4, bArr, 0, i3 - i4);
            fVar.f3746c -= fVar.f3745b;
            fVar.f3745b = 0;
        }
        System.arraycopy(this.f3744a, this.f3745b, fVar.f3744a, fVar.f3746c, i2);
        fVar.f3746c += i2;
        this.f3745b += i2;
    }

    f(byte[] bArr, int i2, int i3, boolean z2, boolean z3) {
        this.f3744a = bArr;
        this.f3745b = i2;
        this.f3746c = i3;
        this.f3747d = z2;
        this.f3748e = z3;
    }
}
