package c.d.b.a.e.a;

/* JADX INFO: loaded from: classes.dex */
public final class wn0 implements a52 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a52 f8194a = new wn0();

    @Override // c.d.b.a.e.a.a52
    public final boolean b(int i) {
        to0 to0Var;
        switch (i) {
            case 0:
                to0Var = to0.DEBUGGER_STATE_UNSPECIFIED;
                break;
            case 1:
                to0Var = to0.DEBUGGER_STATE_NOT_INSTALLED;
                break;
            case 2:
                to0Var = to0.DEBUGGER_STATE_INSTALLED;
                break;
            case 3:
                to0Var = to0.DEBUGGER_STATE_ACTIVE;
                break;
            case 4:
                to0Var = to0.DEBUGGER_STATE_ENVVAR;
                break;
            case 5:
                to0Var = to0.DEBUGGER_STATE_MACHPORT;
                break;
            case 6:
                to0Var = to0.DEBUGGER_STATE_ENVVAR_MACHPORT;
                break;
            default:
                to0Var = null;
                break;
        }
        return to0Var != null;
    }
}
