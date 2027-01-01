package com.google.firebase.installations;

import b0.j;

/* JADX INFO: loaded from: classes.dex */
public class d extends j {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final a f2551i;

    public enum a {
        BAD_CONFIG,
        UNAVAILABLE,
        TOO_MANY_REQUESTS
    }

    public d(a aVar) {
        this.f2551i = aVar;
    }

    public d(String str, a aVar) {
        super(str);
        this.f2551i = aVar;
    }
}
