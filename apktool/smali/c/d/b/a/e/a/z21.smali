.class public final synthetic Lc/d/b/a/e/a/z21;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/u40;


# instance fields
.field public final b:Lc/d/b/a/e/a/m21;

.field public final c:Lc/d/b/a/e/a/ca;


# direct methods
.method public constructor <init>(Lc/d/b/a/e/a/m21;Lc/d/b/a/e/a/ca;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lc/d/b/a/e/a/z21;->b:Lc/d/b/a/e/a/m21;

    iput-object p2, p0, Lc/d/b/a/e/a/z21;->c:Lc/d/b/a/e/a/ca;

    return-void
.end method


# virtual methods
.method public final Q(Lc/d/b/a/e/a/xr2;)V
    .locals 3

    iget-object v0, p0, Lc/d/b/a/e/a/z21;->b:Lc/d/b/a/e/a/m21;

    iget-object v1, p0, Lc/d/b/a/e/a/z21;->c:Lc/d/b/a/e/a/ca;

    invoke-virtual {v0, p1}, Lc/d/b/a/e/a/m21;->Q(Lc/d/b/a/e/a/xr2;)V

    const-string v0, "#007 Could not call remote method."

    if-eqz v1, :cond_0

    :try_start_0
    invoke-interface {v1, p1}, Lc/d/b/a/e/a/ca;->s(Lc/d/b/a/e/a/xr2;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v2

    invoke-static {v0, v2}, Lb/v/c;->z1(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_0
    :goto_0
    if-eqz v1, :cond_1

    :try_start_1
    iget p1, p1, Lc/d/b/a/e/a/xr2;->b:I

    invoke-interface {v1, p1}, Lc/d/b/a/e/a/ca;->G(I)V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_1

    return-void

    :catch_1
    move-exception p1

    invoke-static {v0, p1}, Lb/v/c;->z1(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_1
    return-void
.end method
