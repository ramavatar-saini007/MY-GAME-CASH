package G;

import android.accounts.Account;
import android.view.View;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: G.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0056d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Account f266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f267b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f268c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map f269d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f270e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final View f271f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f272g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final String f273h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final X.a f274i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Integer f275j;

    /* JADX INFO: renamed from: G.d$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Account f276a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private p000a.b f277b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f278c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f279d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private X.a f280e = X.a.f452j;

        public C0056d a() {
            return new C0056d(this.f276a, this.f277b, null, 0, null, this.f278c, this.f279d, this.f280e, false);
        }

        public a b(String str) {
            this.f278c = str;
            return this;
        }

        public final a c(Collection collection) {
            if (this.f277b == null) {
                this.f277b = new p000a.b();
            }
            this.f277b.addAll(collection);
            return this;
        }

        public final a d(Account account) {
            this.f276a = account;
            return this;
        }

        public final a e(String str) {
            this.f279d = str;
            return this;
        }
    }

    public C0056d(Account account, Set set, Map map, int i2, View view, String str, String str2, X.a aVar, boolean z2) {
        this.f266a = account;
        Set setEmptySet = set == null ? Collections.emptySet() : Collections.unmodifiableSet(set);
        this.f267b = setEmptySet;
        map = map == null ? Collections.emptyMap() : map;
        this.f269d = map;
        this.f271f = view;
        this.f270e = i2;
        this.f272g = str;
        this.f273h = str2;
        this.f274i = aVar == null ? X.a.f452j : aVar;
        HashSet hashSet = new HashSet(setEmptySet);
        Iterator it = map.values().iterator();
        if (it.hasNext()) {
            p013n.b.a(it.next());
            throw null;
        }
        this.f268c = Collections.unmodifiableSet(hashSet);
    }

    public Account a() {
        return this.f266a;
    }

    public Account b() {
        Account account = this.f266a;
        return account != null ? account : new Account("<<default account>>", "com.google");
    }

    public Set c() {
        return this.f268c;
    }

    public String d() {
        return this.f272g;
    }

    public Set e() {
        return this.f267b;
    }

    public final X.a f() {
        return this.f274i;
    }

    public final Integer g() {
        return this.f275j;
    }

    public final String h() {
        return this.f273h;
    }

    public final void i(Integer num) {
        this.f275j = num;
    }
}
