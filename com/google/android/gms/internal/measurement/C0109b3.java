package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.b3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
final class C0109b3 extends AbstractC0101a3 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Object f1296i;

    C0109b3(Object obj) {
        this.f1296i = obj;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0101a3
    public final Object a() {
        return this.f1296i;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC0101a3
    public final boolean b() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0109b3) {
            return this.f1296i.equals(((C0109b3) obj).f1296i);
        }
        return false;
    }

    public final int hashCode() {
        return this.f1296i.hashCode() + 1502476572;
    }

    public final String toString() {
        return "Optional.of(" + this.f1296i + ")";
    }
}
