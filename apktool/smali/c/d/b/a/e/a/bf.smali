.class public final Lc/d/b/a/e/a/bf;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/a/x/d;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/a/x/d<",
        "Ljava/lang/Object;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lc/d/b/a/e/a/ke;

.field public final synthetic b:Lc/d/b/a/e/a/ed;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ff;Lc/d/b/a/e/a/ke;Lc/d/b/a/e/a/ed;)V
    .locals 0

    iput-object p2, p0, Lc/d/b/a/e/a/bf;->a:Lc/d/b/a/e/a/ke;

    iput-object p3, p0, Lc/d/b/a/e/a/bf;->b:Lc/d/b/a/e/a/ed;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Lc/d/b/a/a/a;)V
    .locals 1

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/bf;->a:Lc/d/b/a/e/a/ke;

    invoke-virtual {p1}, Lc/d/b/a/a/a;->a()Lc/d/b/a/e/a/xr2;

    move-result-object p1

    invoke-interface {v0, p1}, Lc/d/b/a/e/a/ke;->s(Lc/d/b/a/e/a/xr2;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    const-string v0, ""

    invoke-static {v0, p1}, Lb/v/c;->p1(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method
