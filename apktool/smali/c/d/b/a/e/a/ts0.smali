.class public final Lc/d/b/a/e/a/ts0;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/us1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/us1<",
        "Landroid/os/ParcelFileDescriptor;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lc/d/b/a/e/a/wh;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/wh;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/e/a/ts0;->a:Lc/d/b/a/e/a/wh;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Throwable;)V
    .locals 4

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/ts0;->a:Lc/d/b/a/e/a/wh;

    .line 1
    invoke-static {p1}, Lb/v/c;->m0(Ljava/lang/Throwable;)Lc/d/b/a/e/a/xr2;

    move-result-object v1

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v2

    .line 2
    sget v3, Lc/d/b/a/e/a/wp1;->a:I

    if-eqz v2, :cond_1

    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_0

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v2, 0x1

    :goto_1
    if-eqz v2, :cond_2

    .line 3
    iget-object p1, v1, Lc/d/b/a/e/a/xr2;->c:Ljava/lang/String;

    goto :goto_2

    :cond_2
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    :goto_2
    new-instance v2, Lc/d/b/a/a/v/b/r;

    iget v1, v1, Lc/d/b/a/e/a/xr2;->b:I

    invoke-direct {v2, p1, v1}, Lc/d/b/a/a/v/b/r;-><init>(Ljava/lang/String;I)V

    .line 4
    invoke-interface {v0, v2}, Lc/d/b/a/e/a/wh;->q3(Lc/d/b/a/a/v/b/r;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    const-string v0, "Service can\'t call client"

    invoke-static {v0, p1}, Lb/v/c;->O0(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public final bridge synthetic b(Ljava/lang/Object;)V
    .locals 1

    check-cast p1, Landroid/os/ParcelFileDescriptor;

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/e/a/ts0;->a:Lc/d/b/a/e/a/wh;

    invoke-interface {v0, p1}, Lc/d/b/a/e/a/wh;->q1(Landroid/os/ParcelFileDescriptor;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    const-string v0, "Service can\'t call client"

    invoke-static {v0, p1}, Lb/v/c;->O0(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method
