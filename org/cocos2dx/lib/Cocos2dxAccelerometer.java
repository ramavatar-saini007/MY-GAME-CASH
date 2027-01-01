package org.cocos2dx.lib;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;

/* JADX INFO: loaded from: classes.dex */
public class Cocos2dxAccelerometer implements SensorEventListener {
    private static final String TAG = "Cocos2dxAccelerometer";
    private final Sensor mAcceleration;
    private final Sensor mAccelerationIncludingGravity;
    private final Context mContext;
    private final Sensor mGyroscope;
    private final SensorManager mSensorManager;
    private int mSamplingPeriodUs = 1;
    private b mDeviceMotionEvent = new b();

    class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f3259a = 0.0f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f3260b = 0.0f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f3261c = 0.0f;

        a() {
        }
    }

    class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public a f3263a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public a f3264b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public c f3265c;

        b() {
            this.f3263a = Cocos2dxAccelerometer.this.new a();
            this.f3264b = Cocos2dxAccelerometer.this.new a();
            this.f3265c = Cocos2dxAccelerometer.this.new c();
        }
    }

    class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f3267a = 0.0f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f3268b = 0.0f;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f3269c = 0.0f;

        c() {
        }
    }

    public Cocos2dxAccelerometer(Context context) {
        this.mContext = context;
        SensorManager sensorManager = (SensorManager) context.getSystemService("sensor");
        this.mSensorManager = sensorManager;
        this.mAcceleration = sensorManager.getDefaultSensor(1);
        this.mAccelerationIncludingGravity = sensorManager.getDefaultSensor(10);
        this.mGyroscope = sensorManager.getDefaultSensor(4);
    }

    public static native void onSensorChanged(float f2, float f3, float f4, long j2);

    public void disable() {
        this.mSensorManager.unregisterListener(this);
    }

    public void enable() {
        this.mSensorManager.registerListener(this, this.mAcceleration, this.mSamplingPeriodUs);
        this.mSensorManager.registerListener(this, this.mAccelerationIncludingGravity, this.mSamplingPeriodUs);
        this.mSensorManager.registerListener(this, this.mGyroscope, this.mSamplingPeriodUs);
    }

    public b getDeviceMotionEvent() {
        return this.mDeviceMotionEvent;
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i2) {
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        int type = sensorEvent.sensor.getType();
        if (type == 1) {
            a aVar = this.mDeviceMotionEvent.f3264b;
            float[] fArr = sensorEvent.values;
            aVar.f3259a = fArr[0];
            aVar.f3260b = fArr[1];
            aVar.f3261c = fArr[2];
            return;
        }
        if (type == 10) {
            a aVar2 = this.mDeviceMotionEvent.f3263a;
            float[] fArr2 = sensorEvent.values;
            aVar2.f3259a = fArr2[0];
            aVar2.f3260b = fArr2[1];
            aVar2.f3261c = fArr2[2];
            return;
        }
        if (type == 4) {
            this.mDeviceMotionEvent.f3265c.f3267a = (float) Math.toDegrees(sensorEvent.values[0]);
            this.mDeviceMotionEvent.f3265c.f3268b = (float) Math.toDegrees(sensorEvent.values[1]);
            this.mDeviceMotionEvent.f3265c.f3269c = (float) Math.toDegrees(sensorEvent.values[2]);
        }
    }

    public void setInterval(float f2) {
        this.mSamplingPeriodUs = (int) (f2 * 1000000.0f);
        disable();
        enable();
    }
}
