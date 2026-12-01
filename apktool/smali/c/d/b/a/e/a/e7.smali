.class public final Lc/d/b/a/e/a/e7;
.super Lc/d/b/a/e/a/h6;
.source ""


# instance fields
.field public final synthetic b:Lc/d/b/a/e/a/g7;


# direct methods
.method public synthetic constructor <init>(Lc/d/b/a/e/a/g7;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/e7;->b:Lc/d/b/a/e/a/g7;

    invoke-direct {p0}, Lc/d/b/a/e/a/h6;-><init>()V

    return-void
.end method


# virtual methods
.method public final v0(Lc/d/b/a/e/a/z5;Ljava/lang/String;)V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/e7;->b:Lc/d/b/a/e/a/g7;

    .line 1
    iget-object v1, v0, Lc/d/b/a/e/a/g7;->b:Lc/d/b/a/a/t/e$a;

    if-nez v1, :cond_0

    return-void

    .line 2
    :cond_0
    invoke-static {v0, p1}, Lc/d/b/a/e/a/g7;->a(Lc/d/b/a/e/a/g7;Lc/d/b/a/e/a/z5;)Lc/d/b/a/a/t/e;

    move-result-object p1

    check-cast v1, Lc/d/a/d/l;

    .line 3
    iget-object v0, v1, Lc/d/a/d/l;->c:Lc/d/b/a/a/x/m;

    check-cast v0, Lc/d/b/a/e/a/wd;

    .line 4
    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    instance-of v1, p1, Lc/d/b/a/e/a/b6;

    if-eqz v1, :cond_1

    :try_start_0
    iget-object v0, v0, Lc/d/b/a/e/a/wd;->a:Lc/d/b/a/e/a/ed;

    check-cast p1, Lc/d/b/a/e/a/b6;

    .line 5
    iget-object p1, p1, Lc/d/b/a/e/a/b6;->a:Lc/d/b/a/e/a/z5;

    .line 6
    invoke-interface {v0, p1, p2}, Lc/d/b/a/e/a/ed;->Q0(Lc/d/b/a/e/a/z5;Ljava/lang/String;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    const-string p2, "#007 Could not call remote method."

    invoke-static {p2, p1}, Lb/v/c;->z1(Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_0

    :cond_1
    const-string p1, "Unexpected native custom template ad type."

    invoke-static {p1}, Lb/v/c;->t1(Ljava/lang/String;)V

    :goto_0
    return-void
.end method
