package p016q;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final d f3813c = new a().a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f3814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f3815b;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f3816a = "";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List f3817b = new ArrayList();

        a() {
        }

        public d a() {
            return new d(this.f3816a, Collections.unmodifiableList(this.f3817b));
        }

        public a b(List list) {
            this.f3817b = list;
            return this;
        }

        public a c(String str) {
            this.f3816a = str;
            return this;
        }
    }

    d(String str, List list) {
        this.f3814a = str;
        this.f3815b = list;
    }

    public static a c() {
        return new a();
    }

    public List a() {
        return this.f3815b;
    }

    public String b() {
        return this.f3814a;
    }
}
