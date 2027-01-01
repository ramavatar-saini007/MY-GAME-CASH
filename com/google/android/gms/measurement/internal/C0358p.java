package com.google.android.gms.measurement.internal;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.accounts.AuthenticatorException;
import android.accounts.OperationCanceledException;
import java.io.IOException;
import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.google.android.gms.measurement.internal.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0358p extends AbstractC0306e2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f2324c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f2325d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AccountManager f2326e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Boolean f2327f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f2328g;

    C0358p(K1 k1) {
        super(k1);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC0306e2
    protected final boolean j() {
        Calendar calendar = Calendar.getInstance();
        this.f2324c = TimeUnit.MINUTES.convert(calendar.get(15) + calendar.get(16), TimeUnit.MILLISECONDS);
        Locale locale = Locale.getDefault();
        String language = locale.getLanguage();
        Locale locale2 = Locale.ENGLISH;
        this.f2325d = language.toLowerCase(locale2) + "-" + locale.getCountry().toLowerCase(locale2);
        return false;
    }

    final long o() {
        h();
        return this.f2328g;
    }

    public final long p() {
        k();
        return this.f2324c;
    }

    public final String q() {
        k();
        return this.f2325d;
    }

    final void r() {
        h();
        this.f2327f = null;
        this.f2328g = 0L;
    }

    final boolean s() {
        h();
        long jA = this.f2093a.a().a();
        if (jA - this.f2328g > 86400000) {
            this.f2327f = null;
        }
        Boolean bool = this.f2327f;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (p003d.c.a(this.f2093a.d(), "android.permission.GET_ACCOUNTS") != 0) {
            this.f2093a.f().y().a("Permission error checking for dasher/unicorn accounts");
            this.f2328g = jA;
            this.f2327f = Boolean.FALSE;
            return false;
        }
        if (this.f2326e == null) {
            this.f2326e = AccountManager.get(this.f2093a.d());
        }
        try {
            Account[] result = this.f2326e.getAccountsByTypeAndFeatures("com.google", new String[]{"service_HOSTED"}, null, null).getResult();
            if (result != null && result.length > 0) {
                this.f2327f = Boolean.TRUE;
                this.f2328g = jA;
                return true;
            }
            Account[] result2 = this.f2326e.getAccountsByTypeAndFeatures("com.google", new String[]{"service_uca"}, null, null).getResult();
            if (result2 != null && result2.length > 0) {
                this.f2327f = Boolean.TRUE;
                this.f2328g = jA;
                return true;
            }
            this.f2328g = jA;
            this.f2327f = Boolean.FALSE;
            return false;
        } catch (AuthenticatorException e2) {
            e = e2;
            this.f2093a.f().t().b("Exception checking account types", e);
        } catch (OperationCanceledException e3) {
            e = e3;
            this.f2093a.f().t().b("Exception checking account types", e);
        } catch (IOException e4) {
            e = e4;
            this.f2093a.f().t().b("Exception checking account types", e);
        }
    }
}
