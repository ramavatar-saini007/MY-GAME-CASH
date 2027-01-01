package d0;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class s extends t {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final List f2838i;

    public s(List list) {
        super("Dependency cycle detected: " + Arrays.toString(list.toArray()));
        this.f2838i = list;
    }
}
