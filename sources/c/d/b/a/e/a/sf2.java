package c.d.b.a.e.a;

import android.util.Log;
import android.util.SparseArray;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Stack;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class sf2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f7269a = new byte[8];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Stack<rf2> f7270b = new Stack<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final yf2 f7271c = new yf2();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f7272d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f7273e;
    public long f;
    public uf2 g;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:148:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:150:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:151:0x02af  */
    /* JADX WARN: Code duplicated, block: B:153:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:154:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:156:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:157:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:159:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:160:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:162:0x02da  */
    /* JADX WARN: Code duplicated, block: B:163:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:165:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:166:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:168:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:169:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:171:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:172:0x0300  */
    /* JADX WARN: Code duplicated, block: B:174:0x0308  */
    /* JADX WARN: Code duplicated, block: B:175:0x030c  */
    /* JADX WARN: Code duplicated, block: B:177:0x0314  */
    /* JADX WARN: Code duplicated, block: B:178:0x0318  */
    /* JADX WARN: Code duplicated, block: B:180:0x031e  */
    /* JADX WARN: Code duplicated, block: B:181:0x0321  */
    /* JADX WARN: Code duplicated, block: B:183:0x0329  */
    /* JADX WARN: Code duplicated, block: B:184:0x032c  */
    /* JADX WARN: Code duplicated, block: B:186:0x0334  */
    /* JADX WARN: Code duplicated, block: B:187:0x0338  */
    /* JADX WARN: Code duplicated, block: B:189:0x033e  */
    /* JADX WARN: Code duplicated, block: B:190:0x0342  */
    /* JADX WARN: Code duplicated, block: B:192:0x0348  */
    /* JADX WARN: Code duplicated, block: B:193:0x034c  */
    /* JADX WARN: Code duplicated, block: B:195:0x0352  */
    /* JADX WARN: Code duplicated, block: B:196:0x0356  */
    /* JADX WARN: Code duplicated, block: B:198:0x035c  */
    /* JADX WARN: Code duplicated, block: B:199:0x0360  */
    /* JADX WARN: Code duplicated, block: B:201:0x0366  */
    /* JADX WARN: Code duplicated, block: B:202:0x0369  */
    /* JADX WARN: Code duplicated, block: B:204:0x036f  */
    /* JADX WARN: Code duplicated, block: B:205:0x0371  */
    /* JADX WARN: Code duplicated, block: B:207:0x0377  */
    /* JADX WARN: Code duplicated, block: B:208:0x037a  */
    /* JADX WARN: Code duplicated, block: B:210:0x0380  */
    /* JADX WARN: Code duplicated, block: B:211:0x0383  */
    /* JADX WARN: Code duplicated, block: B:213:0x0389  */
    /* JADX WARN: Code duplicated, block: B:214:0x038c  */
    /* JADX WARN: Code duplicated, block: B:216:0x0392  */
    /* JADX WARN: Code duplicated, block: B:217:0x0395  */
    /* JADX WARN: Code duplicated, block: B:219:0x039b  */
    /* JADX WARN: Code duplicated, block: B:220:0x039e  */
    /* JADX WARN: Code duplicated, block: B:222:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:223:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:225:0x03af  */
    /* JADX WARN: Code duplicated, block: B:226:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:228:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:229:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:231:0x03c4  */
    /* JADX WARN: Code duplicated, block: B:232:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:235:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:237:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:238:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:239:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:240:0x0407  */
    /* JADX WARN: Code duplicated, block: B:241:0x040b  */
    /* JADX WARN: Code duplicated, block: B:243:0x0413  */
    /* JADX WARN: Code duplicated, block: B:244:0x041d  */
    /* JADX WARN: Code duplicated, block: B:247:0x043f  */
    /* JADX WARN: Code duplicated, block: B:248:0x0440  */
    /* JADX WARN: Code duplicated, block: B:250:0x0445 A[Catch: ArrayIndexOutOfBoundsException -> 0x0499, TryCatch #2 {ArrayIndexOutOfBoundsException -> 0x0499, blocks: (B:245:0x0424, B:250:0x0445, B:252:0x0456), top: B:549:0x0424 }] */
    /* JADX WARN: Code duplicated, block: B:252:0x0456 A[Catch: ArrayIndexOutOfBoundsException -> 0x0499, TRY_LEAVE, TryCatch #2 {ArrayIndexOutOfBoundsException -> 0x0499, blocks: (B:245:0x0424, B:250:0x0445, B:252:0x0456), top: B:549:0x0424 }] */
    /* JADX WARN: Code duplicated, block: B:258:0x0467  */
    /* JADX WARN: Code duplicated, block: B:260:0x046f  */
    /* JADX WARN: Code duplicated, block: B:263:0x048e  */
    /* JADX WARN: Code duplicated, block: B:268:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:269:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:270:0x04af  */
    /* JADX WARN: Code duplicated, block: B:271:0x04b3  */
    /* JADX WARN: Code duplicated, block: B:272:0x04b7  */
    /* JADX WARN: Code duplicated, block: B:273:0x04bb  */
    /* JADX WARN: Code duplicated, block: B:274:0x04bf  */
    /* JADX WARN: Code duplicated, block: B:275:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:276:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:277:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:278:0x0514  */
    /* JADX WARN: Code duplicated, block: B:281:0x051e  */
    /* JADX WARN: Code duplicated, block: B:284:0x0525 A[Catch: ArrayIndexOutOfBoundsException -> 0x0584, LOOP:4: B:282:0x0520->B:284:0x0525, LOOP_END, TryCatch #1 {ArrayIndexOutOfBoundsException -> 0x0584, blocks: (B:279:0x0519, B:282:0x0520, B:284:0x0525, B:285:0x052a, B:286:0x052f, B:288:0x0534, B:289:0x0539, B:291:0x0540, B:293:0x054c, B:295:0x0552, B:297:0x056c, B:298:0x0571, B:299:0x0572, B:300:0x0577, B:301:0x0578, B:302:0x057d, B:303:0x057e, B:304:0x0583), top: B:548:0x0519 }] */
    /* JADX WARN: Code duplicated, block: B:288:0x0534 A[Catch: ArrayIndexOutOfBoundsException -> 0x0584, LOOP:5: B:286:0x052f->B:288:0x0534, LOOP_END, TryCatch #1 {ArrayIndexOutOfBoundsException -> 0x0584, blocks: (B:279:0x0519, B:282:0x0520, B:284:0x0525, B:285:0x052a, B:286:0x052f, B:288:0x0534, B:289:0x0539, B:291:0x0540, B:293:0x054c, B:295:0x0552, B:297:0x056c, B:298:0x0571, B:299:0x0572, B:300:0x0577, B:301:0x0578, B:302:0x057d, B:303:0x057e, B:304:0x0583), top: B:548:0x0519 }] */
    /* JADX WARN: Code duplicated, block: B:291:0x0540 A[Catch: ArrayIndexOutOfBoundsException -> 0x0584, TryCatch #1 {ArrayIndexOutOfBoundsException -> 0x0584, blocks: (B:279:0x0519, B:282:0x0520, B:284:0x0525, B:285:0x052a, B:286:0x052f, B:288:0x0534, B:289:0x0539, B:291:0x0540, B:293:0x054c, B:295:0x0552, B:297:0x056c, B:298:0x0571, B:299:0x0572, B:300:0x0577, B:301:0x0578, B:302:0x057d, B:303:0x057e, B:304:0x0583), top: B:548:0x0519 }] */
    /* JADX WARN: Code duplicated, block: B:293:0x054c A[Catch: ArrayIndexOutOfBoundsException -> 0x0584, TryCatch #1 {ArrayIndexOutOfBoundsException -> 0x0584, blocks: (B:279:0x0519, B:282:0x0520, B:284:0x0525, B:285:0x052a, B:286:0x052f, B:288:0x0534, B:289:0x0539, B:291:0x0540, B:293:0x054c, B:295:0x0552, B:297:0x056c, B:298:0x0571, B:299:0x0572, B:300:0x0577, B:301:0x0578, B:302:0x057d, B:303:0x057e, B:304:0x0583), top: B:548:0x0519 }] */
    /* JADX WARN: Code duplicated, block: B:295:0x0552 A[Catch: ArrayIndexOutOfBoundsException -> 0x0584, TRY_LEAVE, TryCatch #1 {ArrayIndexOutOfBoundsException -> 0x0584, blocks: (B:279:0x0519, B:282:0x0520, B:284:0x0525, B:285:0x052a, B:286:0x052f, B:288:0x0534, B:289:0x0539, B:291:0x0540, B:293:0x054c, B:295:0x0552, B:297:0x056c, B:298:0x0571, B:299:0x0572, B:300:0x0577, B:301:0x0578, B:302:0x057d, B:303:0x057e, B:304:0x0583), top: B:548:0x0519 }] */
    /* JADX WARN: Code duplicated, block: B:297:0x056c A[Catch: ArrayIndexOutOfBoundsException -> 0x0584, TRY_ENTER, TryCatch #1 {ArrayIndexOutOfBoundsException -> 0x0584, blocks: (B:279:0x0519, B:282:0x0520, B:284:0x0525, B:285:0x052a, B:286:0x052f, B:288:0x0534, B:289:0x0539, B:291:0x0540, B:293:0x054c, B:295:0x0552, B:297:0x056c, B:298:0x0571, B:299:0x0572, B:300:0x0577, B:301:0x0578, B:302:0x057d, B:303:0x057e, B:304:0x0583), top: B:548:0x0519 }] */
    /* JADX WARN: Code duplicated, block: B:299:0x0572 A[Catch: ArrayIndexOutOfBoundsException -> 0x0584, TryCatch #1 {ArrayIndexOutOfBoundsException -> 0x0584, blocks: (B:279:0x0519, B:282:0x0520, B:284:0x0525, B:285:0x052a, B:286:0x052f, B:288:0x0534, B:289:0x0539, B:291:0x0540, B:293:0x054c, B:295:0x0552, B:297:0x056c, B:298:0x0571, B:299:0x0572, B:300:0x0577, B:301:0x0578, B:302:0x057d, B:303:0x057e, B:304:0x0583), top: B:548:0x0519 }] */
    /* JADX WARN: Code duplicated, block: B:301:0x0578 A[Catch: ArrayIndexOutOfBoundsException -> 0x0584, TryCatch #1 {ArrayIndexOutOfBoundsException -> 0x0584, blocks: (B:279:0x0519, B:282:0x0520, B:284:0x0525, B:285:0x052a, B:286:0x052f, B:288:0x0534, B:289:0x0539, B:291:0x0540, B:293:0x054c, B:295:0x0552, B:297:0x056c, B:298:0x0571, B:299:0x0572, B:300:0x0577, B:301:0x0578, B:302:0x057d, B:303:0x057e, B:304:0x0583), top: B:548:0x0519 }] */
    /* JADX WARN: Code duplicated, block: B:303:0x057e A[Catch: ArrayIndexOutOfBoundsException -> 0x0584, TryCatch #1 {ArrayIndexOutOfBoundsException -> 0x0584, blocks: (B:279:0x0519, B:282:0x0520, B:284:0x0525, B:285:0x052a, B:286:0x052f, B:288:0x0534, B:289:0x0539, B:291:0x0540, B:293:0x054c, B:295:0x0552, B:297:0x056c, B:298:0x0571, B:299:0x0572, B:300:0x0577, B:301:0x0578, B:302:0x057d, B:303:0x057e, B:304:0x0583), top: B:548:0x0519 }] */
    /* JADX WARN: Code duplicated, block: B:307:0x058a  */
    /* JADX WARN: Code duplicated, block: B:309:0x0591  */
    /* JADX WARN: Code duplicated, block: B:310:0x0593  */
    /* JADX WARN: Code duplicated, block: B:313:0x05c0  */
    /* JADX WARN: Code duplicated, block: B:314:0x05c2  */
    /* JADX WARN: Code duplicated, block: B:317:0x05c9 A[Catch: ArrayIndexOutOfBoundsException -> 0x0600, TryCatch #0 {ArrayIndexOutOfBoundsException -> 0x0600, blocks: (B:311:0x0594, B:315:0x05c4, B:317:0x05c9, B:319:0x05cd, B:321:0x05d3, B:323:0x05da, B:325:0x05e2, B:330:0x05f8, B:331:0x05ff), top: B:547:0x0594 }] */
    /* JADX WARN: Code duplicated, block: B:319:0x05cd A[Catch: ArrayIndexOutOfBoundsException -> 0x0600, TryCatch #0 {ArrayIndexOutOfBoundsException -> 0x0600, blocks: (B:311:0x0594, B:315:0x05c4, B:317:0x05c9, B:319:0x05cd, B:321:0x05d3, B:323:0x05da, B:325:0x05e2, B:330:0x05f8, B:331:0x05ff), top: B:547:0x0594 }] */
    /* JADX WARN: Code duplicated, block: B:327:0x05ec  */
    /* JADX WARN: Code duplicated, block: B:328:0x05ef  */
    /* JADX WARN: Code duplicated, block: B:334:0x0608  */
    /* JADX WARN: Code duplicated, block: B:335:0x061c  */
    /* JADX WARN: Code duplicated, block: B:337:0x0632  */
    /* JADX WARN: Code duplicated, block: B:339:0x0636  */
    /* JADX WARN: Code duplicated, block: B:340:0x0638  */
    /* JADX WARN: Code duplicated, block: B:344:0x0648  */
    /* JADX WARN: Code duplicated, block: B:345:0x064b  */
    /* JADX WARN: Code duplicated, block: B:346:0x064e  */
    /* JADX WARN: Code duplicated, block: B:347:0x0650 A[PHI: r4
      0x0650: PHI (r4v28 java.lang.String) = 
      (r4v27 java.lang.String)
      (r4v29 java.lang.String)
      (r4v30 java.lang.String)
      (r4v31 java.lang.String)
      (r4v49 java.lang.String)
      (r4v50 java.lang.String)
      (r4v51 java.lang.String)
      (r4v52 java.lang.String)
      (r4v53 java.lang.String)
      (r4v60 java.lang.String)
      (r4v62 java.lang.String)
     binds: [B:234:0x03cd, B:346:0x064e, B:345:0x064b, B:344:0x0648, B:273:0x04bb, B:272:0x04b7, B:271:0x04b3, B:270:0x04af, B:269:0x04ab, B:240:0x0407, B:238:0x03f9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:352:0x0662  */
    /* JADX WARN: Code duplicated, block: B:353:0x0664  */
    /* JADX WARN: Code duplicated, block: B:356:0x066d  */
    /* JADX WARN: Code duplicated, block: B:357:0x0690  */
    /* JADX WARN: Code duplicated, block: B:359:0x0696  */
    /* JADX WARN: Code duplicated, block: B:361:0x069a  */
    /* JADX WARN: Code duplicated, block: B:363:0x069f  */
    /* JADX WARN: Code duplicated, block: B:366:0x06a7  */
    /* JADX WARN: Code duplicated, block: B:368:0x06ac  */
    /* JADX WARN: Code duplicated, block: B:371:0x06b3  */
    /* JADX WARN: Code duplicated, block: B:374:0x06c3  */
    /* JADX WARN: Code duplicated, block: B:377:0x06c9  */
    /* JADX WARN: Code duplicated, block: B:379:0x06cf  */
    /* JADX WARN: Code duplicated, block: B:399:0x077c  */
    /* JADX WARN: Code duplicated, block: B:401:0x078b  */
    /* JADX WARN: Code duplicated, block: B:403:0x07b4  */
    /* JADX WARN: Code duplicated, block: B:405:0x07bc  */
    /* JADX WARN: Code duplicated, block: B:406:0x07d4  */
    /* JADX WARN: Code duplicated, block: B:408:0x07dc  */
    /* JADX WARN: Code duplicated, block: B:459:0x08f6  */
    /* JADX WARN: Code duplicated, block: B:460:0x08f8  */
    /* JADX WARN: Code duplicated, block: B:461:0x08fa  */
    /* JADX WARN: Code duplicated, block: B:462:0x08fc  */
    /* JADX WARN: Code duplicated, block: B:463:0x08fe  */
    /* JADX WARN: Code duplicated, block: B:467:0x0904  */
    /* JADX WARN: Code duplicated, block: B:469:0x0907  */
    /* JADX WARN: Code duplicated, block: B:471:0x090a  */
    /* JADX WARN: Code duplicated, block: B:473:0x090d  */
    /* JADX WARN: Code duplicated, block: B:482:0x093d  */
    /* JADX WARN: Code duplicated, block: B:483:0x0944  */
    /* JADX WARN: Code duplicated, block: B:486:0x0952  */
    /* JADX WARN: Code duplicated, block: B:488:0x095d  */
    /* JADX WARN: Code duplicated, block: B:490:0x0967  */
    /* JADX WARN: Code duplicated, block: B:492:0x096a  */
    /* JADX WARN: Code duplicated, block: B:493:0x096d  */
    /* JADX WARN: Code duplicated, block: B:496:0x0980  */
    /* JADX WARN: Code duplicated, block: B:498:0x0999  */
    /* JADX WARN: Code duplicated, block: B:500:0x09a1  */
    /* JADX WARN: Code duplicated, block: B:502:0x09b0  */
    /* JADX WARN: Code duplicated, block: B:504:0x09c9  */
    /* JADX WARN: Code duplicated, block: B:506:0x09e5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:507:0x09e7  */
    /* JADX WARN: Code duplicated, block: B:509:0x09eb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:510:0x09ed  */
    /* JADX WARN: Code duplicated, block: B:512:0x09f1  */
    /* JADX WARN: Code duplicated, block: B:514:0x09f5  */
    /* JADX WARN: Code duplicated, block: B:516:0x09fa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:517:0x09fc  */
    /* JADX WARN: Code duplicated, block: B:527:0x0a14  */
    /* JADX WARN: Code duplicated, block: B:528:0x0a2a  */
    /* JADX WARN: Code duplicated, block: B:529:0x0a39  */
    /* JADX WARN: Code duplicated, block: B:537:0x0a51  */
    /* JADX WARN: Code duplicated, block: B:538:0x0a57  */
    /* JADX WARN: Code duplicated, block: B:539:0x0a5d  */
    /* JADX WARN: Code duplicated, block: B:541:0x0a64  */
    /* JADX WARN: Code duplicated, block: B:542:0x0a68  */
    /* JADX WARN: Code duplicated, block: B:543:0x0a72  */
    /* JADX WARN: Code duplicated, block: B:546:0x0a79 A[LOOP:0: B:7:0x000e->B:546:0x0a79, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:553:0x0901 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:560:0x052a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:561:0x0539 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:563:0x05f8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:564:0x05f5 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final boolean a(if2 if2Var) throws InterruptedException, qd2, EOFException {
        boolean z;
        boolean z2;
        char c2;
        sf2 sf2Var;
        uf2 uf2Var;
        int i;
        wf2 wf2Var;
        long j;
        int i2;
        long j2;
        wf2 wf2Var2;
        int i3;
        long j3;
        long j4;
        long j5;
        int i4;
        String str;
        long j6;
        int i5;
        long jB;
        double dLongBitsToDouble;
        String str2;
        Object obj;
        String str3;
        vf2 vf2Var;
        yh2 yh2Var;
        int i6;
        String str4;
        byte b2;
        int i7;
        String str5;
        String str6;
        int iH;
        byte[] bArr;
        List<byte[]> listSingletonList;
        List<byte[]> list;
        String str7;
        List<byte[]> listSingletonList2;
        byte[] bArr2;
        boolean z3;
        int i8;
        int length;
        List<byte[]> listSingletonList3;
        byte[] bArr3;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        byte[] bArr4;
        int i18;
        int i19;
        int i20;
        String str8;
        String str9;
        dk2 dk2Var;
        int i21;
        boolean z4;
        long jM;
        UUID uuid;
        String string;
        int i22;
        StringBuilder sb;
        int i23;
        int i24;
        int i25;
        List list2;
        int i26;
        int i27;
        nd2 nd2Var;
        int i28;
        int i29;
        int i30;
        float f;
        kk2 kk2Var;
        byte[] bArr5;
        int i31;
        int i32;
        int i33;
        wf2 wf2Var3;
        List list3;
        pf2 nf2Var;
        yj2 yj2Var;
        int i34;
        yj2 yj2Var2;
        sf2 sf2Var2 = this;
        wh1.h1(sf2Var2.g != null);
        while (true) {
            if (sf2Var2.f7270b.isEmpty()) {
                z = true;
                z2 = false;
                c2 = 5;
                sf2Var = this;
            } else if (if2Var.f5175c < sf2Var2.f7270b.peek().f7090b) {
                sf2Var = sf2Var2;
                z = true;
                z2 = false;
                c2 = 5;
            } else {
                uf2 uf2Var2 = sf2Var2.g;
                int i35 = sf2Var2.f7270b.pop().f7089a;
                wf2 wf2Var4 = uf2Var2.f7682a;
                Objects.requireNonNull(wf2Var4);
                if (i35 == 160) {
                    if (wf2Var4.D != 2) {
                        return true;
                    }
                    if (!wf2Var4.W) {
                        wf2Var4.L |= 1;
                    }
                    wf2Var4.i(wf2Var4.f8149b.get(wf2Var4.J), wf2Var4.E);
                    wf2Var4.D = 0;
                    return true;
                }
                if (i35 != 174) {
                    if (i35 == 19899) {
                        int i36 = wf2Var4.u;
                        if (i36 != -1) {
                            long j7 = wf2Var4.v;
                            if (j7 != -1) {
                                if (i36 != 475249515) {
                                    return true;
                                }
                                wf2Var4.x = j7;
                                return true;
                            }
                        }
                        throw new qd2("Mandatory element SeekID or SeekPosition not found");
                    }
                    if (i35 == 25152) {
                        vf2 vf2Var2 = wf2Var4.s;
                        if (!vf2Var2.f7925e) {
                            return true;
                        }
                        qf2 qf2Var = vf2Var2.g;
                        if (qf2Var == null) {
                            throw new qd2("Encrypted Track found but ContentEncKeyID was not found");
                        }
                        vf2Var2.i = new ff2(true, new ef2(bd2.f3687b, "video/webm", qf2Var.f6866a));
                        return true;
                    }
                    if (i35 == 28032) {
                        vf2 vf2Var3 = wf2Var4.s;
                        if (!vf2Var3.f7925e || vf2Var3.f == null) {
                            return true;
                        }
                        throw new qd2("Combining encryption and compression is not supported");
                    }
                    if (i35 == 357149030) {
                        if (wf2Var4.p == -9223372036854775807L) {
                            wf2Var4.p = 1000000L;
                        }
                        long j8 = wf2Var4.q;
                        if (j8 == -9223372036854775807L) {
                            return true;
                        }
                        wf2Var4.r = wf2Var4.k(j8);
                        return true;
                    }
                    if (i35 == 374648427) {
                        if (wf2Var4.f8149b.size() == 0) {
                            throw new qd2("No valid tracks were found");
                        }
                        wf2Var4.X.p();
                        return true;
                    }
                    if (i35 != 475249515 || wf2Var4.t) {
                        return true;
                    }
                    yh2 yh2Var2 = wf2Var4.X;
                    if (wf2Var4.o == -1 || wf2Var4.r == -9223372036854775807L || (yj2Var = wf2Var4.A) == null || (i34 = yj2Var.f8567a) == 0 || (yj2Var2 = wf2Var4.B) == null || yj2Var2.f8567a != i34) {
                        wf2Var4.A = null;
                        wf2Var4.B = null;
                        nf2Var = new nf2(wf2Var4.r);
                    } else {
                        int[] iArr = new int[i34];
                        long[] jArr = new long[i34];
                        long[] jArr2 = new long[i34];
                        long[] jArr3 = new long[i34];
                        for (int i37 = 0; i37 < i34; i37++) {
                            jArr3[i37] = wf2Var4.A.b(i37);
                            jArr[i37] = wf2Var4.B.b(i37) + wf2Var4.o;
                        }
                        int i38 = 0;
                        while (true) {
                            int i39 = i34 - 1;
                            if (i38 < i39) {
                                int i40 = i38 + 1;
                                iArr[i38] = (int) (jArr[i40] - jArr[i38]);
                                jArr2[i38] = jArr3[i40] - jArr3[i38];
                                i38 = i40;
                            } else {
                                iArr[i39] = (int) ((wf2Var4.o + wf2Var4.n) - jArr[i39]);
                                jArr2[i39] = wf2Var4.r - jArr3[i39];
                                wf2Var4.A = null;
                                wf2Var4.B = null;
                                nf2Var = new hf2(iArr, jArr, jArr2, jArr3);
                            }
                        }
                    }
                    yh2Var2.q = nf2Var;
                    yh2Var2.n.post(yh2Var2.l);
                    wf2Var4.t = true;
                    return true;
                }
                String str10 = wf2Var4.s.f7921a;
                if ("V_VP8".equals(str10) || "V_VP9".equals(str10) || "V_MPEG2".equals(str10) || "V_MPEG4/ISO/SP".equals(str10) || "V_MPEG4/ISO/ASP".equals(str10) || "V_MPEG4/ISO/AP".equals(str10) || "V_MPEG4/ISO/AVC".equals(str10) || "V_MPEGH/ISO/HEVC".equals(str10) || "V_MS/VFW/FOURCC".equals(str10) || "V_THEORA".equals(str10) || "A_OPUS".equals(str10) || "A_VORBIS".equals(str10) || "A_AAC".equals(str10) || "A_MPEG/L2".equals(str10) || "A_MPEG/L3".equals(str10) || "A_AC3".equals(str10) || "A_EAC3".equals(str10) || "A_TRUEHD".equals(str10) || "A_DTS".equals(str10) || "A_DTS/EXPRESS".equals(str10) || "A_DTS/LOSSLESS".equals(str10) || "A_FLAC".equals(str10) || "A_MS/ACM".equals(str10) || "A_PCM/INT/LIT".equals(str10) || "S_TEXT/UTF8".equals(str10)) {
                    str2 = "S_VOBSUB";
                } else {
                    str2 = "S_VOBSUB";
                    if (!str2.equals(str10)) {
                        obj = "V_MPEG4/ISO/AP";
                        if (!"S_HDMV/PGS".equals(str10)) {
                            str3 = "S_DVBSUB";
                            if (!str3.equals(str10)) {
                                wf2Var3 = wf2Var4;
                            }
                            wf2Var3.s = null;
                            return true;
                        }
                        vf2Var = wf2Var4.s;
                        yh2Var = wf2Var4.X;
                        i6 = vf2Var.f7922b;
                        str4 = vf2Var.f7921a;
                        switch (str4.hashCode()) {
                            case -2095576542:
                                if (str4.equals(obj)) {
                                    b2 = 5;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case -2095575984:
                                if (str4.equals("V_MPEG4/ISO/SP")) {
                                    b2 = 3;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case -1985379776:
                                if (str4.equals("A_MS/ACM")) {
                                    b2 = 22;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case -1784763192:
                                if (str4.equals("A_TRUEHD")) {
                                    b2 = 17;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case -1730367663:
                                if (str4.equals("A_VORBIS")) {
                                    b2 = 10;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case -1482641358:
                                if (str4.equals("A_MPEG/L2")) {
                                    b2 = 13;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case -1482641357:
                                if (str4.equals("A_MPEG/L3")) {
                                    b2 = 14;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case -1373388978:
                                if (str4.equals("V_MS/VFW/FOURCC")) {
                                    b2 = 8;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case -933872740:
                                if (str4.equals(str3)) {
                                    b2 = 27;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case -538363189:
                                if (str4.equals("V_MPEG4/ISO/ASP")) {
                                    b2 = 4;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case -538363109:
                                if (str4.equals("V_MPEG4/ISO/AVC")) {
                                    b2 = 6;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case -425012669:
                                if (str4.equals(str2)) {
                                    b2 = 25;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case -356037306:
                                if (str4.equals("A_DTS/LOSSLESS")) {
                                    b2 = 20;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case 62923557:
                                if (str4.equals("A_AAC")) {
                                    b2 = 12;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case 62923603:
                                if (str4.equals("A_AC3")) {
                                    b2 = 15;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case 62927045:
                                if (str4.equals("A_DTS")) {
                                    b2 = 18;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case 82338133:
                                if (str4.equals("V_VP8")) {
                                    b2 = 0;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case 82338134:
                                if (str4.equals("V_VP9")) {
                                    b2 = 1;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case 99146302:
                                if (str4.equals("S_HDMV/PGS")) {
                                    b2 = 26;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case 444813526:
                                if (str4.equals("V_THEORA")) {
                                    b2 = 9;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case 542569478:
                                if (str4.equals("A_DTS/EXPRESS")) {
                                    b2 = 19;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case 725957860:
                                if (str4.equals("A_PCM/INT/LIT")) {
                                    b2 = 23;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case 855502857:
                                if (str4.equals("V_MPEGH/ISO/HEVC")) {
                                    b2 = 7;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case 1422270023:
                                if (str4.equals("S_TEXT/UTF8")) {
                                    b2 = 24;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case 1809237540:
                                if (str4.equals("V_MPEG2")) {
                                    b2 = 2;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case 1950749482:
                                if (str4.equals("A_EAC3")) {
                                    b2 = 16;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case 1950789798:
                                if (str4.equals("A_FLAC")) {
                                    b2 = 21;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            case 1951062397:
                                if (str4.equals("A_OPUS")) {
                                    b2 = 11;
                                } else {
                                    b2 = -1;
                                }
                                break;
                            default:
                                b2 = -1;
                                break;
                        }
                        i7 = 4096;
                        str5 = "video/x-unknown";
                        switch (b2) {
                            case 0:
                                str5 = "video/x-vnd.on2.vp8";
                                str6 = str5;
                                iH = -1;
                                i23 = iH;
                                str9 = str6;
                                i7 = -1;
                                i24 = i7;
                                i25 = i23;
                                list2 = null;
                                boolean z5 = vf2Var.M;
                                if (true != vf2Var.L) {
                                    i26 = 0;
                                } else {
                                    i26 = 2;
                                }
                                i27 = (z5 ? 1 : 0) | i26;
                                if (wh1.e0(str9)) {
                                    nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                                    i28 = 1;
                                } else if (wh1.A0(str9)) {
                                    if (vf2Var.n == 0) {
                                        i32 = vf2Var.l;
                                        i29 = -1;
                                        if (i32 == -1) {
                                            i32 = vf2Var.j;
                                        }
                                        vf2Var.l = i32;
                                        i33 = vf2Var.m;
                                        if (i33 == -1) {
                                            i33 = vf2Var.k;
                                        }
                                        vf2Var.m = i33;
                                    } else {
                                        i29 = -1;
                                    }
                                    i30 = vf2Var.l;
                                    if (i30 != i29 || (i31 = vf2Var.m) == i29) {
                                        f = -1.0f;
                                    } else {
                                        f = (vf2Var.k * i30) / (vf2Var.j * i31);
                                    }
                                    if (vf2Var.q) {
                                        if (vf2Var.w != -1.0f || vf2Var.x == -1.0f || vf2Var.y == -1.0f || vf2Var.z == -1.0f || vf2Var.A == -1.0f || vf2Var.B == -1.0f || vf2Var.C == -1.0f || vf2Var.D == -1.0f || vf2Var.E == -1.0f || vf2Var.F == -1.0f) {
                                            bArr5 = null;
                                        } else {
                                            bArr5 = new byte[25];
                                            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr5);
                                            byteBufferWrap.put((byte) 0);
                                            byteBufferWrap.putShort((short) ((vf2Var.w * 50000.0f) + 0.5f));
                                            byteBufferWrap.putShort((short) ((vf2Var.x * 50000.0f) + 0.5f));
                                            byteBufferWrap.putShort((short) ((vf2Var.y * 50000.0f) + 0.5f));
                                            byteBufferWrap.putShort((short) ((vf2Var.z * 50000.0f) + 0.5f));
                                            byteBufferWrap.putShort((short) ((vf2Var.A * 50000.0f) + 0.5f));
                                            byteBufferWrap.putShort((short) ((vf2Var.B * 50000.0f) + 0.5f));
                                            byteBufferWrap.putShort((short) ((vf2Var.C * 50000.0f) + 0.5f));
                                            byteBufferWrap.putShort((short) ((vf2Var.D * 50000.0f) + 0.5f));
                                            byteBufferWrap.putShort((short) (vf2Var.E + 0.5f));
                                            byteBufferWrap.putShort((short) (vf2Var.F + 0.5f));
                                            byteBufferWrap.putShort((short) vf2Var.u);
                                            byteBufferWrap.putShort((short) vf2Var.v);
                                        }
                                        kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                    } else {
                                        kk2Var = null;
                                    }
                                    nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                    i28 = 2;
                                } else {
                                    if ("application/x-subrip".equals(str9)) {
                                        nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                    } else {
                                        if ("application/vobsub".equals(str9) && !"application/pgs".equals(str9) && !"application/dvbsubs".equals(str9)) {
                                            throw new qd2("Unexpected MIME type.");
                                        }
                                        nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                    }
                                    i28 = 3;
                                }
                                ni2 ni2VarO = yh2Var.o(vf2Var.f7922b, i28);
                                vf2Var.O = ni2VarO;
                                ni2VarO.a(nd2Var);
                                wf2Var3 = wf2Var4;
                                SparseArray<vf2> sparseArray = wf2Var3.f8149b;
                                vf2 vf2Var4 = wf2Var3.s;
                                sparseArray.put(vf2Var4.f7922b, vf2Var4);
                                wf2Var3.s = null;
                                return true;
                            case 1:
                                str5 = "video/x-vnd.on2.vp9";
                                str6 = str5;
                                iH = -1;
                                i23 = iH;
                                str9 = str6;
                                i7 = -1;
                                i24 = i7;
                                i25 = i23;
                                list2 = null;
                                boolean z6 = vf2Var.M;
                                if (true != vf2Var.L) {
                                    i26 = 0;
                                } else {
                                    i26 = 2;
                                }
                                i27 = (z6 ? 1 : 0) | i26;
                                if (wh1.e0(str9)) {
                                    if (wh1.A0(str9)) {
                                        if (vf2Var.n == 0) {
                                            i32 = vf2Var.l;
                                            i29 = -1;
                                            if (i32 == -1) {
                                                i32 = vf2Var.j;
                                            }
                                            vf2Var.l = i32;
                                            i33 = vf2Var.m;
                                            if (i33 == -1) {
                                                i33 = vf2Var.k;
                                            }
                                            vf2Var.m = i33;
                                        } else {
                                            i29 = -1;
                                        }
                                        i30 = vf2Var.l;
                                        if (i30 != i29) {
                                            f = -1.0f;
                                        } else {
                                            f = -1.0f;
                                        }
                                        if (vf2Var.q) {
                                            if (vf2Var.w != -1.0f) {
                                                bArr5 = null;
                                            } else {
                                                bArr5 = null;
                                            }
                                            kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                        } else {
                                            kk2Var = null;
                                        }
                                        nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                        i28 = 2;
                                    } else {
                                        if ("application/x-subrip".equals(str9)) {
                                            nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                        } else {
                                            if ("application/vobsub".equals(str9)) {
                                            }
                                            nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                        }
                                        i28 = 3;
                                    }
                                    break;
                                } else {
                                    nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                                    i28 = 1;
                                }
                                ni2 ni2VarO2 = yh2Var.o(vf2Var.f7922b, i28);
                                vf2Var.O = ni2VarO2;
                                ni2VarO2.a(nd2Var);
                                wf2Var3 = wf2Var4;
                                SparseArray<vf2> sparseArray2 = wf2Var3.f8149b;
                                vf2 vf2Var5 = wf2Var3.s;
                                sparseArray2.put(vf2Var5.f7922b, vf2Var5);
                                wf2Var3.s = null;
                                return true;
                            case 2:
                                str5 = "video/mpeg2";
                                str6 = str5;
                                iH = -1;
                                i23 = iH;
                                str9 = str6;
                                i7 = -1;
                                i24 = i7;
                                i25 = i23;
                                list2 = null;
                                boolean z7 = vf2Var.M;
                                if (true != vf2Var.L) {
                                    i26 = 0;
                                } else {
                                    i26 = 2;
                                }
                                i27 = (z7 ? 1 : 0) | i26;
                                if (wh1.e0(str9)) {
                                    if (wh1.A0(str9)) {
                                        if (vf2Var.n == 0) {
                                            i32 = vf2Var.l;
                                            i29 = -1;
                                            if (i32 == -1) {
                                                i32 = vf2Var.j;
                                            }
                                            vf2Var.l = i32;
                                            i33 = vf2Var.m;
                                            if (i33 == -1) {
                                                i33 = vf2Var.k;
                                            }
                                            vf2Var.m = i33;
                                        } else {
                                            i29 = -1;
                                        }
                                        i30 = vf2Var.l;
                                        if (i30 != i29) {
                                            f = -1.0f;
                                        } else {
                                            f = -1.0f;
                                        }
                                        if (vf2Var.q) {
                                            if (vf2Var.w != -1.0f) {
                                                bArr5 = null;
                                            } else {
                                                bArr5 = null;
                                            }
                                            kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                        } else {
                                            kk2Var = null;
                                        }
                                        nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                        i28 = 2;
                                    } else {
                                        if ("application/x-subrip".equals(str9)) {
                                            nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                        } else {
                                            if ("application/vobsub".equals(str9)) {
                                            }
                                            nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                        }
                                        i28 = 3;
                                    }
                                    break;
                                } else {
                                    nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                                    i28 = 1;
                                }
                                ni2 ni2VarO3 = yh2Var.o(vf2Var.f7922b, i28);
                                vf2Var.O = ni2VarO3;
                                ni2VarO3.a(nd2Var);
                                wf2Var3 = wf2Var4;
                                SparseArray<vf2> sparseArray3 = wf2Var3.f8149b;
                                vf2 vf2Var6 = wf2Var3.s;
                                sparseArray3.put(vf2Var6.f7922b, vf2Var6);
                                wf2Var3.s = null;
                                return true;
                            case 3:
                            case 4:
                            case 5:
                                bArr = vf2Var.h;
                                if (bArr == null) {
                                    listSingletonList = null;
                                } else {
                                    listSingletonList = Collections.singletonList(bArr);
                                }
                                str5 = "video/mp4v-es";
                                listSingletonList2 = listSingletonList;
                                str8 = str5;
                                i20 = -1;
                                list3 = listSingletonList2;
                                list2 = list3;
                                i24 = i20;
                                str9 = str8;
                                i25 = -1;
                                boolean z8 = vf2Var.M;
                                if (true != vf2Var.L) {
                                    i26 = 0;
                                } else {
                                    i26 = 2;
                                }
                                i27 = (z8 ? 1 : 0) | i26;
                                if (wh1.e0(str9)) {
                                    if (wh1.A0(str9)) {
                                        if (vf2Var.n == 0) {
                                            i32 = vf2Var.l;
                                            i29 = -1;
                                            if (i32 == -1) {
                                                i32 = vf2Var.j;
                                            }
                                            vf2Var.l = i32;
                                            i33 = vf2Var.m;
                                            if (i33 == -1) {
                                                i33 = vf2Var.k;
                                            }
                                            vf2Var.m = i33;
                                        } else {
                                            i29 = -1;
                                        }
                                        i30 = vf2Var.l;
                                        if (i30 != i29) {
                                            f = -1.0f;
                                        } else {
                                            f = -1.0f;
                                        }
                                        if (vf2Var.q) {
                                            if (vf2Var.w != -1.0f) {
                                                bArr5 = null;
                                            } else {
                                                bArr5 = null;
                                            }
                                            kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                        } else {
                                            kk2Var = null;
                                        }
                                        nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                        i28 = 2;
                                    } else {
                                        if ("application/x-subrip".equals(str9)) {
                                            nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                        } else {
                                            if ("application/vobsub".equals(str9)) {
                                            }
                                            nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                        }
                                        i28 = 3;
                                    }
                                    break;
                                } else {
                                    nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                                    i28 = 1;
                                }
                                ni2 ni2VarO4 = yh2Var.o(vf2Var.f7922b, i28);
                                vf2Var.O = ni2VarO4;
                                ni2VarO4.a(nd2Var);
                                wf2Var3 = wf2Var4;
                                SparseArray<vf2> sparseArray4 = wf2Var3.f8149b;
                                vf2 vf2Var7 = wf2Var3.s;
                                sparseArray4.put(vf2Var7.f7922b, vf2Var7);
                                wf2Var3.s = null;
                                return true;
                            case 6:
                                ik2 ik2VarA = ik2.a(new dk2(vf2Var.h));
                                list = ik2VarA.f5215a;
                                vf2Var.P = ik2VarA.f5216b;
                                str7 = "video/avc";
                                str5 = str7;
                                listSingletonList2 = list;
                                str8 = str5;
                                i20 = -1;
                                list3 = listSingletonList2;
                                list2 = list3;
                                i24 = i20;
                                str9 = str8;
                                i25 = -1;
                                boolean z9 = vf2Var.M;
                                if (true != vf2Var.L) {
                                    i26 = 0;
                                } else {
                                    i26 = 2;
                                }
                                i27 = (z9 ? 1 : 0) | i26;
                                if (wh1.e0(str9)) {
                                    if (wh1.A0(str9)) {
                                        if (vf2Var.n == 0) {
                                            i32 = vf2Var.l;
                                            i29 = -1;
                                            if (i32 == -1) {
                                                i32 = vf2Var.j;
                                            }
                                            vf2Var.l = i32;
                                            i33 = vf2Var.m;
                                            if (i33 == -1) {
                                                i33 = vf2Var.k;
                                            }
                                            vf2Var.m = i33;
                                        } else {
                                            i29 = -1;
                                        }
                                        i30 = vf2Var.l;
                                        if (i30 != i29) {
                                            f = -1.0f;
                                        } else {
                                            f = -1.0f;
                                        }
                                        if (vf2Var.q) {
                                            if (vf2Var.w != -1.0f) {
                                                bArr5 = null;
                                            } else {
                                                bArr5 = null;
                                            }
                                            kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                        } else {
                                            kk2Var = null;
                                        }
                                        nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                        i28 = 2;
                                    } else {
                                        if ("application/x-subrip".equals(str9)) {
                                            nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                        } else {
                                            if ("application/vobsub".equals(str9)) {
                                            }
                                            nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                        }
                                        i28 = 3;
                                    }
                                    break;
                                } else {
                                    nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                                    i28 = 1;
                                }
                                ni2 ni2VarO5 = yh2Var.o(vf2Var.f7922b, i28);
                                vf2Var.O = ni2VarO5;
                                ni2VarO5.a(nd2Var);
                                wf2Var3 = wf2Var4;
                                SparseArray<vf2> sparseArray5 = wf2Var3.f8149b;
                                vf2 vf2Var8 = wf2Var3.s;
                                sparseArray5.put(vf2Var8.f7922b, vf2Var8);
                                wf2Var3.s = null;
                                return true;
                            case 7:
                                nk2 nk2VarA = nk2.a(new dk2(vf2Var.h));
                                list = nk2VarA.f6296a;
                                vf2Var.P = nk2VarA.f6297b;
                                str7 = "video/hevc";
                                str5 = str7;
                                listSingletonList2 = list;
                                str8 = str5;
                                i20 = -1;
                                list3 = listSingletonList2;
                                list2 = list3;
                                i24 = i20;
                                str9 = str8;
                                i25 = -1;
                                boolean z10 = vf2Var.M;
                                if (true != vf2Var.L) {
                                    i26 = 0;
                                } else {
                                    i26 = 2;
                                }
                                i27 = (z10 ? 1 : 0) | i26;
                                if (wh1.e0(str9)) {
                                    if (wh1.A0(str9)) {
                                        if (vf2Var.n == 0) {
                                            i32 = vf2Var.l;
                                            i29 = -1;
                                            if (i32 == -1) {
                                                i32 = vf2Var.j;
                                            }
                                            vf2Var.l = i32;
                                            i33 = vf2Var.m;
                                            if (i33 == -1) {
                                                i33 = vf2Var.k;
                                            }
                                            vf2Var.m = i33;
                                        } else {
                                            i29 = -1;
                                        }
                                        i30 = vf2Var.l;
                                        if (i30 != i29) {
                                            f = -1.0f;
                                        } else {
                                            f = -1.0f;
                                        }
                                        if (vf2Var.q) {
                                            if (vf2Var.w != -1.0f) {
                                                bArr5 = null;
                                            } else {
                                                bArr5 = null;
                                            }
                                            kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                        } else {
                                            kk2Var = null;
                                        }
                                        nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                        i28 = 2;
                                    } else {
                                        if ("application/x-subrip".equals(str9)) {
                                            nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                        } else {
                                            if ("application/vobsub".equals(str9)) {
                                            }
                                            nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                        }
                                        i28 = 3;
                                    }
                                    break;
                                } else {
                                    nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                                    i28 = 1;
                                }
                                ni2 ni2VarO6 = yh2Var.o(vf2Var.f7922b, i28);
                                vf2Var.O = ni2VarO6;
                                ni2VarO6.a(nd2Var);
                                wf2Var3 = wf2Var4;
                                SparseArray<vf2> sparseArray6 = wf2Var3.f8149b;
                                vf2 vf2Var9 = wf2Var3.s;
                                sparseArray6.put(vf2Var9.f7922b, vf2Var9);
                                wf2Var3.s = null;
                                return true;
                            case 8:
                                bArr2 = vf2Var.h;
                                if (16 <= bArr2.length) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                try {
                                    wh1.Y(z3);
                                    if ((((((long) bArr2[18]) & 255) << 16) | (((long) bArr2[16]) & 255) | ((((long) bArr2[17]) & 255) << 8) | ((((long) bArr2[19]) & 255) << 24)) != 826496599) {
                                        listSingletonList3 = null;
                                    } else {
                                        i8 = 40;
                                        while (true) {
                                            length = bArr2.length;
                                            if (i8 >= length - 4) {
                                                throw new qd2("Failed to find FourCC VC1 initialization data");
                                            }
                                            if (bArr2[i8] != 0 && bArr2[i8 + 1] == 0 && bArr2[i8 + 2] == 1 && bArr2[i8 + 3] == 15) {
                                                listSingletonList3 = Collections.singletonList(Arrays.copyOfRange(bArr2, i8, length));
                                            } else {
                                                i8++;
                                            }
                                        }
                                    }
                                    if (listSingletonList3 != null) {
                                        str5 = "video/wvc1";
                                        listSingletonList2 = listSingletonList3;
                                    } else {
                                        Log.w("MatroskaExtractor", "Unsupported FourCC. Setting mimeType to video/x-unknown");
                                        listSingletonList2 = listSingletonList3;
                                    }
                                    str8 = str5;
                                    i20 = -1;
                                    list3 = listSingletonList2;
                                    list2 = list3;
                                    i24 = i20;
                                    str9 = str8;
                                    i25 = -1;
                                    boolean z11 = vf2Var.M;
                                    if (true != vf2Var.L) {
                                        i26 = 0;
                                    } else {
                                        i26 = 2;
                                    }
                                    i27 = (z11 ? 1 : 0) | i26;
                                    if (wh1.e0(str9)) {
                                        if (wh1.A0(str9)) {
                                            if (vf2Var.n == 0) {
                                                i32 = vf2Var.l;
                                                i29 = -1;
                                                if (i32 == -1) {
                                                    i32 = vf2Var.j;
                                                }
                                                vf2Var.l = i32;
                                                i33 = vf2Var.m;
                                                if (i33 == -1) {
                                                    i33 = vf2Var.k;
                                                }
                                                vf2Var.m = i33;
                                            } else {
                                                i29 = -1;
                                            }
                                            i30 = vf2Var.l;
                                            if (i30 != i29) {
                                                f = -1.0f;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (vf2Var.q) {
                                                if (vf2Var.w != -1.0f) {
                                                    bArr5 = null;
                                                } else {
                                                    bArr5 = null;
                                                }
                                                kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                            } else {
                                                kk2Var = null;
                                            }
                                            nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                            i28 = 2;
                                        } else {
                                            if ("application/x-subrip".equals(str9)) {
                                                nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                            } else {
                                                if ("application/vobsub".equals(str9)) {
                                                }
                                                nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                            }
                                            i28 = 3;
                                        }
                                        break;
                                    } else {
                                        nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                                        i28 = 1;
                                    }
                                    ni2 ni2VarO7 = yh2Var.o(vf2Var.f7922b, i28);
                                    vf2Var.O = ni2VarO7;
                                    ni2VarO7.a(nd2Var);
                                    wf2Var3 = wf2Var4;
                                    SparseArray<vf2> sparseArray7 = wf2Var3.f8149b;
                                    vf2 vf2Var10 = wf2Var3.s;
                                    sparseArray7.put(vf2Var10.f7922b, vf2Var10);
                                    wf2Var3.s = null;
                                    return true;
                                } catch (ArrayIndexOutOfBoundsException unused) {
                                    throw new qd2("Error parsing FourCC VC1 codec private");
                                }
                            case 9:
                                str6 = str5;
                                iH = -1;
                                i23 = iH;
                                str9 = str6;
                                i7 = -1;
                                i24 = i7;
                                i25 = i23;
                                list2 = null;
                                boolean z12 = vf2Var.M;
                                if (true != vf2Var.L) {
                                    i26 = 0;
                                } else {
                                    i26 = 2;
                                }
                                i27 = (z12 ? 1 : 0) | i26;
                                if (wh1.e0(str9)) {
                                    if (wh1.A0(str9)) {
                                        if (vf2Var.n == 0) {
                                            i32 = vf2Var.l;
                                            i29 = -1;
                                            if (i32 == -1) {
                                                i32 = vf2Var.j;
                                            }
                                            vf2Var.l = i32;
                                            i33 = vf2Var.m;
                                            if (i33 == -1) {
                                                i33 = vf2Var.k;
                                            }
                                            vf2Var.m = i33;
                                        } else {
                                            i29 = -1;
                                        }
                                        i30 = vf2Var.l;
                                        if (i30 != i29) {
                                            f = -1.0f;
                                        } else {
                                            f = -1.0f;
                                        }
                                        if (vf2Var.q) {
                                            if (vf2Var.w != -1.0f) {
                                                bArr5 = null;
                                            } else {
                                                bArr5 = null;
                                            }
                                            kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                        } else {
                                            kk2Var = null;
                                        }
                                        nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                        i28 = 2;
                                    } else {
                                        if ("application/x-subrip".equals(str9)) {
                                            nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                        } else {
                                            if ("application/vobsub".equals(str9)) {
                                            }
                                            nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                        }
                                        i28 = 3;
                                    }
                                    break;
                                } else {
                                    nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                                    i28 = 1;
                                }
                                ni2 ni2VarO8 = yh2Var.o(vf2Var.f7922b, i28);
                                vf2Var.O = ni2VarO8;
                                ni2VarO8.a(nd2Var);
                                wf2Var3 = wf2Var4;
                                SparseArray<vf2> sparseArray8 = wf2Var3.f8149b;
                                vf2 vf2Var11 = wf2Var3.s;
                                sparseArray8.put(vf2Var11.f7922b, vf2Var11);
                                wf2Var3.s = null;
                                return true;
                            case 10:
                                bArr3 = vf2Var.h;
                                try {
                                    if (bArr3[0] != 2) {
                                        throw new qd2("Error parsing vorbis codec private");
                                    }
                                    i9 = 0;
                                    i10 = 1;
                                    while (true) {
                                        i11 = bArr3[i10];
                                        if (i11 == -1) {
                                            i9 += 255;
                                            i10++;
                                        } else {
                                            i12 = i9 + i11;
                                            i13 = i10 + 1;
                                            i14 = 0;
                                            while (true) {
                                                i15 = bArr3[i13];
                                                if (i15 != -1) {
                                                    i16 = i13 + 1;
                                                    i17 = i14 + i15;
                                                    if (bArr3[i16] != 1) {
                                                        throw new qd2("Error parsing vorbis codec private");
                                                    }
                                                    bArr4 = new byte[i12];
                                                    System.arraycopy(bArr3, i16, bArr4, 0, i12);
                                                    i18 = i16 + i12;
                                                    if (bArr3[i18] != 3) {
                                                        throw new qd2("Error parsing vorbis codec private");
                                                    }
                                                    i19 = i18 + i17;
                                                    if (bArr3[i19] != 5) {
                                                        throw new qd2("Error parsing vorbis codec private");
                                                    }
                                                    int length2 = bArr3.length - i19;
                                                    byte[] bArr6 = new byte[length2];
                                                    System.arraycopy(bArr3, i19, bArr6, 0, length2);
                                                    ArrayList arrayList = new ArrayList(2);
                                                    arrayList.add(bArr4);
                                                    arrayList.add(bArr6);
                                                    i20 = 8192;
                                                    str8 = "audio/vorbis";
                                                    list3 = arrayList;
                                                    list2 = list3;
                                                    i24 = i20;
                                                    str9 = str8;
                                                    i25 = -1;
                                                    boolean z13 = vf2Var.M;
                                                    if (true != vf2Var.L) {
                                                        i26 = 0;
                                                    } else {
                                                        i26 = 2;
                                                    }
                                                    i27 = (z13 ? 1 : 0) | i26;
                                                    if (wh1.e0(str9)) {
                                                        if (wh1.A0(str9)) {
                                                            if (vf2Var.n == 0) {
                                                                i32 = vf2Var.l;
                                                                i29 = -1;
                                                                if (i32 == -1) {
                                                                    i32 = vf2Var.j;
                                                                }
                                                                vf2Var.l = i32;
                                                                i33 = vf2Var.m;
                                                                if (i33 == -1) {
                                                                    i33 = vf2Var.k;
                                                                }
                                                                vf2Var.m = i33;
                                                            } else {
                                                                i29 = -1;
                                                            }
                                                            i30 = vf2Var.l;
                                                            if (i30 != i29) {
                                                                f = -1.0f;
                                                            } else {
                                                                f = -1.0f;
                                                            }
                                                            if (vf2Var.q) {
                                                                if (vf2Var.w != -1.0f) {
                                                                    bArr5 = null;
                                                                } else {
                                                                    bArr5 = null;
                                                                }
                                                                kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                                            } else {
                                                                kk2Var = null;
                                                            }
                                                            nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                                            i28 = 2;
                                                        } else {
                                                            if ("application/x-subrip".equals(str9)) {
                                                                nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                                            } else {
                                                                if ("application/vobsub".equals(str9)) {
                                                                }
                                                                nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                                            }
                                                            i28 = 3;
                                                        }
                                                        break;
                                                    } else {
                                                        nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                                                        i28 = 1;
                                                    }
                                                    ni2 ni2VarO9 = yh2Var.o(vf2Var.f7922b, i28);
                                                    vf2Var.O = ni2VarO9;
                                                    ni2VarO9.a(nd2Var);
                                                    wf2Var3 = wf2Var4;
                                                    SparseArray<vf2> sparseArray9 = wf2Var3.f8149b;
                                                    vf2 vf2Var12 = wf2Var3.s;
                                                    sparseArray9.put(vf2Var12.f7922b, vf2Var12);
                                                    wf2Var3.s = null;
                                                    return true;
                                                }
                                                i14 += 255;
                                                i13++;
                                            }
                                        }
                                    }
                                } catch (ArrayIndexOutOfBoundsException unused2) {
                                    throw new qd2("Error parsing vorbis codec private");
                                }
                                break;
                            case 11:
                                ArrayList arrayList2 = new ArrayList(3);
                                arrayList2.add(vf2Var.h);
                                arrayList2.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(vf2Var.J).array());
                                arrayList2.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(vf2Var.K).array());
                                i20 = 5760;
                                str8 = "audio/opus";
                                list3 = arrayList2;
                                list2 = list3;
                                i24 = i20;
                                str9 = str8;
                                i25 = -1;
                                boolean z14 = vf2Var.M;
                                if (true != vf2Var.L) {
                                    i26 = 0;
                                } else {
                                    i26 = 2;
                                }
                                i27 = (z14 ? 1 : 0) | i26;
                                if (wh1.e0(str9)) {
                                    if (wh1.A0(str9)) {
                                        if (vf2Var.n == 0) {
                                            i32 = vf2Var.l;
                                            i29 = -1;
                                            if (i32 == -1) {
                                                i32 = vf2Var.j;
                                            }
                                            vf2Var.l = i32;
                                            i33 = vf2Var.m;
                                            if (i33 == -1) {
                                                i33 = vf2Var.k;
                                            }
                                            vf2Var.m = i33;
                                        } else {
                                            i29 = -1;
                                        }
                                        i30 = vf2Var.l;
                                        if (i30 != i29) {
                                            f = -1.0f;
                                        } else {
                                            f = -1.0f;
                                        }
                                        if (vf2Var.q) {
                                            if (vf2Var.w != -1.0f) {
                                                bArr5 = null;
                                            } else {
                                                bArr5 = null;
                                            }
                                            kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                        } else {
                                            kk2Var = null;
                                        }
                                        nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                        i28 = 2;
                                    } else {
                                        if ("application/x-subrip".equals(str9)) {
                                            nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                        } else {
                                            if ("application/vobsub".equals(str9)) {
                                            }
                                            nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                        }
                                        i28 = 3;
                                    }
                                    break;
                                } else {
                                    nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                                    i28 = 1;
                                }
                                ni2 ni2VarO10 = yh2Var.o(vf2Var.f7922b, i28);
                                vf2Var.O = ni2VarO10;
                                ni2VarO10.a(nd2Var);
                                wf2Var3 = wf2Var4;
                                SparseArray<vf2> sparseArray10 = wf2Var3.f8149b;
                                vf2 vf2Var13 = wf2Var3.s;
                                sparseArray10.put(vf2Var13.f7922b, vf2Var13);
                                wf2Var3.s = null;
                                return true;
                            case 12:
                                str5 = "audio/mp4a-latm";
                                listSingletonList2 = Collections.singletonList(vf2Var.h);
                                str8 = str5;
                                i20 = -1;
                                list3 = listSingletonList2;
                                list2 = list3;
                                i24 = i20;
                                str9 = str8;
                                i25 = -1;
                                boolean z15 = vf2Var.M;
                                if (true != vf2Var.L) {
                                    i26 = 0;
                                } else {
                                    i26 = 2;
                                }
                                i27 = (z15 ? 1 : 0) | i26;
                                if (wh1.e0(str9)) {
                                    if (wh1.A0(str9)) {
                                        if (vf2Var.n == 0) {
                                            i32 = vf2Var.l;
                                            i29 = -1;
                                            if (i32 == -1) {
                                                i32 = vf2Var.j;
                                            }
                                            vf2Var.l = i32;
                                            i33 = vf2Var.m;
                                            if (i33 == -1) {
                                                i33 = vf2Var.k;
                                            }
                                            vf2Var.m = i33;
                                        } else {
                                            i29 = -1;
                                        }
                                        i30 = vf2Var.l;
                                        if (i30 != i29) {
                                            f = -1.0f;
                                        } else {
                                            f = -1.0f;
                                        }
                                        if (vf2Var.q) {
                                            if (vf2Var.w != -1.0f) {
                                                bArr5 = null;
                                            } else {
                                                bArr5 = null;
                                            }
                                            kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                        } else {
                                            kk2Var = null;
                                        }
                                        nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                        i28 = 2;
                                    } else {
                                        if ("application/x-subrip".equals(str9)) {
                                            nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                        } else {
                                            if ("application/vobsub".equals(str9)) {
                                            }
                                            nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                        }
                                        i28 = 3;
                                    }
                                    break;
                                } else {
                                    nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                                    i28 = 1;
                                }
                                ni2 ni2VarO11 = yh2Var.o(vf2Var.f7922b, i28);
                                vf2Var.O = ni2VarO11;
                                ni2VarO11.a(nd2Var);
                                wf2Var3 = wf2Var4;
                                SparseArray<vf2> sparseArray11 = wf2Var3.f8149b;
                                vf2 vf2Var14 = wf2Var3.s;
                                sparseArray11.put(vf2Var14.f7922b, vf2Var14);
                                wf2Var3.s = null;
                                return true;
                            case 13:
                                str9 = "audio/mpeg-L2";
                                i23 = -1;
                                i24 = i7;
                                i25 = i23;
                                list2 = null;
                                boolean z16 = vf2Var.M;
                                if (true != vf2Var.L) {
                                    i26 = 0;
                                } else {
                                    i26 = 2;
                                }
                                i27 = (z16 ? 1 : 0) | i26;
                                if (wh1.e0(str9)) {
                                    if (wh1.A0(str9)) {
                                        if (vf2Var.n == 0) {
                                            i32 = vf2Var.l;
                                            i29 = -1;
                                            if (i32 == -1) {
                                                i32 = vf2Var.j;
                                            }
                                            vf2Var.l = i32;
                                            i33 = vf2Var.m;
                                            if (i33 == -1) {
                                                i33 = vf2Var.k;
                                            }
                                            vf2Var.m = i33;
                                        } else {
                                            i29 = -1;
                                        }
                                        i30 = vf2Var.l;
                                        if (i30 != i29) {
                                            f = -1.0f;
                                        } else {
                                            f = -1.0f;
                                        }
                                        if (vf2Var.q) {
                                            if (vf2Var.w != -1.0f) {
                                                bArr5 = null;
                                            } else {
                                                bArr5 = null;
                                            }
                                            kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                        } else {
                                            kk2Var = null;
                                        }
                                        nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                        i28 = 2;
                                    } else {
                                        if ("application/x-subrip".equals(str9)) {
                                            nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                        } else {
                                            if ("application/vobsub".equals(str9)) {
                                            }
                                            nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                        }
                                        i28 = 3;
                                    }
                                    break;
                                } else {
                                    nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                                    i28 = 1;
                                }
                                ni2 ni2VarO12 = yh2Var.o(vf2Var.f7922b, i28);
                                vf2Var.O = ni2VarO12;
                                ni2VarO12.a(nd2Var);
                                wf2Var3 = wf2Var4;
                                SparseArray<vf2> sparseArray12 = wf2Var3.f8149b;
                                vf2 vf2Var15 = wf2Var3.s;
                                sparseArray12.put(vf2Var15.f7922b, vf2Var15);
                                wf2Var3.s = null;
                                return true;
                            case 14:
                                str9 = "audio/mpeg";
                                i23 = -1;
                                i24 = i7;
                                i25 = i23;
                                list2 = null;
                                boolean z17 = vf2Var.M;
                                if (true != vf2Var.L) {
                                    i26 = 0;
                                } else {
                                    i26 = 2;
                                }
                                i27 = (z17 ? 1 : 0) | i26;
                                if (wh1.e0(str9)) {
                                    if (wh1.A0(str9)) {
                                        if (vf2Var.n == 0) {
                                            i32 = vf2Var.l;
                                            i29 = -1;
                                            if (i32 == -1) {
                                                i32 = vf2Var.j;
                                            }
                                            vf2Var.l = i32;
                                            i33 = vf2Var.m;
                                            if (i33 == -1) {
                                                i33 = vf2Var.k;
                                            }
                                            vf2Var.m = i33;
                                        } else {
                                            i29 = -1;
                                        }
                                        i30 = vf2Var.l;
                                        if (i30 != i29) {
                                            f = -1.0f;
                                        } else {
                                            f = -1.0f;
                                        }
                                        if (vf2Var.q) {
                                            if (vf2Var.w != -1.0f) {
                                                bArr5 = null;
                                            } else {
                                                bArr5 = null;
                                            }
                                            kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                        } else {
                                            kk2Var = null;
                                        }
                                        nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                        i28 = 2;
                                    } else {
                                        if ("application/x-subrip".equals(str9)) {
                                            nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                        } else {
                                            if ("application/vobsub".equals(str9)) {
                                            }
                                            nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                        }
                                        i28 = 3;
                                    }
                                    break;
                                } else {
                                    nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                                    i28 = 1;
                                }
                                ni2 ni2VarO13 = yh2Var.o(vf2Var.f7922b, i28);
                                vf2Var.O = ni2VarO13;
                                ni2VarO13.a(nd2Var);
                                wf2Var3 = wf2Var4;
                                SparseArray<vf2> sparseArray13 = wf2Var3.f8149b;
                                vf2 vf2Var16 = wf2Var3.s;
                                sparseArray13.put(vf2Var16.f7922b, vf2Var16);
                                wf2Var3.s = null;
                                return true;
                            case 15:
                                str5 = "audio/ac3";
                                str6 = str5;
                                iH = -1;
                                i23 = iH;
                                str9 = str6;
                                i7 = -1;
                                i24 = i7;
                                i25 = i23;
                                list2 = null;
                                boolean z18 = vf2Var.M;
                                if (true != vf2Var.L) {
                                    i26 = 0;
                                } else {
                                    i26 = 2;
                                }
                                i27 = (z18 ? 1 : 0) | i26;
                                if (wh1.e0(str9)) {
                                    if (wh1.A0(str9)) {
                                        if (vf2Var.n == 0) {
                                            i32 = vf2Var.l;
                                            i29 = -1;
                                            if (i32 == -1) {
                                                i32 = vf2Var.j;
                                            }
                                            vf2Var.l = i32;
                                            i33 = vf2Var.m;
                                            if (i33 == -1) {
                                                i33 = vf2Var.k;
                                            }
                                            vf2Var.m = i33;
                                        } else {
                                            i29 = -1;
                                        }
                                        i30 = vf2Var.l;
                                        if (i30 != i29) {
                                            f = -1.0f;
                                        } else {
                                            f = -1.0f;
                                        }
                                        if (vf2Var.q) {
                                            if (vf2Var.w != -1.0f) {
                                                bArr5 = null;
                                            } else {
                                                bArr5 = null;
                                            }
                                            kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                        } else {
                                            kk2Var = null;
                                        }
                                        nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                        i28 = 2;
                                    } else {
                                        if ("application/x-subrip".equals(str9)) {
                                            nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                        } else {
                                            if ("application/vobsub".equals(str9)) {
                                            }
                                            nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                        }
                                        i28 = 3;
                                    }
                                    break;
                                } else {
                                    nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                                    i28 = 1;
                                }
                                ni2 ni2VarO14 = yh2Var.o(vf2Var.f7922b, i28);
                                vf2Var.O = ni2VarO14;
                                ni2VarO14.a(nd2Var);
                                wf2Var3 = wf2Var4;
                                SparseArray<vf2> sparseArray14 = wf2Var3.f8149b;
                                vf2 vf2Var17 = wf2Var3.s;
                                sparseArray14.put(vf2Var17.f7922b, vf2Var17);
                                wf2Var3.s = null;
                                return true;
                            case 16:
                                str5 = "audio/eac3";
                                str6 = str5;
                                iH = -1;
                                i23 = iH;
                                str9 = str6;
                                i7 = -1;
                                i24 = i7;
                                i25 = i23;
                                list2 = null;
                                boolean z19 = vf2Var.M;
                                if (true != vf2Var.L) {
                                    i26 = 0;
                                } else {
                                    i26 = 2;
                                }
                                i27 = (z19 ? 1 : 0) | i26;
                                if (wh1.e0(str9)) {
                                    if (wh1.A0(str9)) {
                                        if (vf2Var.n == 0) {
                                            i32 = vf2Var.l;
                                            i29 = -1;
                                            if (i32 == -1) {
                                                i32 = vf2Var.j;
                                            }
                                            vf2Var.l = i32;
                                            i33 = vf2Var.m;
                                            if (i33 == -1) {
                                                i33 = vf2Var.k;
                                            }
                                            vf2Var.m = i33;
                                        } else {
                                            i29 = -1;
                                        }
                                        i30 = vf2Var.l;
                                        if (i30 != i29) {
                                            f = -1.0f;
                                        } else {
                                            f = -1.0f;
                                        }
                                        if (vf2Var.q) {
                                            if (vf2Var.w != -1.0f) {
                                                bArr5 = null;
                                            } else {
                                                bArr5 = null;
                                            }
                                            kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                        } else {
                                            kk2Var = null;
                                        }
                                        nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                        i28 = 2;
                                    } else {
                                        if ("application/x-subrip".equals(str9)) {
                                            nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                        } else {
                                            if ("application/vobsub".equals(str9)) {
                                            }
                                            nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                        }
                                        i28 = 3;
                                    }
                                    break;
                                } else {
                                    nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                                    i28 = 1;
                                }
                                ni2 ni2VarO15 = yh2Var.o(vf2Var.f7922b, i28);
                                vf2Var.O = ni2VarO15;
                                ni2VarO15.a(nd2Var);
                                wf2Var3 = wf2Var4;
                                SparseArray<vf2> sparseArray15 = wf2Var3.f8149b;
                                vf2 vf2Var18 = wf2Var3.s;
                                sparseArray15.put(vf2Var18.f7922b, vf2Var18);
                                wf2Var3.s = null;
                                return true;
                            case 17:
                                str5 = "audio/true-hd";
                                str6 = str5;
                                iH = -1;
                                i23 = iH;
                                str9 = str6;
                                i7 = -1;
                                i24 = i7;
                                i25 = i23;
                                list2 = null;
                                boolean z110 = vf2Var.M;
                                if (true != vf2Var.L) {
                                    i26 = 0;
                                } else {
                                    i26 = 2;
                                }
                                i27 = (z110 ? 1 : 0) | i26;
                                if (wh1.e0(str9)) {
                                    if (wh1.A0(str9)) {
                                        if (vf2Var.n == 0) {
                                            i32 = vf2Var.l;
                                            i29 = -1;
                                            if (i32 == -1) {
                                                i32 = vf2Var.j;
                                            }
                                            vf2Var.l = i32;
                                            i33 = vf2Var.m;
                                            if (i33 == -1) {
                                                i33 = vf2Var.k;
                                            }
                                            vf2Var.m = i33;
                                        } else {
                                            i29 = -1;
                                        }
                                        i30 = vf2Var.l;
                                        if (i30 != i29) {
                                            f = -1.0f;
                                        } else {
                                            f = -1.0f;
                                        }
                                        if (vf2Var.q) {
                                            if (vf2Var.w != -1.0f) {
                                                bArr5 = null;
                                            } else {
                                                bArr5 = null;
                                            }
                                            kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                        } else {
                                            kk2Var = null;
                                        }
                                        nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                        i28 = 2;
                                    } else {
                                        if ("application/x-subrip".equals(str9)) {
                                            nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                        } else {
                                            if ("application/vobsub".equals(str9)) {
                                            }
                                            nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                        }
                                        i28 = 3;
                                    }
                                    break;
                                } else {
                                    nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                                    i28 = 1;
                                }
                                ni2 ni2VarO16 = yh2Var.o(vf2Var.f7922b, i28);
                                vf2Var.O = ni2VarO16;
                                ni2VarO16.a(nd2Var);
                                wf2Var3 = wf2Var4;
                                SparseArray<vf2> sparseArray16 = wf2Var3.f8149b;
                                vf2 vf2Var19 = wf2Var3.s;
                                sparseArray16.put(vf2Var19.f7922b, vf2Var19);
                                wf2Var3.s = null;
                                return true;
                            case 18:
                            case 19:
                                str5 = "audio/vnd.dts";
                                str6 = str5;
                                iH = -1;
                                i23 = iH;
                                str9 = str6;
                                i7 = -1;
                                i24 = i7;
                                i25 = i23;
                                list2 = null;
                                boolean z111 = vf2Var.M;
                                if (true != vf2Var.L) {
                                    i26 = 0;
                                } else {
                                    i26 = 2;
                                }
                                i27 = (z111 ? 1 : 0) | i26;
                                if (wh1.e0(str9)) {
                                    if (wh1.A0(str9)) {
                                        if (vf2Var.n == 0) {
                                            i32 = vf2Var.l;
                                            i29 = -1;
                                            if (i32 == -1) {
                                                i32 = vf2Var.j;
                                            }
                                            vf2Var.l = i32;
                                            i33 = vf2Var.m;
                                            if (i33 == -1) {
                                                i33 = vf2Var.k;
                                            }
                                            vf2Var.m = i33;
                                        } else {
                                            i29 = -1;
                                        }
                                        i30 = vf2Var.l;
                                        if (i30 != i29) {
                                            f = -1.0f;
                                        } else {
                                            f = -1.0f;
                                        }
                                        if (vf2Var.q) {
                                            if (vf2Var.w != -1.0f) {
                                                bArr5 = null;
                                            } else {
                                                bArr5 = null;
                                            }
                                            kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                        } else {
                                            kk2Var = null;
                                        }
                                        nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                        i28 = 2;
                                    } else {
                                        if ("application/x-subrip".equals(str9)) {
                                            nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                        } else {
                                            if ("application/vobsub".equals(str9)) {
                                            }
                                            nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                        }
                                        i28 = 3;
                                    }
                                    break;
                                } else {
                                    nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                                    i28 = 1;
                                }
                                ni2 ni2VarO17 = yh2Var.o(vf2Var.f7922b, i28);
                                vf2Var.O = ni2VarO17;
                                ni2VarO17.a(nd2Var);
                                wf2Var3 = wf2Var4;
                                SparseArray<vf2> sparseArray17 = wf2Var3.f8149b;
                                vf2 vf2Var110 = wf2Var3.s;
                                sparseArray17.put(vf2Var110.f7922b, vf2Var110);
                                wf2Var3.s = null;
                                return true;
                            case ModuleDescriptor.MODULE_VERSION /* 20 */:
                                str5 = "audio/vnd.dts.hd";
                                str6 = str5;
                                iH = -1;
                                i23 = iH;
                                str9 = str6;
                                i7 = -1;
                                i24 = i7;
                                i25 = i23;
                                list2 = null;
                                boolean z112 = vf2Var.M;
                                if (true != vf2Var.L) {
                                    i26 = 0;
                                } else {
                                    i26 = 2;
                                }
                                i27 = (z112 ? 1 : 0) | i26;
                                if (wh1.e0(str9)) {
                                    if (wh1.A0(str9)) {
                                        if (vf2Var.n == 0) {
                                            i32 = vf2Var.l;
                                            i29 = -1;
                                            if (i32 == -1) {
                                                i32 = vf2Var.j;
                                            }
                                            vf2Var.l = i32;
                                            i33 = vf2Var.m;
                                            if (i33 == -1) {
                                                i33 = vf2Var.k;
                                            }
                                            vf2Var.m = i33;
                                        } else {
                                            i29 = -1;
                                        }
                                        i30 = vf2Var.l;
                                        if (i30 != i29) {
                                            f = -1.0f;
                                        } else {
                                            f = -1.0f;
                                        }
                                        if (vf2Var.q) {
                                            if (vf2Var.w != -1.0f) {
                                                bArr5 = null;
                                            } else {
                                                bArr5 = null;
                                            }
                                            kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                        } else {
                                            kk2Var = null;
                                        }
                                        nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                        i28 = 2;
                                    } else {
                                        if ("application/x-subrip".equals(str9)) {
                                            nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                        } else {
                                            if ("application/vobsub".equals(str9)) {
                                            }
                                            nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                        }
                                        i28 = 3;
                                    }
                                    break;
                                } else {
                                    nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                                    i28 = 1;
                                }
                                ni2 ni2VarO18 = yh2Var.o(vf2Var.f7922b, i28);
                                vf2Var.O = ni2VarO18;
                                ni2VarO18.a(nd2Var);
                                wf2Var3 = wf2Var4;
                                SparseArray<vf2> sparseArray18 = wf2Var3.f8149b;
                                vf2 vf2Var111 = wf2Var3.s;
                                sparseArray18.put(vf2Var111.f7922b, vf2Var111);
                                wf2Var3.s = null;
                                return true;
                            case 21:
                                str5 = "audio/x-flac";
                                listSingletonList2 = Collections.singletonList(vf2Var.h);
                                str8 = str5;
                                i20 = -1;
                                list3 = listSingletonList2;
                                list2 = list3;
                                i24 = i20;
                                str9 = str8;
                                i25 = -1;
                                boolean z113 = vf2Var.M;
                                if (true != vf2Var.L) {
                                    i26 = 0;
                                } else {
                                    i26 = 2;
                                }
                                i27 = (z113 ? 1 : 0) | i26;
                                if (wh1.e0(str9)) {
                                    if (wh1.A0(str9)) {
                                        if (vf2Var.n == 0) {
                                            i32 = vf2Var.l;
                                            i29 = -1;
                                            if (i32 == -1) {
                                                i32 = vf2Var.j;
                                            }
                                            vf2Var.l = i32;
                                            i33 = vf2Var.m;
                                            if (i33 == -1) {
                                                i33 = vf2Var.k;
                                            }
                                            vf2Var.m = i33;
                                        } else {
                                            i29 = -1;
                                        }
                                        i30 = vf2Var.l;
                                        if (i30 != i29) {
                                            f = -1.0f;
                                        } else {
                                            f = -1.0f;
                                        }
                                        if (vf2Var.q) {
                                            if (vf2Var.w != -1.0f) {
                                                bArr5 = null;
                                            } else {
                                                bArr5 = null;
                                            }
                                            kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                        } else {
                                            kk2Var = null;
                                        }
                                        nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                        i28 = 2;
                                    } else {
                                        if ("application/x-subrip".equals(str9)) {
                                            nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                        } else {
                                            if ("application/vobsub".equals(str9)) {
                                            }
                                            nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                        }
                                        i28 = 3;
                                    }
                                    break;
                                } else {
                                    nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                                    i28 = 1;
                                }
                                ni2 ni2VarO19 = yh2Var.o(vf2Var.f7922b, i28);
                                vf2Var.O = ni2VarO19;
                                ni2VarO19.a(nd2Var);
                                wf2Var3 = wf2Var4;
                                SparseArray<vf2> sparseArray19 = wf2Var3.f8149b;
                                vf2 vf2Var112 = wf2Var3.s;
                                sparseArray19.put(vf2Var112.f7922b, vf2Var112);
                                wf2Var3.s = null;
                                return true;
                            case 22:
                                dk2Var = new dk2(vf2Var.h);
                                try {
                                    byte[] bArr7 = dk2Var.f4128a;
                                    int i41 = dk2Var.f4129b;
                                    int i42 = i41 + 1;
                                    dk2Var.f4129b = i42;
                                    byte b3 = bArr7[i41];
                                    dk2Var.f4129b = i42 + 1;
                                    i21 = ((bArr7[i42] & 255) << 8) | (b3 & 255);
                                    if (i21 != 1) {
                                        if (i21 == 65534) {
                                            dk2Var.f(24);
                                            jM = dk2Var.m();
                                            uuid = wf2.b0;
                                            if (jM == uuid.getMostSignificantBits() || dk2Var.m() != uuid.getLeastSignificantBits()) {
                                            }
                                            if (z4) {
                                                iH = hk2.h(vf2Var.H);
                                                if (iH == 0) {
                                                    i22 = vf2Var.H;
                                                    sb = new StringBuilder(75);
                                                    sb.append("Unsupported PCM bit depth: ");
                                                    sb.append(i22);
                                                    sb.append(". Setting mimeType to audio/x-unknown");
                                                    string = sb.toString();
                                                }
                                                str6 = "audio/raw";
                                                i23 = iH;
                                                str9 = str6;
                                                i7 = -1;
                                                i24 = i7;
                                                i25 = i23;
                                                list2 = null;
                                                boolean z114 = vf2Var.M;
                                                if (true != vf2Var.L) {
                                                    i26 = 0;
                                                } else {
                                                    i26 = 2;
                                                }
                                                i27 = (z114 ? 1 : 0) | i26;
                                                if (wh1.e0(str9)) {
                                                    if (wh1.A0(str9)) {
                                                        if (vf2Var.n == 0) {
                                                            i32 = vf2Var.l;
                                                            i29 = -1;
                                                            if (i32 == -1) {
                                                                i32 = vf2Var.j;
                                                            }
                                                            vf2Var.l = i32;
                                                            i33 = vf2Var.m;
                                                            if (i33 == -1) {
                                                                i33 = vf2Var.k;
                                                            }
                                                            vf2Var.m = i33;
                                                        } else {
                                                            i29 = -1;
                                                        }
                                                        i30 = vf2Var.l;
                                                        if (i30 != i29) {
                                                            f = -1.0f;
                                                        } else {
                                                            f = -1.0f;
                                                        }
                                                        if (vf2Var.q) {
                                                            if (vf2Var.w != -1.0f) {
                                                                bArr5 = null;
                                                            } else {
                                                                bArr5 = null;
                                                            }
                                                            kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                                        } else {
                                                            kk2Var = null;
                                                        }
                                                        nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                                        i28 = 2;
                                                    } else {
                                                        if ("application/x-subrip".equals(str9)) {
                                                            nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                                        } else {
                                                            if ("application/vobsub".equals(str9)) {
                                                            }
                                                            nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                                        }
                                                        i28 = 3;
                                                    }
                                                    break;
                                                } else {
                                                    nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                                                    i28 = 1;
                                                }
                                                ni2 ni2VarO110 = yh2Var.o(vf2Var.f7922b, i28);
                                                vf2Var.O = ni2VarO110;
                                                ni2VarO110.a(nd2Var);
                                                wf2Var3 = wf2Var4;
                                                SparseArray<vf2> sparseArray110 = wf2Var3.f8149b;
                                                vf2 vf2Var113 = wf2Var3.s;
                                                sparseArray110.put(vf2Var113.f7922b, vf2Var113);
                                                wf2Var3.s = null;
                                                return true;
                                            }
                                            string = "Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown";
                                            Log.w("MatroskaExtractor", string);
                                            str9 = "audio/x-unknown";
                                            i7 = -1;
                                            i23 = -1;
                                            i24 = i7;
                                            i25 = i23;
                                            list2 = null;
                                            boolean z115 = vf2Var.M;
                                            if (true != vf2Var.L) {
                                                i26 = 0;
                                            } else {
                                                i26 = 2;
                                            }
                                            i27 = (z115 ? 1 : 0) | i26;
                                            if (wh1.e0(str9)) {
                                                if (wh1.A0(str9)) {
                                                    if (vf2Var.n == 0) {
                                                        i32 = vf2Var.l;
                                                        i29 = -1;
                                                        if (i32 == -1) {
                                                            i32 = vf2Var.j;
                                                        }
                                                        vf2Var.l = i32;
                                                        i33 = vf2Var.m;
                                                        if (i33 == -1) {
                                                            i33 = vf2Var.k;
                                                        }
                                                        vf2Var.m = i33;
                                                    } else {
                                                        i29 = -1;
                                                    }
                                                    i30 = vf2Var.l;
                                                    if (i30 != i29) {
                                                        f = -1.0f;
                                                    } else {
                                                        f = -1.0f;
                                                    }
                                                    if (vf2Var.q) {
                                                        if (vf2Var.w != -1.0f) {
                                                            bArr5 = null;
                                                        } else {
                                                            bArr5 = null;
                                                        }
                                                        kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                                    } else {
                                                        kk2Var = null;
                                                    }
                                                    nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                                    i28 = 2;
                                                } else {
                                                    if ("application/x-subrip".equals(str9)) {
                                                        nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                                    } else {
                                                        if ("application/vobsub".equals(str9)) {
                                                        }
                                                        nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                                    }
                                                    i28 = 3;
                                                }
                                                break;
                                            } else {
                                                nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                                                i28 = 1;
                                            }
                                            ni2 ni2VarO111 = yh2Var.o(vf2Var.f7922b, i28);
                                            vf2Var.O = ni2VarO111;
                                            ni2VarO111.a(nd2Var);
                                            wf2Var3 = wf2Var4;
                                            SparseArray<vf2> sparseArray111 = wf2Var3.f8149b;
                                            vf2 vf2Var114 = wf2Var3.s;
                                            sparseArray111.put(vf2Var114.f7922b, vf2Var114);
                                            wf2Var3.s = null;
                                            return true;
                                        }
                                        z4 = false;
                                        if (z4) {
                                            iH = hk2.h(vf2Var.H);
                                            if (iH == 0) {
                                                i22 = vf2Var.H;
                                                sb = new StringBuilder(75);
                                                sb.append("Unsupported PCM bit depth: ");
                                                sb.append(i22);
                                                sb.append(". Setting mimeType to audio/x-unknown");
                                                string = sb.toString();
                                            }
                                            str6 = "audio/raw";
                                            i23 = iH;
                                            str9 = str6;
                                            i7 = -1;
                                            i24 = i7;
                                            i25 = i23;
                                            list2 = null;
                                            boolean z116 = vf2Var.M;
                                            if (true != vf2Var.L) {
                                                i26 = 0;
                                            } else {
                                                i26 = 2;
                                            }
                                            i27 = (z116 ? 1 : 0) | i26;
                                            if (wh1.e0(str9)) {
                                                if (wh1.A0(str9)) {
                                                    if (vf2Var.n == 0) {
                                                        i32 = vf2Var.l;
                                                        i29 = -1;
                                                        if (i32 == -1) {
                                                            i32 = vf2Var.j;
                                                        }
                                                        vf2Var.l = i32;
                                                        i33 = vf2Var.m;
                                                        if (i33 == -1) {
                                                            i33 = vf2Var.k;
                                                        }
                                                        vf2Var.m = i33;
                                                    } else {
                                                        i29 = -1;
                                                    }
                                                    i30 = vf2Var.l;
                                                    if (i30 != i29) {
                                                        f = -1.0f;
                                                    } else {
                                                        f = -1.0f;
                                                    }
                                                    if (vf2Var.q) {
                                                        if (vf2Var.w != -1.0f) {
                                                            bArr5 = null;
                                                        } else {
                                                            bArr5 = null;
                                                        }
                                                        kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                                    } else {
                                                        kk2Var = null;
                                                    }
                                                    nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                                    i28 = 2;
                                                } else {
                                                    if ("application/x-subrip".equals(str9)) {
                                                        nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                                    } else {
                                                        if ("application/vobsub".equals(str9)) {
                                                        }
                                                        nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                                    }
                                                    i28 = 3;
                                                }
                                                break;
                                            } else {
                                                nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                                                i28 = 1;
                                            }
                                            ni2 ni2VarO112 = yh2Var.o(vf2Var.f7922b, i28);
                                            vf2Var.O = ni2VarO112;
                                            ni2VarO112.a(nd2Var);
                                            wf2Var3 = wf2Var4;
                                            SparseArray<vf2> sparseArray112 = wf2Var3.f8149b;
                                            vf2 vf2Var115 = wf2Var3.s;
                                            sparseArray112.put(vf2Var115.f7922b, vf2Var115);
                                            wf2Var3.s = null;
                                            return true;
                                        }
                                        string = "Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown";
                                        Log.w("MatroskaExtractor", string);
                                        str9 = "audio/x-unknown";
                                        i7 = -1;
                                        i23 = -1;
                                        i24 = i7;
                                        i25 = i23;
                                        list2 = null;
                                        boolean z117 = vf2Var.M;
                                        if (true != vf2Var.L) {
                                            i26 = 0;
                                        } else {
                                            i26 = 2;
                                        }
                                        i27 = (z117 ? 1 : 0) | i26;
                                        if (wh1.e0(str9)) {
                                            if (wh1.A0(str9)) {
                                                if (vf2Var.n == 0) {
                                                    i32 = vf2Var.l;
                                                    i29 = -1;
                                                    if (i32 == -1) {
                                                        i32 = vf2Var.j;
                                                    }
                                                    vf2Var.l = i32;
                                                    i33 = vf2Var.m;
                                                    if (i33 == -1) {
                                                        i33 = vf2Var.k;
                                                    }
                                                    vf2Var.m = i33;
                                                } else {
                                                    i29 = -1;
                                                }
                                                i30 = vf2Var.l;
                                                if (i30 != i29) {
                                                    f = -1.0f;
                                                } else {
                                                    f = -1.0f;
                                                }
                                                if (vf2Var.q) {
                                                    if (vf2Var.w != -1.0f) {
                                                        bArr5 = null;
                                                    } else {
                                                        bArr5 = null;
                                                    }
                                                    kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                                } else {
                                                    kk2Var = null;
                                                }
                                                nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                                i28 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str9)) {
                                                    nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                                } else {
                                                    if ("application/vobsub".equals(str9)) {
                                                    }
                                                    nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                                }
                                                i28 = 3;
                                            }
                                            break;
                                        } else {
                                            nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                                            i28 = 1;
                                        }
                                        ni2 ni2VarO113 = yh2Var.o(vf2Var.f7922b, i28);
                                        vf2Var.O = ni2VarO113;
                                        ni2VarO113.a(nd2Var);
                                        wf2Var3 = wf2Var4;
                                        SparseArray<vf2> sparseArray113 = wf2Var3.f8149b;
                                        vf2 vf2Var116 = wf2Var3.s;
                                        sparseArray113.put(vf2Var116.f7922b, vf2Var116);
                                        wf2Var3.s = null;
                                        return true;
                                    }
                                    z4 = true;
                                    if (z4) {
                                        iH = hk2.h(vf2Var.H);
                                        if (iH == 0) {
                                            i22 = vf2Var.H;
                                            sb = new StringBuilder(75);
                                            sb.append("Unsupported PCM bit depth: ");
                                            sb.append(i22);
                                            sb.append(". Setting mimeType to audio/x-unknown");
                                            string = sb.toString();
                                        }
                                        str6 = "audio/raw";
                                        i23 = iH;
                                        str9 = str6;
                                        i7 = -1;
                                        i24 = i7;
                                        i25 = i23;
                                        list2 = null;
                                        boolean z118 = vf2Var.M;
                                        if (true != vf2Var.L) {
                                            i26 = 0;
                                        } else {
                                            i26 = 2;
                                        }
                                        i27 = (z118 ? 1 : 0) | i26;
                                        if (wh1.e0(str9)) {
                                            if (wh1.A0(str9)) {
                                                if (vf2Var.n == 0) {
                                                    i32 = vf2Var.l;
                                                    i29 = -1;
                                                    if (i32 == -1) {
                                                        i32 = vf2Var.j;
                                                    }
                                                    vf2Var.l = i32;
                                                    i33 = vf2Var.m;
                                                    if (i33 == -1) {
                                                        i33 = vf2Var.k;
                                                    }
                                                    vf2Var.m = i33;
                                                } else {
                                                    i29 = -1;
                                                }
                                                i30 = vf2Var.l;
                                                if (i30 != i29) {
                                                    f = -1.0f;
                                                } else {
                                                    f = -1.0f;
                                                }
                                                if (vf2Var.q) {
                                                    if (vf2Var.w != -1.0f) {
                                                        bArr5 = null;
                                                    } else {
                                                        bArr5 = null;
                                                    }
                                                    kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                                } else {
                                                    kk2Var = null;
                                                }
                                                nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                                i28 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str9)) {
                                                    nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                                } else {
                                                    if ("application/vobsub".equals(str9)) {
                                                    }
                                                    nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                                }
                                                i28 = 3;
                                            }
                                            break;
                                        } else {
                                            nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                                            i28 = 1;
                                        }
                                        ni2 ni2VarO114 = yh2Var.o(vf2Var.f7922b, i28);
                                        vf2Var.O = ni2VarO114;
                                        ni2VarO114.a(nd2Var);
                                        wf2Var3 = wf2Var4;
                                        SparseArray<vf2> sparseArray114 = wf2Var3.f8149b;
                                        vf2 vf2Var117 = wf2Var3.s;
                                        sparseArray114.put(vf2Var117.f7922b, vf2Var117);
                                        wf2Var3.s = null;
                                        return true;
                                    }
                                    string = "Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown";
                                    Log.w("MatroskaExtractor", string);
                                    str9 = "audio/x-unknown";
                                    i7 = -1;
                                    i23 = -1;
                                    i24 = i7;
                                    i25 = i23;
                                    list2 = null;
                                    boolean z119 = vf2Var.M;
                                    if (true != vf2Var.L) {
                                        i26 = 0;
                                    } else {
                                        i26 = 2;
                                    }
                                    i27 = (z119 ? 1 : 0) | i26;
                                    if (wh1.e0(str9)) {
                                        if (wh1.A0(str9)) {
                                            if (vf2Var.n == 0) {
                                                i32 = vf2Var.l;
                                                i29 = -1;
                                                if (i32 == -1) {
                                                    i32 = vf2Var.j;
                                                }
                                                vf2Var.l = i32;
                                                i33 = vf2Var.m;
                                                if (i33 == -1) {
                                                    i33 = vf2Var.k;
                                                }
                                                vf2Var.m = i33;
                                            } else {
                                                i29 = -1;
                                            }
                                            i30 = vf2Var.l;
                                            if (i30 != i29) {
                                                f = -1.0f;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (vf2Var.q) {
                                                if (vf2Var.w != -1.0f) {
                                                    bArr5 = null;
                                                } else {
                                                    bArr5 = null;
                                                }
                                                kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                            } else {
                                                kk2Var = null;
                                            }
                                            nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                            i28 = 2;
                                        } else {
                                            if ("application/x-subrip".equals(str9)) {
                                                nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                            } else {
                                                if ("application/vobsub".equals(str9)) {
                                                }
                                                nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                            }
                                            i28 = 3;
                                        }
                                        break;
                                    } else {
                                        nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                                        i28 = 1;
                                    }
                                    ni2 ni2VarO115 = yh2Var.o(vf2Var.f7922b, i28);
                                    vf2Var.O = ni2VarO115;
                                    ni2VarO115.a(nd2Var);
                                    wf2Var3 = wf2Var4;
                                    SparseArray<vf2> sparseArray115 = wf2Var3.f8149b;
                                    vf2 vf2Var118 = wf2Var3.s;
                                    sparseArray115.put(vf2Var118.f7922b, vf2Var118);
                                    wf2Var3.s = null;
                                    return true;
                                } catch (ArrayIndexOutOfBoundsException unused3) {
                                    throw new qd2("Error parsing MS/ACM codec private");
                                }
                            case 23:
                                iH = hk2.h(vf2Var.H);
                                if (iH == 0) {
                                    i22 = vf2Var.H;
                                    sb = new StringBuilder(75);
                                    sb.append("Unsupported PCM bit depth: ");
                                    sb.append(i22);
                                    sb.append(". Setting mimeType to audio/x-unknown");
                                    string = sb.toString();
                                    Log.w("MatroskaExtractor", string);
                                    str9 = "audio/x-unknown";
                                    i7 = -1;
                                    i23 = -1;
                                    i24 = i7;
                                    i25 = i23;
                                    list2 = null;
                                    boolean z1110 = vf2Var.M;
                                    if (true != vf2Var.L) {
                                        i26 = 0;
                                    } else {
                                        i26 = 2;
                                    }
                                    i27 = (z1110 ? 1 : 0) | i26;
                                    if (wh1.e0(str9)) {
                                        if (wh1.A0(str9)) {
                                            if (vf2Var.n == 0) {
                                                i32 = vf2Var.l;
                                                i29 = -1;
                                                if (i32 == -1) {
                                                    i32 = vf2Var.j;
                                                }
                                                vf2Var.l = i32;
                                                i33 = vf2Var.m;
                                                if (i33 == -1) {
                                                    i33 = vf2Var.k;
                                                }
                                                vf2Var.m = i33;
                                            } else {
                                                i29 = -1;
                                            }
                                            i30 = vf2Var.l;
                                            if (i30 != i29) {
                                                f = -1.0f;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (vf2Var.q) {
                                                if (vf2Var.w != -1.0f) {
                                                    bArr5 = null;
                                                } else {
                                                    bArr5 = null;
                                                }
                                                kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                            } else {
                                                kk2Var = null;
                                            }
                                            nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                            i28 = 2;
                                        } else {
                                            if ("application/x-subrip".equals(str9)) {
                                                nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                            } else {
                                                if ("application/vobsub".equals(str9)) {
                                                }
                                                nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                            }
                                            i28 = 3;
                                        }
                                        break;
                                    } else {
                                        nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                                        i28 = 1;
                                    }
                                    ni2 ni2VarO116 = yh2Var.o(vf2Var.f7922b, i28);
                                    vf2Var.O = ni2VarO116;
                                    ni2VarO116.a(nd2Var);
                                    wf2Var3 = wf2Var4;
                                    SparseArray<vf2> sparseArray116 = wf2Var3.f8149b;
                                    vf2 vf2Var119 = wf2Var3.s;
                                    sparseArray116.put(vf2Var119.f7922b, vf2Var119);
                                    wf2Var3.s = null;
                                    return true;
                                }
                                str6 = "audio/raw";
                                i23 = iH;
                                str9 = str6;
                                i7 = -1;
                                i24 = i7;
                                i25 = i23;
                                list2 = null;
                                boolean z1111 = vf2Var.M;
                                if (true != vf2Var.L) {
                                    i26 = 0;
                                } else {
                                    i26 = 2;
                                }
                                i27 = (z1111 ? 1 : 0) | i26;
                                if (wh1.e0(str9)) {
                                    if (wh1.A0(str9)) {
                                        if (vf2Var.n == 0) {
                                            i32 = vf2Var.l;
                                            i29 = -1;
                                            if (i32 == -1) {
                                                i32 = vf2Var.j;
                                            }
                                            vf2Var.l = i32;
                                            i33 = vf2Var.m;
                                            if (i33 == -1) {
                                                i33 = vf2Var.k;
                                            }
                                            vf2Var.m = i33;
                                        } else {
                                            i29 = -1;
                                        }
                                        i30 = vf2Var.l;
                                        if (i30 != i29) {
                                            f = -1.0f;
                                        } else {
                                            f = -1.0f;
                                        }
                                        if (vf2Var.q) {
                                            if (vf2Var.w != -1.0f) {
                                                bArr5 = null;
                                            } else {
                                                bArr5 = null;
                                            }
                                            kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                        } else {
                                            kk2Var = null;
                                        }
                                        nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                        i28 = 2;
                                    } else {
                                        if ("application/x-subrip".equals(str9)) {
                                            nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                        } else {
                                            if ("application/vobsub".equals(str9)) {
                                            }
                                            nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                        }
                                        i28 = 3;
                                    }
                                    break;
                                } else {
                                    nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                                    i28 = 1;
                                }
                                ni2 ni2VarO117 = yh2Var.o(vf2Var.f7922b, i28);
                                vf2Var.O = ni2VarO117;
                                ni2VarO117.a(nd2Var);
                                wf2Var3 = wf2Var4;
                                SparseArray<vf2> sparseArray117 = wf2Var3.f8149b;
                                vf2 vf2Var1110 = wf2Var3.s;
                                sparseArray117.put(vf2Var1110.f7922b, vf2Var1110);
                                wf2Var3.s = null;
                                return true;
                            case 24:
                                str5 = "application/x-subrip";
                                str6 = str5;
                                iH = -1;
                                i23 = iH;
                                str9 = str6;
                                i7 = -1;
                                i24 = i7;
                                i25 = i23;
                                list2 = null;
                                boolean z1112 = vf2Var.M;
                                if (true != vf2Var.L) {
                                    i26 = 0;
                                } else {
                                    i26 = 2;
                                }
                                i27 = (z1112 ? 1 : 0) | i26;
                                if (wh1.e0(str9)) {
                                    if (wh1.A0(str9)) {
                                        if (vf2Var.n == 0) {
                                            i32 = vf2Var.l;
                                            i29 = -1;
                                            if (i32 == -1) {
                                                i32 = vf2Var.j;
                                            }
                                            vf2Var.l = i32;
                                            i33 = vf2Var.m;
                                            if (i33 == -1) {
                                                i33 = vf2Var.k;
                                            }
                                            vf2Var.m = i33;
                                        } else {
                                            i29 = -1;
                                        }
                                        i30 = vf2Var.l;
                                        if (i30 != i29) {
                                            f = -1.0f;
                                        } else {
                                            f = -1.0f;
                                        }
                                        if (vf2Var.q) {
                                            if (vf2Var.w != -1.0f) {
                                                bArr5 = null;
                                            } else {
                                                bArr5 = null;
                                            }
                                            kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                        } else {
                                            kk2Var = null;
                                        }
                                        nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                        i28 = 2;
                                    } else {
                                        if ("application/x-subrip".equals(str9)) {
                                            nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                        } else {
                                            if ("application/vobsub".equals(str9)) {
                                            }
                                            nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                        }
                                        i28 = 3;
                                    }
                                    break;
                                } else {
                                    nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                                    i28 = 1;
                                }
                                ni2 ni2VarO118 = yh2Var.o(vf2Var.f7922b, i28);
                                vf2Var.O = ni2VarO118;
                                ni2VarO118.a(nd2Var);
                                wf2Var3 = wf2Var4;
                                SparseArray<vf2> sparseArray118 = wf2Var3.f8149b;
                                vf2 vf2Var1111 = wf2Var3.s;
                                sparseArray118.put(vf2Var1111.f7922b, vf2Var1111);
                                wf2Var3.s = null;
                                return true;
                            case 25:
                                str5 = "application/vobsub";
                                listSingletonList2 = Collections.singletonList(vf2Var.h);
                                str8 = str5;
                                i20 = -1;
                                list3 = listSingletonList2;
                                list2 = list3;
                                i24 = i20;
                                str9 = str8;
                                i25 = -1;
                                boolean z1113 = vf2Var.M;
                                if (true != vf2Var.L) {
                                    i26 = 0;
                                } else {
                                    i26 = 2;
                                }
                                i27 = (z1113 ? 1 : 0) | i26;
                                if (wh1.e0(str9)) {
                                    if (wh1.A0(str9)) {
                                        if (vf2Var.n == 0) {
                                            i32 = vf2Var.l;
                                            i29 = -1;
                                            if (i32 == -1) {
                                                i32 = vf2Var.j;
                                            }
                                            vf2Var.l = i32;
                                            i33 = vf2Var.m;
                                            if (i33 == -1) {
                                                i33 = vf2Var.k;
                                            }
                                            vf2Var.m = i33;
                                        } else {
                                            i29 = -1;
                                        }
                                        i30 = vf2Var.l;
                                        if (i30 != i29) {
                                            f = -1.0f;
                                        } else {
                                            f = -1.0f;
                                        }
                                        if (vf2Var.q) {
                                            if (vf2Var.w != -1.0f) {
                                                bArr5 = null;
                                            } else {
                                                bArr5 = null;
                                            }
                                            kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                        } else {
                                            kk2Var = null;
                                        }
                                        nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                        i28 = 2;
                                    } else {
                                        if ("application/x-subrip".equals(str9)) {
                                            nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                        } else {
                                            if ("application/vobsub".equals(str9)) {
                                            }
                                            nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                        }
                                        i28 = 3;
                                    }
                                    break;
                                } else {
                                    nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                                    i28 = 1;
                                }
                                ni2 ni2VarO119 = yh2Var.o(vf2Var.f7922b, i28);
                                vf2Var.O = ni2VarO119;
                                ni2VarO119.a(nd2Var);
                                wf2Var3 = wf2Var4;
                                SparseArray<vf2> sparseArray119 = wf2Var3.f8149b;
                                vf2 vf2Var1112 = wf2Var3.s;
                                sparseArray119.put(vf2Var1112.f7922b, vf2Var1112);
                                wf2Var3.s = null;
                                return true;
                            case 26:
                                str5 = "application/pgs";
                                str6 = str5;
                                iH = -1;
                                i23 = iH;
                                str9 = str6;
                                i7 = -1;
                                i24 = i7;
                                i25 = i23;
                                list2 = null;
                                boolean z1114 = vf2Var.M;
                                if (true != vf2Var.L) {
                                    i26 = 0;
                                } else {
                                    i26 = 2;
                                }
                                i27 = (z1114 ? 1 : 0) | i26;
                                if (wh1.e0(str9)) {
                                    if (wh1.A0(str9)) {
                                        if (vf2Var.n == 0) {
                                            i32 = vf2Var.l;
                                            i29 = -1;
                                            if (i32 == -1) {
                                                i32 = vf2Var.j;
                                            }
                                            vf2Var.l = i32;
                                            i33 = vf2Var.m;
                                            if (i33 == -1) {
                                                i33 = vf2Var.k;
                                            }
                                            vf2Var.m = i33;
                                        } else {
                                            i29 = -1;
                                        }
                                        i30 = vf2Var.l;
                                        if (i30 != i29) {
                                            f = -1.0f;
                                        } else {
                                            f = -1.0f;
                                        }
                                        if (vf2Var.q) {
                                            if (vf2Var.w != -1.0f) {
                                                bArr5 = null;
                                            } else {
                                                bArr5 = null;
                                            }
                                            kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                        } else {
                                            kk2Var = null;
                                        }
                                        nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                        i28 = 2;
                                    } else {
                                        if ("application/x-subrip".equals(str9)) {
                                            nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                        } else {
                                            if ("application/vobsub".equals(str9)) {
                                            }
                                            nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                        }
                                        i28 = 3;
                                    }
                                    break;
                                } else {
                                    nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                                    i28 = 1;
                                }
                                ni2 ni2VarO1110 = yh2Var.o(vf2Var.f7922b, i28);
                                vf2Var.O = ni2VarO1110;
                                ni2VarO1110.a(nd2Var);
                                wf2Var3 = wf2Var4;
                                SparseArray<vf2> sparseArray1110 = wf2Var3.f8149b;
                                vf2 vf2Var1113 = wf2Var3.s;
                                sparseArray1110.put(vf2Var1113.f7922b, vf2Var1113);
                                wf2Var3.s = null;
                                return true;
                            case 27:
                                byte[] bArr8 = vf2Var.h;
                                str5 = "application/dvbsubs";
                                listSingletonList2 = Collections.singletonList(new byte[]{bArr8[0], bArr8[1], bArr8[2], bArr8[3]});
                                str8 = str5;
                                i20 = -1;
                                list3 = listSingletonList2;
                                list2 = list3;
                                i24 = i20;
                                str9 = str8;
                                i25 = -1;
                                boolean z1115 = vf2Var.M;
                                if (true != vf2Var.L) {
                                    i26 = 0;
                                } else {
                                    i26 = 2;
                                }
                                i27 = (z1115 ? 1 : 0) | i26;
                                if (wh1.e0(str9)) {
                                    if (wh1.A0(str9)) {
                                        if (vf2Var.n == 0) {
                                            i32 = vf2Var.l;
                                            i29 = -1;
                                            if (i32 == -1) {
                                                i32 = vf2Var.j;
                                            }
                                            vf2Var.l = i32;
                                            i33 = vf2Var.m;
                                            if (i33 == -1) {
                                                i33 = vf2Var.k;
                                            }
                                            vf2Var.m = i33;
                                        } else {
                                            i29 = -1;
                                        }
                                        i30 = vf2Var.l;
                                        if (i30 != i29) {
                                            f = -1.0f;
                                        } else {
                                            f = -1.0f;
                                        }
                                        if (vf2Var.q) {
                                            if (vf2Var.w != -1.0f) {
                                                bArr5 = null;
                                            } else {
                                                bArr5 = null;
                                            }
                                            kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                        } else {
                                            kk2Var = null;
                                        }
                                        nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                        i28 = 2;
                                    } else {
                                        if ("application/x-subrip".equals(str9)) {
                                            nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                        } else {
                                            if ("application/vobsub".equals(str9)) {
                                            }
                                            nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                        }
                                        i28 = 3;
                                    }
                                    break;
                                } else {
                                    nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                                    i28 = 1;
                                }
                                ni2 ni2VarO1111 = yh2Var.o(vf2Var.f7922b, i28);
                                vf2Var.O = ni2VarO1111;
                                ni2VarO1111.a(nd2Var);
                                wf2Var3 = wf2Var4;
                                SparseArray<vf2> sparseArray1111 = wf2Var3.f8149b;
                                vf2 vf2Var1114 = wf2Var3.s;
                                sparseArray1111.put(vf2Var1114.f7922b, vf2Var1114);
                                wf2Var3.s = null;
                                return true;
                            default:
                                throw new qd2("Unrecognized codec identifier.");
                        }
                    }
                    str3 = "S_DVBSUB";
                    vf2Var = wf2Var4.s;
                    yh2Var = wf2Var4.X;
                    i6 = vf2Var.f7922b;
                    str4 = vf2Var.f7921a;
                    switch (str4.hashCode()) {
                        case -2095576542:
                            if (str4.equals(obj)) {
                                b2 = 5;
                            } else {
                                b2 = -1;
                            }
                            break;
                        case -2095575984:
                            if (str4.equals("V_MPEG4/ISO/SP")) {
                                b2 = 3;
                            } else {
                                b2 = -1;
                            }
                            break;
                        case -1985379776:
                            if (str4.equals("A_MS/ACM")) {
                                b2 = 22;
                            } else {
                                b2 = -1;
                            }
                            break;
                        case -1784763192:
                            if (str4.equals("A_TRUEHD")) {
                                b2 = 17;
                            } else {
                                b2 = -1;
                            }
                            break;
                        case -1730367663:
                            if (str4.equals("A_VORBIS")) {
                                b2 = 10;
                            } else {
                                b2 = -1;
                            }
                            break;
                        case -1482641358:
                            if (str4.equals("A_MPEG/L2")) {
                                b2 = 13;
                            } else {
                                b2 = -1;
                            }
                            break;
                        case -1482641357:
                            if (str4.equals("A_MPEG/L3")) {
                                b2 = 14;
                            } else {
                                b2 = -1;
                            }
                            break;
                        case -1373388978:
                            if (str4.equals("V_MS/VFW/FOURCC")) {
                                b2 = 8;
                            } else {
                                b2 = -1;
                            }
                            break;
                        case -933872740:
                            if (str4.equals(str3)) {
                                b2 = 27;
                            } else {
                                b2 = -1;
                            }
                            break;
                        case -538363189:
                            if (str4.equals("V_MPEG4/ISO/ASP")) {
                                b2 = 4;
                            } else {
                                b2 = -1;
                            }
                            break;
                        case -538363109:
                            if (str4.equals("V_MPEG4/ISO/AVC")) {
                                b2 = 6;
                            } else {
                                b2 = -1;
                            }
                            break;
                        case -425012669:
                            if (str4.equals(str2)) {
                                b2 = 25;
                            } else {
                                b2 = -1;
                            }
                            break;
                        case -356037306:
                            if (str4.equals("A_DTS/LOSSLESS")) {
                                b2 = 20;
                            } else {
                                b2 = -1;
                            }
                            break;
                        case 62923557:
                            if (str4.equals("A_AAC")) {
                                b2 = 12;
                            } else {
                                b2 = -1;
                            }
                            break;
                        case 62923603:
                            if (str4.equals("A_AC3")) {
                                b2 = 15;
                            } else {
                                b2 = -1;
                            }
                            break;
                        case 62927045:
                            if (str4.equals("A_DTS")) {
                                b2 = 18;
                            } else {
                                b2 = -1;
                            }
                            break;
                        case 82338133:
                            if (str4.equals("V_VP8")) {
                                b2 = 0;
                            } else {
                                b2 = -1;
                            }
                            break;
                        case 82338134:
                            if (str4.equals("V_VP9")) {
                                b2 = 1;
                            } else {
                                b2 = -1;
                            }
                            break;
                        case 99146302:
                            if (str4.equals("S_HDMV/PGS")) {
                                b2 = 26;
                            } else {
                                b2 = -1;
                            }
                            break;
                        case 444813526:
                            if (str4.equals("V_THEORA")) {
                                b2 = 9;
                            } else {
                                b2 = -1;
                            }
                            break;
                        case 542569478:
                            if (str4.equals("A_DTS/EXPRESS")) {
                                b2 = 19;
                            } else {
                                b2 = -1;
                            }
                            break;
                        case 725957860:
                            if (str4.equals("A_PCM/INT/LIT")) {
                                b2 = 23;
                            } else {
                                b2 = -1;
                            }
                            break;
                        case 855502857:
                            if (str4.equals("V_MPEGH/ISO/HEVC")) {
                                b2 = 7;
                            } else {
                                b2 = -1;
                            }
                            break;
                        case 1422270023:
                            if (str4.equals("S_TEXT/UTF8")) {
                                b2 = 24;
                            } else {
                                b2 = -1;
                            }
                            break;
                        case 1809237540:
                            if (str4.equals("V_MPEG2")) {
                                b2 = 2;
                            } else {
                                b2 = -1;
                            }
                            break;
                        case 1950749482:
                            if (str4.equals("A_EAC3")) {
                                b2 = 16;
                            } else {
                                b2 = -1;
                            }
                            break;
                        case 1950789798:
                            if (str4.equals("A_FLAC")) {
                                b2 = 21;
                            } else {
                                b2 = -1;
                            }
                            break;
                        case 1951062397:
                            if (str4.equals("A_OPUS")) {
                                b2 = 11;
                            } else {
                                b2 = -1;
                            }
                            break;
                        default:
                            b2 = -1;
                            break;
                    }
                    i7 = 4096;
                    str5 = "video/x-unknown";
                    switch (b2) {
                        case 0:
                            str5 = "video/x-vnd.on2.vp8";
                            str6 = str5;
                            iH = -1;
                            i23 = iH;
                            str9 = str6;
                            i7 = -1;
                            i24 = i7;
                            i25 = i23;
                            list2 = null;
                            boolean z1116 = vf2Var.M;
                            if (true != vf2Var.L) {
                                i26 = 0;
                            } else {
                                i26 = 2;
                            }
                            i27 = (z1116 ? 1 : 0) | i26;
                            if (wh1.e0(str9)) {
                                if (wh1.A0(str9)) {
                                    if (vf2Var.n == 0) {
                                        i32 = vf2Var.l;
                                        i29 = -1;
                                        if (i32 == -1) {
                                            i32 = vf2Var.j;
                                        }
                                        vf2Var.l = i32;
                                        i33 = vf2Var.m;
                                        if (i33 == -1) {
                                            i33 = vf2Var.k;
                                        }
                                        vf2Var.m = i33;
                                    } else {
                                        i29 = -1;
                                    }
                                    i30 = vf2Var.l;
                                    if (i30 != i29) {
                                        f = -1.0f;
                                    } else {
                                        f = -1.0f;
                                    }
                                    if (vf2Var.q) {
                                        if (vf2Var.w != -1.0f) {
                                            bArr5 = null;
                                        } else {
                                            bArr5 = null;
                                        }
                                        kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                    } else {
                                        kk2Var = null;
                                    }
                                    nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                    i28 = 2;
                                } else {
                                    if ("application/x-subrip".equals(str9)) {
                                        nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                    } else {
                                        if ("application/vobsub".equals(str9)) {
                                        }
                                        nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                    }
                                    i28 = 3;
                                }
                                break;
                            } else {
                                nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                                i28 = 1;
                            }
                            ni2 ni2VarO1112 = yh2Var.o(vf2Var.f7922b, i28);
                            vf2Var.O = ni2VarO1112;
                            ni2VarO1112.a(nd2Var);
                            wf2Var3 = wf2Var4;
                            SparseArray<vf2> sparseArray1112 = wf2Var3.f8149b;
                            vf2 vf2Var1115 = wf2Var3.s;
                            sparseArray1112.put(vf2Var1115.f7922b, vf2Var1115);
                            wf2Var3.s = null;
                            return true;
                        case 1:
                            str5 = "video/x-vnd.on2.vp9";
                            str6 = str5;
                            iH = -1;
                            i23 = iH;
                            str9 = str6;
                            i7 = -1;
                            i24 = i7;
                            i25 = i23;
                            list2 = null;
                            boolean z1117 = vf2Var.M;
                            if (true != vf2Var.L) {
                                i26 = 0;
                            } else {
                                i26 = 2;
                            }
                            i27 = (z1117 ? 1 : 0) | i26;
                            if (wh1.e0(str9)) {
                                if (wh1.A0(str9)) {
                                    if (vf2Var.n == 0) {
                                        i32 = vf2Var.l;
                                        i29 = -1;
                                        if (i32 == -1) {
                                            i32 = vf2Var.j;
                                        }
                                        vf2Var.l = i32;
                                        i33 = vf2Var.m;
                                        if (i33 == -1) {
                                            i33 = vf2Var.k;
                                        }
                                        vf2Var.m = i33;
                                    } else {
                                        i29 = -1;
                                    }
                                    i30 = vf2Var.l;
                                    if (i30 != i29) {
                                        f = -1.0f;
                                    } else {
                                        f = -1.0f;
                                    }
                                    if (vf2Var.q) {
                                        if (vf2Var.w != -1.0f) {
                                            bArr5 = null;
                                        } else {
                                            bArr5 = null;
                                        }
                                        kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                    } else {
                                        kk2Var = null;
                                    }
                                    nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                    i28 = 2;
                                } else {
                                    if ("application/x-subrip".equals(str9)) {
                                        nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                    } else {
                                        if ("application/vobsub".equals(str9)) {
                                        }
                                        nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                    }
                                    i28 = 3;
                                }
                                break;
                            } else {
                                nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                                i28 = 1;
                            }
                            ni2 ni2VarO1113 = yh2Var.o(vf2Var.f7922b, i28);
                            vf2Var.O = ni2VarO1113;
                            ni2VarO1113.a(nd2Var);
                            wf2Var3 = wf2Var4;
                            SparseArray<vf2> sparseArray1113 = wf2Var3.f8149b;
                            vf2 vf2Var1116 = wf2Var3.s;
                            sparseArray1113.put(vf2Var1116.f7922b, vf2Var1116);
                            wf2Var3.s = null;
                            return true;
                        case 2:
                            str5 = "video/mpeg2";
                            str6 = str5;
                            iH = -1;
                            i23 = iH;
                            str9 = str6;
                            i7 = -1;
                            i24 = i7;
                            i25 = i23;
                            list2 = null;
                            boolean z1118 = vf2Var.M;
                            if (true != vf2Var.L) {
                                i26 = 0;
                            } else {
                                i26 = 2;
                            }
                            i27 = (z1118 ? 1 : 0) | i26;
                            if (wh1.e0(str9)) {
                                if (wh1.A0(str9)) {
                                    if (vf2Var.n == 0) {
                                        i32 = vf2Var.l;
                                        i29 = -1;
                                        if (i32 == -1) {
                                            i32 = vf2Var.j;
                                        }
                                        vf2Var.l = i32;
                                        i33 = vf2Var.m;
                                        if (i33 == -1) {
                                            i33 = vf2Var.k;
                                        }
                                        vf2Var.m = i33;
                                    } else {
                                        i29 = -1;
                                    }
                                    i30 = vf2Var.l;
                                    if (i30 != i29) {
                                        f = -1.0f;
                                    } else {
                                        f = -1.0f;
                                    }
                                    if (vf2Var.q) {
                                        if (vf2Var.w != -1.0f) {
                                            bArr5 = null;
                                        } else {
                                            bArr5 = null;
                                        }
                                        kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                    } else {
                                        kk2Var = null;
                                    }
                                    nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                    i28 = 2;
                                } else {
                                    if ("application/x-subrip".equals(str9)) {
                                        nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                    } else {
                                        if ("application/vobsub".equals(str9)) {
                                        }
                                        nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                    }
                                    i28 = 3;
                                }
                                break;
                            } else {
                                nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                                i28 = 1;
                            }
                            ni2 ni2VarO1114 = yh2Var.o(vf2Var.f7922b, i28);
                            vf2Var.O = ni2VarO1114;
                            ni2VarO1114.a(nd2Var);
                            wf2Var3 = wf2Var4;
                            SparseArray<vf2> sparseArray1114 = wf2Var3.f8149b;
                            vf2 vf2Var1117 = wf2Var3.s;
                            sparseArray1114.put(vf2Var1117.f7922b, vf2Var1117);
                            wf2Var3.s = null;
                            return true;
                        case 3:
                        case 4:
                        case 5:
                            bArr = vf2Var.h;
                            if (bArr == null) {
                                listSingletonList = null;
                            } else {
                                listSingletonList = Collections.singletonList(bArr);
                            }
                            str5 = "video/mp4v-es";
                            listSingletonList2 = listSingletonList;
                            str8 = str5;
                            i20 = -1;
                            list3 = listSingletonList2;
                            list2 = list3;
                            i24 = i20;
                            str9 = str8;
                            i25 = -1;
                            boolean z1119 = vf2Var.M;
                            if (true != vf2Var.L) {
                                i26 = 0;
                            } else {
                                i26 = 2;
                            }
                            i27 = (z1119 ? 1 : 0) | i26;
                            if (wh1.e0(str9)) {
                                if (wh1.A0(str9)) {
                                    if (vf2Var.n == 0) {
                                        i32 = vf2Var.l;
                                        i29 = -1;
                                        if (i32 == -1) {
                                            i32 = vf2Var.j;
                                        }
                                        vf2Var.l = i32;
                                        i33 = vf2Var.m;
                                        if (i33 == -1) {
                                            i33 = vf2Var.k;
                                        }
                                        vf2Var.m = i33;
                                    } else {
                                        i29 = -1;
                                    }
                                    i30 = vf2Var.l;
                                    if (i30 != i29) {
                                        f = -1.0f;
                                    } else {
                                        f = -1.0f;
                                    }
                                    if (vf2Var.q) {
                                        if (vf2Var.w != -1.0f) {
                                            bArr5 = null;
                                        } else {
                                            bArr5 = null;
                                        }
                                        kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                    } else {
                                        kk2Var = null;
                                    }
                                    nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                    i28 = 2;
                                } else {
                                    if ("application/x-subrip".equals(str9)) {
                                        nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                    } else {
                                        if ("application/vobsub".equals(str9)) {
                                        }
                                        nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                    }
                                    i28 = 3;
                                }
                                break;
                            } else {
                                nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                                i28 = 1;
                            }
                            ni2 ni2VarO1115 = yh2Var.o(vf2Var.f7922b, i28);
                            vf2Var.O = ni2VarO1115;
                            ni2VarO1115.a(nd2Var);
                            wf2Var3 = wf2Var4;
                            SparseArray<vf2> sparseArray1115 = wf2Var3.f8149b;
                            vf2 vf2Var1118 = wf2Var3.s;
                            sparseArray1115.put(vf2Var1118.f7922b, vf2Var1118);
                            wf2Var3.s = null;
                            return true;
                        case 6:
                            ik2 ik2VarA2 = ik2.a(new dk2(vf2Var.h));
                            list = ik2VarA2.f5215a;
                            vf2Var.P = ik2VarA2.f5216b;
                            str7 = "video/avc";
                            str5 = str7;
                            listSingletonList2 = list;
                            str8 = str5;
                            i20 = -1;
                            list3 = listSingletonList2;
                            list2 = list3;
                            i24 = i20;
                            str9 = str8;
                            i25 = -1;
                            boolean z11110 = vf2Var.M;
                            if (true != vf2Var.L) {
                                i26 = 0;
                            } else {
                                i26 = 2;
                            }
                            i27 = (z11110 ? 1 : 0) | i26;
                            if (wh1.e0(str9)) {
                                if (wh1.A0(str9)) {
                                    if (vf2Var.n == 0) {
                                        i32 = vf2Var.l;
                                        i29 = -1;
                                        if (i32 == -1) {
                                            i32 = vf2Var.j;
                                        }
                                        vf2Var.l = i32;
                                        i33 = vf2Var.m;
                                        if (i33 == -1) {
                                            i33 = vf2Var.k;
                                        }
                                        vf2Var.m = i33;
                                    } else {
                                        i29 = -1;
                                    }
                                    i30 = vf2Var.l;
                                    if (i30 != i29) {
                                        f = -1.0f;
                                    } else {
                                        f = -1.0f;
                                    }
                                    if (vf2Var.q) {
                                        if (vf2Var.w != -1.0f) {
                                            bArr5 = null;
                                        } else {
                                            bArr5 = null;
                                        }
                                        kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                    } else {
                                        kk2Var = null;
                                    }
                                    nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                    i28 = 2;
                                } else {
                                    if ("application/x-subrip".equals(str9)) {
                                        nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                    } else {
                                        if ("application/vobsub".equals(str9)) {
                                        }
                                        nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                    }
                                    i28 = 3;
                                }
                                break;
                            } else {
                                nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                                i28 = 1;
                            }
                            ni2 ni2VarO1116 = yh2Var.o(vf2Var.f7922b, i28);
                            vf2Var.O = ni2VarO1116;
                            ni2VarO1116.a(nd2Var);
                            wf2Var3 = wf2Var4;
                            SparseArray<vf2> sparseArray1116 = wf2Var3.f8149b;
                            vf2 vf2Var1119 = wf2Var3.s;
                            sparseArray1116.put(vf2Var1119.f7922b, vf2Var1119);
                            wf2Var3.s = null;
                            return true;
                        case 7:
                            nk2 nk2VarA2 = nk2.a(new dk2(vf2Var.h));
                            list = nk2VarA2.f6296a;
                            vf2Var.P = nk2VarA2.f6297b;
                            str7 = "video/hevc";
                            str5 = str7;
                            listSingletonList2 = list;
                            str8 = str5;
                            i20 = -1;
                            list3 = listSingletonList2;
                            list2 = list3;
                            i24 = i20;
                            str9 = str8;
                            i25 = -1;
                            boolean z11111 = vf2Var.M;
                            if (true != vf2Var.L) {
                                i26 = 0;
                            } else {
                                i26 = 2;
                            }
                            i27 = (z11111 ? 1 : 0) | i26;
                            if (wh1.e0(str9)) {
                                if (wh1.A0(str9)) {
                                    if (vf2Var.n == 0) {
                                        i32 = vf2Var.l;
                                        i29 = -1;
                                        if (i32 == -1) {
                                            i32 = vf2Var.j;
                                        }
                                        vf2Var.l = i32;
                                        i33 = vf2Var.m;
                                        if (i33 == -1) {
                                            i33 = vf2Var.k;
                                        }
                                        vf2Var.m = i33;
                                    } else {
                                        i29 = -1;
                                    }
                                    i30 = vf2Var.l;
                                    if (i30 != i29) {
                                        f = -1.0f;
                                    } else {
                                        f = -1.0f;
                                    }
                                    if (vf2Var.q) {
                                        if (vf2Var.w != -1.0f) {
                                            bArr5 = null;
                                        } else {
                                            bArr5 = null;
                                        }
                                        kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                    } else {
                                        kk2Var = null;
                                    }
                                    nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                    i28 = 2;
                                } else {
                                    if ("application/x-subrip".equals(str9)) {
                                        nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                    } else {
                                        if ("application/vobsub".equals(str9)) {
                                        }
                                        nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                    }
                                    i28 = 3;
                                }
                                break;
                            } else {
                                nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                                i28 = 1;
                            }
                            ni2 ni2VarO1117 = yh2Var.o(vf2Var.f7922b, i28);
                            vf2Var.O = ni2VarO1117;
                            ni2VarO1117.a(nd2Var);
                            wf2Var3 = wf2Var4;
                            SparseArray<vf2> sparseArray1117 = wf2Var3.f8149b;
                            vf2 vf2Var11110 = wf2Var3.s;
                            sparseArray1117.put(vf2Var11110.f7922b, vf2Var11110);
                            wf2Var3.s = null;
                            return true;
                        case 8:
                            bArr2 = vf2Var.h;
                            if (16 <= bArr2.length) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            wh1.Y(z3);
                            if ((((((long) bArr2[18]) & 255) << 16) | (((long) bArr2[16]) & 255) | ((((long) bArr2[17]) & 255) << 8) | ((((long) bArr2[19]) & 255) << 24)) != 826496599) {
                                listSingletonList3 = null;
                            } else {
                                i8 = 40;
                                while (true) {
                                    length = bArr2.length;
                                    if (i8 >= length - 4) {
                                        throw new qd2("Failed to find FourCC VC1 initialization data");
                                    }
                                    if (bArr2[i8] != 0) {
                                    }
                                    i8++;
                                }
                            }
                            if (listSingletonList3 != null) {
                                str5 = "video/wvc1";
                                listSingletonList2 = listSingletonList3;
                            } else {
                                Log.w("MatroskaExtractor", "Unsupported FourCC. Setting mimeType to video/x-unknown");
                                listSingletonList2 = listSingletonList3;
                            }
                            str8 = str5;
                            i20 = -1;
                            list3 = listSingletonList2;
                            list2 = list3;
                            i24 = i20;
                            str9 = str8;
                            i25 = -1;
                            boolean z11112 = vf2Var.M;
                            if (true != vf2Var.L) {
                                i26 = 0;
                            } else {
                                i26 = 2;
                            }
                            i27 = (z11112 ? 1 : 0) | i26;
                            if (wh1.e0(str9)) {
                                if (wh1.A0(str9)) {
                                    if (vf2Var.n == 0) {
                                        i32 = vf2Var.l;
                                        i29 = -1;
                                        if (i32 == -1) {
                                            i32 = vf2Var.j;
                                        }
                                        vf2Var.l = i32;
                                        i33 = vf2Var.m;
                                        if (i33 == -1) {
                                            i33 = vf2Var.k;
                                        }
                                        vf2Var.m = i33;
                                    } else {
                                        i29 = -1;
                                    }
                                    i30 = vf2Var.l;
                                    if (i30 != i29) {
                                        f = -1.0f;
                                    } else {
                                        f = -1.0f;
                                    }
                                    if (vf2Var.q) {
                                        if (vf2Var.w != -1.0f) {
                                            bArr5 = null;
                                        } else {
                                            bArr5 = null;
                                        }
                                        kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                    } else {
                                        kk2Var = null;
                                    }
                                    nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                    i28 = 2;
                                } else {
                                    if ("application/x-subrip".equals(str9)) {
                                        nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                    } else {
                                        if ("application/vobsub".equals(str9)) {
                                        }
                                        nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                    }
                                    i28 = 3;
                                }
                                break;
                            } else {
                                nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                                i28 = 1;
                            }
                            ni2 ni2VarO1118 = yh2Var.o(vf2Var.f7922b, i28);
                            vf2Var.O = ni2VarO1118;
                            ni2VarO1118.a(nd2Var);
                            wf2Var3 = wf2Var4;
                            SparseArray<vf2> sparseArray1118 = wf2Var3.f8149b;
                            vf2 vf2Var11111 = wf2Var3.s;
                            sparseArray1118.put(vf2Var11111.f7922b, vf2Var11111);
                            wf2Var3.s = null;
                            return true;
                        case 9:
                            str6 = str5;
                            iH = -1;
                            i23 = iH;
                            str9 = str6;
                            i7 = -1;
                            i24 = i7;
                            i25 = i23;
                            list2 = null;
                            boolean z11113 = vf2Var.M;
                            if (true != vf2Var.L) {
                                i26 = 0;
                            } else {
                                i26 = 2;
                            }
                            i27 = (z11113 ? 1 : 0) | i26;
                            if (wh1.e0(str9)) {
                                if (wh1.A0(str9)) {
                                    if (vf2Var.n == 0) {
                                        i32 = vf2Var.l;
                                        i29 = -1;
                                        if (i32 == -1) {
                                            i32 = vf2Var.j;
                                        }
                                        vf2Var.l = i32;
                                        i33 = vf2Var.m;
                                        if (i33 == -1) {
                                            i33 = vf2Var.k;
                                        }
                                        vf2Var.m = i33;
                                    } else {
                                        i29 = -1;
                                    }
                                    i30 = vf2Var.l;
                                    if (i30 != i29) {
                                        f = -1.0f;
                                    } else {
                                        f = -1.0f;
                                    }
                                    if (vf2Var.q) {
                                        if (vf2Var.w != -1.0f) {
                                            bArr5 = null;
                                        } else {
                                            bArr5 = null;
                                        }
                                        kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                    } else {
                                        kk2Var = null;
                                    }
                                    nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                    i28 = 2;
                                } else {
                                    if ("application/x-subrip".equals(str9)) {
                                        nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                    } else {
                                        if ("application/vobsub".equals(str9)) {
                                        }
                                        nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                    }
                                    i28 = 3;
                                }
                                break;
                            } else {
                                nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                                i28 = 1;
                            }
                            ni2 ni2VarO1119 = yh2Var.o(vf2Var.f7922b, i28);
                            vf2Var.O = ni2VarO1119;
                            ni2VarO1119.a(nd2Var);
                            wf2Var3 = wf2Var4;
                            SparseArray<vf2> sparseArray1119 = wf2Var3.f8149b;
                            vf2 vf2Var11112 = wf2Var3.s;
                            sparseArray1119.put(vf2Var11112.f7922b, vf2Var11112);
                            wf2Var3.s = null;
                            return true;
                        case 10:
                            bArr3 = vf2Var.h;
                            if (bArr3[0] != 2) {
                                throw new qd2("Error parsing vorbis codec private");
                            }
                            i9 = 0;
                            i10 = 1;
                            while (true) {
                                i11 = bArr3[i10];
                                if (i11 == -1) {
                                    i9 += 255;
                                    i10++;
                                } else {
                                    i12 = i9 + i11;
                                    i13 = i10 + 1;
                                    i14 = 0;
                                    while (true) {
                                        i15 = bArr3[i13];
                                        if (i15 != -1) {
                                            i16 = i13 + 1;
                                            i17 = i14 + i15;
                                            if (bArr3[i16] != 1) {
                                                throw new qd2("Error parsing vorbis codec private");
                                            }
                                            bArr4 = new byte[i12];
                                            System.arraycopy(bArr3, i16, bArr4, 0, i12);
                                            i18 = i16 + i12;
                                            if (bArr3[i18] != 3) {
                                                throw new qd2("Error parsing vorbis codec private");
                                            }
                                            i19 = i18 + i17;
                                            if (bArr3[i19] != 5) {
                                                throw new qd2("Error parsing vorbis codec private");
                                            }
                                            int length3 = bArr3.length - i19;
                                            byte[] bArr9 = new byte[length3];
                                            System.arraycopy(bArr3, i19, bArr9, 0, length3);
                                            ArrayList arrayList3 = new ArrayList(2);
                                            arrayList3.add(bArr4);
                                            arrayList3.add(bArr9);
                                            i20 = 8192;
                                            str8 = "audio/vorbis";
                                            list3 = arrayList3;
                                            list2 = list3;
                                            i24 = i20;
                                            str9 = str8;
                                            i25 = -1;
                                            boolean z11114 = vf2Var.M;
                                            if (true != vf2Var.L) {
                                                i26 = 0;
                                            } else {
                                                i26 = 2;
                                            }
                                            i27 = (z11114 ? 1 : 0) | i26;
                                            if (wh1.e0(str9)) {
                                                if (wh1.A0(str9)) {
                                                    if (vf2Var.n == 0) {
                                                        i32 = vf2Var.l;
                                                        i29 = -1;
                                                        if (i32 == -1) {
                                                            i32 = vf2Var.j;
                                                        }
                                                        vf2Var.l = i32;
                                                        i33 = vf2Var.m;
                                                        if (i33 == -1) {
                                                            i33 = vf2Var.k;
                                                        }
                                                        vf2Var.m = i33;
                                                    } else {
                                                        i29 = -1;
                                                    }
                                                    i30 = vf2Var.l;
                                                    if (i30 != i29) {
                                                        f = -1.0f;
                                                    } else {
                                                        f = -1.0f;
                                                    }
                                                    if (vf2Var.q) {
                                                        if (vf2Var.w != -1.0f) {
                                                            bArr5 = null;
                                                        } else {
                                                            bArr5 = null;
                                                        }
                                                        kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                                    } else {
                                                        kk2Var = null;
                                                    }
                                                    nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                                    i28 = 2;
                                                } else {
                                                    if ("application/x-subrip".equals(str9)) {
                                                        nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                                    } else {
                                                        if ("application/vobsub".equals(str9)) {
                                                        }
                                                        nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                                    }
                                                    i28 = 3;
                                                }
                                                break;
                                            } else {
                                                nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                                                i28 = 1;
                                            }
                                            ni2 ni2VarO11110 = yh2Var.o(vf2Var.f7922b, i28);
                                            vf2Var.O = ni2VarO11110;
                                            ni2VarO11110.a(nd2Var);
                                            wf2Var3 = wf2Var4;
                                            SparseArray<vf2> sparseArray11110 = wf2Var3.f8149b;
                                            vf2 vf2Var11113 = wf2Var3.s;
                                            sparseArray11110.put(vf2Var11113.f7922b, vf2Var11113);
                                            wf2Var3.s = null;
                                            return true;
                                        }
                                        i14 += 255;
                                        i13++;
                                    }
                                }
                            }
                            break;
                        case 11:
                            ArrayList arrayList4 = new ArrayList(3);
                            arrayList4.add(vf2Var.h);
                            arrayList4.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(vf2Var.J).array());
                            arrayList4.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(vf2Var.K).array());
                            i20 = 5760;
                            str8 = "audio/opus";
                            list3 = arrayList4;
                            list2 = list3;
                            i24 = i20;
                            str9 = str8;
                            i25 = -1;
                            boolean z11115 = vf2Var.M;
                            if (true != vf2Var.L) {
                                i26 = 0;
                            } else {
                                i26 = 2;
                            }
                            i27 = (z11115 ? 1 : 0) | i26;
                            if (wh1.e0(str9)) {
                                if (wh1.A0(str9)) {
                                    if (vf2Var.n == 0) {
                                        i32 = vf2Var.l;
                                        i29 = -1;
                                        if (i32 == -1) {
                                            i32 = vf2Var.j;
                                        }
                                        vf2Var.l = i32;
                                        i33 = vf2Var.m;
                                        if (i33 == -1) {
                                            i33 = vf2Var.k;
                                        }
                                        vf2Var.m = i33;
                                    } else {
                                        i29 = -1;
                                    }
                                    i30 = vf2Var.l;
                                    if (i30 != i29) {
                                        f = -1.0f;
                                    } else {
                                        f = -1.0f;
                                    }
                                    if (vf2Var.q) {
                                        if (vf2Var.w != -1.0f) {
                                            bArr5 = null;
                                        } else {
                                            bArr5 = null;
                                        }
                                        kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                    } else {
                                        kk2Var = null;
                                    }
                                    nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                    i28 = 2;
                                } else {
                                    if ("application/x-subrip".equals(str9)) {
                                        nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                    } else {
                                        if ("application/vobsub".equals(str9)) {
                                        }
                                        nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                    }
                                    i28 = 3;
                                }
                                break;
                            } else {
                                nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                                i28 = 1;
                            }
                            ni2 ni2VarO11111 = yh2Var.o(vf2Var.f7922b, i28);
                            vf2Var.O = ni2VarO11111;
                            ni2VarO11111.a(nd2Var);
                            wf2Var3 = wf2Var4;
                            SparseArray<vf2> sparseArray11111 = wf2Var3.f8149b;
                            vf2 vf2Var11114 = wf2Var3.s;
                            sparseArray11111.put(vf2Var11114.f7922b, vf2Var11114);
                            wf2Var3.s = null;
                            return true;
                        case 12:
                            str5 = "audio/mp4a-latm";
                            listSingletonList2 = Collections.singletonList(vf2Var.h);
                            str8 = str5;
                            i20 = -1;
                            list3 = listSingletonList2;
                            list2 = list3;
                            i24 = i20;
                            str9 = str8;
                            i25 = -1;
                            boolean z11116 = vf2Var.M;
                            if (true != vf2Var.L) {
                                i26 = 0;
                            } else {
                                i26 = 2;
                            }
                            i27 = (z11116 ? 1 : 0) | i26;
                            if (wh1.e0(str9)) {
                                if (wh1.A0(str9)) {
                                    if (vf2Var.n == 0) {
                                        i32 = vf2Var.l;
                                        i29 = -1;
                                        if (i32 == -1) {
                                            i32 = vf2Var.j;
                                        }
                                        vf2Var.l = i32;
                                        i33 = vf2Var.m;
                                        if (i33 == -1) {
                                            i33 = vf2Var.k;
                                        }
                                        vf2Var.m = i33;
                                    } else {
                                        i29 = -1;
                                    }
                                    i30 = vf2Var.l;
                                    if (i30 != i29) {
                                        f = -1.0f;
                                    } else {
                                        f = -1.0f;
                                    }
                                    if (vf2Var.q) {
                                        if (vf2Var.w != -1.0f) {
                                            bArr5 = null;
                                        } else {
                                            bArr5 = null;
                                        }
                                        kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                    } else {
                                        kk2Var = null;
                                    }
                                    nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                    i28 = 2;
                                } else {
                                    if ("application/x-subrip".equals(str9)) {
                                        nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                    } else {
                                        if ("application/vobsub".equals(str9)) {
                                        }
                                        nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                    }
                                    i28 = 3;
                                }
                                break;
                            } else {
                                nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                                i28 = 1;
                            }
                            ni2 ni2VarO11112 = yh2Var.o(vf2Var.f7922b, i28);
                            vf2Var.O = ni2VarO11112;
                            ni2VarO11112.a(nd2Var);
                            wf2Var3 = wf2Var4;
                            SparseArray<vf2> sparseArray11112 = wf2Var3.f8149b;
                            vf2 vf2Var11115 = wf2Var3.s;
                            sparseArray11112.put(vf2Var11115.f7922b, vf2Var11115);
                            wf2Var3.s = null;
                            return true;
                        case 13:
                            str9 = "audio/mpeg-L2";
                            i23 = -1;
                            i24 = i7;
                            i25 = i23;
                            list2 = null;
                            boolean z11117 = vf2Var.M;
                            if (true != vf2Var.L) {
                                i26 = 0;
                            } else {
                                i26 = 2;
                            }
                            i27 = (z11117 ? 1 : 0) | i26;
                            if (wh1.e0(str9)) {
                                if (wh1.A0(str9)) {
                                    if (vf2Var.n == 0) {
                                        i32 = vf2Var.l;
                                        i29 = -1;
                                        if (i32 == -1) {
                                            i32 = vf2Var.j;
                                        }
                                        vf2Var.l = i32;
                                        i33 = vf2Var.m;
                                        if (i33 == -1) {
                                            i33 = vf2Var.k;
                                        }
                                        vf2Var.m = i33;
                                    } else {
                                        i29 = -1;
                                    }
                                    i30 = vf2Var.l;
                                    if (i30 != i29) {
                                        f = -1.0f;
                                    } else {
                                        f = -1.0f;
                                    }
                                    if (vf2Var.q) {
                                        if (vf2Var.w != -1.0f) {
                                            bArr5 = null;
                                        } else {
                                            bArr5 = null;
                                        }
                                        kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                    } else {
                                        kk2Var = null;
                                    }
                                    nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                    i28 = 2;
                                } else {
                                    if ("application/x-subrip".equals(str9)) {
                                        nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                    } else {
                                        if ("application/vobsub".equals(str9)) {
                                        }
                                        nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                    }
                                    i28 = 3;
                                }
                                break;
                            } else {
                                nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                                i28 = 1;
                            }
                            ni2 ni2VarO11113 = yh2Var.o(vf2Var.f7922b, i28);
                            vf2Var.O = ni2VarO11113;
                            ni2VarO11113.a(nd2Var);
                            wf2Var3 = wf2Var4;
                            SparseArray<vf2> sparseArray11113 = wf2Var3.f8149b;
                            vf2 vf2Var11116 = wf2Var3.s;
                            sparseArray11113.put(vf2Var11116.f7922b, vf2Var11116);
                            wf2Var3.s = null;
                            return true;
                        case 14:
                            str9 = "audio/mpeg";
                            i23 = -1;
                            i24 = i7;
                            i25 = i23;
                            list2 = null;
                            boolean z11118 = vf2Var.M;
                            if (true != vf2Var.L) {
                                i26 = 0;
                            } else {
                                i26 = 2;
                            }
                            i27 = (z11118 ? 1 : 0) | i26;
                            if (wh1.e0(str9)) {
                                if (wh1.A0(str9)) {
                                    if (vf2Var.n == 0) {
                                        i32 = vf2Var.l;
                                        i29 = -1;
                                        if (i32 == -1) {
                                            i32 = vf2Var.j;
                                        }
                                        vf2Var.l = i32;
                                        i33 = vf2Var.m;
                                        if (i33 == -1) {
                                            i33 = vf2Var.k;
                                        }
                                        vf2Var.m = i33;
                                    } else {
                                        i29 = -1;
                                    }
                                    i30 = vf2Var.l;
                                    if (i30 != i29) {
                                        f = -1.0f;
                                    } else {
                                        f = -1.0f;
                                    }
                                    if (vf2Var.q) {
                                        if (vf2Var.w != -1.0f) {
                                            bArr5 = null;
                                        } else {
                                            bArr5 = null;
                                        }
                                        kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                    } else {
                                        kk2Var = null;
                                    }
                                    nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                    i28 = 2;
                                } else {
                                    if ("application/x-subrip".equals(str9)) {
                                        nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                    } else {
                                        if ("application/vobsub".equals(str9)) {
                                        }
                                        nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                    }
                                    i28 = 3;
                                }
                                break;
                            } else {
                                nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                                i28 = 1;
                            }
                            ni2 ni2VarO11114 = yh2Var.o(vf2Var.f7922b, i28);
                            vf2Var.O = ni2VarO11114;
                            ni2VarO11114.a(nd2Var);
                            wf2Var3 = wf2Var4;
                            SparseArray<vf2> sparseArray11114 = wf2Var3.f8149b;
                            vf2 vf2Var11117 = wf2Var3.s;
                            sparseArray11114.put(vf2Var11117.f7922b, vf2Var11117);
                            wf2Var3.s = null;
                            return true;
                        case 15:
                            str5 = "audio/ac3";
                            str6 = str5;
                            iH = -1;
                            i23 = iH;
                            str9 = str6;
                            i7 = -1;
                            i24 = i7;
                            i25 = i23;
                            list2 = null;
                            boolean z11119 = vf2Var.M;
                            if (true != vf2Var.L) {
                                i26 = 0;
                            } else {
                                i26 = 2;
                            }
                            i27 = (z11119 ? 1 : 0) | i26;
                            if (wh1.e0(str9)) {
                                if (wh1.A0(str9)) {
                                    if (vf2Var.n == 0) {
                                        i32 = vf2Var.l;
                                        i29 = -1;
                                        if (i32 == -1) {
                                            i32 = vf2Var.j;
                                        }
                                        vf2Var.l = i32;
                                        i33 = vf2Var.m;
                                        if (i33 == -1) {
                                            i33 = vf2Var.k;
                                        }
                                        vf2Var.m = i33;
                                    } else {
                                        i29 = -1;
                                    }
                                    i30 = vf2Var.l;
                                    if (i30 != i29) {
                                        f = -1.0f;
                                    } else {
                                        f = -1.0f;
                                    }
                                    if (vf2Var.q) {
                                        if (vf2Var.w != -1.0f) {
                                            bArr5 = null;
                                        } else {
                                            bArr5 = null;
                                        }
                                        kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                    } else {
                                        kk2Var = null;
                                    }
                                    nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                    i28 = 2;
                                } else {
                                    if ("application/x-subrip".equals(str9)) {
                                        nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                    } else {
                                        if ("application/vobsub".equals(str9)) {
                                        }
                                        nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                    }
                                    i28 = 3;
                                }
                                break;
                            } else {
                                nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                                i28 = 1;
                            }
                            ni2 ni2VarO11115 = yh2Var.o(vf2Var.f7922b, i28);
                            vf2Var.O = ni2VarO11115;
                            ni2VarO11115.a(nd2Var);
                            wf2Var3 = wf2Var4;
                            SparseArray<vf2> sparseArray11115 = wf2Var3.f8149b;
                            vf2 vf2Var11118 = wf2Var3.s;
                            sparseArray11115.put(vf2Var11118.f7922b, vf2Var11118);
                            wf2Var3.s = null;
                            return true;
                        case 16:
                            str5 = "audio/eac3";
                            str6 = str5;
                            iH = -1;
                            i23 = iH;
                            str9 = str6;
                            i7 = -1;
                            i24 = i7;
                            i25 = i23;
                            list2 = null;
                            boolean z111110 = vf2Var.M;
                            if (true != vf2Var.L) {
                                i26 = 0;
                            } else {
                                i26 = 2;
                            }
                            i27 = (z111110 ? 1 : 0) | i26;
                            if (wh1.e0(str9)) {
                                if (wh1.A0(str9)) {
                                    if (vf2Var.n == 0) {
                                        i32 = vf2Var.l;
                                        i29 = -1;
                                        if (i32 == -1) {
                                            i32 = vf2Var.j;
                                        }
                                        vf2Var.l = i32;
                                        i33 = vf2Var.m;
                                        if (i33 == -1) {
                                            i33 = vf2Var.k;
                                        }
                                        vf2Var.m = i33;
                                    } else {
                                        i29 = -1;
                                    }
                                    i30 = vf2Var.l;
                                    if (i30 != i29) {
                                        f = -1.0f;
                                    } else {
                                        f = -1.0f;
                                    }
                                    if (vf2Var.q) {
                                        if (vf2Var.w != -1.0f) {
                                            bArr5 = null;
                                        } else {
                                            bArr5 = null;
                                        }
                                        kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                    } else {
                                        kk2Var = null;
                                    }
                                    nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                    i28 = 2;
                                } else {
                                    if ("application/x-subrip".equals(str9)) {
                                        nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                    } else {
                                        if ("application/vobsub".equals(str9)) {
                                        }
                                        nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                    }
                                    i28 = 3;
                                }
                                break;
                            } else {
                                nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                                i28 = 1;
                            }
                            ni2 ni2VarO11116 = yh2Var.o(vf2Var.f7922b, i28);
                            vf2Var.O = ni2VarO11116;
                            ni2VarO11116.a(nd2Var);
                            wf2Var3 = wf2Var4;
                            SparseArray<vf2> sparseArray11116 = wf2Var3.f8149b;
                            vf2 vf2Var11119 = wf2Var3.s;
                            sparseArray11116.put(vf2Var11119.f7922b, vf2Var11119);
                            wf2Var3.s = null;
                            return true;
                        case 17:
                            str5 = "audio/true-hd";
                            str6 = str5;
                            iH = -1;
                            i23 = iH;
                            str9 = str6;
                            i7 = -1;
                            i24 = i7;
                            i25 = i23;
                            list2 = null;
                            boolean z111111 = vf2Var.M;
                            if (true != vf2Var.L) {
                                i26 = 0;
                            } else {
                                i26 = 2;
                            }
                            i27 = (z111111 ? 1 : 0) | i26;
                            if (wh1.e0(str9)) {
                                if (wh1.A0(str9)) {
                                    if (vf2Var.n == 0) {
                                        i32 = vf2Var.l;
                                        i29 = -1;
                                        if (i32 == -1) {
                                            i32 = vf2Var.j;
                                        }
                                        vf2Var.l = i32;
                                        i33 = vf2Var.m;
                                        if (i33 == -1) {
                                            i33 = vf2Var.k;
                                        }
                                        vf2Var.m = i33;
                                    } else {
                                        i29 = -1;
                                    }
                                    i30 = vf2Var.l;
                                    if (i30 != i29) {
                                        f = -1.0f;
                                    } else {
                                        f = -1.0f;
                                    }
                                    if (vf2Var.q) {
                                        if (vf2Var.w != -1.0f) {
                                            bArr5 = null;
                                        } else {
                                            bArr5 = null;
                                        }
                                        kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                    } else {
                                        kk2Var = null;
                                    }
                                    nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                    i28 = 2;
                                } else {
                                    if ("application/x-subrip".equals(str9)) {
                                        nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                    } else {
                                        if ("application/vobsub".equals(str9)) {
                                        }
                                        nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                    }
                                    i28 = 3;
                                }
                                break;
                            } else {
                                nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                                i28 = 1;
                            }
                            ni2 ni2VarO11117 = yh2Var.o(vf2Var.f7922b, i28);
                            vf2Var.O = ni2VarO11117;
                            ni2VarO11117.a(nd2Var);
                            wf2Var3 = wf2Var4;
                            SparseArray<vf2> sparseArray11117 = wf2Var3.f8149b;
                            vf2 vf2Var111110 = wf2Var3.s;
                            sparseArray11117.put(vf2Var111110.f7922b, vf2Var111110);
                            wf2Var3.s = null;
                            return true;
                        case 18:
                        case 19:
                            str5 = "audio/vnd.dts";
                            str6 = str5;
                            iH = -1;
                            i23 = iH;
                            str9 = str6;
                            i7 = -1;
                            i24 = i7;
                            i25 = i23;
                            list2 = null;
                            boolean z111112 = vf2Var.M;
                            if (true != vf2Var.L) {
                                i26 = 0;
                            } else {
                                i26 = 2;
                            }
                            i27 = (z111112 ? 1 : 0) | i26;
                            if (wh1.e0(str9)) {
                                if (wh1.A0(str9)) {
                                    if (vf2Var.n == 0) {
                                        i32 = vf2Var.l;
                                        i29 = -1;
                                        if (i32 == -1) {
                                            i32 = vf2Var.j;
                                        }
                                        vf2Var.l = i32;
                                        i33 = vf2Var.m;
                                        if (i33 == -1) {
                                            i33 = vf2Var.k;
                                        }
                                        vf2Var.m = i33;
                                    } else {
                                        i29 = -1;
                                    }
                                    i30 = vf2Var.l;
                                    if (i30 != i29) {
                                        f = -1.0f;
                                    } else {
                                        f = -1.0f;
                                    }
                                    if (vf2Var.q) {
                                        if (vf2Var.w != -1.0f) {
                                            bArr5 = null;
                                        } else {
                                            bArr5 = null;
                                        }
                                        kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                    } else {
                                        kk2Var = null;
                                    }
                                    nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                    i28 = 2;
                                } else {
                                    if ("application/x-subrip".equals(str9)) {
                                        nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                    } else {
                                        if ("application/vobsub".equals(str9)) {
                                        }
                                        nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                    }
                                    i28 = 3;
                                }
                                break;
                            } else {
                                nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                                i28 = 1;
                            }
                            ni2 ni2VarO11118 = yh2Var.o(vf2Var.f7922b, i28);
                            vf2Var.O = ni2VarO11118;
                            ni2VarO11118.a(nd2Var);
                            wf2Var3 = wf2Var4;
                            SparseArray<vf2> sparseArray11118 = wf2Var3.f8149b;
                            vf2 vf2Var111111 = wf2Var3.s;
                            sparseArray11118.put(vf2Var111111.f7922b, vf2Var111111);
                            wf2Var3.s = null;
                            return true;
                        case ModuleDescriptor.MODULE_VERSION /* 20 */:
                            str5 = "audio/vnd.dts.hd";
                            str6 = str5;
                            iH = -1;
                            i23 = iH;
                            str9 = str6;
                            i7 = -1;
                            i24 = i7;
                            i25 = i23;
                            list2 = null;
                            boolean z111113 = vf2Var.M;
                            if (true != vf2Var.L) {
                                i26 = 0;
                            } else {
                                i26 = 2;
                            }
                            i27 = (z111113 ? 1 : 0) | i26;
                            if (wh1.e0(str9)) {
                                if (wh1.A0(str9)) {
                                    if (vf2Var.n == 0) {
                                        i32 = vf2Var.l;
                                        i29 = -1;
                                        if (i32 == -1) {
                                            i32 = vf2Var.j;
                                        }
                                        vf2Var.l = i32;
                                        i33 = vf2Var.m;
                                        if (i33 == -1) {
                                            i33 = vf2Var.k;
                                        }
                                        vf2Var.m = i33;
                                    } else {
                                        i29 = -1;
                                    }
                                    i30 = vf2Var.l;
                                    if (i30 != i29) {
                                        f = -1.0f;
                                    } else {
                                        f = -1.0f;
                                    }
                                    if (vf2Var.q) {
                                        if (vf2Var.w != -1.0f) {
                                            bArr5 = null;
                                        } else {
                                            bArr5 = null;
                                        }
                                        kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                    } else {
                                        kk2Var = null;
                                    }
                                    nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                    i28 = 2;
                                } else {
                                    if ("application/x-subrip".equals(str9)) {
                                        nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                    } else {
                                        if ("application/vobsub".equals(str9)) {
                                        }
                                        nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                    }
                                    i28 = 3;
                                }
                                break;
                            } else {
                                nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                                i28 = 1;
                            }
                            ni2 ni2VarO11119 = yh2Var.o(vf2Var.f7922b, i28);
                            vf2Var.O = ni2VarO11119;
                            ni2VarO11119.a(nd2Var);
                            wf2Var3 = wf2Var4;
                            SparseArray<vf2> sparseArray11119 = wf2Var3.f8149b;
                            vf2 vf2Var111112 = wf2Var3.s;
                            sparseArray11119.put(vf2Var111112.f7922b, vf2Var111112);
                            wf2Var3.s = null;
                            return true;
                        case 21:
                            str5 = "audio/x-flac";
                            listSingletonList2 = Collections.singletonList(vf2Var.h);
                            str8 = str5;
                            i20 = -1;
                            list3 = listSingletonList2;
                            list2 = list3;
                            i24 = i20;
                            str9 = str8;
                            i25 = -1;
                            boolean z111114 = vf2Var.M;
                            if (true != vf2Var.L) {
                                i26 = 0;
                            } else {
                                i26 = 2;
                            }
                            i27 = (z111114 ? 1 : 0) | i26;
                            if (wh1.e0(str9)) {
                                if (wh1.A0(str9)) {
                                    if (vf2Var.n == 0) {
                                        i32 = vf2Var.l;
                                        i29 = -1;
                                        if (i32 == -1) {
                                            i32 = vf2Var.j;
                                        }
                                        vf2Var.l = i32;
                                        i33 = vf2Var.m;
                                        if (i33 == -1) {
                                            i33 = vf2Var.k;
                                        }
                                        vf2Var.m = i33;
                                    } else {
                                        i29 = -1;
                                    }
                                    i30 = vf2Var.l;
                                    if (i30 != i29) {
                                        f = -1.0f;
                                    } else {
                                        f = -1.0f;
                                    }
                                    if (vf2Var.q) {
                                        if (vf2Var.w != -1.0f) {
                                            bArr5 = null;
                                        } else {
                                            bArr5 = null;
                                        }
                                        kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                    } else {
                                        kk2Var = null;
                                    }
                                    nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                    i28 = 2;
                                } else {
                                    if ("application/x-subrip".equals(str9)) {
                                        nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                    } else {
                                        if ("application/vobsub".equals(str9)) {
                                        }
                                        nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                    }
                                    i28 = 3;
                                }
                                break;
                            } else {
                                nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                                i28 = 1;
                            }
                            ni2 ni2VarO111110 = yh2Var.o(vf2Var.f7922b, i28);
                            vf2Var.O = ni2VarO111110;
                            ni2VarO111110.a(nd2Var);
                            wf2Var3 = wf2Var4;
                            SparseArray<vf2> sparseArray111110 = wf2Var3.f8149b;
                            vf2 vf2Var111113 = wf2Var3.s;
                            sparseArray111110.put(vf2Var111113.f7922b, vf2Var111113);
                            wf2Var3.s = null;
                            return true;
                        case 22:
                            dk2Var = new dk2(vf2Var.h);
                            byte[] bArr10 = dk2Var.f4128a;
                            int i43 = dk2Var.f4129b;
                            int i44 = i43 + 1;
                            dk2Var.f4129b = i44;
                            byte b4 = bArr10[i43];
                            dk2Var.f4129b = i44 + 1;
                            i21 = ((bArr10[i44] & 255) << 8) | (b4 & 255);
                            if (i21 != 1) {
                                if (i21 == 65534) {
                                    dk2Var.f(24);
                                    jM = dk2Var.m();
                                    uuid = wf2.b0;
                                    if (jM == uuid.getMostSignificantBits()) {
                                    }
                                    break;
                                }
                                z4 = false;
                                if (z4) {
                                    iH = hk2.h(vf2Var.H);
                                    if (iH == 0) {
                                        i22 = vf2Var.H;
                                        sb = new StringBuilder(75);
                                        sb.append("Unsupported PCM bit depth: ");
                                        sb.append(i22);
                                        sb.append(". Setting mimeType to audio/x-unknown");
                                        string = sb.toString();
                                    }
                                    str6 = "audio/raw";
                                    i23 = iH;
                                    str9 = str6;
                                    i7 = -1;
                                    i24 = i7;
                                    i25 = i23;
                                    list2 = null;
                                    boolean z111115 = vf2Var.M;
                                    if (true != vf2Var.L) {
                                        i26 = 0;
                                    } else {
                                        i26 = 2;
                                    }
                                    i27 = (z111115 ? 1 : 0) | i26;
                                    if (wh1.e0(str9)) {
                                        if (wh1.A0(str9)) {
                                            if (vf2Var.n == 0) {
                                                i32 = vf2Var.l;
                                                i29 = -1;
                                                if (i32 == -1) {
                                                    i32 = vf2Var.j;
                                                }
                                                vf2Var.l = i32;
                                                i33 = vf2Var.m;
                                                if (i33 == -1) {
                                                    i33 = vf2Var.k;
                                                }
                                                vf2Var.m = i33;
                                            } else {
                                                i29 = -1;
                                            }
                                            i30 = vf2Var.l;
                                            if (i30 != i29) {
                                                f = -1.0f;
                                            } else {
                                                f = -1.0f;
                                            }
                                            if (vf2Var.q) {
                                                if (vf2Var.w != -1.0f) {
                                                    bArr5 = null;
                                                } else {
                                                    bArr5 = null;
                                                }
                                                kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                            } else {
                                                kk2Var = null;
                                            }
                                            nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                            i28 = 2;
                                        } else {
                                            if ("application/x-subrip".equals(str9)) {
                                                nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                            } else {
                                                if ("application/vobsub".equals(str9)) {
                                                }
                                                nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                            }
                                            i28 = 3;
                                        }
                                        break;
                                    } else {
                                        nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                                        i28 = 1;
                                    }
                                    ni2 ni2VarO111111 = yh2Var.o(vf2Var.f7922b, i28);
                                    vf2Var.O = ni2VarO111111;
                                    ni2VarO111111.a(nd2Var);
                                    wf2Var3 = wf2Var4;
                                    SparseArray<vf2> sparseArray111111 = wf2Var3.f8149b;
                                    vf2 vf2Var111114 = wf2Var3.s;
                                    sparseArray111111.put(vf2Var111114.f7922b, vf2Var111114);
                                    wf2Var3.s = null;
                                    return true;
                                }
                                string = "Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown";
                                Log.w("MatroskaExtractor", string);
                                str9 = "audio/x-unknown";
                                i7 = -1;
                                i23 = -1;
                                i24 = i7;
                                i25 = i23;
                                list2 = null;
                                boolean z111116 = vf2Var.M;
                                if (true != vf2Var.L) {
                                    i26 = 0;
                                } else {
                                    i26 = 2;
                                }
                                i27 = (z111116 ? 1 : 0) | i26;
                                if (wh1.e0(str9)) {
                                    if (wh1.A0(str9)) {
                                        if (vf2Var.n == 0) {
                                            i32 = vf2Var.l;
                                            i29 = -1;
                                            if (i32 == -1) {
                                                i32 = vf2Var.j;
                                            }
                                            vf2Var.l = i32;
                                            i33 = vf2Var.m;
                                            if (i33 == -1) {
                                                i33 = vf2Var.k;
                                            }
                                            vf2Var.m = i33;
                                        } else {
                                            i29 = -1;
                                        }
                                        i30 = vf2Var.l;
                                        if (i30 != i29) {
                                            f = -1.0f;
                                        } else {
                                            f = -1.0f;
                                        }
                                        if (vf2Var.q) {
                                            if (vf2Var.w != -1.0f) {
                                                bArr5 = null;
                                            } else {
                                                bArr5 = null;
                                            }
                                            kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                        } else {
                                            kk2Var = null;
                                        }
                                        nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                        i28 = 2;
                                    } else {
                                        if ("application/x-subrip".equals(str9)) {
                                            nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                        } else {
                                            if ("application/vobsub".equals(str9)) {
                                            }
                                            nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                        }
                                        i28 = 3;
                                    }
                                    break;
                                } else {
                                    nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                                    i28 = 1;
                                }
                                ni2 ni2VarO111112 = yh2Var.o(vf2Var.f7922b, i28);
                                vf2Var.O = ni2VarO111112;
                                ni2VarO111112.a(nd2Var);
                                wf2Var3 = wf2Var4;
                                SparseArray<vf2> sparseArray111112 = wf2Var3.f8149b;
                                vf2 vf2Var111115 = wf2Var3.s;
                                sparseArray111112.put(vf2Var111115.f7922b, vf2Var111115);
                                wf2Var3.s = null;
                                return true;
                            }
                            z4 = true;
                            if (z4) {
                                iH = hk2.h(vf2Var.H);
                                if (iH == 0) {
                                    i22 = vf2Var.H;
                                    sb = new StringBuilder(75);
                                    sb.append("Unsupported PCM bit depth: ");
                                    sb.append(i22);
                                    sb.append(". Setting mimeType to audio/x-unknown");
                                    string = sb.toString();
                                }
                                str6 = "audio/raw";
                                i23 = iH;
                                str9 = str6;
                                i7 = -1;
                                i24 = i7;
                                i25 = i23;
                                list2 = null;
                                boolean z111117 = vf2Var.M;
                                if (true != vf2Var.L) {
                                    i26 = 0;
                                } else {
                                    i26 = 2;
                                }
                                i27 = (z111117 ? 1 : 0) | i26;
                                if (wh1.e0(str9)) {
                                    if (wh1.A0(str9)) {
                                        if (vf2Var.n == 0) {
                                            i32 = vf2Var.l;
                                            i29 = -1;
                                            if (i32 == -1) {
                                                i32 = vf2Var.j;
                                            }
                                            vf2Var.l = i32;
                                            i33 = vf2Var.m;
                                            if (i33 == -1) {
                                                i33 = vf2Var.k;
                                            }
                                            vf2Var.m = i33;
                                        } else {
                                            i29 = -1;
                                        }
                                        i30 = vf2Var.l;
                                        if (i30 != i29) {
                                            f = -1.0f;
                                        } else {
                                            f = -1.0f;
                                        }
                                        if (vf2Var.q) {
                                            if (vf2Var.w != -1.0f) {
                                                bArr5 = null;
                                            } else {
                                                bArr5 = null;
                                            }
                                            kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                        } else {
                                            kk2Var = null;
                                        }
                                        nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                        i28 = 2;
                                    } else {
                                        if ("application/x-subrip".equals(str9)) {
                                            nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                        } else {
                                            if ("application/vobsub".equals(str9)) {
                                            }
                                            nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                        }
                                        i28 = 3;
                                    }
                                    break;
                                } else {
                                    nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                                    i28 = 1;
                                }
                                ni2 ni2VarO111113 = yh2Var.o(vf2Var.f7922b, i28);
                                vf2Var.O = ni2VarO111113;
                                ni2VarO111113.a(nd2Var);
                                wf2Var3 = wf2Var4;
                                SparseArray<vf2> sparseArray111113 = wf2Var3.f8149b;
                                vf2 vf2Var111116 = wf2Var3.s;
                                sparseArray111113.put(vf2Var111116.f7922b, vf2Var111116);
                                wf2Var3.s = null;
                                return true;
                            }
                            string = "Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown";
                            Log.w("MatroskaExtractor", string);
                            str9 = "audio/x-unknown";
                            i7 = -1;
                            i23 = -1;
                            i24 = i7;
                            i25 = i23;
                            list2 = null;
                            boolean z111118 = vf2Var.M;
                            if (true != vf2Var.L) {
                                i26 = 0;
                            } else {
                                i26 = 2;
                            }
                            i27 = (z111118 ? 1 : 0) | i26;
                            if (wh1.e0(str9)) {
                                if (wh1.A0(str9)) {
                                    if (vf2Var.n == 0) {
                                        i32 = vf2Var.l;
                                        i29 = -1;
                                        if (i32 == -1) {
                                            i32 = vf2Var.j;
                                        }
                                        vf2Var.l = i32;
                                        i33 = vf2Var.m;
                                        if (i33 == -1) {
                                            i33 = vf2Var.k;
                                        }
                                        vf2Var.m = i33;
                                    } else {
                                        i29 = -1;
                                    }
                                    i30 = vf2Var.l;
                                    if (i30 != i29) {
                                        f = -1.0f;
                                    } else {
                                        f = -1.0f;
                                    }
                                    if (vf2Var.q) {
                                        if (vf2Var.w != -1.0f) {
                                            bArr5 = null;
                                        } else {
                                            bArr5 = null;
                                        }
                                        kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                    } else {
                                        kk2Var = null;
                                    }
                                    nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                    i28 = 2;
                                } else {
                                    if ("application/x-subrip".equals(str9)) {
                                        nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                    } else {
                                        if ("application/vobsub".equals(str9)) {
                                        }
                                        nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                    }
                                    i28 = 3;
                                }
                                break;
                            } else {
                                nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                                i28 = 1;
                            }
                            ni2 ni2VarO111114 = yh2Var.o(vf2Var.f7922b, i28);
                            vf2Var.O = ni2VarO111114;
                            ni2VarO111114.a(nd2Var);
                            wf2Var3 = wf2Var4;
                            SparseArray<vf2> sparseArray111114 = wf2Var3.f8149b;
                            vf2 vf2Var111117 = wf2Var3.s;
                            sparseArray111114.put(vf2Var111117.f7922b, vf2Var111117);
                            wf2Var3.s = null;
                            return true;
                        case 23:
                            iH = hk2.h(vf2Var.H);
                            if (iH == 0) {
                                i22 = vf2Var.H;
                                sb = new StringBuilder(75);
                                sb.append("Unsupported PCM bit depth: ");
                                sb.append(i22);
                                sb.append(". Setting mimeType to audio/x-unknown");
                                string = sb.toString();
                                Log.w("MatroskaExtractor", string);
                                str9 = "audio/x-unknown";
                                i7 = -1;
                                i23 = -1;
                                i24 = i7;
                                i25 = i23;
                                list2 = null;
                                boolean z111119 = vf2Var.M;
                                if (true != vf2Var.L) {
                                    i26 = 0;
                                } else {
                                    i26 = 2;
                                }
                                i27 = (z111119 ? 1 : 0) | i26;
                                if (wh1.e0(str9)) {
                                    if (wh1.A0(str9)) {
                                        if (vf2Var.n == 0) {
                                            i32 = vf2Var.l;
                                            i29 = -1;
                                            if (i32 == -1) {
                                                i32 = vf2Var.j;
                                            }
                                            vf2Var.l = i32;
                                            i33 = vf2Var.m;
                                            if (i33 == -1) {
                                                i33 = vf2Var.k;
                                            }
                                            vf2Var.m = i33;
                                        } else {
                                            i29 = -1;
                                        }
                                        i30 = vf2Var.l;
                                        if (i30 != i29) {
                                            f = -1.0f;
                                        } else {
                                            f = -1.0f;
                                        }
                                        if (vf2Var.q) {
                                            if (vf2Var.w != -1.0f) {
                                                bArr5 = null;
                                            } else {
                                                bArr5 = null;
                                            }
                                            kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                        } else {
                                            kk2Var = null;
                                        }
                                        nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                        i28 = 2;
                                    } else {
                                        if ("application/x-subrip".equals(str9)) {
                                            nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                        } else {
                                            if ("application/vobsub".equals(str9)) {
                                            }
                                            nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                        }
                                        i28 = 3;
                                    }
                                    break;
                                } else {
                                    nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                                    i28 = 1;
                                }
                                ni2 ni2VarO111115 = yh2Var.o(vf2Var.f7922b, i28);
                                vf2Var.O = ni2VarO111115;
                                ni2VarO111115.a(nd2Var);
                                wf2Var3 = wf2Var4;
                                SparseArray<vf2> sparseArray111115 = wf2Var3.f8149b;
                                vf2 vf2Var111118 = wf2Var3.s;
                                sparseArray111115.put(vf2Var111118.f7922b, vf2Var111118);
                                wf2Var3.s = null;
                                return true;
                            }
                            str6 = "audio/raw";
                            i23 = iH;
                            str9 = str6;
                            i7 = -1;
                            i24 = i7;
                            i25 = i23;
                            list2 = null;
                            boolean z1111110 = vf2Var.M;
                            if (true != vf2Var.L) {
                                i26 = 0;
                            } else {
                                i26 = 2;
                            }
                            i27 = (z1111110 ? 1 : 0) | i26;
                            if (wh1.e0(str9)) {
                                if (wh1.A0(str9)) {
                                    if (vf2Var.n == 0) {
                                        i32 = vf2Var.l;
                                        i29 = -1;
                                        if (i32 == -1) {
                                            i32 = vf2Var.j;
                                        }
                                        vf2Var.l = i32;
                                        i33 = vf2Var.m;
                                        if (i33 == -1) {
                                            i33 = vf2Var.k;
                                        }
                                        vf2Var.m = i33;
                                    } else {
                                        i29 = -1;
                                    }
                                    i30 = vf2Var.l;
                                    if (i30 != i29) {
                                        f = -1.0f;
                                    } else {
                                        f = -1.0f;
                                    }
                                    if (vf2Var.q) {
                                        if (vf2Var.w != -1.0f) {
                                            bArr5 = null;
                                        } else {
                                            bArr5 = null;
                                        }
                                        kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                    } else {
                                        kk2Var = null;
                                    }
                                    nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                    i28 = 2;
                                } else {
                                    if ("application/x-subrip".equals(str9)) {
                                        nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                    } else {
                                        if ("application/vobsub".equals(str9)) {
                                        }
                                        nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                    }
                                    i28 = 3;
                                }
                                break;
                            } else {
                                nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                                i28 = 1;
                            }
                            ni2 ni2VarO111116 = yh2Var.o(vf2Var.f7922b, i28);
                            vf2Var.O = ni2VarO111116;
                            ni2VarO111116.a(nd2Var);
                            wf2Var3 = wf2Var4;
                            SparseArray<vf2> sparseArray111116 = wf2Var3.f8149b;
                            vf2 vf2Var111119 = wf2Var3.s;
                            sparseArray111116.put(vf2Var111119.f7922b, vf2Var111119);
                            wf2Var3.s = null;
                            return true;
                        case 24:
                            str5 = "application/x-subrip";
                            str6 = str5;
                            iH = -1;
                            i23 = iH;
                            str9 = str6;
                            i7 = -1;
                            i24 = i7;
                            i25 = i23;
                            list2 = null;
                            boolean z1111111 = vf2Var.M;
                            if (true != vf2Var.L) {
                                i26 = 0;
                            } else {
                                i26 = 2;
                            }
                            i27 = (z1111111 ? 1 : 0) | i26;
                            if (wh1.e0(str9)) {
                                if (wh1.A0(str9)) {
                                    if (vf2Var.n == 0) {
                                        i32 = vf2Var.l;
                                        i29 = -1;
                                        if (i32 == -1) {
                                            i32 = vf2Var.j;
                                        }
                                        vf2Var.l = i32;
                                        i33 = vf2Var.m;
                                        if (i33 == -1) {
                                            i33 = vf2Var.k;
                                        }
                                        vf2Var.m = i33;
                                    } else {
                                        i29 = -1;
                                    }
                                    i30 = vf2Var.l;
                                    if (i30 != i29) {
                                        f = -1.0f;
                                    } else {
                                        f = -1.0f;
                                    }
                                    if (vf2Var.q) {
                                        if (vf2Var.w != -1.0f) {
                                            bArr5 = null;
                                        } else {
                                            bArr5 = null;
                                        }
                                        kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                    } else {
                                        kk2Var = null;
                                    }
                                    nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                    i28 = 2;
                                } else {
                                    if ("application/x-subrip".equals(str9)) {
                                        nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                    } else {
                                        if ("application/vobsub".equals(str9)) {
                                        }
                                        nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                    }
                                    i28 = 3;
                                }
                                break;
                            } else {
                                nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                                i28 = 1;
                            }
                            ni2 ni2VarO111117 = yh2Var.o(vf2Var.f7922b, i28);
                            vf2Var.O = ni2VarO111117;
                            ni2VarO111117.a(nd2Var);
                            wf2Var3 = wf2Var4;
                            SparseArray<vf2> sparseArray111117 = wf2Var3.f8149b;
                            vf2 vf2Var1111110 = wf2Var3.s;
                            sparseArray111117.put(vf2Var1111110.f7922b, vf2Var1111110);
                            wf2Var3.s = null;
                            return true;
                        case 25:
                            str5 = "application/vobsub";
                            listSingletonList2 = Collections.singletonList(vf2Var.h);
                            str8 = str5;
                            i20 = -1;
                            list3 = listSingletonList2;
                            list2 = list3;
                            i24 = i20;
                            str9 = str8;
                            i25 = -1;
                            boolean z1111112 = vf2Var.M;
                            if (true != vf2Var.L) {
                                i26 = 0;
                            } else {
                                i26 = 2;
                            }
                            i27 = (z1111112 ? 1 : 0) | i26;
                            if (wh1.e0(str9)) {
                                if (wh1.A0(str9)) {
                                    if (vf2Var.n == 0) {
                                        i32 = vf2Var.l;
                                        i29 = -1;
                                        if (i32 == -1) {
                                            i32 = vf2Var.j;
                                        }
                                        vf2Var.l = i32;
                                        i33 = vf2Var.m;
                                        if (i33 == -1) {
                                            i33 = vf2Var.k;
                                        }
                                        vf2Var.m = i33;
                                    } else {
                                        i29 = -1;
                                    }
                                    i30 = vf2Var.l;
                                    if (i30 != i29) {
                                        f = -1.0f;
                                    } else {
                                        f = -1.0f;
                                    }
                                    if (vf2Var.q) {
                                        if (vf2Var.w != -1.0f) {
                                            bArr5 = null;
                                        } else {
                                            bArr5 = null;
                                        }
                                        kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                    } else {
                                        kk2Var = null;
                                    }
                                    nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                    i28 = 2;
                                } else {
                                    if ("application/x-subrip".equals(str9)) {
                                        nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                    } else {
                                        if ("application/vobsub".equals(str9)) {
                                        }
                                        nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                    }
                                    i28 = 3;
                                }
                                break;
                            } else {
                                nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                                i28 = 1;
                            }
                            ni2 ni2VarO111118 = yh2Var.o(vf2Var.f7922b, i28);
                            vf2Var.O = ni2VarO111118;
                            ni2VarO111118.a(nd2Var);
                            wf2Var3 = wf2Var4;
                            SparseArray<vf2> sparseArray111118 = wf2Var3.f8149b;
                            vf2 vf2Var1111111 = wf2Var3.s;
                            sparseArray111118.put(vf2Var1111111.f7922b, vf2Var1111111);
                            wf2Var3.s = null;
                            return true;
                        case 26:
                            str5 = "application/pgs";
                            str6 = str5;
                            iH = -1;
                            i23 = iH;
                            str9 = str6;
                            i7 = -1;
                            i24 = i7;
                            i25 = i23;
                            list2 = null;
                            boolean z1111113 = vf2Var.M;
                            if (true != vf2Var.L) {
                                i26 = 0;
                            } else {
                                i26 = 2;
                            }
                            i27 = (z1111113 ? 1 : 0) | i26;
                            if (wh1.e0(str9)) {
                                if (wh1.A0(str9)) {
                                    if (vf2Var.n == 0) {
                                        i32 = vf2Var.l;
                                        i29 = -1;
                                        if (i32 == -1) {
                                            i32 = vf2Var.j;
                                        }
                                        vf2Var.l = i32;
                                        i33 = vf2Var.m;
                                        if (i33 == -1) {
                                            i33 = vf2Var.k;
                                        }
                                        vf2Var.m = i33;
                                    } else {
                                        i29 = -1;
                                    }
                                    i30 = vf2Var.l;
                                    if (i30 != i29) {
                                        f = -1.0f;
                                    } else {
                                        f = -1.0f;
                                    }
                                    if (vf2Var.q) {
                                        if (vf2Var.w != -1.0f) {
                                            bArr5 = null;
                                        } else {
                                            bArr5 = null;
                                        }
                                        kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                    } else {
                                        kk2Var = null;
                                    }
                                    nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                    i28 = 2;
                                } else {
                                    if ("application/x-subrip".equals(str9)) {
                                        nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                    } else {
                                        if ("application/vobsub".equals(str9)) {
                                        }
                                        nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                    }
                                    i28 = 3;
                                }
                                break;
                            } else {
                                nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                                i28 = 1;
                            }
                            ni2 ni2VarO111119 = yh2Var.o(vf2Var.f7922b, i28);
                            vf2Var.O = ni2VarO111119;
                            ni2VarO111119.a(nd2Var);
                            wf2Var3 = wf2Var4;
                            SparseArray<vf2> sparseArray111119 = wf2Var3.f8149b;
                            vf2 vf2Var1111112 = wf2Var3.s;
                            sparseArray111119.put(vf2Var1111112.f7922b, vf2Var1111112);
                            wf2Var3.s = null;
                            return true;
                        case 27:
                            byte[] bArr11 = vf2Var.h;
                            str5 = "application/dvbsubs";
                            listSingletonList2 = Collections.singletonList(new byte[]{bArr11[0], bArr11[1], bArr11[2], bArr11[3]});
                            str8 = str5;
                            i20 = -1;
                            list3 = listSingletonList2;
                            list2 = list3;
                            i24 = i20;
                            str9 = str8;
                            i25 = -1;
                            boolean z1111114 = vf2Var.M;
                            if (true != vf2Var.L) {
                                i26 = 0;
                            } else {
                                i26 = 2;
                            }
                            i27 = (z1111114 ? 1 : 0) | i26;
                            if (wh1.e0(str9)) {
                                if (wh1.A0(str9)) {
                                    if (vf2Var.n == 0) {
                                        i32 = vf2Var.l;
                                        i29 = -1;
                                        if (i32 == -1) {
                                            i32 = vf2Var.j;
                                        }
                                        vf2Var.l = i32;
                                        i33 = vf2Var.m;
                                        if (i33 == -1) {
                                            i33 = vf2Var.k;
                                        }
                                        vf2Var.m = i33;
                                    } else {
                                        i29 = -1;
                                    }
                                    i30 = vf2Var.l;
                                    if (i30 != i29) {
                                        f = -1.0f;
                                    } else {
                                        f = -1.0f;
                                    }
                                    if (vf2Var.q) {
                                        if (vf2Var.w != -1.0f) {
                                            bArr5 = null;
                                        } else {
                                            bArr5 = null;
                                        }
                                        kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                    } else {
                                        kk2Var = null;
                                    }
                                    nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                    i28 = 2;
                                } else {
                                    if ("application/x-subrip".equals(str9)) {
                                        nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                    } else {
                                        if ("application/vobsub".equals(str9)) {
                                        }
                                        nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                    }
                                    i28 = 3;
                                }
                                break;
                            } else {
                                nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                                i28 = 1;
                            }
                            ni2 ni2VarO1111110 = yh2Var.o(vf2Var.f7922b, i28);
                            vf2Var.O = ni2VarO1111110;
                            ni2VarO1111110.a(nd2Var);
                            wf2Var3 = wf2Var4;
                            SparseArray<vf2> sparseArray1111110 = wf2Var3.f8149b;
                            vf2 vf2Var1111113 = wf2Var3.s;
                            sparseArray1111110.put(vf2Var1111113.f7922b, vf2Var1111113);
                            wf2Var3.s = null;
                            return true;
                        default:
                            throw new qd2("Unrecognized codec identifier.");
                    }
                }
                obj = "V_MPEG4/ISO/AP";
                str3 = "S_DVBSUB";
                vf2Var = wf2Var4.s;
                yh2Var = wf2Var4.X;
                i6 = vf2Var.f7922b;
                str4 = vf2Var.f7921a;
                switch (str4.hashCode()) {
                    case -2095576542:
                        if (str4.equals(obj)) {
                            b2 = 5;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case -2095575984:
                        if (str4.equals("V_MPEG4/ISO/SP")) {
                            b2 = 3;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case -1985379776:
                        if (str4.equals("A_MS/ACM")) {
                            b2 = 22;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case -1784763192:
                        if (str4.equals("A_TRUEHD")) {
                            b2 = 17;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case -1730367663:
                        if (str4.equals("A_VORBIS")) {
                            b2 = 10;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case -1482641358:
                        if (str4.equals("A_MPEG/L2")) {
                            b2 = 13;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case -1482641357:
                        if (str4.equals("A_MPEG/L3")) {
                            b2 = 14;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case -1373388978:
                        if (str4.equals("V_MS/VFW/FOURCC")) {
                            b2 = 8;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case -933872740:
                        if (str4.equals(str3)) {
                            b2 = 27;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case -538363189:
                        if (str4.equals("V_MPEG4/ISO/ASP")) {
                            b2 = 4;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case -538363109:
                        if (str4.equals("V_MPEG4/ISO/AVC")) {
                            b2 = 6;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case -425012669:
                        if (str4.equals(str2)) {
                            b2 = 25;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case -356037306:
                        if (str4.equals("A_DTS/LOSSLESS")) {
                            b2 = 20;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case 62923557:
                        if (str4.equals("A_AAC")) {
                            b2 = 12;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case 62923603:
                        if (str4.equals("A_AC3")) {
                            b2 = 15;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case 62927045:
                        if (str4.equals("A_DTS")) {
                            b2 = 18;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case 82338133:
                        if (str4.equals("V_VP8")) {
                            b2 = 0;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case 82338134:
                        if (str4.equals("V_VP9")) {
                            b2 = 1;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case 99146302:
                        if (str4.equals("S_HDMV/PGS")) {
                            b2 = 26;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case 444813526:
                        if (str4.equals("V_THEORA")) {
                            b2 = 9;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case 542569478:
                        if (str4.equals("A_DTS/EXPRESS")) {
                            b2 = 19;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case 725957860:
                        if (str4.equals("A_PCM/INT/LIT")) {
                            b2 = 23;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case 855502857:
                        if (str4.equals("V_MPEGH/ISO/HEVC")) {
                            b2 = 7;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case 1422270023:
                        if (str4.equals("S_TEXT/UTF8")) {
                            b2 = 24;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case 1809237540:
                        if (str4.equals("V_MPEG2")) {
                            b2 = 2;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case 1950749482:
                        if (str4.equals("A_EAC3")) {
                            b2 = 16;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case 1950789798:
                        if (str4.equals("A_FLAC")) {
                            b2 = 21;
                        } else {
                            b2 = -1;
                        }
                        break;
                    case 1951062397:
                        if (str4.equals("A_OPUS")) {
                            b2 = 11;
                        } else {
                            b2 = -1;
                        }
                        break;
                    default:
                        b2 = -1;
                        break;
                }
                i7 = 4096;
                str5 = "video/x-unknown";
                switch (b2) {
                    case 0:
                        str5 = "video/x-vnd.on2.vp8";
                        str6 = str5;
                        iH = -1;
                        i23 = iH;
                        str9 = str6;
                        i7 = -1;
                        i24 = i7;
                        i25 = i23;
                        list2 = null;
                        boolean z1111115 = vf2Var.M;
                        if (true != vf2Var.L) {
                            i26 = 0;
                        } else {
                            i26 = 2;
                        }
                        i27 = (z1111115 ? 1 : 0) | i26;
                        if (wh1.e0(str9)) {
                            if (wh1.A0(str9)) {
                                if (vf2Var.n == 0) {
                                    i32 = vf2Var.l;
                                    i29 = -1;
                                    if (i32 == -1) {
                                        i32 = vf2Var.j;
                                    }
                                    vf2Var.l = i32;
                                    i33 = vf2Var.m;
                                    if (i33 == -1) {
                                        i33 = vf2Var.k;
                                    }
                                    vf2Var.m = i33;
                                } else {
                                    i29 = -1;
                                }
                                i30 = vf2Var.l;
                                if (i30 != i29) {
                                    f = -1.0f;
                                } else {
                                    f = -1.0f;
                                }
                                if (vf2Var.q) {
                                    if (vf2Var.w != -1.0f) {
                                        bArr5 = null;
                                    } else {
                                        bArr5 = null;
                                    }
                                    kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                } else {
                                    kk2Var = null;
                                }
                                nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                i28 = 2;
                            } else {
                                if ("application/x-subrip".equals(str9)) {
                                    nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                } else {
                                    if ("application/vobsub".equals(str9)) {
                                    }
                                    nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                }
                                i28 = 3;
                            }
                            break;
                        } else {
                            nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                            i28 = 1;
                        }
                        ni2 ni2VarO1111111 = yh2Var.o(vf2Var.f7922b, i28);
                        vf2Var.O = ni2VarO1111111;
                        ni2VarO1111111.a(nd2Var);
                        wf2Var3 = wf2Var4;
                        SparseArray<vf2> sparseArray1111111 = wf2Var3.f8149b;
                        vf2 vf2Var1111114 = wf2Var3.s;
                        sparseArray1111111.put(vf2Var1111114.f7922b, vf2Var1111114);
                        wf2Var3.s = null;
                        return true;
                    case 1:
                        str5 = "video/x-vnd.on2.vp9";
                        str6 = str5;
                        iH = -1;
                        i23 = iH;
                        str9 = str6;
                        i7 = -1;
                        i24 = i7;
                        i25 = i23;
                        list2 = null;
                        boolean z1111116 = vf2Var.M;
                        if (true != vf2Var.L) {
                            i26 = 0;
                        } else {
                            i26 = 2;
                        }
                        i27 = (z1111116 ? 1 : 0) | i26;
                        if (wh1.e0(str9)) {
                            if (wh1.A0(str9)) {
                                if (vf2Var.n == 0) {
                                    i32 = vf2Var.l;
                                    i29 = -1;
                                    if (i32 == -1) {
                                        i32 = vf2Var.j;
                                    }
                                    vf2Var.l = i32;
                                    i33 = vf2Var.m;
                                    if (i33 == -1) {
                                        i33 = vf2Var.k;
                                    }
                                    vf2Var.m = i33;
                                } else {
                                    i29 = -1;
                                }
                                i30 = vf2Var.l;
                                if (i30 != i29) {
                                    f = -1.0f;
                                } else {
                                    f = -1.0f;
                                }
                                if (vf2Var.q) {
                                    if (vf2Var.w != -1.0f) {
                                        bArr5 = null;
                                    } else {
                                        bArr5 = null;
                                    }
                                    kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                } else {
                                    kk2Var = null;
                                }
                                nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                i28 = 2;
                            } else {
                                if ("application/x-subrip".equals(str9)) {
                                    nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                } else {
                                    if ("application/vobsub".equals(str9)) {
                                    }
                                    nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                }
                                i28 = 3;
                            }
                            break;
                        } else {
                            nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                            i28 = 1;
                        }
                        ni2 ni2VarO1111112 = yh2Var.o(vf2Var.f7922b, i28);
                        vf2Var.O = ni2VarO1111112;
                        ni2VarO1111112.a(nd2Var);
                        wf2Var3 = wf2Var4;
                        SparseArray<vf2> sparseArray1111112 = wf2Var3.f8149b;
                        vf2 vf2Var1111115 = wf2Var3.s;
                        sparseArray1111112.put(vf2Var1111115.f7922b, vf2Var1111115);
                        wf2Var3.s = null;
                        return true;
                    case 2:
                        str5 = "video/mpeg2";
                        str6 = str5;
                        iH = -1;
                        i23 = iH;
                        str9 = str6;
                        i7 = -1;
                        i24 = i7;
                        i25 = i23;
                        list2 = null;
                        boolean z1111117 = vf2Var.M;
                        if (true != vf2Var.L) {
                            i26 = 0;
                        } else {
                            i26 = 2;
                        }
                        i27 = (z1111117 ? 1 : 0) | i26;
                        if (wh1.e0(str9)) {
                            if (wh1.A0(str9)) {
                                if (vf2Var.n == 0) {
                                    i32 = vf2Var.l;
                                    i29 = -1;
                                    if (i32 == -1) {
                                        i32 = vf2Var.j;
                                    }
                                    vf2Var.l = i32;
                                    i33 = vf2Var.m;
                                    if (i33 == -1) {
                                        i33 = vf2Var.k;
                                    }
                                    vf2Var.m = i33;
                                } else {
                                    i29 = -1;
                                }
                                i30 = vf2Var.l;
                                if (i30 != i29) {
                                    f = -1.0f;
                                } else {
                                    f = -1.0f;
                                }
                                if (vf2Var.q) {
                                    if (vf2Var.w != -1.0f) {
                                        bArr5 = null;
                                    } else {
                                        bArr5 = null;
                                    }
                                    kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                } else {
                                    kk2Var = null;
                                }
                                nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                i28 = 2;
                            } else {
                                if ("application/x-subrip".equals(str9)) {
                                    nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                } else {
                                    if ("application/vobsub".equals(str9)) {
                                    }
                                    nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                }
                                i28 = 3;
                            }
                            break;
                        } else {
                            nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                            i28 = 1;
                        }
                        ni2 ni2VarO1111113 = yh2Var.o(vf2Var.f7922b, i28);
                        vf2Var.O = ni2VarO1111113;
                        ni2VarO1111113.a(nd2Var);
                        wf2Var3 = wf2Var4;
                        SparseArray<vf2> sparseArray1111113 = wf2Var3.f8149b;
                        vf2 vf2Var1111116 = wf2Var3.s;
                        sparseArray1111113.put(vf2Var1111116.f7922b, vf2Var1111116);
                        wf2Var3.s = null;
                        return true;
                    case 3:
                    case 4:
                    case 5:
                        bArr = vf2Var.h;
                        if (bArr == null) {
                            listSingletonList = null;
                        } else {
                            listSingletonList = Collections.singletonList(bArr);
                        }
                        str5 = "video/mp4v-es";
                        listSingletonList2 = listSingletonList;
                        str8 = str5;
                        i20 = -1;
                        list3 = listSingletonList2;
                        list2 = list3;
                        i24 = i20;
                        str9 = str8;
                        i25 = -1;
                        boolean z1111118 = vf2Var.M;
                        if (true != vf2Var.L) {
                            i26 = 0;
                        } else {
                            i26 = 2;
                        }
                        i27 = (z1111118 ? 1 : 0) | i26;
                        if (wh1.e0(str9)) {
                            if (wh1.A0(str9)) {
                                if (vf2Var.n == 0) {
                                    i32 = vf2Var.l;
                                    i29 = -1;
                                    if (i32 == -1) {
                                        i32 = vf2Var.j;
                                    }
                                    vf2Var.l = i32;
                                    i33 = vf2Var.m;
                                    if (i33 == -1) {
                                        i33 = vf2Var.k;
                                    }
                                    vf2Var.m = i33;
                                } else {
                                    i29 = -1;
                                }
                                i30 = vf2Var.l;
                                if (i30 != i29) {
                                    f = -1.0f;
                                } else {
                                    f = -1.0f;
                                }
                                if (vf2Var.q) {
                                    if (vf2Var.w != -1.0f) {
                                        bArr5 = null;
                                    } else {
                                        bArr5 = null;
                                    }
                                    kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                } else {
                                    kk2Var = null;
                                }
                                nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                i28 = 2;
                            } else {
                                if ("application/x-subrip".equals(str9)) {
                                    nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                } else {
                                    if ("application/vobsub".equals(str9)) {
                                    }
                                    nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                }
                                i28 = 3;
                            }
                            break;
                        } else {
                            nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                            i28 = 1;
                        }
                        ni2 ni2VarO1111114 = yh2Var.o(vf2Var.f7922b, i28);
                        vf2Var.O = ni2VarO1111114;
                        ni2VarO1111114.a(nd2Var);
                        wf2Var3 = wf2Var4;
                        SparseArray<vf2> sparseArray1111114 = wf2Var3.f8149b;
                        vf2 vf2Var1111117 = wf2Var3.s;
                        sparseArray1111114.put(vf2Var1111117.f7922b, vf2Var1111117);
                        wf2Var3.s = null;
                        return true;
                    case 6:
                        ik2 ik2VarA3 = ik2.a(new dk2(vf2Var.h));
                        list = ik2VarA3.f5215a;
                        vf2Var.P = ik2VarA3.f5216b;
                        str7 = "video/avc";
                        str5 = str7;
                        listSingletonList2 = list;
                        str8 = str5;
                        i20 = -1;
                        list3 = listSingletonList2;
                        list2 = list3;
                        i24 = i20;
                        str9 = str8;
                        i25 = -1;
                        boolean z1111119 = vf2Var.M;
                        if (true != vf2Var.L) {
                            i26 = 0;
                        } else {
                            i26 = 2;
                        }
                        i27 = (z1111119 ? 1 : 0) | i26;
                        if (wh1.e0(str9)) {
                            if (wh1.A0(str9)) {
                                if (vf2Var.n == 0) {
                                    i32 = vf2Var.l;
                                    i29 = -1;
                                    if (i32 == -1) {
                                        i32 = vf2Var.j;
                                    }
                                    vf2Var.l = i32;
                                    i33 = vf2Var.m;
                                    if (i33 == -1) {
                                        i33 = vf2Var.k;
                                    }
                                    vf2Var.m = i33;
                                } else {
                                    i29 = -1;
                                }
                                i30 = vf2Var.l;
                                if (i30 != i29) {
                                    f = -1.0f;
                                } else {
                                    f = -1.0f;
                                }
                                if (vf2Var.q) {
                                    if (vf2Var.w != -1.0f) {
                                        bArr5 = null;
                                    } else {
                                        bArr5 = null;
                                    }
                                    kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                } else {
                                    kk2Var = null;
                                }
                                nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                i28 = 2;
                            } else {
                                if ("application/x-subrip".equals(str9)) {
                                    nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                } else {
                                    if ("application/vobsub".equals(str9)) {
                                    }
                                    nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                }
                                i28 = 3;
                            }
                            break;
                        } else {
                            nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                            i28 = 1;
                        }
                        ni2 ni2VarO1111115 = yh2Var.o(vf2Var.f7922b, i28);
                        vf2Var.O = ni2VarO1111115;
                        ni2VarO1111115.a(nd2Var);
                        wf2Var3 = wf2Var4;
                        SparseArray<vf2> sparseArray1111115 = wf2Var3.f8149b;
                        vf2 vf2Var1111118 = wf2Var3.s;
                        sparseArray1111115.put(vf2Var1111118.f7922b, vf2Var1111118);
                        wf2Var3.s = null;
                        return true;
                    case 7:
                        nk2 nk2VarA3 = nk2.a(new dk2(vf2Var.h));
                        list = nk2VarA3.f6296a;
                        vf2Var.P = nk2VarA3.f6297b;
                        str7 = "video/hevc";
                        str5 = str7;
                        listSingletonList2 = list;
                        str8 = str5;
                        i20 = -1;
                        list3 = listSingletonList2;
                        list2 = list3;
                        i24 = i20;
                        str9 = str8;
                        i25 = -1;
                        boolean z11111110 = vf2Var.M;
                        if (true != vf2Var.L) {
                            i26 = 0;
                        } else {
                            i26 = 2;
                        }
                        i27 = (z11111110 ? 1 : 0) | i26;
                        if (wh1.e0(str9)) {
                            if (wh1.A0(str9)) {
                                if (vf2Var.n == 0) {
                                    i32 = vf2Var.l;
                                    i29 = -1;
                                    if (i32 == -1) {
                                        i32 = vf2Var.j;
                                    }
                                    vf2Var.l = i32;
                                    i33 = vf2Var.m;
                                    if (i33 == -1) {
                                        i33 = vf2Var.k;
                                    }
                                    vf2Var.m = i33;
                                } else {
                                    i29 = -1;
                                }
                                i30 = vf2Var.l;
                                if (i30 != i29) {
                                    f = -1.0f;
                                } else {
                                    f = -1.0f;
                                }
                                if (vf2Var.q) {
                                    if (vf2Var.w != -1.0f) {
                                        bArr5 = null;
                                    } else {
                                        bArr5 = null;
                                    }
                                    kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                } else {
                                    kk2Var = null;
                                }
                                nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                i28 = 2;
                            } else {
                                if ("application/x-subrip".equals(str9)) {
                                    nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                } else {
                                    if ("application/vobsub".equals(str9)) {
                                    }
                                    nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                }
                                i28 = 3;
                            }
                            break;
                        } else {
                            nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                            i28 = 1;
                        }
                        ni2 ni2VarO1111116 = yh2Var.o(vf2Var.f7922b, i28);
                        vf2Var.O = ni2VarO1111116;
                        ni2VarO1111116.a(nd2Var);
                        wf2Var3 = wf2Var4;
                        SparseArray<vf2> sparseArray1111116 = wf2Var3.f8149b;
                        vf2 vf2Var1111119 = wf2Var3.s;
                        sparseArray1111116.put(vf2Var1111119.f7922b, vf2Var1111119);
                        wf2Var3.s = null;
                        return true;
                    case 8:
                        bArr2 = vf2Var.h;
                        if (16 <= bArr2.length) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        wh1.Y(z3);
                        if ((((((long) bArr2[18]) & 255) << 16) | (((long) bArr2[16]) & 255) | ((((long) bArr2[17]) & 255) << 8) | ((((long) bArr2[19]) & 255) << 24)) != 826496599) {
                            listSingletonList3 = null;
                        } else {
                            i8 = 40;
                            while (true) {
                                length = bArr2.length;
                                if (i8 >= length - 4) {
                                    throw new qd2("Failed to find FourCC VC1 initialization data");
                                }
                                if (bArr2[i8] != 0) {
                                }
                                i8++;
                            }
                        }
                        if (listSingletonList3 != null) {
                            str5 = "video/wvc1";
                            listSingletonList2 = listSingletonList3;
                        } else {
                            Log.w("MatroskaExtractor", "Unsupported FourCC. Setting mimeType to video/x-unknown");
                            listSingletonList2 = listSingletonList3;
                        }
                        str8 = str5;
                        i20 = -1;
                        list3 = listSingletonList2;
                        list2 = list3;
                        i24 = i20;
                        str9 = str8;
                        i25 = -1;
                        boolean z11111111 = vf2Var.M;
                        if (true != vf2Var.L) {
                            i26 = 0;
                        } else {
                            i26 = 2;
                        }
                        i27 = (z11111111 ? 1 : 0) | i26;
                        if (wh1.e0(str9)) {
                            if (wh1.A0(str9)) {
                                if (vf2Var.n == 0) {
                                    i32 = vf2Var.l;
                                    i29 = -1;
                                    if (i32 == -1) {
                                        i32 = vf2Var.j;
                                    }
                                    vf2Var.l = i32;
                                    i33 = vf2Var.m;
                                    if (i33 == -1) {
                                        i33 = vf2Var.k;
                                    }
                                    vf2Var.m = i33;
                                } else {
                                    i29 = -1;
                                }
                                i30 = vf2Var.l;
                                if (i30 != i29) {
                                    f = -1.0f;
                                } else {
                                    f = -1.0f;
                                }
                                if (vf2Var.q) {
                                    if (vf2Var.w != -1.0f) {
                                        bArr5 = null;
                                    } else {
                                        bArr5 = null;
                                    }
                                    kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                } else {
                                    kk2Var = null;
                                }
                                nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                i28 = 2;
                            } else {
                                if ("application/x-subrip".equals(str9)) {
                                    nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                } else {
                                    if ("application/vobsub".equals(str9)) {
                                    }
                                    nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                }
                                i28 = 3;
                            }
                            break;
                        } else {
                            nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                            i28 = 1;
                        }
                        ni2 ni2VarO1111117 = yh2Var.o(vf2Var.f7922b, i28);
                        vf2Var.O = ni2VarO1111117;
                        ni2VarO1111117.a(nd2Var);
                        wf2Var3 = wf2Var4;
                        SparseArray<vf2> sparseArray1111117 = wf2Var3.f8149b;
                        vf2 vf2Var11111110 = wf2Var3.s;
                        sparseArray1111117.put(vf2Var11111110.f7922b, vf2Var11111110);
                        wf2Var3.s = null;
                        return true;
                    case 9:
                        str6 = str5;
                        iH = -1;
                        i23 = iH;
                        str9 = str6;
                        i7 = -1;
                        i24 = i7;
                        i25 = i23;
                        list2 = null;
                        boolean z11111112 = vf2Var.M;
                        if (true != vf2Var.L) {
                            i26 = 0;
                        } else {
                            i26 = 2;
                        }
                        i27 = (z11111112 ? 1 : 0) | i26;
                        if (wh1.e0(str9)) {
                            if (wh1.A0(str9)) {
                                if (vf2Var.n == 0) {
                                    i32 = vf2Var.l;
                                    i29 = -1;
                                    if (i32 == -1) {
                                        i32 = vf2Var.j;
                                    }
                                    vf2Var.l = i32;
                                    i33 = vf2Var.m;
                                    if (i33 == -1) {
                                        i33 = vf2Var.k;
                                    }
                                    vf2Var.m = i33;
                                } else {
                                    i29 = -1;
                                }
                                i30 = vf2Var.l;
                                if (i30 != i29) {
                                    f = -1.0f;
                                } else {
                                    f = -1.0f;
                                }
                                if (vf2Var.q) {
                                    if (vf2Var.w != -1.0f) {
                                        bArr5 = null;
                                    } else {
                                        bArr5 = null;
                                    }
                                    kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                } else {
                                    kk2Var = null;
                                }
                                nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                i28 = 2;
                            } else {
                                if ("application/x-subrip".equals(str9)) {
                                    nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                } else {
                                    if ("application/vobsub".equals(str9)) {
                                    }
                                    nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                }
                                i28 = 3;
                            }
                            break;
                        } else {
                            nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                            i28 = 1;
                        }
                        ni2 ni2VarO1111118 = yh2Var.o(vf2Var.f7922b, i28);
                        vf2Var.O = ni2VarO1111118;
                        ni2VarO1111118.a(nd2Var);
                        wf2Var3 = wf2Var4;
                        SparseArray<vf2> sparseArray1111118 = wf2Var3.f8149b;
                        vf2 vf2Var11111111 = wf2Var3.s;
                        sparseArray1111118.put(vf2Var11111111.f7922b, vf2Var11111111);
                        wf2Var3.s = null;
                        return true;
                    case 10:
                        bArr3 = vf2Var.h;
                        if (bArr3[0] != 2) {
                            throw new qd2("Error parsing vorbis codec private");
                        }
                        i9 = 0;
                        i10 = 1;
                        while (true) {
                            i11 = bArr3[i10];
                            if (i11 == -1) {
                                i9 += 255;
                                i10++;
                            } else {
                                i12 = i9 + i11;
                                i13 = i10 + 1;
                                i14 = 0;
                                while (true) {
                                    i15 = bArr3[i13];
                                    if (i15 != -1) {
                                        i16 = i13 + 1;
                                        i17 = i14 + i15;
                                        if (bArr3[i16] != 1) {
                                            throw new qd2("Error parsing vorbis codec private");
                                        }
                                        bArr4 = new byte[i12];
                                        System.arraycopy(bArr3, i16, bArr4, 0, i12);
                                        i18 = i16 + i12;
                                        if (bArr3[i18] != 3) {
                                            throw new qd2("Error parsing vorbis codec private");
                                        }
                                        i19 = i18 + i17;
                                        if (bArr3[i19] != 5) {
                                            throw new qd2("Error parsing vorbis codec private");
                                        }
                                        int length4 = bArr3.length - i19;
                                        byte[] bArr12 = new byte[length4];
                                        System.arraycopy(bArr3, i19, bArr12, 0, length4);
                                        ArrayList arrayList5 = new ArrayList(2);
                                        arrayList5.add(bArr4);
                                        arrayList5.add(bArr12);
                                        i20 = 8192;
                                        str8 = "audio/vorbis";
                                        list3 = arrayList5;
                                        list2 = list3;
                                        i24 = i20;
                                        str9 = str8;
                                        i25 = -1;
                                        boolean z11111113 = vf2Var.M;
                                        if (true != vf2Var.L) {
                                            i26 = 0;
                                        } else {
                                            i26 = 2;
                                        }
                                        i27 = (z11111113 ? 1 : 0) | i26;
                                        if (wh1.e0(str9)) {
                                            if (wh1.A0(str9)) {
                                                if (vf2Var.n == 0) {
                                                    i32 = vf2Var.l;
                                                    i29 = -1;
                                                    if (i32 == -1) {
                                                        i32 = vf2Var.j;
                                                    }
                                                    vf2Var.l = i32;
                                                    i33 = vf2Var.m;
                                                    if (i33 == -1) {
                                                        i33 = vf2Var.k;
                                                    }
                                                    vf2Var.m = i33;
                                                } else {
                                                    i29 = -1;
                                                }
                                                i30 = vf2Var.l;
                                                if (i30 != i29) {
                                                    f = -1.0f;
                                                } else {
                                                    f = -1.0f;
                                                }
                                                if (vf2Var.q) {
                                                    if (vf2Var.w != -1.0f) {
                                                        bArr5 = null;
                                                    } else {
                                                        bArr5 = null;
                                                    }
                                                    kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                                } else {
                                                    kk2Var = null;
                                                }
                                                nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                                i28 = 2;
                                            } else {
                                                if ("application/x-subrip".equals(str9)) {
                                                    nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                                } else {
                                                    if ("application/vobsub".equals(str9)) {
                                                    }
                                                    nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                                }
                                                i28 = 3;
                                            }
                                            break;
                                        } else {
                                            nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                                            i28 = 1;
                                        }
                                        ni2 ni2VarO1111119 = yh2Var.o(vf2Var.f7922b, i28);
                                        vf2Var.O = ni2VarO1111119;
                                        ni2VarO1111119.a(nd2Var);
                                        wf2Var3 = wf2Var4;
                                        SparseArray<vf2> sparseArray1111119 = wf2Var3.f8149b;
                                        vf2 vf2Var11111112 = wf2Var3.s;
                                        sparseArray1111119.put(vf2Var11111112.f7922b, vf2Var11111112);
                                        wf2Var3.s = null;
                                        return true;
                                    }
                                    i14 += 255;
                                    i13++;
                                }
                            }
                        }
                        break;
                    case 11:
                        ArrayList arrayList6 = new ArrayList(3);
                        arrayList6.add(vf2Var.h);
                        arrayList6.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(vf2Var.J).array());
                        arrayList6.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(vf2Var.K).array());
                        i20 = 5760;
                        str8 = "audio/opus";
                        list3 = arrayList6;
                        list2 = list3;
                        i24 = i20;
                        str9 = str8;
                        i25 = -1;
                        boolean z11111114 = vf2Var.M;
                        if (true != vf2Var.L) {
                            i26 = 0;
                        } else {
                            i26 = 2;
                        }
                        i27 = (z11111114 ? 1 : 0) | i26;
                        if (wh1.e0(str9)) {
                            if (wh1.A0(str9)) {
                                if (vf2Var.n == 0) {
                                    i32 = vf2Var.l;
                                    i29 = -1;
                                    if (i32 == -1) {
                                        i32 = vf2Var.j;
                                    }
                                    vf2Var.l = i32;
                                    i33 = vf2Var.m;
                                    if (i33 == -1) {
                                        i33 = vf2Var.k;
                                    }
                                    vf2Var.m = i33;
                                } else {
                                    i29 = -1;
                                }
                                i30 = vf2Var.l;
                                if (i30 != i29) {
                                    f = -1.0f;
                                } else {
                                    f = -1.0f;
                                }
                                if (vf2Var.q) {
                                    if (vf2Var.w != -1.0f) {
                                        bArr5 = null;
                                    } else {
                                        bArr5 = null;
                                    }
                                    kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                } else {
                                    kk2Var = null;
                                }
                                nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                i28 = 2;
                            } else {
                                if ("application/x-subrip".equals(str9)) {
                                    nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                } else {
                                    if ("application/vobsub".equals(str9)) {
                                    }
                                    nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                }
                                i28 = 3;
                            }
                            break;
                        } else {
                            nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                            i28 = 1;
                        }
                        ni2 ni2VarO11111110 = yh2Var.o(vf2Var.f7922b, i28);
                        vf2Var.O = ni2VarO11111110;
                        ni2VarO11111110.a(nd2Var);
                        wf2Var3 = wf2Var4;
                        SparseArray<vf2> sparseArray11111110 = wf2Var3.f8149b;
                        vf2 vf2Var11111113 = wf2Var3.s;
                        sparseArray11111110.put(vf2Var11111113.f7922b, vf2Var11111113);
                        wf2Var3.s = null;
                        return true;
                    case 12:
                        str5 = "audio/mp4a-latm";
                        listSingletonList2 = Collections.singletonList(vf2Var.h);
                        str8 = str5;
                        i20 = -1;
                        list3 = listSingletonList2;
                        list2 = list3;
                        i24 = i20;
                        str9 = str8;
                        i25 = -1;
                        boolean z11111115 = vf2Var.M;
                        if (true != vf2Var.L) {
                            i26 = 0;
                        } else {
                            i26 = 2;
                        }
                        i27 = (z11111115 ? 1 : 0) | i26;
                        if (wh1.e0(str9)) {
                            if (wh1.A0(str9)) {
                                if (vf2Var.n == 0) {
                                    i32 = vf2Var.l;
                                    i29 = -1;
                                    if (i32 == -1) {
                                        i32 = vf2Var.j;
                                    }
                                    vf2Var.l = i32;
                                    i33 = vf2Var.m;
                                    if (i33 == -1) {
                                        i33 = vf2Var.k;
                                    }
                                    vf2Var.m = i33;
                                } else {
                                    i29 = -1;
                                }
                                i30 = vf2Var.l;
                                if (i30 != i29) {
                                    f = -1.0f;
                                } else {
                                    f = -1.0f;
                                }
                                if (vf2Var.q) {
                                    if (vf2Var.w != -1.0f) {
                                        bArr5 = null;
                                    } else {
                                        bArr5 = null;
                                    }
                                    kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                } else {
                                    kk2Var = null;
                                }
                                nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                i28 = 2;
                            } else {
                                if ("application/x-subrip".equals(str9)) {
                                    nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                } else {
                                    if ("application/vobsub".equals(str9)) {
                                    }
                                    nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                }
                                i28 = 3;
                            }
                            break;
                        } else {
                            nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                            i28 = 1;
                        }
                        ni2 ni2VarO11111111 = yh2Var.o(vf2Var.f7922b, i28);
                        vf2Var.O = ni2VarO11111111;
                        ni2VarO11111111.a(nd2Var);
                        wf2Var3 = wf2Var4;
                        SparseArray<vf2> sparseArray11111111 = wf2Var3.f8149b;
                        vf2 vf2Var11111114 = wf2Var3.s;
                        sparseArray11111111.put(vf2Var11111114.f7922b, vf2Var11111114);
                        wf2Var3.s = null;
                        return true;
                    case 13:
                        str9 = "audio/mpeg-L2";
                        i23 = -1;
                        i24 = i7;
                        i25 = i23;
                        list2 = null;
                        boolean z11111116 = vf2Var.M;
                        if (true != vf2Var.L) {
                            i26 = 0;
                        } else {
                            i26 = 2;
                        }
                        i27 = (z11111116 ? 1 : 0) | i26;
                        if (wh1.e0(str9)) {
                            if (wh1.A0(str9)) {
                                if (vf2Var.n == 0) {
                                    i32 = vf2Var.l;
                                    i29 = -1;
                                    if (i32 == -1) {
                                        i32 = vf2Var.j;
                                    }
                                    vf2Var.l = i32;
                                    i33 = vf2Var.m;
                                    if (i33 == -1) {
                                        i33 = vf2Var.k;
                                    }
                                    vf2Var.m = i33;
                                } else {
                                    i29 = -1;
                                }
                                i30 = vf2Var.l;
                                if (i30 != i29) {
                                    f = -1.0f;
                                } else {
                                    f = -1.0f;
                                }
                                if (vf2Var.q) {
                                    if (vf2Var.w != -1.0f) {
                                        bArr5 = null;
                                    } else {
                                        bArr5 = null;
                                    }
                                    kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                } else {
                                    kk2Var = null;
                                }
                                nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                i28 = 2;
                            } else {
                                if ("application/x-subrip".equals(str9)) {
                                    nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                } else {
                                    if ("application/vobsub".equals(str9)) {
                                    }
                                    nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                }
                                i28 = 3;
                            }
                            break;
                        } else {
                            nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                            i28 = 1;
                        }
                        ni2 ni2VarO11111112 = yh2Var.o(vf2Var.f7922b, i28);
                        vf2Var.O = ni2VarO11111112;
                        ni2VarO11111112.a(nd2Var);
                        wf2Var3 = wf2Var4;
                        SparseArray<vf2> sparseArray11111112 = wf2Var3.f8149b;
                        vf2 vf2Var11111115 = wf2Var3.s;
                        sparseArray11111112.put(vf2Var11111115.f7922b, vf2Var11111115);
                        wf2Var3.s = null;
                        return true;
                    case 14:
                        str9 = "audio/mpeg";
                        i23 = -1;
                        i24 = i7;
                        i25 = i23;
                        list2 = null;
                        boolean z11111117 = vf2Var.M;
                        if (true != vf2Var.L) {
                            i26 = 0;
                        } else {
                            i26 = 2;
                        }
                        i27 = (z11111117 ? 1 : 0) | i26;
                        if (wh1.e0(str9)) {
                            if (wh1.A0(str9)) {
                                if (vf2Var.n == 0) {
                                    i32 = vf2Var.l;
                                    i29 = -1;
                                    if (i32 == -1) {
                                        i32 = vf2Var.j;
                                    }
                                    vf2Var.l = i32;
                                    i33 = vf2Var.m;
                                    if (i33 == -1) {
                                        i33 = vf2Var.k;
                                    }
                                    vf2Var.m = i33;
                                } else {
                                    i29 = -1;
                                }
                                i30 = vf2Var.l;
                                if (i30 != i29) {
                                    f = -1.0f;
                                } else {
                                    f = -1.0f;
                                }
                                if (vf2Var.q) {
                                    if (vf2Var.w != -1.0f) {
                                        bArr5 = null;
                                    } else {
                                        bArr5 = null;
                                    }
                                    kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                } else {
                                    kk2Var = null;
                                }
                                nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                i28 = 2;
                            } else {
                                if ("application/x-subrip".equals(str9)) {
                                    nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                } else {
                                    if ("application/vobsub".equals(str9)) {
                                    }
                                    nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                }
                                i28 = 3;
                            }
                            break;
                        } else {
                            nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                            i28 = 1;
                        }
                        ni2 ni2VarO11111113 = yh2Var.o(vf2Var.f7922b, i28);
                        vf2Var.O = ni2VarO11111113;
                        ni2VarO11111113.a(nd2Var);
                        wf2Var3 = wf2Var4;
                        SparseArray<vf2> sparseArray11111113 = wf2Var3.f8149b;
                        vf2 vf2Var11111116 = wf2Var3.s;
                        sparseArray11111113.put(vf2Var11111116.f7922b, vf2Var11111116);
                        wf2Var3.s = null;
                        return true;
                    case 15:
                        str5 = "audio/ac3";
                        str6 = str5;
                        iH = -1;
                        i23 = iH;
                        str9 = str6;
                        i7 = -1;
                        i24 = i7;
                        i25 = i23;
                        list2 = null;
                        boolean z11111118 = vf2Var.M;
                        if (true != vf2Var.L) {
                            i26 = 0;
                        } else {
                            i26 = 2;
                        }
                        i27 = (z11111118 ? 1 : 0) | i26;
                        if (wh1.e0(str9)) {
                            if (wh1.A0(str9)) {
                                if (vf2Var.n == 0) {
                                    i32 = vf2Var.l;
                                    i29 = -1;
                                    if (i32 == -1) {
                                        i32 = vf2Var.j;
                                    }
                                    vf2Var.l = i32;
                                    i33 = vf2Var.m;
                                    if (i33 == -1) {
                                        i33 = vf2Var.k;
                                    }
                                    vf2Var.m = i33;
                                } else {
                                    i29 = -1;
                                }
                                i30 = vf2Var.l;
                                if (i30 != i29) {
                                    f = -1.0f;
                                } else {
                                    f = -1.0f;
                                }
                                if (vf2Var.q) {
                                    if (vf2Var.w != -1.0f) {
                                        bArr5 = null;
                                    } else {
                                        bArr5 = null;
                                    }
                                    kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                } else {
                                    kk2Var = null;
                                }
                                nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                i28 = 2;
                            } else {
                                if ("application/x-subrip".equals(str9)) {
                                    nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                } else {
                                    if ("application/vobsub".equals(str9)) {
                                    }
                                    nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                }
                                i28 = 3;
                            }
                            break;
                        } else {
                            nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                            i28 = 1;
                        }
                        ni2 ni2VarO11111114 = yh2Var.o(vf2Var.f7922b, i28);
                        vf2Var.O = ni2VarO11111114;
                        ni2VarO11111114.a(nd2Var);
                        wf2Var3 = wf2Var4;
                        SparseArray<vf2> sparseArray11111114 = wf2Var3.f8149b;
                        vf2 vf2Var11111117 = wf2Var3.s;
                        sparseArray11111114.put(vf2Var11111117.f7922b, vf2Var11111117);
                        wf2Var3.s = null;
                        return true;
                    case 16:
                        str5 = "audio/eac3";
                        str6 = str5;
                        iH = -1;
                        i23 = iH;
                        str9 = str6;
                        i7 = -1;
                        i24 = i7;
                        i25 = i23;
                        list2 = null;
                        boolean z11111119 = vf2Var.M;
                        if (true != vf2Var.L) {
                            i26 = 0;
                        } else {
                            i26 = 2;
                        }
                        i27 = (z11111119 ? 1 : 0) | i26;
                        if (wh1.e0(str9)) {
                            if (wh1.A0(str9)) {
                                if (vf2Var.n == 0) {
                                    i32 = vf2Var.l;
                                    i29 = -1;
                                    if (i32 == -1) {
                                        i32 = vf2Var.j;
                                    }
                                    vf2Var.l = i32;
                                    i33 = vf2Var.m;
                                    if (i33 == -1) {
                                        i33 = vf2Var.k;
                                    }
                                    vf2Var.m = i33;
                                } else {
                                    i29 = -1;
                                }
                                i30 = vf2Var.l;
                                if (i30 != i29) {
                                    f = -1.0f;
                                } else {
                                    f = -1.0f;
                                }
                                if (vf2Var.q) {
                                    if (vf2Var.w != -1.0f) {
                                        bArr5 = null;
                                    } else {
                                        bArr5 = null;
                                    }
                                    kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                } else {
                                    kk2Var = null;
                                }
                                nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                i28 = 2;
                            } else {
                                if ("application/x-subrip".equals(str9)) {
                                    nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                } else {
                                    if ("application/vobsub".equals(str9)) {
                                    }
                                    nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                }
                                i28 = 3;
                            }
                            break;
                        } else {
                            nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                            i28 = 1;
                        }
                        ni2 ni2VarO11111115 = yh2Var.o(vf2Var.f7922b, i28);
                        vf2Var.O = ni2VarO11111115;
                        ni2VarO11111115.a(nd2Var);
                        wf2Var3 = wf2Var4;
                        SparseArray<vf2> sparseArray11111115 = wf2Var3.f8149b;
                        vf2 vf2Var11111118 = wf2Var3.s;
                        sparseArray11111115.put(vf2Var11111118.f7922b, vf2Var11111118);
                        wf2Var3.s = null;
                        return true;
                    case 17:
                        str5 = "audio/true-hd";
                        str6 = str5;
                        iH = -1;
                        i23 = iH;
                        str9 = str6;
                        i7 = -1;
                        i24 = i7;
                        i25 = i23;
                        list2 = null;
                        boolean z111111110 = vf2Var.M;
                        if (true != vf2Var.L) {
                            i26 = 0;
                        } else {
                            i26 = 2;
                        }
                        i27 = (z111111110 ? 1 : 0) | i26;
                        if (wh1.e0(str9)) {
                            if (wh1.A0(str9)) {
                                if (vf2Var.n == 0) {
                                    i32 = vf2Var.l;
                                    i29 = -1;
                                    if (i32 == -1) {
                                        i32 = vf2Var.j;
                                    }
                                    vf2Var.l = i32;
                                    i33 = vf2Var.m;
                                    if (i33 == -1) {
                                        i33 = vf2Var.k;
                                    }
                                    vf2Var.m = i33;
                                } else {
                                    i29 = -1;
                                }
                                i30 = vf2Var.l;
                                if (i30 != i29) {
                                    f = -1.0f;
                                } else {
                                    f = -1.0f;
                                }
                                if (vf2Var.q) {
                                    if (vf2Var.w != -1.0f) {
                                        bArr5 = null;
                                    } else {
                                        bArr5 = null;
                                    }
                                    kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                } else {
                                    kk2Var = null;
                                }
                                nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                i28 = 2;
                            } else {
                                if ("application/x-subrip".equals(str9)) {
                                    nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                } else {
                                    if ("application/vobsub".equals(str9)) {
                                    }
                                    nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                }
                                i28 = 3;
                            }
                            break;
                        } else {
                            nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                            i28 = 1;
                        }
                        ni2 ni2VarO11111116 = yh2Var.o(vf2Var.f7922b, i28);
                        vf2Var.O = ni2VarO11111116;
                        ni2VarO11111116.a(nd2Var);
                        wf2Var3 = wf2Var4;
                        SparseArray<vf2> sparseArray11111116 = wf2Var3.f8149b;
                        vf2 vf2Var11111119 = wf2Var3.s;
                        sparseArray11111116.put(vf2Var11111119.f7922b, vf2Var11111119);
                        wf2Var3.s = null;
                        return true;
                    case 18:
                    case 19:
                        str5 = "audio/vnd.dts";
                        str6 = str5;
                        iH = -1;
                        i23 = iH;
                        str9 = str6;
                        i7 = -1;
                        i24 = i7;
                        i25 = i23;
                        list2 = null;
                        boolean z111111111 = vf2Var.M;
                        if (true != vf2Var.L) {
                            i26 = 0;
                        } else {
                            i26 = 2;
                        }
                        i27 = (z111111111 ? 1 : 0) | i26;
                        if (wh1.e0(str9)) {
                            if (wh1.A0(str9)) {
                                if (vf2Var.n == 0) {
                                    i32 = vf2Var.l;
                                    i29 = -1;
                                    if (i32 == -1) {
                                        i32 = vf2Var.j;
                                    }
                                    vf2Var.l = i32;
                                    i33 = vf2Var.m;
                                    if (i33 == -1) {
                                        i33 = vf2Var.k;
                                    }
                                    vf2Var.m = i33;
                                } else {
                                    i29 = -1;
                                }
                                i30 = vf2Var.l;
                                if (i30 != i29) {
                                    f = -1.0f;
                                } else {
                                    f = -1.0f;
                                }
                                if (vf2Var.q) {
                                    if (vf2Var.w != -1.0f) {
                                        bArr5 = null;
                                    } else {
                                        bArr5 = null;
                                    }
                                    kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                } else {
                                    kk2Var = null;
                                }
                                nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                i28 = 2;
                            } else {
                                if ("application/x-subrip".equals(str9)) {
                                    nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                } else {
                                    if ("application/vobsub".equals(str9)) {
                                    }
                                    nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                }
                                i28 = 3;
                            }
                            break;
                        } else {
                            nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                            i28 = 1;
                        }
                        ni2 ni2VarO11111117 = yh2Var.o(vf2Var.f7922b, i28);
                        vf2Var.O = ni2VarO11111117;
                        ni2VarO11111117.a(nd2Var);
                        wf2Var3 = wf2Var4;
                        SparseArray<vf2> sparseArray11111117 = wf2Var3.f8149b;
                        vf2 vf2Var111111110 = wf2Var3.s;
                        sparseArray11111117.put(vf2Var111111110.f7922b, vf2Var111111110);
                        wf2Var3.s = null;
                        return true;
                    case ModuleDescriptor.MODULE_VERSION /* 20 */:
                        str5 = "audio/vnd.dts.hd";
                        str6 = str5;
                        iH = -1;
                        i23 = iH;
                        str9 = str6;
                        i7 = -1;
                        i24 = i7;
                        i25 = i23;
                        list2 = null;
                        boolean z111111112 = vf2Var.M;
                        if (true != vf2Var.L) {
                            i26 = 0;
                        } else {
                            i26 = 2;
                        }
                        i27 = (z111111112 ? 1 : 0) | i26;
                        if (wh1.e0(str9)) {
                            if (wh1.A0(str9)) {
                                if (vf2Var.n == 0) {
                                    i32 = vf2Var.l;
                                    i29 = -1;
                                    if (i32 == -1) {
                                        i32 = vf2Var.j;
                                    }
                                    vf2Var.l = i32;
                                    i33 = vf2Var.m;
                                    if (i33 == -1) {
                                        i33 = vf2Var.k;
                                    }
                                    vf2Var.m = i33;
                                } else {
                                    i29 = -1;
                                }
                                i30 = vf2Var.l;
                                if (i30 != i29) {
                                    f = -1.0f;
                                } else {
                                    f = -1.0f;
                                }
                                if (vf2Var.q) {
                                    if (vf2Var.w != -1.0f) {
                                        bArr5 = null;
                                    } else {
                                        bArr5 = null;
                                    }
                                    kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                } else {
                                    kk2Var = null;
                                }
                                nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                i28 = 2;
                            } else {
                                if ("application/x-subrip".equals(str9)) {
                                    nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                } else {
                                    if ("application/vobsub".equals(str9)) {
                                    }
                                    nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                }
                                i28 = 3;
                            }
                            break;
                        } else {
                            nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                            i28 = 1;
                        }
                        ni2 ni2VarO11111118 = yh2Var.o(vf2Var.f7922b, i28);
                        vf2Var.O = ni2VarO11111118;
                        ni2VarO11111118.a(nd2Var);
                        wf2Var3 = wf2Var4;
                        SparseArray<vf2> sparseArray11111118 = wf2Var3.f8149b;
                        vf2 vf2Var111111111 = wf2Var3.s;
                        sparseArray11111118.put(vf2Var111111111.f7922b, vf2Var111111111);
                        wf2Var3.s = null;
                        return true;
                    case 21:
                        str5 = "audio/x-flac";
                        listSingletonList2 = Collections.singletonList(vf2Var.h);
                        str8 = str5;
                        i20 = -1;
                        list3 = listSingletonList2;
                        list2 = list3;
                        i24 = i20;
                        str9 = str8;
                        i25 = -1;
                        boolean z111111113 = vf2Var.M;
                        if (true != vf2Var.L) {
                            i26 = 0;
                        } else {
                            i26 = 2;
                        }
                        i27 = (z111111113 ? 1 : 0) | i26;
                        if (wh1.e0(str9)) {
                            if (wh1.A0(str9)) {
                                if (vf2Var.n == 0) {
                                    i32 = vf2Var.l;
                                    i29 = -1;
                                    if (i32 == -1) {
                                        i32 = vf2Var.j;
                                    }
                                    vf2Var.l = i32;
                                    i33 = vf2Var.m;
                                    if (i33 == -1) {
                                        i33 = vf2Var.k;
                                    }
                                    vf2Var.m = i33;
                                } else {
                                    i29 = -1;
                                }
                                i30 = vf2Var.l;
                                if (i30 != i29) {
                                    f = -1.0f;
                                } else {
                                    f = -1.0f;
                                }
                                if (vf2Var.q) {
                                    if (vf2Var.w != -1.0f) {
                                        bArr5 = null;
                                    } else {
                                        bArr5 = null;
                                    }
                                    kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                } else {
                                    kk2Var = null;
                                }
                                nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                i28 = 2;
                            } else {
                                if ("application/x-subrip".equals(str9)) {
                                    nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                } else {
                                    if ("application/vobsub".equals(str9)) {
                                    }
                                    nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                }
                                i28 = 3;
                            }
                            break;
                        } else {
                            nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                            i28 = 1;
                        }
                        ni2 ni2VarO11111119 = yh2Var.o(vf2Var.f7922b, i28);
                        vf2Var.O = ni2VarO11111119;
                        ni2VarO11111119.a(nd2Var);
                        wf2Var3 = wf2Var4;
                        SparseArray<vf2> sparseArray11111119 = wf2Var3.f8149b;
                        vf2 vf2Var111111112 = wf2Var3.s;
                        sparseArray11111119.put(vf2Var111111112.f7922b, vf2Var111111112);
                        wf2Var3.s = null;
                        return true;
                    case 22:
                        dk2Var = new dk2(vf2Var.h);
                        byte[] bArr13 = dk2Var.f4128a;
                        int i45 = dk2Var.f4129b;
                        int i46 = i45 + 1;
                        dk2Var.f4129b = i46;
                        byte b5 = bArr13[i45];
                        dk2Var.f4129b = i46 + 1;
                        i21 = ((bArr13[i46] & 255) << 8) | (b5 & 255);
                        if (i21 != 1) {
                            if (i21 == 65534) {
                                dk2Var.f(24);
                                jM = dk2Var.m();
                                uuid = wf2.b0;
                                if (jM == uuid.getMostSignificantBits()) {
                                }
                                break;
                            }
                            z4 = false;
                            if (z4) {
                                iH = hk2.h(vf2Var.H);
                                if (iH == 0) {
                                    i22 = vf2Var.H;
                                    sb = new StringBuilder(75);
                                    sb.append("Unsupported PCM bit depth: ");
                                    sb.append(i22);
                                    sb.append(". Setting mimeType to audio/x-unknown");
                                    string = sb.toString();
                                }
                                str6 = "audio/raw";
                                i23 = iH;
                                str9 = str6;
                                i7 = -1;
                                i24 = i7;
                                i25 = i23;
                                list2 = null;
                                boolean z111111114 = vf2Var.M;
                                if (true != vf2Var.L) {
                                    i26 = 0;
                                } else {
                                    i26 = 2;
                                }
                                i27 = (z111111114 ? 1 : 0) | i26;
                                if (wh1.e0(str9)) {
                                    if (wh1.A0(str9)) {
                                        if (vf2Var.n == 0) {
                                            i32 = vf2Var.l;
                                            i29 = -1;
                                            if (i32 == -1) {
                                                i32 = vf2Var.j;
                                            }
                                            vf2Var.l = i32;
                                            i33 = vf2Var.m;
                                            if (i33 == -1) {
                                                i33 = vf2Var.k;
                                            }
                                            vf2Var.m = i33;
                                        } else {
                                            i29 = -1;
                                        }
                                        i30 = vf2Var.l;
                                        if (i30 != i29) {
                                            f = -1.0f;
                                        } else {
                                            f = -1.0f;
                                        }
                                        if (vf2Var.q) {
                                            if (vf2Var.w != -1.0f) {
                                                bArr5 = null;
                                            } else {
                                                bArr5 = null;
                                            }
                                            kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                        } else {
                                            kk2Var = null;
                                        }
                                        nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                        i28 = 2;
                                    } else {
                                        if ("application/x-subrip".equals(str9)) {
                                            nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                        } else {
                                            if ("application/vobsub".equals(str9)) {
                                            }
                                            nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                        }
                                        i28 = 3;
                                    }
                                    break;
                                } else {
                                    nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                                    i28 = 1;
                                }
                                ni2 ni2VarO111111110 = yh2Var.o(vf2Var.f7922b, i28);
                                vf2Var.O = ni2VarO111111110;
                                ni2VarO111111110.a(nd2Var);
                                wf2Var3 = wf2Var4;
                                SparseArray<vf2> sparseArray111111110 = wf2Var3.f8149b;
                                vf2 vf2Var111111113 = wf2Var3.s;
                                sparseArray111111110.put(vf2Var111111113.f7922b, vf2Var111111113);
                                wf2Var3.s = null;
                                return true;
                            }
                            string = "Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown";
                            Log.w("MatroskaExtractor", string);
                            str9 = "audio/x-unknown";
                            i7 = -1;
                            i23 = -1;
                            i24 = i7;
                            i25 = i23;
                            list2 = null;
                            boolean z111111115 = vf2Var.M;
                            if (true != vf2Var.L) {
                                i26 = 0;
                            } else {
                                i26 = 2;
                            }
                            i27 = (z111111115 ? 1 : 0) | i26;
                            if (wh1.e0(str9)) {
                                if (wh1.A0(str9)) {
                                    if (vf2Var.n == 0) {
                                        i32 = vf2Var.l;
                                        i29 = -1;
                                        if (i32 == -1) {
                                            i32 = vf2Var.j;
                                        }
                                        vf2Var.l = i32;
                                        i33 = vf2Var.m;
                                        if (i33 == -1) {
                                            i33 = vf2Var.k;
                                        }
                                        vf2Var.m = i33;
                                    } else {
                                        i29 = -1;
                                    }
                                    i30 = vf2Var.l;
                                    if (i30 != i29) {
                                        f = -1.0f;
                                    } else {
                                        f = -1.0f;
                                    }
                                    if (vf2Var.q) {
                                        if (vf2Var.w != -1.0f) {
                                            bArr5 = null;
                                        } else {
                                            bArr5 = null;
                                        }
                                        kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                    } else {
                                        kk2Var = null;
                                    }
                                    nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                    i28 = 2;
                                } else {
                                    if ("application/x-subrip".equals(str9)) {
                                        nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                    } else {
                                        if ("application/vobsub".equals(str9)) {
                                        }
                                        nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                    }
                                    i28 = 3;
                                }
                                break;
                            } else {
                                nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                                i28 = 1;
                            }
                            ni2 ni2VarO111111111 = yh2Var.o(vf2Var.f7922b, i28);
                            vf2Var.O = ni2VarO111111111;
                            ni2VarO111111111.a(nd2Var);
                            wf2Var3 = wf2Var4;
                            SparseArray<vf2> sparseArray111111111 = wf2Var3.f8149b;
                            vf2 vf2Var111111114 = wf2Var3.s;
                            sparseArray111111111.put(vf2Var111111114.f7922b, vf2Var111111114);
                            wf2Var3.s = null;
                            return true;
                        }
                        z4 = true;
                        if (z4) {
                            iH = hk2.h(vf2Var.H);
                            if (iH == 0) {
                                i22 = vf2Var.H;
                                sb = new StringBuilder(75);
                                sb.append("Unsupported PCM bit depth: ");
                                sb.append(i22);
                                sb.append(". Setting mimeType to audio/x-unknown");
                                string = sb.toString();
                            }
                            str6 = "audio/raw";
                            i23 = iH;
                            str9 = str6;
                            i7 = -1;
                            i24 = i7;
                            i25 = i23;
                            list2 = null;
                            boolean z111111116 = vf2Var.M;
                            if (true != vf2Var.L) {
                                i26 = 0;
                            } else {
                                i26 = 2;
                            }
                            i27 = (z111111116 ? 1 : 0) | i26;
                            if (wh1.e0(str9)) {
                                if (wh1.A0(str9)) {
                                    if (vf2Var.n == 0) {
                                        i32 = vf2Var.l;
                                        i29 = -1;
                                        if (i32 == -1) {
                                            i32 = vf2Var.j;
                                        }
                                        vf2Var.l = i32;
                                        i33 = vf2Var.m;
                                        if (i33 == -1) {
                                            i33 = vf2Var.k;
                                        }
                                        vf2Var.m = i33;
                                    } else {
                                        i29 = -1;
                                    }
                                    i30 = vf2Var.l;
                                    if (i30 != i29) {
                                        f = -1.0f;
                                    } else {
                                        f = -1.0f;
                                    }
                                    if (vf2Var.q) {
                                        if (vf2Var.w != -1.0f) {
                                            bArr5 = null;
                                        } else {
                                            bArr5 = null;
                                        }
                                        kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                    } else {
                                        kk2Var = null;
                                    }
                                    nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                    i28 = 2;
                                } else {
                                    if ("application/x-subrip".equals(str9)) {
                                        nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                    } else {
                                        if ("application/vobsub".equals(str9)) {
                                        }
                                        nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                    }
                                    i28 = 3;
                                }
                                break;
                            } else {
                                nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                                i28 = 1;
                            }
                            ni2 ni2VarO111111112 = yh2Var.o(vf2Var.f7922b, i28);
                            vf2Var.O = ni2VarO111111112;
                            ni2VarO111111112.a(nd2Var);
                            wf2Var3 = wf2Var4;
                            SparseArray<vf2> sparseArray111111112 = wf2Var3.f8149b;
                            vf2 vf2Var111111115 = wf2Var3.s;
                            sparseArray111111112.put(vf2Var111111115.f7922b, vf2Var111111115);
                            wf2Var3.s = null;
                            return true;
                        }
                        string = "Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown";
                        Log.w("MatroskaExtractor", string);
                        str9 = "audio/x-unknown";
                        i7 = -1;
                        i23 = -1;
                        i24 = i7;
                        i25 = i23;
                        list2 = null;
                        boolean z111111117 = vf2Var.M;
                        if (true != vf2Var.L) {
                            i26 = 0;
                        } else {
                            i26 = 2;
                        }
                        i27 = (z111111117 ? 1 : 0) | i26;
                        if (wh1.e0(str9)) {
                            if (wh1.A0(str9)) {
                                if (vf2Var.n == 0) {
                                    i32 = vf2Var.l;
                                    i29 = -1;
                                    if (i32 == -1) {
                                        i32 = vf2Var.j;
                                    }
                                    vf2Var.l = i32;
                                    i33 = vf2Var.m;
                                    if (i33 == -1) {
                                        i33 = vf2Var.k;
                                    }
                                    vf2Var.m = i33;
                                } else {
                                    i29 = -1;
                                }
                                i30 = vf2Var.l;
                                if (i30 != i29) {
                                    f = -1.0f;
                                } else {
                                    f = -1.0f;
                                }
                                if (vf2Var.q) {
                                    if (vf2Var.w != -1.0f) {
                                        bArr5 = null;
                                    } else {
                                        bArr5 = null;
                                    }
                                    kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                } else {
                                    kk2Var = null;
                                }
                                nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                i28 = 2;
                            } else {
                                if ("application/x-subrip".equals(str9)) {
                                    nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                } else {
                                    if ("application/vobsub".equals(str9)) {
                                    }
                                    nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                }
                                i28 = 3;
                            }
                            break;
                        } else {
                            nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                            i28 = 1;
                        }
                        ni2 ni2VarO111111113 = yh2Var.o(vf2Var.f7922b, i28);
                        vf2Var.O = ni2VarO111111113;
                        ni2VarO111111113.a(nd2Var);
                        wf2Var3 = wf2Var4;
                        SparseArray<vf2> sparseArray111111113 = wf2Var3.f8149b;
                        vf2 vf2Var111111116 = wf2Var3.s;
                        sparseArray111111113.put(vf2Var111111116.f7922b, vf2Var111111116);
                        wf2Var3.s = null;
                        return true;
                    case 23:
                        iH = hk2.h(vf2Var.H);
                        if (iH == 0) {
                            i22 = vf2Var.H;
                            sb = new StringBuilder(75);
                            sb.append("Unsupported PCM bit depth: ");
                            sb.append(i22);
                            sb.append(". Setting mimeType to audio/x-unknown");
                            string = sb.toString();
                            Log.w("MatroskaExtractor", string);
                            str9 = "audio/x-unknown";
                            i7 = -1;
                            i23 = -1;
                            i24 = i7;
                            i25 = i23;
                            list2 = null;
                            boolean z111111118 = vf2Var.M;
                            if (true != vf2Var.L) {
                                i26 = 0;
                            } else {
                                i26 = 2;
                            }
                            i27 = (z111111118 ? 1 : 0) | i26;
                            if (wh1.e0(str9)) {
                                if (wh1.A0(str9)) {
                                    if (vf2Var.n == 0) {
                                        i32 = vf2Var.l;
                                        i29 = -1;
                                        if (i32 == -1) {
                                            i32 = vf2Var.j;
                                        }
                                        vf2Var.l = i32;
                                        i33 = vf2Var.m;
                                        if (i33 == -1) {
                                            i33 = vf2Var.k;
                                        }
                                        vf2Var.m = i33;
                                    } else {
                                        i29 = -1;
                                    }
                                    i30 = vf2Var.l;
                                    if (i30 != i29) {
                                        f = -1.0f;
                                    } else {
                                        f = -1.0f;
                                    }
                                    if (vf2Var.q) {
                                        if (vf2Var.w != -1.0f) {
                                            bArr5 = null;
                                        } else {
                                            bArr5 = null;
                                        }
                                        kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                    } else {
                                        kk2Var = null;
                                    }
                                    nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                    i28 = 2;
                                } else {
                                    if ("application/x-subrip".equals(str9)) {
                                        nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                    } else {
                                        if ("application/vobsub".equals(str9)) {
                                        }
                                        nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                    }
                                    i28 = 3;
                                }
                                break;
                            } else {
                                nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                                i28 = 1;
                            }
                            ni2 ni2VarO111111114 = yh2Var.o(vf2Var.f7922b, i28);
                            vf2Var.O = ni2VarO111111114;
                            ni2VarO111111114.a(nd2Var);
                            wf2Var3 = wf2Var4;
                            SparseArray<vf2> sparseArray111111114 = wf2Var3.f8149b;
                            vf2 vf2Var111111117 = wf2Var3.s;
                            sparseArray111111114.put(vf2Var111111117.f7922b, vf2Var111111117);
                            wf2Var3.s = null;
                            return true;
                        }
                        str6 = "audio/raw";
                        i23 = iH;
                        str9 = str6;
                        i7 = -1;
                        i24 = i7;
                        i25 = i23;
                        list2 = null;
                        boolean z111111119 = vf2Var.M;
                        if (true != vf2Var.L) {
                            i26 = 0;
                        } else {
                            i26 = 2;
                        }
                        i27 = (z111111119 ? 1 : 0) | i26;
                        if (wh1.e0(str9)) {
                            if (wh1.A0(str9)) {
                                if (vf2Var.n == 0) {
                                    i32 = vf2Var.l;
                                    i29 = -1;
                                    if (i32 == -1) {
                                        i32 = vf2Var.j;
                                    }
                                    vf2Var.l = i32;
                                    i33 = vf2Var.m;
                                    if (i33 == -1) {
                                        i33 = vf2Var.k;
                                    }
                                    vf2Var.m = i33;
                                } else {
                                    i29 = -1;
                                }
                                i30 = vf2Var.l;
                                if (i30 != i29) {
                                    f = -1.0f;
                                } else {
                                    f = -1.0f;
                                }
                                if (vf2Var.q) {
                                    if (vf2Var.w != -1.0f) {
                                        bArr5 = null;
                                    } else {
                                        bArr5 = null;
                                    }
                                    kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                } else {
                                    kk2Var = null;
                                }
                                nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                i28 = 2;
                            } else {
                                if ("application/x-subrip".equals(str9)) {
                                    nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                } else {
                                    if ("application/vobsub".equals(str9)) {
                                    }
                                    nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                }
                                i28 = 3;
                            }
                            break;
                        } else {
                            nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                            i28 = 1;
                        }
                        ni2 ni2VarO111111115 = yh2Var.o(vf2Var.f7922b, i28);
                        vf2Var.O = ni2VarO111111115;
                        ni2VarO111111115.a(nd2Var);
                        wf2Var3 = wf2Var4;
                        SparseArray<vf2> sparseArray111111115 = wf2Var3.f8149b;
                        vf2 vf2Var111111118 = wf2Var3.s;
                        sparseArray111111115.put(vf2Var111111118.f7922b, vf2Var111111118);
                        wf2Var3.s = null;
                        return true;
                    case 24:
                        str5 = "application/x-subrip";
                        str6 = str5;
                        iH = -1;
                        i23 = iH;
                        str9 = str6;
                        i7 = -1;
                        i24 = i7;
                        i25 = i23;
                        list2 = null;
                        boolean z1111111110 = vf2Var.M;
                        if (true != vf2Var.L) {
                            i26 = 0;
                        } else {
                            i26 = 2;
                        }
                        i27 = (z1111111110 ? 1 : 0) | i26;
                        if (wh1.e0(str9)) {
                            if (wh1.A0(str9)) {
                                if (vf2Var.n == 0) {
                                    i32 = vf2Var.l;
                                    i29 = -1;
                                    if (i32 == -1) {
                                        i32 = vf2Var.j;
                                    }
                                    vf2Var.l = i32;
                                    i33 = vf2Var.m;
                                    if (i33 == -1) {
                                        i33 = vf2Var.k;
                                    }
                                    vf2Var.m = i33;
                                } else {
                                    i29 = -1;
                                }
                                i30 = vf2Var.l;
                                if (i30 != i29) {
                                    f = -1.0f;
                                } else {
                                    f = -1.0f;
                                }
                                if (vf2Var.q) {
                                    if (vf2Var.w != -1.0f) {
                                        bArr5 = null;
                                    } else {
                                        bArr5 = null;
                                    }
                                    kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                } else {
                                    kk2Var = null;
                                }
                                nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                i28 = 2;
                            } else {
                                if ("application/x-subrip".equals(str9)) {
                                    nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                } else {
                                    if ("application/vobsub".equals(str9)) {
                                    }
                                    nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                }
                                i28 = 3;
                            }
                            break;
                        } else {
                            nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                            i28 = 1;
                        }
                        ni2 ni2VarO111111116 = yh2Var.o(vf2Var.f7922b, i28);
                        vf2Var.O = ni2VarO111111116;
                        ni2VarO111111116.a(nd2Var);
                        wf2Var3 = wf2Var4;
                        SparseArray<vf2> sparseArray111111116 = wf2Var3.f8149b;
                        vf2 vf2Var111111119 = wf2Var3.s;
                        sparseArray111111116.put(vf2Var111111119.f7922b, vf2Var111111119);
                        wf2Var3.s = null;
                        return true;
                    case 25:
                        str5 = "application/vobsub";
                        listSingletonList2 = Collections.singletonList(vf2Var.h);
                        str8 = str5;
                        i20 = -1;
                        list3 = listSingletonList2;
                        list2 = list3;
                        i24 = i20;
                        str9 = str8;
                        i25 = -1;
                        boolean z1111111111 = vf2Var.M;
                        if (true != vf2Var.L) {
                            i26 = 0;
                        } else {
                            i26 = 2;
                        }
                        i27 = (z1111111111 ? 1 : 0) | i26;
                        if (wh1.e0(str9)) {
                            if (wh1.A0(str9)) {
                                if (vf2Var.n == 0) {
                                    i32 = vf2Var.l;
                                    i29 = -1;
                                    if (i32 == -1) {
                                        i32 = vf2Var.j;
                                    }
                                    vf2Var.l = i32;
                                    i33 = vf2Var.m;
                                    if (i33 == -1) {
                                        i33 = vf2Var.k;
                                    }
                                    vf2Var.m = i33;
                                } else {
                                    i29 = -1;
                                }
                                i30 = vf2Var.l;
                                if (i30 != i29) {
                                    f = -1.0f;
                                } else {
                                    f = -1.0f;
                                }
                                if (vf2Var.q) {
                                    if (vf2Var.w != -1.0f) {
                                        bArr5 = null;
                                    } else {
                                        bArr5 = null;
                                    }
                                    kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                } else {
                                    kk2Var = null;
                                }
                                nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                i28 = 2;
                            } else {
                                if ("application/x-subrip".equals(str9)) {
                                    nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                } else {
                                    if ("application/vobsub".equals(str9)) {
                                    }
                                    nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                }
                                i28 = 3;
                            }
                            break;
                        } else {
                            nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                            i28 = 1;
                        }
                        ni2 ni2VarO111111117 = yh2Var.o(vf2Var.f7922b, i28);
                        vf2Var.O = ni2VarO111111117;
                        ni2VarO111111117.a(nd2Var);
                        wf2Var3 = wf2Var4;
                        SparseArray<vf2> sparseArray111111117 = wf2Var3.f8149b;
                        vf2 vf2Var1111111110 = wf2Var3.s;
                        sparseArray111111117.put(vf2Var1111111110.f7922b, vf2Var1111111110);
                        wf2Var3.s = null;
                        return true;
                    case 26:
                        str5 = "application/pgs";
                        str6 = str5;
                        iH = -1;
                        i23 = iH;
                        str9 = str6;
                        i7 = -1;
                        i24 = i7;
                        i25 = i23;
                        list2 = null;
                        boolean z1111111112 = vf2Var.M;
                        if (true != vf2Var.L) {
                            i26 = 0;
                        } else {
                            i26 = 2;
                        }
                        i27 = (z1111111112 ? 1 : 0) | i26;
                        if (wh1.e0(str9)) {
                            if (wh1.A0(str9)) {
                                if (vf2Var.n == 0) {
                                    i32 = vf2Var.l;
                                    i29 = -1;
                                    if (i32 == -1) {
                                        i32 = vf2Var.j;
                                    }
                                    vf2Var.l = i32;
                                    i33 = vf2Var.m;
                                    if (i33 == -1) {
                                        i33 = vf2Var.k;
                                    }
                                    vf2Var.m = i33;
                                } else {
                                    i29 = -1;
                                }
                                i30 = vf2Var.l;
                                if (i30 != i29) {
                                    f = -1.0f;
                                } else {
                                    f = -1.0f;
                                }
                                if (vf2Var.q) {
                                    if (vf2Var.w != -1.0f) {
                                        bArr5 = null;
                                    } else {
                                        bArr5 = null;
                                    }
                                    kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                } else {
                                    kk2Var = null;
                                }
                                nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                i28 = 2;
                            } else {
                                if ("application/x-subrip".equals(str9)) {
                                    nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                } else {
                                    if ("application/vobsub".equals(str9)) {
                                    }
                                    nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                }
                                i28 = 3;
                            }
                            break;
                        } else {
                            nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                            i28 = 1;
                        }
                        ni2 ni2VarO111111118 = yh2Var.o(vf2Var.f7922b, i28);
                        vf2Var.O = ni2VarO111111118;
                        ni2VarO111111118.a(nd2Var);
                        wf2Var3 = wf2Var4;
                        SparseArray<vf2> sparseArray111111118 = wf2Var3.f8149b;
                        vf2 vf2Var1111111111 = wf2Var3.s;
                        sparseArray111111118.put(vf2Var1111111111.f7922b, vf2Var1111111111);
                        wf2Var3.s = null;
                        return true;
                    case 27:
                        byte[] bArr14 = vf2Var.h;
                        str5 = "application/dvbsubs";
                        listSingletonList2 = Collections.singletonList(new byte[]{bArr14[0], bArr14[1], bArr14[2], bArr14[3]});
                        str8 = str5;
                        i20 = -1;
                        list3 = listSingletonList2;
                        list2 = list3;
                        i24 = i20;
                        str9 = str8;
                        i25 = -1;
                        boolean z1111111113 = vf2Var.M;
                        if (true != vf2Var.L) {
                            i26 = 0;
                        } else {
                            i26 = 2;
                        }
                        i27 = (z1111111113 ? 1 : 0) | i26;
                        if (wh1.e0(str9)) {
                            if (wh1.A0(str9)) {
                                if (vf2Var.n == 0) {
                                    i32 = vf2Var.l;
                                    i29 = -1;
                                    if (i32 == -1) {
                                        i32 = vf2Var.j;
                                    }
                                    vf2Var.l = i32;
                                    i33 = vf2Var.m;
                                    if (i33 == -1) {
                                        i33 = vf2Var.k;
                                    }
                                    vf2Var.m = i33;
                                } else {
                                    i29 = -1;
                                }
                                i30 = vf2Var.l;
                                if (i30 != i29) {
                                    f = -1.0f;
                                } else {
                                    f = -1.0f;
                                }
                                if (vf2Var.q) {
                                    if (vf2Var.w != -1.0f) {
                                        bArr5 = null;
                                    } else {
                                        bArr5 = null;
                                    }
                                    kk2Var = new kk2(vf2Var.r, vf2Var.t, vf2Var.s, bArr5);
                                } else {
                                    kk2Var = null;
                                }
                                nd2Var = nd2.a(Integer.toString(i6), str9, null, i24, vf2Var.j, vf2Var.k, list2, -1, f, vf2Var.o, vf2Var.p, kk2Var, vf2Var.i);
                                i28 = 2;
                            } else {
                                if ("application/x-subrip".equals(str9)) {
                                    nd2Var = nd2.e(Integer.toString(i6), str9, null, i27, vf2Var.N, vf2Var.i, Long.MAX_VALUE, Collections.emptyList());
                                } else {
                                    if ("application/vobsub".equals(str9)) {
                                    }
                                    nd2Var = new nd2(Integer.toString(i6), null, str9, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, vf2Var.N, -1, Long.MAX_VALUE, list2, vf2Var.i, null);
                                }
                                i28 = 3;
                            }
                            break;
                        } else {
                            nd2Var = nd2.c(Integer.toString(i6), str9, null, i24, vf2Var.G, vf2Var.I, i25, list2, vf2Var.i, i27, vf2Var.N);
                            i28 = 1;
                        }
                        ni2 ni2VarO111111119 = yh2Var.o(vf2Var.f7922b, i28);
                        vf2Var.O = ni2VarO111111119;
                        ni2VarO111111119.a(nd2Var);
                        wf2Var3 = wf2Var4;
                        SparseArray<vf2> sparseArray111111119 = wf2Var3.f8149b;
                        vf2 vf2Var1111111112 = wf2Var3.s;
                        sparseArray111111119.put(vf2Var1111111112.f7922b, vf2Var1111111112);
                        wf2Var3.s = null;
                        return true;
                    default:
                        throw new qd2("Unrecognized codec identifier.");
                }
            }
            int i47 = sf2Var.f7272d;
            if (i47 == 0) {
                int i48 = 4;
                long jC = sf2Var.f7271c.c(if2Var, z, z2, 4);
                if (jC == -2) {
                    if2Var.f5177e = z2 ? 1 : 0;
                    while (true) {
                        if2Var.c(sf2Var.f7269a, z2 ? 1 : 0, i48);
                        int iA = yf2.a(sf2Var.f7269a[z2 ? 1 : 0]);
                        if (iA != -1 && iA <= i48) {
                            int iB = (int) yf2.b(sf2Var.f7269a, iA, z2);
                            wf2 wf2Var5 = sf2Var.g.f7682a;
                            z2 = false;
                            z2 = false;
                            if (iB == 357149030 || iB == 524531317 || iB == 475249515 || iB == 374648427) {
                                if2Var.b(iA, false);
                                jC = iB;
                            }
                        }
                        if2Var.b(1, z2);
                        i48 = 4;
                    }
                }
                z = true;
                if (jC == -1) {
                    return z2;
                }
                sf2Var.f7273e = (int) jC;
                sf2Var.f7272d = 1;
            } else {
                if (i47 == z) {
                }
                uf2Var = sf2Var.g;
                i = sf2Var.f7273e;
                wf2Var = uf2Var.f7682a;
                switch (i) {
                    case 131:
                    case 136:
                    case 155:
                    case 159:
                    case 176:
                    case 179:
                    case 186:
                    case 215:
                    case 231:
                    case 241:
                    case 251:
                    case 16980:
                    case 17029:
                    case 17143:
                    case 18401:
                    case 18408:
                    case 20529:
                    case 20530:
                    case 21420:
                    case 21432:
                    case 21680:
                    case 21682:
                    case 21690:
                    case 21930:
                    case 21945:
                    case 21946:
                    case 21947:
                    case 21948:
                    case 21949:
                    case 22186:
                    case 22203:
                    case 25188:
                    case 2352003:
                    case 2807729:
                        c2 = 2;
                        break;
                    case 134:
                    case 17026:
                    case 2274716:
                        c2 = 3;
                        break;
                    case 160:
                    case 174:
                    case 183:
                    case 187:
                    case 224:
                    case 225:
                    case 18407:
                    case 19899:
                    case 20532:
                    case 20533:
                    case 21936:
                    case 21968:
                    case 25152:
                    case 28032:
                    case 30320:
                    case 290298740:
                    case 357149030:
                    case 374648427:
                    case 408125543:
                    case 440786851:
                    case 475249515:
                    case 524531317:
                        c2 = 1;
                        break;
                    case 161:
                    case 163:
                    case 16981:
                    case 18402:
                    case 21419:
                    case 25506:
                    case 30322:
                        c2 = 4;
                        break;
                    case 181:
                    case 17545:
                    case 21969:
                    case 21970:
                    case 21971:
                    case 21972:
                    case 21973:
                    case 21974:
                    case 21975:
                    case 21976:
                    case 21977:
                    case 21978:
                        break;
                    default:
                        c2 = 0;
                        break;
                }
                if (c2 != 0) {
                    if (c2 != 1) {
                        if (c2 != 2) {
                            j4 = sf2Var.f;
                            if (j4 <= 8) {
                                uf2Var.f7682a.a(i, sf2Var.b(if2Var, (int) j4));
                                sf2Var.f7272d = 0;
                                return true;
                            }
                            StringBuilder sb2 = new StringBuilder(42);
                            sb2.append("Invalid integer size: ");
                            sb2.append(j4);
                            throw new qd2(sb2.toString());
                        }
                        if (c2 == 3) {
                            j5 = sf2Var.f;
                            if (j5 <= 2147483647L) {
                                StringBuilder sb3 = new StringBuilder(41);
                                sb3.append("String element size: ");
                                sb3.append(j5);
                                throw new qd2(sb3.toString());
                            }
                            i4 = (int) j5;
                            if (i4 == 0) {
                                str = "";
                            } else {
                                byte[] bArr15 = new byte[i4];
                                if2Var.a(bArr15, 0, i4, false);
                                str = new String(bArr15);
                            }
                            uf2Var.f7682a.g(i, str);
                            sf2Var.f7272d = 0;
                            return true;
                        }
                        if (c2 != 4) {
                            wf2Var.h(i, (int) sf2Var.f, if2Var);
                            sf2Var.f7272d = 0;
                            return true;
                        }
                        j6 = sf2Var.f;
                        if (j6 == 4 && j6 != 8) {
                            StringBuilder sb4 = new StringBuilder(40);
                            sb4.append("Invalid float size: ");
                            sb4.append(j6);
                            throw new qd2(sb4.toString());
                        }
                        i5 = (int) j6;
                        jB = sf2Var.b(if2Var, i5);
                        if (i5 == 4) {
                            dLongBitsToDouble = Float.intBitsToFloat((int) jB);
                        } else {
                            dLongBitsToDouble = Double.longBitsToDouble(jB);
                        }
                        uf2Var.f7682a.f(i, dLongBitsToDouble);
                        sf2Var.f7272d = 0;
                        return true;
                    }
                    j = if2Var.f5175c;
                    sf2Var.f7270b.add(new rf2(i, sf2Var.f + j));
                    uf2 uf2Var3 = sf2Var.g;
                    i2 = sf2Var.f7273e;
                    j2 = sf2Var.f;
                    wf2Var2 = uf2Var3.f7682a;
                    Objects.requireNonNull(wf2Var2);
                    if (i2 != 160) {
                        i3 = 0;
                        wf2Var2.W = false;
                    } else if (i2 != 174) {
                        i3 = 0;
                        wf2Var2.s = new vf2(null);
                    } else if (i2 != 187) {
                        if (i2 != 19899) {
                            wf2Var2.u = -1;
                            wf2Var2.v = -1L;
                        } else if (i2 != 20533) {
                            wf2Var2.s.f7925e = true;
                        } else if (i2 != 21968) {
                            wf2Var2.s.q = true;
                        } else if (i2 != 408125543) {
                            j3 = wf2Var2.o;
                            if (j3 == -1 && j3 != j) {
                                throw new qd2("Multiple Segment elements not supported");
                            }
                            wf2Var2.o = j;
                            wf2Var2.n = j2;
                        } else if (i2 != 475249515) {
                            wf2Var2.A = new yj2();
                            wf2Var2.B = new yj2();
                        } else if (i2 == 524531317 && !wf2Var2.t) {
                            if (wf2Var2.f8150c || wf2Var2.x == -1) {
                                yh2 yh2Var3 = wf2Var2.X;
                                yh2Var3.q = new nf2(wf2Var2.r);
                                yh2Var3.n.post(yh2Var3.l);
                                wf2Var2.t = true;
                            } else {
                                wf2Var2.w = true;
                            }
                        }
                        i3 = 0;
                    } else {
                        i3 = 0;
                        wf2Var2.C = false;
                    }
                    sf2Var.f7272d = i3;
                    return true;
                }
                if2Var.b((int) sf2Var.f, false);
                sf2Var.f7272d = 0;
                sf2Var2 = sf2Var;
            }
            sf2Var.f = sf2Var.f7271c.c(if2Var, z2, z, 8);
            sf2Var.f7272d = 2;
            uf2Var = sf2Var.g;
            i = sf2Var.f7273e;
            wf2Var = uf2Var.f7682a;
            switch (i) {
                case 131:
                case 136:
                case 155:
                case 159:
                case 176:
                case 179:
                case 186:
                case 215:
                case 231:
                case 241:
                case 251:
                case 16980:
                case 17029:
                case 17143:
                case 18401:
                case 18408:
                case 20529:
                case 20530:
                case 21420:
                case 21432:
                case 21680:
                case 21682:
                case 21690:
                case 21930:
                case 21945:
                case 21946:
                case 21947:
                case 21948:
                case 21949:
                case 22186:
                case 22203:
                case 25188:
                case 2352003:
                case 2807729:
                    c2 = 2;
                    break;
                case 134:
                case 17026:
                case 2274716:
                    c2 = 3;
                    break;
                case 160:
                case 174:
                case 183:
                case 187:
                case 224:
                case 225:
                case 18407:
                case 19899:
                case 20532:
                case 20533:
                case 21936:
                case 21968:
                case 25152:
                case 28032:
                case 30320:
                case 290298740:
                case 357149030:
                case 374648427:
                case 408125543:
                case 440786851:
                case 475249515:
                case 524531317:
                    c2 = 1;
                    break;
                case 161:
                case 163:
                case 16981:
                case 18402:
                case 21419:
                case 25506:
                case 30322:
                    c2 = 4;
                    break;
                case 181:
                case 17545:
                case 21969:
                case 21970:
                case 21971:
                case 21972:
                case 21973:
                case 21974:
                case 21975:
                case 21976:
                case 21977:
                case 21978:
                    break;
                default:
                    c2 = 0;
                    break;
            }
            if (c2 != 0) {
                if (c2 != 1) {
                    if (c2 != 2) {
                        j4 = sf2Var.f;
                        if (j4 <= 8) {
                            uf2Var.f7682a.a(i, sf2Var.b(if2Var, (int) j4));
                            sf2Var.f7272d = 0;
                            return true;
                        }
                        StringBuilder sb5 = new StringBuilder(42);
                        sb5.append("Invalid integer size: ");
                        sb5.append(j4);
                        throw new qd2(sb5.toString());
                    }
                    if (c2 == 3) {
                        if (c2 != 4) {
                            wf2Var.h(i, (int) sf2Var.f, if2Var);
                            sf2Var.f7272d = 0;
                            return true;
                        }
                        j6 = sf2Var.f;
                        if (j6 == 4) {
                        }
                        i5 = (int) j6;
                        jB = sf2Var.b(if2Var, i5);
                        if (i5 == 4) {
                            dLongBitsToDouble = Float.intBitsToFloat((int) jB);
                        } else {
                            dLongBitsToDouble = Double.longBitsToDouble(jB);
                        }
                        uf2Var.f7682a.f(i, dLongBitsToDouble);
                        sf2Var.f7272d = 0;
                        return true;
                    }
                    j5 = sf2Var.f;
                    if (j5 <= 2147483647L) {
                        StringBuilder sb6 = new StringBuilder(41);
                        sb6.append("String element size: ");
                        sb6.append(j5);
                        throw new qd2(sb6.toString());
                    }
                    i4 = (int) j5;
                    if (i4 == 0) {
                        str = "";
                    } else {
                        byte[] bArr16 = new byte[i4];
                        if2Var.a(bArr16, 0, i4, false);
                        str = new String(bArr16);
                    }
                    uf2Var.f7682a.g(i, str);
                    sf2Var.f7272d = 0;
                    return true;
                }
                j = if2Var.f5175c;
                sf2Var.f7270b.add(new rf2(i, sf2Var.f + j));
                uf2 uf2Var4 = sf2Var.g;
                i2 = sf2Var.f7273e;
                j2 = sf2Var.f;
                wf2Var2 = uf2Var4.f7682a;
                Objects.requireNonNull(wf2Var2);
                if (i2 != 160) {
                    i3 = 0;
                    wf2Var2.W = false;
                } else if (i2 != 174) {
                    i3 = 0;
                    wf2Var2.s = new vf2(null);
                } else if (i2 != 187) {
                    if (i2 != 19899) {
                        wf2Var2.u = -1;
                        wf2Var2.v = -1L;
                    } else if (i2 != 20533) {
                        wf2Var2.s.f7925e = true;
                    } else if (i2 != 21968) {
                        wf2Var2.s.q = true;
                    } else if (i2 != 408125543) {
                        j3 = wf2Var2.o;
                        if (j3 == -1) {
                        }
                        wf2Var2.o = j;
                        wf2Var2.n = j2;
                    } else if (i2 != 475249515) {
                        wf2Var2.A = new yj2();
                        wf2Var2.B = new yj2();
                    } else if (i2 == 524531317) {
                        if (wf2Var2.f8150c) {
                            yh2 yh2Var4 = wf2Var2.X;
                            yh2Var4.q = new nf2(wf2Var2.r);
                            yh2Var4.n.post(yh2Var4.l);
                            wf2Var2.t = true;
                        } else {
                            yh2 yh2Var5 = wf2Var2.X;
                            yh2Var5.q = new nf2(wf2Var2.r);
                            yh2Var5.n.post(yh2Var5.l);
                            wf2Var2.t = true;
                        }
                    }
                    i3 = 0;
                } else {
                    i3 = 0;
                    wf2Var2.C = false;
                }
                sf2Var.f7272d = i3;
                return true;
            }
            if2Var.b((int) sf2Var.f, false);
            sf2Var.f7272d = 0;
            sf2Var2 = sf2Var;
        }
    }

    public final long b(if2 if2Var, int i) throws InterruptedException, EOFException {
        if2Var.a(this.f7269a, 0, i, false);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j = (j << 8) | ((long) (this.f7269a[i2] & 255));
        }
        return j;
    }
}
