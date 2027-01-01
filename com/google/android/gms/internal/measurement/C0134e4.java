package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.e4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0134e4 extends IOException {
    public C0134e4(String str) {
        super(str);
    }

    static C0126d4 a() {
        return new C0126d4("Protocol message tag had invalid wire type.");
    }

    static C0134e4 b() {
        return new C0134e4("Protocol message contained an invalid tag (zero).");
    }

    static C0134e4 c() {
        return new C0134e4("Protocol message had invalid UTF-8.");
    }

    static C0134e4 d() {
        return new C0134e4("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
    }

    static C0134e4 e() {
        return new C0134e4("Failed to parse the message.");
    }

    static C0134e4 f() {
        return new C0134e4("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }
}
