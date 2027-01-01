package p020u;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import android.util.Base64;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.zip.Adler32;
import p013n.p;
import p017r.a;
import p021v.InterfaceC0445d;

/* JADX INFO: loaded from: classes.dex */
public class d implements x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f3948a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final InterfaceC0445d f3949b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f3950c;

    public d(Context context, InterfaceC0445d interfaceC0445d, f fVar) {
        this.f3948a = context;
        this.f3949b = interfaceC0445d;
        this.f3950c = fVar;
    }

    private boolean d(JobScheduler jobScheduler, int i2, int i3) {
        for (JobInfo jobInfo : jobScheduler.getAllPendingJobs()) {
            int i4 = jobInfo.getExtras().getInt("attemptNumber");
            if (jobInfo.getId() == i2) {
                return i4 >= i3;
            }
        }
        return false;
    }

    @Override // p020u.x
    public void a(p pVar, int i2) {
        b(pVar, i2, false);
    }

    @Override // p020u.x
    public void b(p pVar, int i2, boolean z2) {
        ComponentName componentName = new ComponentName(this.f3948a, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) this.f3948a.getSystemService("jobscheduler");
        int iC = c(pVar);
        if (!z2 && d(jobScheduler, iC, i2)) {
            a.b("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", pVar);
            return;
        }
        long jF = this.f3949b.f(pVar);
        JobInfo.Builder builderC = this.f3950c.c(new JobInfo.Builder(iC, componentName), pVar.d(), jF, i2);
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putInt("attemptNumber", i2);
        persistableBundle.putString("backendName", pVar.b());
        persistableBundle.putInt("priority", p024y.a.a(pVar.d()));
        if (pVar.c() != null) {
            persistableBundle.putString("extras", Base64.encodeToString(pVar.c(), 0));
        }
        builderC.setExtras(persistableBundle);
        a.c("JobInfoScheduler", "Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", pVar, Integer.valueOf(iC), Long.valueOf(this.f3950c.g(pVar.d(), jF, i2)), Long.valueOf(jF), Integer.valueOf(i2));
        jobScheduler.schedule(builderC.build());
    }

    int c(p pVar) {
        Adler32 adler32 = new Adler32();
        adler32.update(this.f3948a.getPackageName().getBytes(Charset.forName("UTF-8")));
        adler32.update(pVar.b().getBytes(Charset.forName("UTF-8")));
        adler32.update(ByteBuffer.allocate(4).putInt(p024y.a.a(pVar.d())).array());
        if (pVar.c() != null) {
            adler32.update(pVar.c());
        }
        return (int) adler32.getValue();
    }
}
