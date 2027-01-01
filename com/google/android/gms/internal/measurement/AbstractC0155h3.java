package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.h3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0155h3 implements InterfaceC0274y4 {
    @Override // com.google.android.gms.internal.measurement.InterfaceC0274y4
    public final /* synthetic */ InterfaceC0274y4 c(byte[] bArr) {
        return f(bArr, 0, bArr.length);
    }

    public abstract AbstractC0155h3 f(byte[] bArr, int i2, int i3);

    @Override // com.google.android.gms.internal.measurement.InterfaceC0274y4
    public final /* synthetic */ InterfaceC0274y4 h(byte[] bArr, K3 k3) {
        return i(bArr, 0, bArr.length, k3);
    }

    public abstract AbstractC0155h3 i(byte[] bArr, int i2, int i3, K3 k3);
}
