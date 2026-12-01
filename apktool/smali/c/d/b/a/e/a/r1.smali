.class public final Lc/d/b/a/e/a/r1;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Lc/d/b/a/e/a/s1;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/s1;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/r1;->b:Lc/d/b/a/e/a/s1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/r1;->b:Lc/d/b/a/e/a/s1;

    iget-object v0, v0, Lc/d/b/a/e/a/s1;->b:Lc/d/b/a/e/a/t1;

    .line 1
    iget-object v0, v0, Lc/d/b/a/e/a/t1;->b:Lc/d/b/a/e/a/g;

    if-eqz v0, :cond_0

    const/4 v1, 0x1

    .line 2
    :try_start_0
    invoke-interface {v0, v1}, Lc/d/b/a/e/a/g;->L(I)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v0

    const-string v1, "Could not notify onAdFailedToLoad event."

    invoke-static {v1, v0}, Lb/v/c;->w1(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_0
    return-void
.end method
