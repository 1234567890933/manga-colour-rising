.class public final Lc/d/b/a/e/a/cf;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/a/x/d;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/a/x/d<",
        "Lc/d/a/d/h;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lc/d/b/a/e/a/ne;

.field public final synthetic b:Lc/d/b/a/e/a/ed;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/ne;Lc/d/b/a/e/a/ed;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/cf;->a:Lc/d/b/a/e/a/ne;

    iput-object p2, p0, Lc/d/b/a/e/a/cf;->b:Lc/d/b/a/e/a/ed;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Lc/d/b/a/a/a;)V
    .locals 1

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/cf;->a:Lc/d/b/a/e/a/ne;

    invoke-virtual {p1}, Lc/d/b/a/a/a;->a()Lc/d/b/a/e/a/xr2;

    move-result-object p1

    invoke-interface {v0, p1}, Lc/d/b/a/e/a/ne;->s(Lc/d/b/a/e/a/xr2;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    const-string v0, ""

    invoke-static {v0, p1}, Lb/v/c;->p1(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method
