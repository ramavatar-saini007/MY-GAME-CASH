package p014o;

import android.content.Context;
import p023x.a;

/* JADX INFO: loaded from: classes.dex */
final class c extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f3210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f3211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f3212c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f3213d;

    c(Context context, a aVar, a aVar2, String str) {
        if (context == null) {
            throw new NullPointerException("Null applicationContext");
        }
        this.f3210a = context;
        if (aVar == null) {
            throw new NullPointerException("Null wallClock");
        }
        this.f3211b = aVar;
        if (aVar2 == null) {
            throw new NullPointerException("Null monotonicClock");
        }
        this.f3212c = aVar2;
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.f3213d = str;
    }

    @Override // p014o.h
    public Context b() {
        return this.f3210a;
    }

    @Override // p014o.h
    public String c() {
        return this.f3213d;
    }

    @Override // p014o.h
    public a d() {
        return this.f3212c;
    }

    @Override // p014o.h
    public a e() {
        return this.f3211b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f3210a.equals(hVar.b()) && this.f3211b.equals(hVar.e()) && this.f3212c.equals(hVar.d()) && this.f3213d.equals(hVar.c());
    }

    public int hashCode() {
        return ((((((this.f3210a.hashCode() ^ 1000003) * 1000003) ^ this.f3211b.hashCode()) * 1000003) ^ this.f3212c.hashCode()) * 1000003) ^ this.f3213d.hashCode();
    }

    public String toString() {
        return "CreationContext{applicationContext=" + this.f3210a + ", wallClock=" + this.f3211b + ", monotonicClock=" + this.f3212c + ", backendName=" + this.f3213d + "}";
    }
}
