.class public final Lc/d/b/a/e/a/ce;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lc/d/a/a;

.field public final synthetic c:Lc/d/b/a/e/a/de;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/de;Lc/d/a/a;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/ce;->c:Lc/d/b/a/e/a/de;

    iput-object p2, p0, Lc/d/b/a/e/a/ce;->b:Lc/d/a/a;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/ce;->c:Lc/d/b/a/e/a/de;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/de;->a:Lc/d/b/a/e/a/ed;

    .line 2
    iget-object v1, p0, Lc/d/b/a/e/a/ce;->b:Lc/d/a/a;

    invoke-static {v1}, Lb/v/c;->g0(Lc/d/a/a;)I

    move-result v1

    invoke-interface {v0, v1}, Lc/d/b/a/e/a/ed;->e0(I)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v0

    const-string v1, "#007 Could not call remote method."

    invoke-static {v1, v0}, Lb/v/c;->z1(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method
