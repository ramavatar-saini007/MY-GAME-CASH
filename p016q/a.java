package p016q;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p013n.m;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final a f3787e = new C0026a().b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f3788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f3789b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b f3790c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f3791d;

    /* JADX INFO: renamed from: q.a$a, reason: collision with other inner class name */
    public static final class C0026a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private f f3792a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List f3793b = new ArrayList();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private b f3794c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f3795d = "";

        C0026a() {
        }

        public C0026a a(d dVar) {
            this.f3793b.add(dVar);
            return this;
        }

        public a b() {
            return new a(this.f3792a, Collections.unmodifiableList(this.f3793b), this.f3794c, this.f3795d);
        }

        public C0026a c(String str) {
            this.f3795d = str;
            return this;
        }

        public C0026a d(b bVar) {
            this.f3794c = bVar;
            return this;
        }

        public C0026a e(f fVar) {
            this.f3792a = fVar;
            return this;
        }
    }

    a(f fVar, List list, b bVar, String str) {
        this.f3788a = fVar;
        this.f3789b = list;
        this.f3790c = bVar;
        this.f3791d = str;
    }

    public static C0026a e() {
        return new C0026a();
    }

    public String a() {
        return this.f3791d;
    }

    public b b() {
        return this.f3790c;
    }

    public List c() {
        return this.f3789b;
    }

    public f d() {
        return this.f3788a;
    }

    public byte[] f() {
        return m.a(this);
    }
}
