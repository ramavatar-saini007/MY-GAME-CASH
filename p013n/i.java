package p013n;

import java.util.Arrays;
import p011l.b;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f3180a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f3181b;

    public i(b bVar, byte[] bArr) {
        if (bVar == null) {
            throw new NullPointerException("encoding is null");
        }
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        }
        this.f3180a = bVar;
        this.f3181b = bArr;
    }

    public byte[] a() {
        return this.f3181b;
    }

    public b b() {
        return this.f3180a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        if (this.f3180a.equals(iVar.f3180a)) {
            return Arrays.equals(this.f3181b, iVar.f3181b);
        }
        return false;
    }

    public int hashCode() {
        return ((this.f3180a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f3181b);
    }

    public String toString() {
        return "EncodedPayload{encoding=" + this.f3180a + ", bytes=[...]}";
    }
}
