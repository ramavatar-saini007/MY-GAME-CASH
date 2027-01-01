package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IInterface;
import java.util.Map;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.i0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0159i0 extends IInterface {
    void beginAdUnitExposure(String str, long j2);

    void clearConditionalUserProperty(String str, String str2, Bundle bundle);

    void clearMeasurementEnabled(long j2);

    void endAdUnitExposure(String str, long j2);

    void generateEventId(InterfaceC0180l0 interfaceC0180l0);

    void getAppInstanceId(InterfaceC0180l0 interfaceC0180l0);

    void getCachedAppInstanceId(InterfaceC0180l0 interfaceC0180l0);

    void getConditionalUserProperties(String str, String str2, InterfaceC0180l0 interfaceC0180l0);

    void getCurrentScreenClass(InterfaceC0180l0 interfaceC0180l0);

    void getCurrentScreenName(InterfaceC0180l0 interfaceC0180l0);

    void getGmpAppId(InterfaceC0180l0 interfaceC0180l0);

    void getMaxUserProperties(String str, InterfaceC0180l0 interfaceC0180l0);

    void getSessionId(InterfaceC0180l0 interfaceC0180l0);

    void getTestFlag(InterfaceC0180l0 interfaceC0180l0, int i2);

    void getUserProperties(String str, String str2, boolean z2, InterfaceC0180l0 interfaceC0180l0);

    void initForTests(Map map);

    void initialize(N.a aVar, C0215q0 c0215q0, long j2);

    void isDataCollectionEnabled(InterfaceC0180l0 interfaceC0180l0);

    void logEvent(String str, String str2, Bundle bundle, boolean z2, boolean z3, long j2);

    void logEventAndBundle(String str, String str2, Bundle bundle, InterfaceC0180l0 interfaceC0180l0, long j2);

    void logHealthData(int i2, String str, N.a aVar, N.a aVar2, N.a aVar3);

    void onActivityCreated(N.a aVar, Bundle bundle, long j2);

    void onActivityDestroyed(N.a aVar, long j2);

    void onActivityPaused(N.a aVar, long j2);

    void onActivityResumed(N.a aVar, long j2);

    void onActivitySaveInstanceState(N.a aVar, InterfaceC0180l0 interfaceC0180l0, long j2);

    void onActivityStarted(N.a aVar, long j2);

    void onActivityStopped(N.a aVar, long j2);

    void performAction(Bundle bundle, InterfaceC0180l0 interfaceC0180l0, long j2);

    void registerOnMeasurementEventListener(InterfaceC0194n0 interfaceC0194n0);

    void resetAnalyticsData(long j2);

    void setConditionalUserProperty(Bundle bundle, long j2);

    void setConsent(Bundle bundle, long j2);

    void setConsentThirdParty(Bundle bundle, long j2);

    void setCurrentScreen(N.a aVar, String str, String str2, long j2);

    void setDataCollectionEnabled(boolean z2);

    void setDefaultEventParameters(Bundle bundle);

    void setEventInterceptor(InterfaceC0194n0 interfaceC0194n0);

    void setInstanceIdProvider(InterfaceC0208p0 interfaceC0208p0);

    void setMeasurementEnabled(boolean z2, long j2);

    void setMinimumSessionDuration(long j2);

    void setSessionTimeoutDuration(long j2);

    void setUserId(String str, long j2);

    void setUserProperty(String str, String str2, N.a aVar, boolean z2, long j2);

    void unregisterOnMeasurementEventListener(InterfaceC0194n0 interfaceC0194n0);
}
