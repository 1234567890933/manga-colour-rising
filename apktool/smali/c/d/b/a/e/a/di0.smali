.class public final synthetic Lc/d/b/a/e/a/di0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final b:Lc/d/b/a/e/a/fi0;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/fi0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/di0;->b:Lc/d/b/a/e/a/fi0;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Lc/d/b/a/e/a/di0;->b:Lc/d/b/a/e/a/fi0;

    :try_start_0
    invoke-virtual {v0}, Lc/d/b/a/e/a/fi0;->b()V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v0

    const-string v1, "#007 Could not call remote method."

    invoke-static {v1, v0}, Lb/v/c;->z1(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method
