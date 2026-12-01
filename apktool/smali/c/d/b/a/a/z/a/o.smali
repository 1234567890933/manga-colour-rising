.class public final Lc/d/b/a/a/z/a/o;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lc/d/b/a/e/a/us1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lc/d/b/a/e/a/us1<",
        "Lc/d/b/a/a/z/a/c;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic a:Lc/d/b/a/e/a/gl;

.field public final synthetic b:Lc/d/b/a/a/z/a/r;


# direct methods
.method public constructor <init>(Lc/d/b/a/a/z/a/r;Lc/d/b/a/e/a/gl;)V
    .locals 0

    iput-object p1, p0, Lc/d/b/a/a/z/a/o;->b:Lc/d/b/a/a/z/a/r;

    iput-object p2, p0, Lc/d/b/a/a/z/a/o;->a:Lc/d/b/a/e/a/gl;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Throwable;)V
    .locals 3

    :try_start_0
    iget-object v0, p0, Lc/d/b/a/a/z/a/o;->a:Lc/d/b/a/e/a/gl;

    const-string v1, "Internal error. "

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v2

    if-eqz v2, :cond_0

    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/String;

    invoke-direct {p1, v1}, Ljava/lang/String;-><init>(Ljava/lang/String;)V

    :goto_0
    invoke-interface {v0, p1}, Lc/d/b/a/e/a/gl;->w(Ljava/lang/String;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    const-string v0, ""

    invoke-static {v0, p1}, Lb/v/c;->p1(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public final b(Ljava/lang/Object;)V
    .locals 4

    check-cast p1, Lc/d/b/a/a/z/a/c;

    :try_start_0
    sget-object v0, Lc/d/b/a/e/a/w2;->p4:Lc/d/b/a/e/a/o2;

    .line 1
    sget-object v1, Lc/d/b/a/e/a/ct2;->j:Lc/d/b/a/e/a/ct2;

    iget-object v2, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 2
    invoke-virtual {v2, v0}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const/4 v2, 0x0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lc/d/b/a/a/z/a/o;->b:Lc/d/b/a/a/z/a/r;

    .line 3
    iget-object v0, v0, Lc/d/b/a/a/z/a/r;->f:Lc/d/b/a/e/a/tm;

    .line 4
    iget v0, v0, Lc/d/b/a/e/a/tm;->d:I

    sget-object v3, Lc/d/b/a/e/a/w2;->r4:Lc/d/b/a/e/a/o2;

    .line 5
    iget-object v1, v1, Lc/d/b/a/e/a/ct2;->f:Lc/d/b/a/e/a/u2;

    .line 6
    invoke-virtual {v1, v3}, Lc/d/b/a/e/a/u2;->a(Lc/d/b/a/e/a/o2;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    if-lt v0, v1, :cond_1

    if-nez p1, :cond_0

    iget-object p1, p0, Lc/d/b/a/a/z/a/o;->a:Lc/d/b/a/e/a/gl;

    invoke-interface {p1, v2, v2, v2}, Lc/d/b/a/e/a/gl;->S(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V

    return-void

    :cond_0
    iget-object v0, p0, Lc/d/b/a/a/z/a/o;->a:Lc/d/b/a/e/a/gl;

    iget-object v1, p1, Lc/d/b/a/a/z/a/c;->a:Ljava/lang/String;

    iget-object v2, p1, Lc/d/b/a/a/z/a/c;->b:Ljava/lang/String;

    iget-object p1, p1, Lc/d/b/a/a/z/a/c;->c:Landroid/os/Bundle;

    invoke-interface {v0, v1, v2, p1}, Lc/d/b/a/e/a/gl;->S(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V

    return-void

    :cond_1
    if-nez p1, :cond_2

    iget-object p1, p0, Lc/d/b/a/a/z/a/o;->a:Lc/d/b/a/e/a/gl;

    invoke-interface {p1, v2, v2}, Lc/d/b/a/e/a/gl;->K(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_2
    iget-object v0, p0, Lc/d/b/a/a/z/a/o;->a:Lc/d/b/a/e/a/gl;

    iget-object v1, p1, Lc/d/b/a/a/z/a/c;->a:Ljava/lang/String;

    iget-object p1, p1, Lc/d/b/a/a/z/a/c;->b:Ljava/lang/String;

    invoke-interface {v0, v1, p1}, Lc/d/b/a/e/a/gl;->K(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    const-string v0, ""

    invoke-static {v0, p1}, Lb/v/c;->p1(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method
