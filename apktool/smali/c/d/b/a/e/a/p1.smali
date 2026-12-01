.class public final Lc/d/b/a/e/a/p1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/a/m;


# instance fields
.field public final a:Lc/d/b/a/e/a/j5;

.field public final b:Lc/d/b/a/a/q;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/j5;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lc/d/b/a/a/q;

    invoke-direct {v0}, Lc/d/b/a/a/q;-><init>()V

    iput-object v0, p0, Lc/d/b/a/e/a/p1;->b:Lc/d/b/a/a/q;

    iput-object p1, p0, Lc/d/b/a/e/a/p1;->a:Lc/d/b/a/e/a/j5;

    return-void
.end method


# virtual methods
.method public final a()Lc/d/b/a/a/q;
    .locals 2

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/p1;->a:Lc/d/b/a/e/a/j5;

    invoke-interface {v0}, Lc/d/b/a/e/a/j5;->h()Lc/d/b/a/e/a/a1;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lc/d/b/a/e/a/p1;->b:Lc/d/b/a/a/q;

    iget-object v1, p0, Lc/d/b/a/e/a/p1;->a:Lc/d/b/a/e/a/j5;

    invoke-interface {v1}, Lc/d/b/a/e/a/j5;->h()Lc/d/b/a/e/a/a1;

    move-result-object v1

    invoke-virtual {v0, v1}, Lc/d/b/a/a/q;->c(Lc/d/b/a/e/a/a1;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    const-string v1, "Exception occurred while getting video controller"

    invoke-static {v1, v0}, Lb/v/c;->p1(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_0
    :goto_0
    iget-object v0, p0, Lc/d/b/a/e/a/p1;->b:Lc/d/b/a/a/q;

    return-object v0
.end method
