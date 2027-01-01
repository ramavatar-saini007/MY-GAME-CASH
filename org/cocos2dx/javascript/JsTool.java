package org.cocos2dx.javascript;

import android.util.Log;
import org.cocos2dx.lib.Cocos2dxActivity;
import org.cocos2dx.lib.Cocos2dxJavascriptJavaBridge;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class JsTool {
    public static AppActivity context = (AppActivity) Cocos2dxActivity.getContext();
    public static final String fName = "trigerCallback";
    public static final String objPath = "cc.vv.PlatformApiMgr";

    class a implements Runnable {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final /* synthetic */ String f3241i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        final /* synthetic */ String f3242j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        final /* synthetic */ JSONObject f3243k;

        a(String str, String str2, JSONObject jSONObject) {
            this.f3241i = str;
            this.f3242j = str2;
            this.f3243k = jSONObject;
        }

        @Override // java.lang.Runnable
        public void run() {
            Log.d("RummySlots", this.f3241i + "   " + this.f3242j + "   " + this.f3243k.toString());
            Cocos2dxJavascriptJavaBridge.evalString(this.f3242j + "." + this.f3241i + "(" + this.f3243k.toString() + ")");
        }
    }

    public static void callJsFunc(String str, String str2, JSONObject jSONObject) {
        context.runOnGLThread(new a(str, str2, jSONObject));
    }

    public static void sendToPlatformApiCbFunc(String str, JSONObject jSONObject) {
        try {
            jSONObject.put("cbName", str);
            callJsFunc(fName, objPath, jSONObject);
        } catch (JSONException unused) {
        }
    }
}
