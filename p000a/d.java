package p000a;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LinkedHashMap f524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f525b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f526c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f527d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f528e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f529f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f530g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f531h;

    public d(int i2) {
        if (i2 <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.f526c = i2;
        this.f524a = new LinkedHashMap(0, 0.75f, true);
    }

    private int f(Object obj, Object obj2) {
        int iG = g(obj, obj2);
        if (iG >= 0) {
            return iG;
        }
        throw new IllegalStateException("Negative size: " + obj + "=" + obj2);
    }

    protected abstract Object a(Object obj);

    public final Object c(Object obj) {
        Object objPut;
        if (obj == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            try {
                Object obj2 = this.f524a.get(obj);
                if (obj2 != null) {
                    this.f530g++;
                    return obj2;
                }
                this.f531h++;
                Object objA = a(obj);
                if (objA == null) {
                    return null;
                }
                synchronized (this) {
                    try {
                        this.f528e++;
                        objPut = this.f524a.put(obj, objA);
                        if (objPut != null) {
                            this.f524a.put(obj, objPut);
                        } else {
                            this.f525b += f(obj, objA);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (objPut != null) {
                    b(false, obj, objA, objPut);
                    return objPut;
                }
                i(this.f526c);
                return objA;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final Object d(Object obj, Object obj2) {
        Object objPut;
        if (obj == null || obj2 == null) {
            throw new NullPointerException("key == null || value == null");
        }
        synchronized (this) {
            try {
                this.f527d++;
                this.f525b += f(obj, obj2);
                objPut = this.f524a.put(obj, obj2);
                if (objPut != null) {
                    this.f525b -= f(obj, objPut);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (objPut != null) {
            b(false, obj, objPut, obj2);
        }
        i(this.f526c);
        return objPut;
    }

    public final Object e(Object obj) {
        Object objRemove;
        if (obj == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            try {
                objRemove = this.f524a.remove(obj);
                if (objRemove != null) {
                    this.f525b -= f(obj, objRemove);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (objRemove != null) {
            b(false, obj, objRemove, null);
        }
        return objRemove;
    }

    protected int g(Object obj, Object obj2) {
        return 1;
    }

    public final synchronized Map h() {
        return new LinkedHashMap(this.f524a);
    }

    public void i(int i2) {
        Object key;
        Object value;
        while (true) {
            synchronized (this) {
                try {
                    if (this.f525b < 0 || (this.f524a.isEmpty() && this.f525b != 0)) {
                        break;
                    }
                    if (this.f525b > i2 && !this.f524a.isEmpty()) {
                        Map.Entry entry = (Map.Entry) this.f524a.entrySet().iterator().next();
                        key = entry.getKey();
                        value = entry.getValue();
                        this.f524a.remove(key);
                        this.f525b -= f(key, value);
                        this.f529f++;
                    }
                    return;
                } catch (Throwable th) {
                    throw th;
                }
            }
            b(true, key, value, null);
        }
        throw new IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
    }

    public final synchronized String toString() {
        int i2;
        int i3;
        try {
            i2 = this.f530g;
            i3 = this.f531h + i2;
        } catch (Throwable th) {
            throw th;
        }
        return String.format(Locale.US, "LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.f526c), Integer.valueOf(this.f530g), Integer.valueOf(this.f531h), Integer.valueOf(i3 != 0 ? (i2 * 100) / i3 : 0));
    }

    protected void b(boolean z2, Object obj, Object obj2, Object obj3) {
    }
}
