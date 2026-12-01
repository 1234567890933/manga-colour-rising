package c.d.b.a.e.a;

import android.content.Context;
import android.os.Build;
import android.os.ConditionVariable;
import android.os.Looper;
import android.util.Log;
import android.util.Pair;
import dalvik.system.DexClassLoader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class eb2 {
    public static final String r = "eb2";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f4295a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ExecutorService f4296b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public DexClassLoader f4297c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ja2 f4298d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f4299e;
    public final boolean i;
    public d72 l;
    public final Map<Pair<String, String>, kc2> o;
    public wa2 q;
    public volatile c.d.b.a.a.u.a f = null;
    public volatile boolean g = false;
    public Future h = null;
    public volatile w01 j = null;
    public Future k = null;
    public boolean m = false;
    public boolean n = false;
    public boolean p = false;

    public eb2(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.i = applicationContext != null;
        context = applicationContext != null ? applicationContext : context;
        this.f4295a = context;
        this.o = new HashMap();
        if (this.q != null) {
            return;
        }
        this.q = new wa2(context);
    }

    public static eb2 a(Context context, String str, String str2, boolean z) throws Throwable {
        eb2 eb2Var = new eb2(context);
        try {
            eb2Var.f4296b = Executors.newCachedThreadPool(new za2());
            eb2Var.g = z;
            if (z) {
                eb2Var.h = eb2Var.f4296b.submit(new bb2(eb2Var));
            }
            eb2Var.f4296b.execute(new db2(eb2Var));
            try {
                c.d.b.a.b.d dVar = c.d.b.a.b.d.f3267b;
                eb2Var.m = dVar.a(eb2Var.f4295a) > 0;
                eb2Var.n = dVar.b(eb2Var.f4295a, c.d.b.a.b.d.f3266a) == 0;
            } catch (Throwable unused) {
            }
            if (eb2Var.n) {
                eb2Var.k = eb2Var.f4296b.submit(new cb2(eb2Var, 0));
            }
            int i = gb2.f4737a;
            if ((Looper.myLooper() == Looper.getMainLooper()) && ((Boolean) ct2.j.f.a(w2.y1)).booleanValue()) {
                throw new IllegalStateException("Task Context initialization must not be called from the UI thread.");
            }
            eb2Var.f4298d = new ja2();
            try {
                try {
                    byte[] bArrB0 = wh1.B0("pPUxBYyr76piI8i0eva67UkfRUCvzuFdlUmAk6Mi2Tw=", false);
                    if (bArrB0.length != 32) {
                        throw new ia2();
                    }
                    byte[] bArr = new byte[16];
                    ByteBuffer.wrap(bArrB0, 4, 16).get(bArr);
                    for (int i2 = 0; i2 < 16; i2++) {
                        bArr[i2] = (byte) (bArr[i2] ^ 68);
                    }
                    eb2Var.f4299e = bArr;
                    try {
                        try {
                            File cacheDir = eb2Var.f4295a.getCacheDir();
                            if (cacheDir == null && (cacheDir = eb2Var.f4295a.getDir("dex", 0)) == null) {
                                throw new ua2();
                            }
                            File file = new File(String.format("%s/%s.jar", cacheDir, "1610724645094"));
                            if (!file.exists()) {
                                byte[] bArrB = eb2Var.f4298d.b(eb2Var.f4299e, "GFrmnxYKNIGZPJUODNtO8M9siIwHhOhU4ryhsF5PLfqXpB2ZEpYZqQBdRwUoH8nP1MRnhRga5G5RyQmwTBJN1OqA7qfHTvVk3VUnd91fkwFnjLLM0HL3wuVOXAtn2U/4sfup/iNAARuslryiuhKxsHlwtW0FtxgpvWYs+EKp14BwOjF7Wzl+aRzgN7XSlrjlIL8q5rHteerayf5dN9WpSpL7WnKqFCRgYyN1Zel/Ed2ltLeLsBMWR5pF+3AkZtMVM/l/f/yjH6He0Nb+PZGv00x7BaGz4gBCT6kCW4Z/2wNAcs0w3Wc3PWpd0y3chxZ3LX5+gqvTDrQaeIbw0NvNpKTz1o9FRW5x2Uzqa0ORGLcWZZldovu/Lk9uQBIIHIy5L+svniFbmZ/5h5xhvnjBIoQjwozZMTbN2k+B3aMmgAqKqEoktCTvTHO8g4VN2XnZ9I/7LDd2E2QEOH3l7HUiI6JNUDI3wYygJSeIoCXbs7CmFpROBvtr8UzGgxWim38ijVH0+jRK5/0uMJMKhsW/BUd4S6uJ8c8ojfzMAQLY00KqDYN+P7rUrU4aEiF3GwIfA66aCOuYu4d7DbU/O9yNBRB1tNlT68zEo8NH3Kcpiov7t/PVh1CqaSC8pfv5QkUs0Omm3Nbn9ADb2/zPIF20CoVPaJBSrUxewCaJWId/zFv8FNIz9SkzFvxkiZt9yLpgQw/v/+iZnOU/mzfQvG/jKrcx9XSpOyFEtT5pHUoTARoMvNo+5fecOacOpf9ebECjYIaqaUh30XAnhtfNYN+1AIEKO0p4dUG3Vp4fQEwpUP0d7r8qybnZsAhugy00KduVLXlyvHVHgZqOTnOFYWXn3NvGZMCPzU9onrZprVrl1XAjwhC/ywN5pAkDznm1lm8zzglhqWkr/zmNVbRAw2OJI0m7YKhUgPTDXdNOgFHQgPju43cezdAAG28GyiGLn3cHuiDQmcW+gh+kqFk7TfjZuUnxliU3UtqZAnTu6h2pa8K7osyrMvtUBWbF7o7sDKJt++H1yaajcJKrJxyvtxCo9JOkypQ8pDQQpcLVo1nPOpGjRrS9WRe6Xp4nJbg2OPoIvM+HcDbfHQ0Wt5tl7PnTZyVp3K0n2elPUDBBe5+lmRa2hVtGlIejwOSSCN2icc5BqqnjA/Tg+fdCMTWivFGyK7O6clpDCsJEaFz1yChmAQ3YtMGB7jOtf4Ul3kq4IJALTdRg9PJNfs/9Q8Me/7opvsQL0v9sRpXA9cpHZL/u8PuBguxL1/LuNEGUFEWgWJ0UsQQYnUchYNaiFCsW/ZGUb3DKYEEo3fb9C5W4rojj+2G/WL6htz5vxAijs9B3MpludVbZt8Lc2I/p7VSvMvX8jNhFR7tH49NvE0rUwJATDxJFOtD3gO7Iw8j0Ny/U90MBm5ILCuLCRGjNs2ZT6eiHmytWRY+8Gg2jOiPG3anOO0nIfe6IjR1ZkkVbt+hZ9NG8nXY4FCLm5svINYRgbDn7VatcOFURElBNfXAKgnviGCH2y6+tQ1b6RAmYOTnKHMpewGw8xjGNZ4YpGLY12zfhLlEJ73/C8ZbZoWkDd8zMmu83BJ1HeRBSqfE6f4qfUbIQ6bJuD/6u884/C372cODGQjRxaJ1BUN7ewhfRZgjFz2P7+F8RXkpVosnbQ5eyN70HYeY10eO/X5prtoskpE9o2HspbSf3NBXVq8wNJzLKfeTeavNUAdbLqEcCk1hkZ1D9WyOotHVvucjfY/4x9tlTfdB8/j1he3WEWKx+FKxIrxBnDnCz5/ut13OzuPlL28xUMsn4dU3eVMYcnHQN26Sk9OW5V3t4I0zget0VoqV26PE6NacgPSuR7LOzaNIPsafVzJEv8rNvyLmMAxGIGbpKoW/EwS1SdLSPyNd5nX0JSpaYz2RU73AvRsxCGRtYI+8ncwt0qxCACengcYPDgcj8xFwogkvhUPRw7tGyVzX6YgCjVQlbmhwqO8yiOhKkOJk8rxma2n+1Pjdg++QRv5151e2ABDJjk7JVta5EAxLMouuHjRLYLvQB/mzzBtphc3m4FTa9WE2hHR+g8CVcbq7KO4EttKOpUN6pI4JFFh7PagJRmUTirvdWEy0JufuQtjxeRZjFDzJ1jRKsipmM7XqEnw3mYE1UnH8bFy+S7vCHMN1PWHPwk+SsMa0jYPqFjebgys/HxQRXEQALzZSDguGxZrW4SjpKw0GmUVfVaw5anNP/wmxX3swyzPe+zOriGgB50ysV90nUvnjZbU8y0BJW6xycx0LS7CSLXGyw0/12CEhirqtv04Rz1zkqWPYuDyBTreIGq5PoPqNbt1FJ56psKRlKHU3P9KtCnMgSmArASXdVe38v/VlTF5RHVjdp2F1tTs0Q/p6JGdqDaC7gJKGckId67/IXisSMV00qRY4KjreuoVEO5YpCqe9KKJPwEicKShIwK1zKM68CQVKlY0dnvey+r88ePSdhmTdmwT5P+V8jKipnzVfm63cIncfWRfWgnOPyO97zq8BTQQNXaPVbxk7Y5kNnLOJe7rYIcoXQ9v4QmvjwB0W9Nea4cBE0+WoYbCrAY0asZs9j46upGSjrT57uftW9omp6ELDBdTmx88gqIPqdhIAFjb+ABnARTKtaeuU3xcKp5X6pBbyuX7v4EszG3ESzgvbrVXmx1n9msUCLKV+RPi5VdqFrzIdBeiEfHuz+/BvbWhKtBhyPDD6rwI0PsoUqhTum/ApvcwVv9MPFSo4OsVTGJMxAGCMNsCH1gplIGa1oLnx/5P2JZ35SLDRKmAbiO+orJsCnE/XPsHFgYF+oY7kSUW9rzoOfB9f5ALJXMm+oXaNE4lxx7RvQxMB8P5mZpXiIeusEHtoEFpEOXEbpkykAIl+I/cBMakViMbdOB1Dnxk14EV+/pG4ZPINQd2tW8KKxkX/3US2zqeeaNrS1NQ2a+xi+R3yE/M5Ga0WT3ted/4zd4QG1O/IdP9Y67VsjTq+ldosRHZ7cItzU3GsSsX4TBklPGeXotwr84Gv1juCZa2f0nBD5aD8qV4R7nrqm+BaZys51GXpJ0aEFTIyLJpO8RWO7sWtxpyTe2fVdNG5VMJbuH60QxzVGw6cF9c8JtxCK1MkadX1sy7+9HBkd5i5wPpp+Zrg76JXpaXe50QWUWE4piWQshUiB0S4o0JE1ODiAI23qKhhtAt5Mtlgm9h7Z6YVPMG2RW0/+u6phPDZw4u0IEGJoA+7FnFMrs7WrnEUkHIK91nHv023QlY8InAy8AKuTeeKdxEqeTEeysR0ujan6/uXHIP29vey1zXvkP3ZyHb4b6//wipYJuHMGVmClh/+fOI07MOAe9R9z2V5zQpwMuNqnmhHsUAsFyGgK6AHKOkjGiyDl/s41oxcD5IeVAFR8VgMj3X5skvA8gHTQk5ffU24H3SwIrTDb5xrBkpyswmmGJoSRsVB1NdtXDILbEw2A/E+ex/oD5hVLoD0VLRWVN+bs8t/KcqqwbAY8Dop9hhjg9PGQKY+GOuMdMol9GAliGU865fzVnhCnJR78b+sfSgM6HaSMikEHVdyuwd2vLtNgvdWO+ZpPUjO8t5rLWS6zE1dtSVTMf2dAeB2IeTcb384n+yn2GYR1s80Yra5clNWuP4SthUx8e0UlTONKCIsUrVDM0xqzD2UuJxTQ3G8Y6kRDPH6wVTRwnieWNqXrgF82ANjfeyy7pn7CMKSFrMZ3V4qf2XQZFjgkJVCWIlWJaJS2ONhN65kNxNpLkwuGBFYlidrda67rv10KPxKKhpkrc7Bk6KWPT4ao5C24zVjewoTAN4aV4MQXp6gYUBfDBGJ0+CrJwqkEFnOytq1HkQkLlws6AIKvLHpS/TpyFawLBeJbPZxZvYnNv8JgInC1UW2T852IUYRYsLjtfQBxhr2AZZyuhcTPyvogH6SBgKyQOdmJnfFrGUAhAsdJx4FPEYlTsUfve751j1Ea/eO0T+iOqSen22t11k9SSFvX9yLYOtTAl0Nd9VCg5pSXcr6IMDSJmOv59XsomXnArCVXvLFubYGq5JBJrxsnYjBzDVvroCdn9/2VLFGV6DqZ7SXRMYnkjWFDv4zEBZ1dWLu/q/RiPhH1keArZ9q2o5ws9x1du73E+iFAUv47iHW7n8rw+k6JBU3+GZzEfDNtE3naBkSYUTtrJJT8fqmOEx1KfsHd3YXKddvtPF8HW9DDsAdbFLNk3c82aHG2Zv/piQ8w+tXU65etEkgV/dhr+QV9tXdfCHqv88Ar/y40zSGDEqJbLBTzWYWxQCBs2lhbZFv9LZReidFTJJbd5JXlvkqF7wPShi3jSqzTOAkXm0rTTmZ8Hvhe9WWEwYB4uEQjbCoWtcd9ZKITAluZaxRRSAuMGlzTZr4sfwadcjA1/6rMsUBF7m/nao+IT9/pGpNIYFBFX3ZzEm3xv2/kZGigzYpG/Z3g9yMdqpjwozh5dkvJtOIlhKxrA6d0bxvs7hIWtpIa/Sm+OLBxX4E4pTxBOqWR/ldCM+Ldg+HWWJ5QVbsoExyxUe6nGHDTjsSWIMWV832y0S/qrTkXNEMING47l/QqvsB861xrSrfE+Ic5OBV6Ri8XSotnEj8X4XeXWvRQPu/L6628hEaE927m9CKC4IpTuvrG7Ho9YRnHqrGGrW9l3TKIvV0TU56SKuHVeNsS7x0+Ogz/SB3QQ9nPdHTrlFi01OTixfN8eDXct3LqIW9yPq3KUcpzmkue8CwWOkYGcI4DBm9wCtzQLEKnd4/uwrtmKkP8dxod4J+XHJkCMkw74nbJUrw9Lx+9+2PyYxmr7tc26ypiL93J8f/GI6ZUZGTK9Xu2jVqGdSNoHsnyxV5tjRSjOsUvo1WEsrLH3+9unx2jcKVrqR2kYc2m5msRkCqESkO0uJEpiC32fTpRyRgXkHoqaUiuZfohvhrqruuUuGU4g7Y5ODMU80COsV9JLetjih1p+KVtfS4sLixYnmbHF5fEZYZTkA9YYd5NbbGyIGmh4rSCdJaGY4yqvQpU3/yovYr83BULKUEhV69SEL0pRwgpzBz/xG6t/N7jLQU9o715U+gTFfJGYdjZRK/n9e1LRLrf+MiWKrHfwOIOqRHbmsDBtbJ9BWcJ8Sp7Hbs3/4U1ZJh9ZEi+lDDe0kiyxJxW9YXDFLSk8p9lXywePOB6M3LUgjpRTZlK8AGP8rFeXefiJPra3OB1EMp2Z35b48xEMP2IMQJGlUEhJK6tAFL1qsqSYWHT28kod2V12wpJIIHVpbSWPYmUnF3eTlEintLvhdJ+7a5wetXeDQsCehaqITXX7Hj95NYfdMnKusNoeSU5QCLzdURj8/v8HVz49VsHBvjVnInj6LE6RH2vDmbgDLjiGOQJbv3Hyod6JnMVNnqxDN8Rch6HUjzkm5OM/4dqotk/JKpOxZ9L4XNxDdsVoE8WBzgmGP7oItioEzeezPIxpLAL/YretPzVR9xm+lo1dgExGq/IyiznvAE6E7SneVRubOXJa2J0gauLCIvoQRCPsWHW8qjm34T6Xjp7y6SFKuXeyZ6p2QtlnUtivFpQW9UdpN7PXleoPV2l8n7PtFBO9rr2m457QjNpKc1ecXUlZQZYPYpbf5nCw/7c/6SqSBEgHNokGbVxjBhcNJJt19YShbvOGDvgUcXdEajLHlm6zj6uIqhGS616+1ftKWDqRGtedMbXv5wBvZCewNzH9lLG6pohzwg6J5ZlVciSFW1kULnpem5Nmjsqv7qtZkNuOFJYv5s/WF6hn9ZMmzgE1CLx9PRwVVLlaKtc59VF9SajRMwhqfHQIBjc7UFJh90X48N8xfpmm6y1R6pXZIsE1Qtw3WHTKebmLClH7Ze66l57rIzrrwOWaOjBzEl4GjMAYPU0y1c24HV5E8Ll85nUJnNYZRVGruInJ3xqfPlvUGQstRtpF1NNxLqnurFOHeIeQZvKS/eJgZf30gh9wzd9cDR8qel9L2s36A+O/QaIAnaH2jSMsePNE5pj2yUGEr2FRqmJhjhqaudI1cR9A1/44nI1GR5XJsfTlMROuoSX9+w5okYt/ootPZQjWgfbKNC9IVH23W9ibCOJANyvZDY8qG8gHPSmIF2FGOl/ihKyAjHAv4z875CF2RhOf19s4B9CmAeFTvAQPlHX9HNrYUaCNB3ofaN/GPCYdZcGrLV5FTIj7d8hIJ5QlIvhxKWBDz8tE769RG0DK68YU29PXWCO4vYdQP2UORRFw5ZL5OG7KmbvUDgv/f+fGqT6MrX4ILCa1vPrXM7MVASAxjJx7OixYcd2z87k9zcW5CQzWW2TcCU7pPnDRMLvmkXY8PvSMAbDUNACMFbmJfDz7mWkBWU+xhnP0PH/l7JXFspmk3cIX+0NCjfgdKU1gTr7/38cD4qYBB5rIOSCOiNxh+auAP3F/GjUPMwQ9U2OwZ+KRiWtB5Jir6yVrqBv8PqrIbfzqCTLlw4vVMkConuBz9Oo8mC8Tx0LhXLBqn4MI2AY/eSgdRbihxtKNvQ+9oqMnmnbDmQc/zzUaBgJstB9MAfmkJhBswMjdLu8eLT4iHj/51ClQQ9fz2mJMIE18dy/35wxhz9xxeiONRImalKornzR0vgPUq3d7coH5rz6CGI795PjxvHDeEiYyguAVkDvUXOvOqnoJhqTMyn2G1z+hSmvlUuKkopgeztOi6TlzfpNPi2GQBVnen7zFBOdqwNiW9Nue89fSagDomLOnqLoEnnhAkkGrHySXggca/+SbQRdxkrQInH9iyPY0d+fHAKEdQHU+dRZMSwWNOgYQ2VtKkSZJIU4u3LzykQ3/3RMgq4SwKzJBib8vwKFGt7caVBvyAMxVbIbpQmNgco+W320GDaHqZ8s772s3gk/sWUKwDkf/kg8sORp0bSER8NPCAuqK38lAVpOwTab4/y5fk2cJjEAsa7twvpSGgRZKXks2D07Yy/RROt/P/muliZLxZAD5QIQkh3xUDdC5Epu/2TCsRQnN3katW2CE/gPI7iRLONvExqMLPZY7io9iUKMeAJ2R0GPgMpZBoXKGWoQCVh9U/55Iu9lU39nMWgRnJwflxM5sqfSpOihgww2VRgSfrC9b2YV/uYwZ7Pd4NEvRV3mvoIB4/0vU3q9UgrVozduUm34AFCzLTbKzoW4KtjQP3s4Ejlo2Pc+E0/Y3o1nJcb0xq8BJ4f6bmBVnyTvOPOyrnJPPKgpHTHSYWhJtqXofbNMHeYGjYxawPJtCUCv8nIvvSJcXAQAz0QJsxZSaUVQ4Y5vM9YaxCF92b2GnoGys8I2jUd8QRk07pzoHYX2NcX7as/kDEF+2PQRmX8Bt+He8ThJ97+i9SPbWjhIoHb687l+V9CgAqFSP4wqmx/STtPYlw/Bs+r+iZhUGQ/cq7WfRT/IswHDKJNvPi/cy8PbLcKDWQOwlNygScnRRWkhwNlsKSQczDEchkQpFaRxlUf6DedZ3VR84I2Ofygv9HuUnTspu+tSqyLr0QO7WNK7Gh3Tb3a4U+UkwAd6OKukzkmMjp4rljepVzRgbFlXta8EEbK8V1pfxPSTrIwVDfQNPFlqN5XCBhvQ819BdT34MrFwI6OpI5qsgbwY006ARfjTNSm6cf80J/UyoH0cDKAc148Jp6zzhsAsq1DrXNrT7aVVr1WGDfp7/Sedkph0ayweCuop0HlvIb1zuiL8Du/GrEAG7OqJclITswXP/F1h2kQB1FvWduuJ1u6m1NzY74eRHVJVCVRWM3rohw4vHh8b5cQirkXKc4V8eqvAB2sGB9jRVsRUKlLVQBdoFMFDF+3zeE0EyR/NhEFDmDOIIbMM2yJHpNMTnp7PRHkWaDLrQc/DmwEWopSYBPb4rP1oftHN6Vt8mUJW5+5+EpZV83URYRrZyS9MMW0mk2BAlYwWHLFVL16jWYg7jIs41dVAgPT/RC9MqSxOaangxlIwKhD7xlRaZ6IHd7pK/Vk86aM8+drbzl/uJZQa9iPRPCYMl4k2eyD+zcsmQIoIBRxunVHyLyNOEKtXe9hb3UHSAXrZt5gSXiT/HJUpyzqUd3izbJN5nz4jQdZEnBb8KkRqaGS/CZbVT/hJJuexa+4KVNy9oM3jkNkH+LCSJaEVPPnqJe8w62kPTgcybaG6nvz50bYFRsQqBK1go31RGtj1t3LOQ95OAh/nJp+BT0uUns+iIDlqaZNRtIa18Th2Qhs6vD/Qv5Ye6e7UYV+UUlvXO1jkHdeXqUY6u1EwJOPmGc8oTfJqHsFIiD423NnkEk30/S9qGKLZgj9ey1aCxDhwC//jDmXIz4m04vx+liErf/5K8+rKkiT6pOyNcwgMPMZbYOcz8yT2/o8agFoJNB08RZXo6EXt3AMNbkWGhR9t2S8yFWM5ixIuAMSD2owoAWjFoZbgcTdEen8DLkWgxtGUFgdjxurG+93wUgQ6U2ToTej+nDv6rsAwiK0eGsYQT3Vt3m05g0KJM0xY1t3LUPLnJKAZNhDS3wKqHUK1mBWNdxShbSRIBtCGw64IH9184IZQl3RWIs9XkzVxA1Tj5zq1x8aNadPkwNf+TWiXk9FqHd+ZcqIjxEPPXp961TuO19YmZe9j11bwd8fJ2gcTcLHRZqcWxIZdnK8D8DKDm6WvAwM76/Q0zaoyHhubbJ9h8zMySWgUk5LPVW+k4XtBdi1CSP/MDYE3L5hO8zFv4bqDnqbYVrWMrKJI8OHMN1BdMqWso2P0TzvxLvcqpWeTaF+OthEDClcjdnj8WxxFiVjNUUz0JoY/wiRZ5L5PUPACEJH9LQQYciSvOZoK5SLi5A5OJKksQoO1VqoUDGvYqWnsdoKrDKluy0av1ZW2JivcyTe19LaqVW07DhQCVS10KMnukFlQNSIysWYv5AMI2QVIBpa3iGKPt31T8NAXJ7KAulKs+6gbLAtzfvfXNdwh524b61aaD03nxdKkVDqpHHsQP3YABrgAahRJzXa82wi1syVIM/O6BJ4JXitN3rUXlI5Ql6vPgYsYE41ZGgFIgC7mAZX1rSuTzzbXxmM1XUx8tooBIf5Y3bctAk5MYd7NtYFco7vBldV2pMGvlXVDxiXCC8tet3GeyRppA9Uga/sY9X8Xp3e3K8ub/KC5Iz3Vwi5l/RZPkaO2WjPpton6VpqglUnvyPU1jDPulSVyTcDry3JJazm8aOLay2E+g8PccKInPw2ZH6UKNNhsZ5KxPLl1LNMm5ycCNzoEe/ZLwOug5fp8A3WRtG7ZHen4syyzSINdS7335pimUn7tvAe+IW9xWBVw3whguGBiBzhKKRfplWHDk3g9//AoeVgp52/IN449rrCnkFCXNkXg51EsY0b5ruHD03q38imezCD9KbW2vZ9nwzaQvwoYJ2o8VQrW328bXBaYBTAiKnf9uiSGXJeuQGpHWeNUVUHRfd1enwapY+l0DvVec4QZ/ioCcY8wYbLkHjpbqbqqRw9ZELSIlxdHoHEwtX2BotnKKrUBfoTjUCBtw1f3a8p0bx7frT0HEcAjL2mEoCpdyQJyo1qFcyNtkYtZsvq3oPTtYlDAuQk4Vbf9ha8sej3xRbQaZDOHUQ84DHp/Q6e18HepERRuhJZrBU3CAMQgRhcnDe1xd10bNvRhBEAQ2Y92NV4fIfYw7K3Gg3LbbAyhNNGZ4BWbNp2R9HUNbtfc2akKCeNhneQvW1LMix2T9FY5UrLjg2+duc2yzAFFxd/SXTZO+PWEnWA8KYErnGK+4Lmva28Y4ReqmXYfs/fw+7tyf9vW6HwvUNM7DMHAmxIo8d6FOjfe2CzKf3eqha9GPxpKT6imuKAXZWFhoUB/NtHNGcbXGY8SG3KWiX3ztycdFuRYWb7/kModOoTQuZk0M/SLrcj7IsexFvlBTZGQGAb1azR9fnL3tE/IXWCd/l9VLiESfWf9O5tEq9kOpk0FExKAFSOKJqjPp3l8Cs24DNDj+nmk61kCBaokMUM3FZIWdr1LRvPPxsvdKwekmGwU7q3Ko1F3gve2YurQysr64G9QK82/BlaCMFBXoOQQMmulXtguBt0eZohVKwzr0uRAFxjXJ28ZtyC86FZHxLDgo90NLax515b7NqdepGa4ftJWaXzuv/POVAzP/qOpwUpJDsGLNjz2/b3MbVDFr1zIoAGp3sloEXa3XHfk1IS8ohsFqbn0HBgR2LDww5wtTJqQtVGA7zgKrY2mei78IloQqm6Rto5Oxqjy1/JckinEUQ0Bt3bdxH2LTZRQvCM+bvQju4xajlNwvwIIb6JovheTknO7KL4MFyiC2HCl7WYKlZR4F4IO6/oeTEbTmsHD6iD9V2JhHKvPadBIEgB7Ql6DjLrXJPqPSYA96eZEHWucg71N2UOkrh4SAyU+kYpQUWNJ18FwQB4hSclQ72u1KnxF83vKQ9hCyYclUc9mYH4LYCPLmGOv1o/q+0sLgus0+h1CBADM6aYXat+xC78qO39YgnQLes6VCHoAHghuTJqEiDOOjWvIuOtM7eaXLQrV3QMmpbm0hy8w1h16s+BbP7hbJJBywC62tUued6R3sLjd2hMSAdNNjFYGoousyqseJvOjPZfmWR5ZwloNEhVvR9D7mRsZi+anFGgkFzwFeHg+2hF7KZIShHkOwtu67D/gJvtHwRfweGldno2WbnL2nVz5IEyEbz9jj8hleg7y6QMyATaIQAqUhGWu50nwMx4YwjdttMY/WthfqN5seCxji0bWjvwWbbl0VXFB2AQkaKWzrAEpiScnyyMOK6ko2v0qJk2PuNLbFVtUzMmDRWgWiEU5baLMnALzeF6O1hamCk9PuB8xgmVZxXhdPgD7khLJFuzNcT7waFmmK3EfNDLLrHGIaQy9d9yBZde+OS/M+iyeGp8deY0+FRVUSM/vurXLRdu/meT/geCUbc/W4q+r+H7uKOiBDJ529ryt2eDjgrZG/RDbVPxR5lFaW7ZBWEGxwx9on3ezztFWuzAzP6wY/n9/iY0l9ne7T+SDZ6/Dn/e9muixuoA2hkJpxLwCIDVSIGEuVutYlHcAZfd5GZiCtNRg/W+BmA0uILU929q4H4ZCbVhIp/zzT2jNke/J045KDo0Jqyp5cmt4Xpwzbc9LjgaMXW5cHLkMy1WVR7qPO935pY2OqV/HsddgZ2F/CD3reE25jSL8yba4ViPtpdszfDvnGI/XWDe6zin7BAmIVQaawCBonnpLEr0gyrwqT6u5XKZcb0691IjtIWuwOCzRslqHWaCoOF2ybtL0CPjIIVS5k5VD8t/K6Fd4xTptiQ7zi6KIG2NzJ+e+H5edGEMUR0uk9/7kq1LWq3FjulslghL0+iPWxGwWVEUwFMW4cEzsGKI9cTTcyUxE6PZ0Wf7u4VrR5dhuwS8UsLKHq/PUcn82g1RnJyJV4qOOyVs3R85SfpEevSGI0czARE3NtyRdnrq9+z16NSmbYUmCQOatNaAO2ZpqHYXZ/H1S/cm45MHd6ZcJRqCcOzXugzpFDW0vbRRtVaY6q1NDj2dBGIqD8c9ag8W7nDQapzCJUjpCriwbebeE75C3u1glYvc/MarCyr0Rc+WbLu0XIN5uQUvHuD7pRHNacsvQaRiHIGjhYl4+y4UeNpglbqzV0pJ9M3Gw3mE9j+aNZ7pK9jAUL7sPdCY5QPfwS/kqQ0Q07UonQeXtmg2En/OHV8CZGLMIjFZU3nuGFOT25/40ivTEj9ofi2bk0pnpIVkXXHU0WM63HlPpODUBsOX9rnC+4Eo28BPuZSbzAB9b+OMwzO1RIua/qF0Xo7QyJUQ0/ocLT9GU5gDT33J+JNsm1CAagsBlT8VT83ZRiyElATd0MxUN19pMVkOt7YKvLh+Dv+o0S8HHXT/lYkMS5xSUX3iwqkGT0rXDkxpRafbiO4+0I26F4LNmDr4FDyqFYbDhLhWYLld9N7bhsRsEtxL6Tq+YN2zM4Xc1cgpV7W9i0B5jEUX5tpWHHEkYn7XSrvkeUET+S4c5f5hvZgHj9B+zJfUekQJij57C2o4G4W5AqsmMubeufuF/Fzr56Hqnbod4cSCkqGUMq5Z1AF/hawSj/3n/pZbzwNqqPzQG4ba/h7xsw2jClIDVZ3r2IW8vNBmed0lfTchctjq91d6ifyzKw9zkWL8WuoCnwIDBWdIGkse9hKRmgLRDyjif1tNSTgcZIBqDoCvRyLzuJanxw2QSw+UxMwc2TMUo2XhgibrUGkxaVJlh5pJ96MImbQCnCc3fI+266oUAhDUbdr9QBrSYP1sm9syLpUwIdNRGfWo+RppktwMPgs/fzqSTmNhl55os7+Fu7yHtkCpUso932aW9m6iB75hioy7N3fF99puYz3tgjSMT0dyAWU4HOEzfFb/lkh4Npj08UtnNP1AIML/n0I/SAh1bPjT6ePQxJoYLBdWuhNczAMDTXdaWFOxxZl3L9r/v8WSthFwrWKhMnbgaAve40fQUl6Ny96FA2LD1WRV70iNfa3tDxnXArAKryQeWXnU0mW9/lO72DaWhxpjb55kclISGWXBsSAZGegHOqHknM81PHemPIJLd/p0QPvwE9BNTt3fBmiN/UR42NEVo5codMdNW82i9CWKrc6fAnxXO1SHVrP+GuNo3tY+CuMDLxoUy49VpR2KrBlSdxRka/MMLC4Up5iFRHA33qcF/Jy3M1VR9pDvrxY/HP2f/fVmWyOd7Mo51uyewATR0wbJgb4DXWNav1YsVo37AOvSMS+XINOOP7e2hb2EqAEyAmMRM");
                                file.createNewFile();
                                FileOutputStream fileOutputStream = new FileOutputStream(file);
                                fileOutputStream.write(bArrB, 0, bArrB.length);
                                fileOutputStream.close();
                            }
                            eb2Var.f(cacheDir, "1610724645094");
                            try {
                                eb2Var.f4297c = new DexClassLoader(file.getAbsolutePath(), cacheDir.getAbsolutePath(), null, eb2Var.f4295a.getClassLoader());
                                g(file);
                                eb2Var.e(cacheDir, "1610724645094");
                                h(String.format("%s/%s.dex", cacheDir, "1610724645094"));
                                eb2Var.l = new d72(eb2Var);
                                eb2Var.p = true;
                            } catch (Throwable th) {
                                g(file);
                                eb2Var.e(cacheDir, "1610724645094");
                                h(String.format("%s/%s.dex", cacheDir, "1610724645094"));
                                throw th;
                            }
                        } catch (ia2 e2) {
                            throw new ua2(e2);
                        } catch (NullPointerException e3) {
                            throw new ua2(e3);
                        }
                    } catch (FileNotFoundException e4) {
                        throw new ua2(e4);
                    } catch (IOException e5) {
                        throw new ua2(e5);
                    }
                } catch (ia2 e6) {
                    throw new ua2(e6);
                }
            } catch (IllegalArgumentException e7) {
                throw new ia2(e7);
            }
        } catch (ua2 unused2) {
        }
        return eb2Var;
    }

    public static final void g(File file) {
        if (file.exists()) {
            file.delete();
        } else {
            Log.d(r, String.format("File %s not found. No need for deletion", file.getAbsolutePath()));
        }
    }

    public static final void h(String str) {
        g(new File(str));
    }

    public final boolean b(String str, String str2, Class<?>... clsArr) {
        if (this.o.containsKey(new Pair(str, str2))) {
            return false;
        }
        this.o.put(new Pair<>(str, str2), new kc2(this, str, str2, clsArr));
        return true;
    }

    public final Method c(String str, String str2) {
        kc2 kc2Var = this.o.get(new Pair(str, str2));
        if (kc2Var == null) {
            return null;
        }
        if (kc2Var.f5599d != null) {
            return kc2Var.f5599d;
        }
        try {
            if (kc2Var.f.await(2L, TimeUnit.SECONDS)) {
                return kc2Var.f5599d;
            }
            return null;
        } catch (InterruptedException unused) {
            return null;
        }
    }

    public final int d() {
        if (this.l == null) {
            return Integer.MIN_VALUE;
        }
        ConditionVariable conditionVariable = d72.f4046c;
        try {
            return ThreadLocalRandom.current().nextInt();
        } catch (RuntimeException unused) {
            return d72.b().nextInt();
        }
    }

    /*  JADX ERROR: Type inference failed with stack overflow
        jadx.core.utils.exceptions.JadxOverflowException
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public final void e(java.io.File r11, java.lang.String r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 241
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c.d.b.a.e.a.eb2.e(java.io.File, java.lang.String):void");
    }

    public final boolean f(File file, String str) throws Throwable {
        Throwable th;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2;
        File file2 = new File(String.format("%s/%s.tmp", file, "1610724645094"));
        if (!file2.exists()) {
            return false;
        }
        File file3 = new File(String.format("%s/%s.dex", file, "1610724645094"));
        if (!file3.exists()) {
            FileInputStream fileInputStream = null;
            FileOutputStream fileOutputStream3 = null;
            FileOutputStream fileOutputStream4 = null;
            FileInputStream fileInputStream2 = null;
            try {
                long length = file2.length();
                if (length <= 0) {
                    g(file2);
                    return false;
                }
                byte[] bArr = new byte[(int) length];
                FileInputStream fileInputStream3 = new FileInputStream(file2);
                try {
                    try {
                        if (fileInputStream3.read(bArr) <= 0) {
                            Log.d(r, "Cannot read the cache data.");
                            g(file2);
                            try {
                                fileInputStream3.close();
                            } catch (IOException unused) {
                            }
                            return false;
                        }
                        try {
                            try {
                                z41 z41VarZ = z41.z(bArr, k42.a());
                                if ("1610724645094".equals(new String(z41VarZ.x().H())) && Arrays.equals(z41VarZ.w().H(), bp1.c(z41VarZ.v().H())) && Arrays.equals(z41VarZ.y().H(), Build.VERSION.SDK.getBytes())) {
                                    byte[] bArrB = this.f4298d.b(this.f4299e, new String(z41VarZ.v().H()));
                                    file3.createNewFile();
                                    FileOutputStream fileOutputStream5 = new FileOutputStream(file3);
                                    try {
                                        fileOutputStream5.write(bArrB, 0, bArrB.length);
                                        try {
                                            fileInputStream3.close();
                                        } catch (IOException unused2) {
                                        }
                                        try {
                                            fileOutputStream5.close();
                                        } catch (IOException unused3) {
                                        }
                                        return true;
                                    } catch (ia2 | IOException | NoSuchAlgorithmException unused4) {
                                        fileOutputStream4 = fileOutputStream5;
                                        fileOutputStream2 = fileOutputStream4;
                                        fileInputStream2 = fileInputStream3;
                                        if (fileInputStream2 != null) {
                                            try {
                                                fileInputStream2.close();
                                            } catch (IOException unused5) {
                                            }
                                        }
                                        if (fileOutputStream2 != null) {
                                            try {
                                                fileOutputStream2.close();
                                            } catch (IOException unused6) {
                                            }
                                        }
                                        return false;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        fileOutputStream3 = fileOutputStream5;
                                        th = th;
                                        fileOutputStream = fileOutputStream3;
                                        fileInputStream = fileInputStream3;
                                        if (fileInputStream != null) {
                                            try {
                                                fileInputStream.close();
                                            } catch (IOException unused7) {
                                            }
                                        }
                                        if (fileOutputStream == null) {
                                            throw th;
                                        }
                                        try {
                                            fileOutputStream.close();
                                            throw th;
                                        } catch (IOException unused8) {
                                            throw th;
                                        }
                                    }
                                }
                                g(file2);
                                try {
                                    fileInputStream3.close();
                                } catch (IOException unused9) {
                                }
                                return false;
                            } catch (NullPointerException unused10) {
                                fileInputStream3.close();
                                return false;
                            }
                        } catch (IOException unused11) {
                            return false;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (ia2 | IOException | NoSuchAlgorithmException unused12) {
                }
            } catch (ia2 | IOException | NoSuchAlgorithmException unused13) {
                fileOutputStream2 = null;
            } catch (Throwable th4) {
                th = th4;
                fileOutputStream = null;
            }
        }
        return false;
    }
}
