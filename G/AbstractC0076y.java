package G;

import D.AbstractC0049m;
import android.R;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Log;
import java.util.Locale;
import org.cocos2dx.lib.Cocos2dxHelper;
import org.cocos2dx.okhttp3.internal.platform.Platform;

/* JADX INFO: renamed from: G.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0076y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final p000a.f f364a = new p000a.f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Locale f365b;

    public static String a(Context context) {
        String packageName = context.getPackageName();
        try {
            return M.e.a(context).d(packageName).toString();
        } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
            String str = context.getApplicationInfo().name;
            return TextUtils.isEmpty(str) ? packageName : str;
        }
    }

    public static String b(Context context) {
        return context.getResources().getString(B.b.f11g);
    }

    public static String c(Context context, int i2) {
        Resources resources = context.getResources();
        if (i2 == 1) {
            return resources.getString(B.b.f8d);
        }
        if (i2 != 2) {
            return i2 != 3 ? resources.getString(R.string.ok) : resources.getString(B.b.f5a);
        }
        return resources.getString(B.b.f14j);
    }

    public static String d(Context context, int i2) {
        Resources resources = context.getResources();
        String strA = a(context);
        if (i2 == 1) {
            return resources.getString(B.b.f9e, strA);
        }
        if (i2 == 2) {
            return K.h.d(context) ? resources.getString(B.b.f18n) : resources.getString(B.b.f15k, strA);
        }
        if (i2 == 3) {
            return resources.getString(B.b.f6b, strA);
        }
        if (i2 == 5) {
            return h(context, "common_google_play_services_invalid_account_text", strA);
        }
        if (i2 == 7) {
            return h(context, "common_google_play_services_network_error_text", strA);
        }
        if (i2 == 9) {
            return resources.getString(B.b.f13i, strA);
        }
        if (i2 == 20) {
            return h(context, "common_google_play_services_restricted_profile_text", strA);
        }
        switch (i2) {
            case 16:
                return h(context, "common_google_play_services_api_unavailable_text", strA);
            case 17:
                return h(context, "common_google_play_services_sign_in_failed_text", strA);
            case 18:
                return resources.getString(B.b.f17m, strA);
            default:
                return resources.getString(D.p.f136a, strA);
        }
    }

    public static String e(Context context, int i2) {
        return (i2 == 6 || i2 == 19) ? h(context, "common_google_play_services_resolution_required_text", a(context)) : d(context, i2);
    }

    public static String f(Context context, int i2) {
        String strI = i2 == 6 ? i(context, "common_google_play_services_resolution_required_title") : g(context, i2);
        return strI == null ? context.getResources().getString(B.b.f12h) : strI;
    }

    public static String g(Context context, int i2) {
        Resources resources = context.getResources();
        switch (i2) {
            case 1:
                return resources.getString(B.b.f10f);
            case Cocos2dxHelper.NETWORK_TYPE_WWAN /* 2 */:
                return resources.getString(B.b.f16l);
            case 3:
                return resources.getString(B.b.f7c);
            case Platform.INFO /* 4 */:
            case 6:
            case 18:
                return null;
            case Platform.WARN /* 5 */:
                Log.e("GoogleApiAvailability", "An invalid account was specified when connecting. Please provide a valid account.");
                return i(context, "common_google_play_services_invalid_account_title");
            case 7:
                Log.e("GoogleApiAvailability", "Network error occurred. Please retry request later.");
                return i(context, "common_google_play_services_network_error_title");
            case 8:
                Log.e("GoogleApiAvailability", "Internal error occurred. Please see logs for detailed information");
                return null;
            case 9:
                Log.e("GoogleApiAvailability", "Google Play services is invalid. Cannot recover.");
                return null;
            case 10:
                Log.e("GoogleApiAvailability", "Developer error occurred. Please see logs for detailed information");
                return null;
            case 11:
                Log.e("GoogleApiAvailability", "The application is not licensed to the user.");
                return null;
            case 12:
            case 13:
            case 14:
            case 15:
            case 19:
            default:
                Log.e("GoogleApiAvailability", "Unexpected error code " + i2);
                return null;
            case 16:
                Log.e("GoogleApiAvailability", "One of the API components you attempted to connect to is not available.");
                return null;
            case 17:
                Log.e("GoogleApiAvailability", "The specified account could not be signed in.");
                return i(context, "common_google_play_services_sign_in_failed_title");
            case 20:
                Log.e("GoogleApiAvailability", "The current user profile is restricted and could not use authenticated features.");
                return i(context, "common_google_play_services_restricted_profile_title");
        }
    }

    private static String h(Context context, String str, String str2) {
        Resources resources = context.getResources();
        String strI = i(context, str);
        if (strI == null) {
            strI = resources.getString(D.p.f136a);
        }
        return String.format(resources.getConfiguration().locale, strI, str2);
    }

    private static String i(Context context, String str) {
        p000a.f fVar = f364a;
        synchronized (fVar) {
            try {
                Locale localeC = p005f.b.a(context.getResources().getConfiguration()).c(0);
                if (!localeC.equals(f365b)) {
                    fVar.clear();
                    f365b = localeC;
                }
                String str2 = (String) fVar.get(str);
                if (str2 != null) {
                    return str2;
                }
                Resources resourcesC = AbstractC0049m.c(context);
                if (resourcesC == null) {
                    return null;
                }
                int identifier = resourcesC.getIdentifier(str, "string", "com.google.android.gms");
                if (identifier == 0) {
                    Log.w("GoogleApiAvailability", "Missing resource: " + str);
                    return null;
                }
                String string = resourcesC.getString(identifier);
                if (!TextUtils.isEmpty(string)) {
                    fVar.put(str, string);
                    return string;
                }
                Log.w("GoogleApiAvailability", "Got empty resource: " + str);
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
