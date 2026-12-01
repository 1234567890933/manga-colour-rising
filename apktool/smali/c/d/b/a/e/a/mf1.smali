.class public final Lc/d/b/a/e/a/mf1;
.super Lc/d/b/a/e/a/ln1;
.source ""


# instance fields
.field public final synthetic a:Lc/d/b/a/e/a/r0;

.field public final synthetic b:Lc/d/b/a/e/a/of1;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/of1;Lc/d/b/a/e/a/r0;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/mf1;->b:Lc/d/b/a/e/a/of1;

    iput-object p2, p0, Lc/d/b/a/e/a/mf1;->a:Lc/d/b/a/e/a/r0;

    invoke-direct {p0}, Lc/d/b/a/e/a/ln1;-><init>()V

    return-void
.end method


# virtual methods
.method public final n()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/mf1;->b:Lc/d/b/a/e/a/of1;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/of1;->g:Lc/d/b/a/e/a/mj0;

    if-eqz v0, :cond_0

    .line 2
    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/mf1;->a:Lc/d/b/a/e/a/r0;

    invoke-interface {v0}, Lc/d/b/a/e/a/r0;->c()V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v0

    const-string v1, "#007 Could not call remote method."

    invoke-static {v1, v0}, Lb/v/c;->z1(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_0
    return-void
.end method
