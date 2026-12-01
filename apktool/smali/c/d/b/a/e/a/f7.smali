.class public final Lc/d/b/a/e/a/f7;
.super Lc/d/b/a/e/a/k6;
.source ""


# instance fields
.field public final synthetic b:Lc/d/b/a/e/a/g7;


# direct methods
.method public synthetic constructor <init>(Lc/d/b/a/e/a/g7;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/f7;->b:Lc/d/b/a/e/a/g7;

    invoke-direct {p0}, Lc/d/b/a/e/a/k6;-><init>()V

    return-void
.end method


# virtual methods
.method public final V1(Lc/d/b/a/e/a/z5;)V
    .locals 4

    iget-object v0, p0, Lc/d/b/a/e/a/f7;->b:Lc/d/b/a/e/a/g7;

    .line 1
    iget-object v1, v0, Lc/d/b/a/e/a/g7;->a:Lc/d/b/a/a/t/e$b;

    .line 2
    invoke-static {v0, p1}, Lc/d/b/a/e/a/g7;->a(Lc/d/b/a/e/a/g7;Lc/d/b/a/e/a/z5;)Lc/d/b/a/a/t/e;

    move-result-object p1

    check-cast v1, Lc/d/a/d/l;

    .line 3
    iget-object v0, v1, Lc/d/a/d/l;->c:Lc/d/b/a/a/x/m;

    check-cast v0, Lc/d/b/a/e/a/wd;

    .line 4
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "#008 Must be called on the main UI thread."

    invoke-static {v1}, Lb/v/c;->e(Ljava/lang/String;)V

    move-object v1, p1

    check-cast v1, Lc/d/b/a/e/a/b6;

    .line 5
    :try_start_0
    iget-object v1, v1, Lc/d/b/a/e/a/b6;->a:Lc/d/b/a/e/a/z5;

    invoke-interface {v1}, Lc/d/b/a/e/a/z5;->f()Ljava/lang/String;

    move-result-object v1
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v1

    const-string v2, ""

    invoke-static {v2, v1}, Lb/v/c;->p1(Ljava/lang/String;Ljava/lang/Throwable;)V

    const/4 v1, 0x0

    .line 6
    :goto_0
    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "Adapter called onAdLoaded with template id "

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v3

    if-eqz v3, :cond_0

    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    goto :goto_1

    :cond_0
    new-instance v1, Ljava/lang/String;

    invoke-direct {v1, v2}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    :goto_1
    invoke-static {v1}, Lb/v/c;->h1(Ljava/lang/String;)V

    iput-object p1, v0, Lc/d/b/a/e/a/wd;->c:Lc/d/b/a/a/t/e;

    :try_start_1
    iget-object p1, v0, Lc/d/b/a/e/a/wd;->a:Lc/d/b/a/e/a/ed;

    invoke-interface {p1}, Lc/d/b/a/e/a/ed;->h()V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_2

    :catch_1
    move-exception p1

    const-string v0, "#007 Could not call remote method."

    invoke-static {v0, p1}, Lb/v/c;->z1(Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_2
    return-void
.end method
